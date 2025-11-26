package com.org.ComboPackReport.config;



import java.io.FileInputStream;
import java.io.Serializable;
import java.util.Properties;
//import java.util.logging.Logger;



public  class Configurator implements Serializable {
	

	private static String Operator;

	public static String getOperator() {
		return Operator;
	}

	public static void setOperator(String operator) {
		Operator = operator;
	}

	private static final long serialVersionUID = 1L;
	private static Properties props = null;

	private Configurator() {
		init();
	}

	private static class SingletonHolder {
		private final static Configurator configurator = new Configurator();
	}

	public static Configurator getInstance() {
		return SingletonHolder.configurator;
	}

	private void init() {
		loadProps();
	}

	public static String getProperty(String _key) {
		try {
			return props.getProperty(_key);
		} catch (Exception e) {
			System.out.println("There is no entry in property file for key "
					+ _key + " and " + e.getMessage());
			return null;
		}
	}

	public void loadProps() {
		try {
		props = new Properties();
	    props.load(this.getClass().getClassLoader().getResourceAsStream("loader.properties"));
//	    props.load(new FileInputStream(new StringBuilder().append("/var/opt/Bubbly_report/loader.properties").toString()));
			
	
		
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
	}
	
	protected Object readResolve() {
		return SingletonHolder.configurator;
	}

}
