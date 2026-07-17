package com.demowebshop.utils;

import net.datafaker.Faker;

public class DataGenerator {
    private static final Faker faker = new Faker();

    public static String generateRandomFirstName() {

        return faker.name().firstName();
    }

    public static String generateRandomLastName() {
        return faker.name().lastName();
    }

    public static String generateRandomEmail() {
        return faker.name().firstName().toLowerCase() + faker.name().lastName().toLowerCase() + faker.random().nextInt(0, 100) + "@test.com";
    }

    public static String generateRandomCity(){
        return faker.address().city();
    }

    public static String generateRandomAddress(){
        return faker.address().streetAddress();
    }

    public static String generateZipCode(){
        return faker.address().zipCode();
    }

    public static String generatePhoneNumber(){
        return faker.phoneNumber().cellPhone();
    }
}
