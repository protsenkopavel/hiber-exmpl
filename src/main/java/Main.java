import entity.Birthday;
import entity.Role;
import entity.User;
import util.HibernateUtil;

void main() {
    User user = User.builder()
            .username("admin")
            .firstName("admin")
            .lastName("admin")
            .role(Role.USER)
            .birthDate(new Birthday(LocalDate.now()))
            .age(23)
            .build();

    try (var sessionFactory = HibernateUtil.buildSessionFactory(); var session = sessionFactory.openSession()) {
        session.beginTransaction();

        session.persist(user);

        session.getTransaction().commit();
    }
}
