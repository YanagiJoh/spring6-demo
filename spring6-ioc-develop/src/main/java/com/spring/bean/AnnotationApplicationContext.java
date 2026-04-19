package com.spring.bean;

import com.spring.anno.Bean;
import com.spring.anno.Di;
import org.springframework.beans.factory.BeanFactory;

import java.io.File;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.net.URL;
import java.net.URLDecoder;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class AnnotationApplicationContext implements ApplicationContext {

    private Map<Class, Object> beanFactory = new HashMap<>();
    private static String rootPath;

    @Override
    public Object getBean(Class clazz) {
        return beanFactory.get(clazz);
    }

    public AnnotationApplicationContext(String basePackage) {

        try {
            String packagePath = basePackage.replaceAll("\\.", "\\\\");
            Enumeration<URL> urls = Thread.currentThread().getContextClassLoader().getResources(packagePath);

            while (urls.hasMoreElements()) {
                URL url = urls.nextElement();
                String filePath = URLDecoder.decode(url.getFile(), "utf-8");
                rootPath = filePath.substring(0, filePath.length() - packagePath.length());
                loadBean(new File(filePath));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        loadDi();

    }



    private void loadBean(File file) throws Exception {

        if (file.isDirectory()) {

            File[] childFiles = file.listFiles();

            if (childFiles == null || childFiles.length == 0) {
                return;
            }

            for (File child : childFiles) {

                if (child.isDirectory()) {
                    loadBean(child);
                } else {

                    String pathWithClass = child.getAbsolutePath().substring(rootPath.length() - 1);

                    if (pathWithClass.contains(".class")) {

                        String allName = pathWithClass.replaceAll("\\\\", ".").replace(".class", "");

                        Class clazz = Class.forName(allName);

                        if (!clazz.isInterface()) {

                            Bean annotation = (Bean) clazz.getAnnotation(Bean.class);

                            if (annotation != null) {
                                Object instance = clazz.getConstructor().newInstance();

                                if (clazz.getInterfaces().length > 0) {
                                    beanFactory.put(clazz.getInterfaces()[0],instance );
                                } else {
                                    beanFactory.put(clazz,instance );
                                }
                            }
                        }
                    }


                }
            }

        }
    }

//    public static void main() {
//
//        AnnotationApplicationContext context = new AnnotationApplicationContext("com.spring");
//        context.getBean()
//    }

    private void loadDi() {

        Set<Map.Entry<Class, Object>> entries = beanFactory.entrySet();

        for(Map.Entry<Class, Object> entry :entries){

            Object obj = entry.getValue();
            Class clazz = obj.getClass();
            Field[] fields = clazz.getDeclaredFields();

            for(Field field : fields){

                Di annotation = field.getAnnotation(Di.class);

                if(annotation != null){

                    field.setAccessible(true);

                    try {
                        field.set(obj,beanFactory.get(field.getType()));
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }

    }
}
