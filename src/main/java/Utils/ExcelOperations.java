package Utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

import Base.BaseClass;

public class ExcelOperations extends UtilClass {
     

	 @DataProvider(name = "RTConnector")
	public  static Object[][] getData() throws IOException {
		 BaseClass objBase = new BaseClass();
		 HashMap<String,String> inputData;
		  Object[][] objData;
			 String filepath = "D:\\Automation files\\RT Script\\RTConnect_ReWork_Configured2\\ConfigAndHybridUpdated\\src\\test\\resources\\finalData_Configured.xlsx";
			try {
				filepath = openConfig("file_path");
			} catch (IOException e) 
			{
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("filepath :"+filepath);
		 FileInputStream  objfs = new FileInputStream(filepath);
		  XSSFWorkbook objwb = new XSSFWorkbook(objfs);
		  XSSFSheet objSheet = objwb.getSheet("Sheet3");
		   int rowCount = objSheet.getLastRowNum();
		   int columnCount = objSheet.getRow(0).getLastCellNum();
		   objData = new Object[rowCount][1];
		  // System.out.println(rowCount);
		   for(int i=0;i<rowCount;i++)
           {
			   inputData = new HashMap<>();
			   for(int j=0;j<columnCount;j++) {
		
					   XSSFCell keyCell = objSheet.getRow(0).getCell(j); // Fetching column header as hashmap's key value
					   XSSFCell valueCell = objSheet.getRow(i+1).getCell(j); // Fetching each values from row using i+1
					   String currKey = keyCell.getStringCellValue();
					   //System.out.println(currKey);
					   String valueKey = valueCell.getStringCellValue();
					  //System.out.println(valueKey);
					   
					   inputData.put(currKey, valueKey);				  
			   }
			   objData[i][0] = inputData;
			   //System.out.println(objData);
		   }    	 
		return objData;   	  
      }
	 
	 public static void writeData(int currRow,String submissionNo) throws IOException {
		 String filepath="D:\\Automation files\\RT Script\\RTConnect_ReWork_Configured2\\ConfigAndHybridUpdated\\src\\test\\resources\\finalData_Configured.xlsx";
		
		 try 
		{
			filepath = openConfig("file_path");
		} 
		catch (IOException e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 FileInputStream fileInputStream = new FileInputStream(filepath);
			  XSSFWorkbook objwb = new XSSFWorkbook(fileInputStream);
			  XSSFSheet objSheet = objwb.getSheet("Sheet3");
			  XSSFCell objCell = objSheet.getRow(currRow).getCell(2);
			  XSSFCell objCell2 = objSheet.getRow(currRow).getCell(3);
			  objCell.setCellValue(submissionNo);		  
			  System.out.println("Inside excel writing");
			  FileOutputStream fileOutputStream = new FileOutputStream(filepath);
			  objwb.write(fileOutputStream);
			  objwb.close();
	 }
}

