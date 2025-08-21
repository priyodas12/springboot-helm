package lab.springboot.springboothelm.orm.data.init;

import com.github.javafaker.Faker;
import lab.springboot.springboothelm.orm.dao.CommerceProductDao;
import lab.springboot.springboothelm.orm.model.CommerceProduct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Configuration
public class CommerceDataInitConfig {

    private final Faker faker;
    private final CommerceProductDao commerceProductDao;


    public CommerceDataInitConfig(Faker faker, CommerceProductDao commerceProductDao) {
        this.faker = faker;
        this.commerceProductDao = commerceProductDao;
    }

    @Bean
    CommandLineRunner loadData(CommerceProductDao commerceProductDao) {
        return args -> {
            List<CommerceProduct> commerceProducts = create100Products();
            commerceProductDao.saveAll(commerceProducts);
            log.info("created fresh commerce products at : {}", LocalDateTime.now());
        };
    }

    private List<CommerceProduct> create100Products() {
        List<CommerceProduct> commerceProducts = new ArrayList<>();
        DecimalFormat df = new DecimalFormat("0.00");
        for (int i = 0; i < 100; i++) {
            CommerceProduct commerceProduct = new CommerceProduct();
            commerceProduct.setProductDescription(faker.gameOfThrones().character());
            commerceProduct.setProductPrice(Double.valueOf(df.format(faker.random().nextDouble() * 1000)));
            commerceProduct.setProductName(faker.company().name());
            commerceProduct.setCreatedTime(System.currentTimeMillis() - 100L);
            commerceProduct.setProductStock(faker.random().nextInt(300));
            commerceProduct.setModifiedTime(System.currentTimeMillis());
            commerceProducts.add(commerceProduct);
        }
        return commerceProducts;
    }
}
