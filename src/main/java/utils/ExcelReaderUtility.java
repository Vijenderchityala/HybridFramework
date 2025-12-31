package utils;

import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.formula.EvaluationWorkbook;
import org.apache.poi.ss.formula.udf.UDFFinder;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelReaderUtility {

    public static List<String[]> getSheetData(String filePath,String sheetName){

        List<String[]> data=new ArrayList<>();

        try(FileInputStream fis= new FileInputStream(filePath); Workbook workbook=
                new XSSFWorkbook(fis)){
        Sheet sheet=workbook.getSheet(sheetName);
        if(sheet==null){
            throw new IllegalArgumentException("Sheet "+sheetName+" does not exists");
        }

        //iterate through rows
            for(Row row:sheet){
                if(row.getRowNum()==0){//skip first row
                    continue;
                }

                List<String> rowData=new ArrayList<>();
                for(Cell cell:row){
                    rowData.add(getCellValue(cell));
                }
                //convert rowData to String[]
                data.add(rowData.toArray(new String[0]));
            }

        }catch (Exception e){
            e.printStackTrace();
        }
    return data;
    }

    private static String getCellValue(Cell cell){
        if(cell==null){
            return "";
        }
        switch (cell.getCellType()){
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if(DateUtil.isCellDateFormatted(cell)){
                    return cell.getDateCellValue().toString();
                }
                return String.valueOf((int)cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }

    }
}
