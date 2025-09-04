package com.shopperstack.ecommerce.GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
    String filepath="C:\\Users\\santhosh\\eclipse-workspace\\Shopper_Stack\\src\\main\\resources\\configdata.properties";
	public String getDataFromPropertyFile(String key) throws IOException {
		FileInputStream fis=new FileInputStream(filepath);
		Properties ps=new Properties();
		ps.load(fis);
		return ps.getProperty(key);
	}
}
