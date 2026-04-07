import entity.User;
import org.hibernate.cfg.Configuration;

void main() {
    Configuration cfg = new Configuration();
    cfg.configure();
    cfg.addAnnotatedClass(User.class);
    try (var sessionFactory = cfg.buildSessionFactory(); var session = sessionFactory.openSession()) {
        session.beginTransaction();

        session.persist(User.builder()
                .username("admin")
                .firstName("admin")
                .lastName("admin")
                .birthDate(LocalDate.now())
                .age(23)
                .build());

        session.getTransaction().commit();
    }
}
