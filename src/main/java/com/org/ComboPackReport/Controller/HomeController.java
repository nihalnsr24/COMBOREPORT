package com.org.ComboPackReport.Controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import com.org.ComboPackReport.Utility.EmailSend;
import com.org.ComboPackReport.Utility.Utility;
import com.org.ComboPackReport.config.Configurator;
import com.org.ComboPackReport.model.Celeb_details;
import com.org.ComboPackReport.model.Celebcode;
import com.org.ComboPackReport.service.Provider.Celeb_5230;
import com.org.ComboPackReport.service.Provider.ComboPackM;
import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class HomeController {

	private static final Logger logger = LogManager.getLogger(HomeController.class);
	public static Configurator configurator = Configurator.getInstance();
	public static void main(String[] args) {
		
		String date = Utility.getDate();

		Celeb_5230 celeb_5230 = new Celeb_5230();

		List<String> alceleb = celeb_5230.getCelebcode();
		// alceleb.addAll(namesList);

		for (String celebcode : alceleb) {

			List<Celeb_details> listcelebdata = celeb_5230.getCelebDetails(celebcode);// for date

			Celeb_details clb = listcelebdata.get(0);

			celeb_5230.WriteInEXL(listcelebdata, celebcode);

		}

		/*
		 * logger.info("total date..........................................." +
		 * celeblist.size());
		 * 
		 * HashMap<String, List<Celeb_details>> dataall = new HashMap<String,
		 * List<Celeb_details>>();// store celeb and // date in hashmap
		 * 
		 * for (String celeb : celeblist) { List<Celeb_details> listdatedata = new
		 * ArrayList<Celeb_details>();
		 * 
		 * System.out.println("listcelebdata.size()" +listcelebdata.size()); for (int i
		 * = 0; i < listcelebdata.size(); i++) { Celeb_details obj =
		 * listcelebdata.get(i);
		 * 
		 * if (obj.getCeleb().equals(celeb)) { listdatedata.add(obj);
		 * System.out.println(listdatedata.toString()); }
		 * 
		 * }
		 * 
		 * dataall.put(celeb, listdatedata); }
		 * 
		 * // combopack.writeToXLSAct(dataall, celeblist);
		 */
		/*
		 * String dstloc=null; try {
		 * 
		 * 
		  String newtemplateloc = configurator.getProperty("XLSXOuttemplateLocation");
		 * dstloc = newtemplateloc.replace("DATE",date); FileOutputStream out = new
		 * FileOutputStream(new File(dstloc)); out.close();
		 * 
		 * } catch (Exception e) { e.printStackTrace(); }
		 */
		String newtemplateloc = configurator.getProperty("XLSXOuttemplateLocation");
		String head = "<html>" + "<b>Hi Team,</b><br><br>" + "Please find attached Combo Pack  Report. <br><br>";
		String end = "<br><i>With Best Regards</i><br><i>Bimlesh Dwivedi</i><br></html>";
		String msg = head + end;
		System.out.println(msg);

		try {
			EmailSend.sendEmail(msg, "Combo Pack  Report", newtemplateloc);
			//EmailSend.sendEmail(msg, "Combo Pack  Report", dstloc);

		} catch (IOException e) { // TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("fail to sending mails ");
		}

		System.out.println("writing done");
		System.exit(0);
	}

}
