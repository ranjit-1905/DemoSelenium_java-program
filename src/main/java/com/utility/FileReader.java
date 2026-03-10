package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.junit.Assert;

public class FileReader {

    private static Properties property;

    private static void setupProperty() {

        File file = new File("C:\\Users\\ranjith.raghavan\\OneDrive - HTC Global Services, Inc\\Selenium Java\\SeleniumJava_class\\Zseconddemo\\src\\main\\resources\\Datafile.properties");

        try {
            FileInputStream fis = new FileInputStream(file);
            property = new Properties();
            property.load(fis);// key = value
        } catch (FileNotFoundException e) {
            Assert.fail("ERROR : OCCUR DURING THE FILENOTFOUND CHECK THE LOCATION OF THE FILE");
        } catch (IOException e) {
            Assert.fail("ERROR : OCCUR DURING THE FILE READING ");
        }
    }

    public static String getDataproperty(String key) {
        setupProperty();

        String value = property.getProperty(key);
        return value;
    }

    public static void main(String[] args) {
        System.out.println(getDataproperty("password"));
    }
}