package com.org.ComboPackReport.service.Provider;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.math.NumberUtils;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.formula.udf.UDFFinder;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Name;
import org.apache.poi.ss.usermodel.PictureData;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Row.MissingCellPolicy;
import org.hibernate.Session;

import com.org.ComboPackReport.Utility.Utility;
import com.org.ComboPackReport.config.Configurator;
import com.org.ComboPackReport.config.HibernateUtil;
import com.org.ComboPackReport.model.Celeb_details;

public class Celeb_5230 {

	public Logger logger = LogManager.getLogger(ComboPackM.class);
	Configurator configurator=Configurator.getInstance();

	
	
	public List<Celeb_details> getCelebDetails(String celebcode) {
		Session session = HibernateUtil.getSession().openSession();
		session.beginTransaction();
   		
		String strtdate = Utility.getFirstDayOfMonth();
		String enddate = Utility.getCurrentDate();
		
		
		@SuppressWarnings("unchecked")

		// String hql = " ";
		org.hibernate.Query query = session.createQuery("from Celeb_details where celeb='" + celebcode + "' and date>= :param1  and date <:parma2 order by date asc");
       
		
		
		 	query.setParameter("param1", strtdate);

			query.setParameter("parma2", enddate);
	     

		List<Celeb_details> celeb1 = (List<Celeb_details>) query.list();
		logger.info("employees.size()::" + celeb1.size());

		session.getTransaction().commit();
		session.close();
		return celeb1;

	}

	public List<String> getCelebcode() {
		Session session = HibernateUtil.getSession().openSession();
		session.beginTransaction();

		@SuppressWarnings("unchecked")

		// String hql = "from Celeb_details";
		org.hibernate.Query query = session.createQuery("select distinct celeb from Celebcode order by celeb asc");
		List<String> celeb = (List<String>) query.list();
		System.out.println("celeb_list.size()::" + celeb.size());

		session.getTransaction().commit();
		session.close();
		return celeb;

	}
	public void WriteInEXL(List<Celeb_details> celebdata, String celebcode) {

		try {

			String date = Utility.getDate();
            String inputfile=configurator.getProperty("XLSXtemplateLocation");
			File excel = new File(inputfile);
			FileInputStream fis = new FileInputStream(excel);
			XSSFWorkbook workbook = new XSSFWorkbook(fis);
			FileOutputStream outstream = new FileOutputStream(excel);
			
			XSSFSheet sheet = workbook.getSheet(celebcode);
			workbook.setSheetHidden(workbook.getSheetIndex(sheet), HSSFWorkbook.SHEET_STATE_HIDDEN);
			//workbook.setSheetHidden(2, XSSFWorkbook.SHEET_STATE_VERY_HIDDEN);
			XSSFRow row;

			// to calculate formaula
			workbook.setForceFormulaRecalculation(true);

			int rownum = 1;

			for (int i = 0; i < celebdata.size(); i++) {

				row = sheet.createRow(rownum++);

				Celeb_details objectarr = celebdata.get(i);
				
				SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
				String dateToString = objectarr.getDate();
			//	String date_value = formatter.format(dateToString);

				Object arr[] = new Object[] { dateToString, objectarr.getTotal_act(), objectarr.getPaid_act(),
						objectarr.getLow_act(), objectarr.getAct_rev(), objectarr.getRen_cnt(),objectarr.getlow_ren(), objectarr.getRen_rev(),
						objectarr.getDct(),objectarr.getActive_base()};
				int cellid = 0;
				for (Object obj : arr) {
					Cell cell;
					cell = row.createCell(cellid++);

					if (NumberUtils.isDigits((String) obj)) {
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Integer.parseInt((String) obj));
					} else {
						cell.setCellValue((String) obj);
					}
				}
			}

			workbook.write(outstream);
			outstream.close();
			workbook.close();
			fis.close();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
