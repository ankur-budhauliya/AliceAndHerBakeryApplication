package com.aliceandherbakery.aliceandherbakery;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AliceAndHerBakeryApplication implements CommandLineRunner {

    private final CakeBaker cakeBaker;

    public AliceAndHerBakeryApplication(CakeBaker cakeBaker) {
        this.cakeBaker = cakeBaker;
    }

    public static void main(String[] args) {
        SpringApplication.run(AliceAndHerBakeryApplication.class, args);
    }
    @Override
    public void run(String... args) throws Exception {
        cakeBaker.bakeCake();
    }
}
