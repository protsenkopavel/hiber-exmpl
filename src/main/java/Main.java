import converter.BirthdayConverter;
import entity.Birthday;
import entity.Role;
import entity.User;
import org.hibernate.cfg.Configuration;

void main() {
    Configuration cfg = new Configuration();
    cfg.configure();
    cfg.addAnnotatedClass(User.class);
    cfg.addAttributeConverter(BirthdayConverter.class, true);
    try (var sessionFactory = cfg.buildSessionFactory(); var session = sessionFactory.openSession()) {
        session.beginTransaction();

        session.persist(User.builder()
                .username("admin")
                .firstName("admin")
                .lastName("admin")
                .role(Role.USER)
                .birthDate(new Birthday(LocalDate.now()))
                .age(23)
                .build());

        session.getTransaction().commit();
    }
}
