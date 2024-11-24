package com.example.demo.bootstrap;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {
       if (outsourcedPartRepository.count() == 0) {

           OutsourcedPart o1 = new OutsourcedPart();
           o1.setCompanyName("Wax Inc");
           o1.setName("Soy Wax");
           o1.setInv(45);
           o1.setPrice(15.0);
           o1.setId(101);
           o1.setMinInv(0);
           o1.setMaxInv(250);
           outsourcedPartRepository.save(o1);

           System.out.println(o1.getCompanyName());

           OutsourcedPart o2 = new OutsourcedPart();
           o2.setCompanyName("Wicks Inc");
           o2.setName("Wood Wick");
           o2.setInv(90);
           o2.setPrice(5.0);
           o2.setId(102);
           o2.setMinInv(0);
           o2.setMaxInv(250);
           outsourcedPartRepository.save(o2);

           System.out.println(o2.getCompanyName());

           OutsourcedPart o3 = new OutsourcedPart();
           o3.setCompanyName("Essential Oils Company");
           o3.setName("Fragrance");
           o3.setInv(50);
           o3.setPrice(7.0);
           o3.setId(103);
           o3.setMinInv(0);
           o3.setMaxInv(250);
           outsourcedPartRepository.save(o3);

           System.out.println(o3.getCompanyName());

           OutsourcedPart o4 = new OutsourcedPart();
           o4.setCompanyName("Glassmiths");
           o4.setName("Small Jar");
           o4.setInv(75);
           o4.setPrice(8.0);
           o4.setId(104);
           o4.setMinInv(0);
           o4.setMaxInv(250);
           outsourcedPartRepository.save(o4);

           System.out.println(o4.getCompanyName());

           OutsourcedPart o5 = new OutsourcedPart();
           o5.setCompanyName("Colors and More");
           o5.setName("Dye");
           o5.setInv(40);
           o5.setPrice(3.0);
           o5.setId(105);
           o5.setMinInv(0);
           o5.setMaxInv(250);
           outsourcedPartRepository.save(o5);

           System.out.println(o5.getCompanyName());

           List<OutsourcedPart> outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
           for (OutsourcedPart part : outsourcedParts) {
               System.out.println(part.getName() + " " + part.getCompanyName());
           }

           Product candle_making = new Product("Candle Making Kit", 50.0, 20);
           Product candle_decorating = new Product("Candle Decorating Kit", 40.0, 20);
           Product scented_candle = new Product("Scented Candle", 15.0, 50);
           Product decorative_candle = new Product("Decorative Candle", 10.0, 50);
           Product birthday_candle = new Product("Birthday Candle", 5.0, 100);


           productRepository.save(candle_making);
           productRepository.save(candle_decorating);
           productRepository.save(scented_candle);
           productRepository.save(decorative_candle);
           productRepository.save(birthday_candle);
       }

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
