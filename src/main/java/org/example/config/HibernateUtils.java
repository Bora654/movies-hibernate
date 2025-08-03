package org.example.config;

import org.example.entities.Actor;
import org.example.entities.Genre;
import org.example.entities.Movie;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtils {
    private SessionFactory sessionFactory;


    public SessionFactory getSessionFactory() {
        if(sessionFactory == null){
            Configuration configuration = new Configuration();
            configuration.addAnnotatedClasses(Actor.class);
            configuration.addAnnotatedClasses(Movie.class);
            configuration.addAnnotatedClasses(Genre.class);
            return configuration.buildSessionFactory();

        }else{
            return this.sessionFactory;

        }
    }
}
