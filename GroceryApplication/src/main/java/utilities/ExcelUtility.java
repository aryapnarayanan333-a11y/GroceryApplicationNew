package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constant.Constant;

public class ExcelUtility {
	
	public static FileInputStream f; //non-primitive datatype
	public static XSSFWorkbook w;
	public static XSSFSheet s;
	
	public static String readStringData(int i, int j, String sheet) throws IOException // i represent row and j represent column
	{
		f=new FileInputStream(Constant.TESTDATA);
		w=new XSSFWorkbook(f);
		s=w.getSheet(sheet);//predefined method to get sheet
		XSSFRow r=s.getRow(i); //predefined rowclass r is variable= s is sheet variable
		XSSFCell c=r.getCell(j);//predefined column class r is variable= s is sheet variable
		return c.getStringCellValue(); // to fetch string value we are using return and predefined method name getstringvalue
	}
	
	public static double readIntegerData(int i, int j, String sheet) throws IOException
	{
		f=new FileInputStream(Constant.TESTDATA);
		w=new XSSFWorkbook(f);
		s=w.getSheet(sheet);//predefined method to get sheet
		XSSFRow r=s.getRow(i); //predefined rowclass r is variable= s is sheet variable
		XSSFCell c=r.getCell(j);
		return c.getNumericCellValue(); // to fetch integer value we are using return and predefined method name getstringvalue
	
	}


}
