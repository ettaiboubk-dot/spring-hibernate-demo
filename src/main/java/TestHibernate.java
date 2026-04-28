import org.hibernate.SessionFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import util.HibernateConfig;

public class TestHibernate {
    public static void main(String[] args) {
        ApplicationContext context =
            new AnnotationConfigApplicationContext(HibernateConfig.class);

        SessionFactory sf = context.getBean(SessionFactory.class);
        System.out.println(sf != null
            ? "✅ SessionFactory configurée correctement."
            : "❌ SessionFactory introuvable.");

        HibernateTransactionManager tx =
            context.getBean(HibernateTransactionManager.class);
        System.out.println(tx != null
            ? "✅ Transaction Manager configuré correctement."
            : "❌ Transaction Manager introuvable.");
    }
}