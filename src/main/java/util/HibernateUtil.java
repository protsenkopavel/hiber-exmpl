package util;

import converter.BirthdayConverter;
import entity.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    public static SessionFactory buildSessionFactory() {
        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(User.class);
        cfg.addAttributeConverter(BirthdayConverter.class, true);
        return cfg.buildSessionFactory();
    }
}
