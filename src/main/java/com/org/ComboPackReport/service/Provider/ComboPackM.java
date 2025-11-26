package com.org.ComboPackReport.service.Provider;

import java.io.File;
import java.io.FileOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.persistence.Query;
import javax.persistence.criteria.CriteriaBuilder.In;

import org.apache.commons.lang3.math.NumberUtils;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.hibernate.Session;

import com.org.ComboPackReport.Utility.Utility;
import com.org.ComboPackReport.config.HibernateUtil;
import com.org.ComboPackReport.model.Celeb_details;
import com.org.ComboPackReport.model.Celebcode;

public class ComboPackM {

	public Logger logger = LogManager.getLogger(ComboPackM.class);

	public List<String> getdetails() {
		Session session = HibernateUtil.getSession().openSession();
		session.beginTransaction();

		@SuppressWarnings("unchecked")

		// String hql = "from Celeb_details";
		org.hibernate.Query query = session.createQuery("select distinct celeb from Celeb_details order by celeb asc");
		List<String> celeb = (List<String>) query.list();
		System.out.println("celeb_list.size()::" + celeb.size());

		session.getTransaction().commit();
		session.close();
		return celeb;

	}

	public List<Celeb_details> getCelebDetails() {
		Session session = HibernateUtil.getSession().openSession();
		session.beginTransaction();
		System.out.println("in date block of celeb details");
		String strtdate = Utility.getFirstDayOfMonth();
		String enddate = Utility.getDate();
		@SuppressWarnings("unchecked")

		// String hql = " ";
		org.hibernate.Query query = session.createQuery("from Celeb_details  order by date asc");

		List<Celeb_details> celeb1 = (List<Celeb_details>) query.list();
		logger.info("employees.size()::" + celeb1.size());

		session.getTransaction().commit();
		session.close();
		return celeb1;

	}

	public void writeToXLSAct(HashMap<String, List<Celeb_details>> dataall, List<String> celeb) {

		try {
			String outPath = "C:\\Users\\Bimlesh\\Documents\\";
			String inPath = "C:\\Users\\Bimlesh\\Documents\\Combo_Pack_Nov202.xlsx";
			String date = Utility.getDate();
			FileOutputStream out1 = new FileOutputStream(new File("" + outPath + "Combo_Pack_" + date + ".xlsx"));
			XSSFWorkbook workbook = new XSSFWorkbook(new File(inPath));

			// get sheet index from workbook
			XSSFSheet spreadsheet = workbook.getSheetAt(4);

			// Create row object
			XSSFRow row;
			CellStyle style = workbook.createCellStyle();
			style.setBorderBottom(CellStyle.BORDER_THIN);
			// .setBorderBottom(BorderStyle.THIN);
			// style.setBorderLeft(BorderStyle.THIN);
			style.setBorderLeft(CellStyle.BORDER_THIN);
			style.setBorderRight(CellStyle.BORDER_THIN);
			// style.setBorderRight(BorderStyle.THIN);
			style.setBorderTop(CellStyle.BORDER_THIN);
			// style.setBorderTop(BorderStyle.THIN);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			CellStyle style2 = workbook.createCellStyle();
			style2.setBorderBottom(CellStyle.BORDER_THIN);
			// .setBorderBottom(BorderStyle.THIN);
			// style.setBorderLeft(BorderStyle.THIN);
			style2.setBorderLeft(CellStyle.BORDER_THIN);
			style2.setBorderRight(CellStyle.BORDER_THIN);
			// style.setBorderRight(BorderStyle.THIN);
			style2.setBorderTop(CellStyle.BORDER_THIN);
			// style.setBorderTop(BorderStyle.THIN);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			XSSFFont font = workbook.createFont();
			font.setBold(true);

			style2.setFillForegroundColor(IndexedColors.GOLD.getIndex());
			style2.setFillPattern(CellStyle.SOLID_FOREGROUND);
			int cellval = 0;
			int cellid = 0;

			// exclude first row of the sheet
			int rowid = 1;
			// this is for column wise itration
			for (int i = 0; i < celeb.size(); i++) {
				
				//for row wise itration
				for (int k = 0; k < (dataall.get(celeb.get(i)).size())+2; k++) {

					if (i == 0) {
						row = spreadsheet.createRow(rowid++);

					} else {
						row = spreadsheet.getRow(rowid++);

					}

					cellid = 0;

					Object arr[] = null;

					if (i == 0) {

						cellid = 0;
						if (k == 0) {
                             System.out.println("row.getRowNum()"+row.getRowNum());
							if (row.getRowNum() == 0) {
                               
								cellid = 1;
								String objectArr = celeb.get(i);
								arr = new Object[] { objectArr };
                                System.out.println("arr"+arr.toString());
							}
						} else {

							if (k == 1) {
								arr = new Object[] { "date", "paid_act", "low_act" };

							} else {

								Celeb_details objectArr = dataall.get(celeb.get(i)).get(k-2);
								System.out.println("dataall.get(celeb.get(i)).get(k - 2)"+dataall.get(celeb.get(i)).get(k-2));
								
								arr = new Object[] { String.valueOf(objectArr.getDate()), objectArr.getPaid_act(),
										objectArr.getLow_act() };

							}
						}

					} else {
						if (k == 0) {
							if (row.getRowNum() == 0) {
								cellid = (i * 2) + 1;
								String objectArr = celeb.get(i);
								arr = new Object[] { objectArr };

							}
							if (k == 1) {
								cellid = (i * 2) + 1;
								arr = new Object[] { "paid_act", "low_act" };
							} else {
								cellid = cellval;
								Celeb_details objectArr = dataall.get(celeb.get(i)).get(k-2);
								arr = new Object[] { objectArr.getPaid_act(), objectArr.getLow_act() };

							}
						}

						System.out.println("enter in else........" + cellval + "....." + cellid);
					}

					for (Object obj1 : arr) {
						System.out.println("value of cell id" + cellid + "row num is...." + row.getRowNum());
						Cell cell = row.createCell(cellid++);

						if (NumberUtils.isDigits((String) obj1)) {
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(Integer.parseInt((String) obj1));
						} else {
							cell.setCellValue((String) obj1);
						}
						
					}

					/*
					 * if (k == ((dataall.get(celeb.get(i)).size()) + 2)) { XSSFRow r =
					 * spreadsheet.getRow(k - 1); int jkl = 0; try { jkl = row.getLastCellNum();
					 * 
					 * cellval = jkl; } catch (Exception h) { h.printStackTrace(); }
					 * System.out.println("value of cellval" + cellval + "value of kkkkk" + k); }
					 */
				}
			}

			// Write the workbook in file system

			workbook.write(out1);
			out1.close();
			System.out.println("CombopackMis" + date + "_new" + ".xlsx" + " written successfully");
		}

		catch (Exception er) {
			er.printStackTrace();

		}
	}

}
