import dao.IDao;
import entities.Product;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

public class Presentation2 {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        ApplicationContext context =
            new AnnotationConfigApplicationContext(HibernateConfig.class);

        IDao<Product> productDao = context.getBean(IDao.class);

        // Créer un produit
        Product p = new Product();
        p.setName("Produit 1");
        p.setPrice(100.0);
        productDao.create(p);
        System.out.println("✅ Produit sauvegardé : " + p.getName());

        // Lire tous les produits
        productDao.findAll().forEach(prod ->
            System.out.println("  → id=" + prod.getId()
                + " | " + prod.getName()
                + " | " + prod.getPrice() + "€")
        );
    }
}