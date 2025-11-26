package com.org.ComboPackReport.config;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import com.fasterxml.classmate.AnnotationConfiguration;

 

 
@SuppressWarnings("deprecation")
public class HibernateUtil {
     
    
     
    static public SessionFactory getSession(){
    	 SessionFactory factory=null;
    	try{
        	
           //sessionFactory = new AnnotationConfiguration.configure().buildSessionFactory();
        	
        	StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();  
            Metadata meta = new MetadataSources(ssr).getMetadataBuilder().build();  
          
            factory = meta.getSessionFactoryBuilder().build(); 
            return   factory;
 
        }catch (Throwable ex) {
            System.err.println("Session Factory could not be created." + ex);
            throw new ExceptionInInitializerError(ex);
        }  
    	
    }
     
    
     
}
