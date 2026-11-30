package org.example;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class CartService /*implements InitializingBean*/ {
    Map<Integer, String >mp;
    public CartService(){
        mp=new HashMap<>();
        System.out.println("CartService Constructor called");
    }

//    public void afterPropertiesSet() throws Exception {
//        System.out.println("Initialization callback");
//        mp.put(1,"Vinu");
//        mp.put(2,"Patil");
//    }

    @PostConstruct
    public void start2(){
        System.out.println("Bean is Ready");
        mp.put(1,"Prasad");
        mp.put(2,"Banti");
    }
    public void addToCart(){
        System.out.println("Added to Cart");
    }

    public String getValue(int key){
        return mp.get(key);
    }


}
