package com.train.iRailAccess.serviceImplementation;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.train.iRailAccess.model.Stations;
import com.train.iRailAccess.repository.StationsRepository;
import com.train.iRailAccess.service.ReadAndSaveExcelStationService;

@Service
public class readAndWriteExcelSheet implements ReadAndSaveExcelStationService{

	@Override
	public ResponseEntity<String> readAndWriteExcelStationDeatils() throws IOException {
		// TODO Auto-generated method stub
		return null;
	}

/*
@Value("${app.file.upload-path}")
private String filePath;

@Autowired
private StationsRepository stationsRepository;

@Override
public ResponseEntity<String> readAndWriteExcelStationDeatils() throws IOException
{
	if(!Files.exists(Path.of(filePath)))
		
	{
		System.out.println("File not Available: "+filePath);
	
	}
	
	try {
		FileInputStream fis = new FileInputStream(filePath);
		
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		
		XSSFSheet sheet = workbook.getSheetAt(0);
		
		List<Stations> station = IntStream.range(1, sheet.getLastRowNum())
				.mapToObj(sheet::getRow)
				.filter(Objects::nonNull)
				.map(row -> mapRowToStation((Row) row))
				.collect(Collectors.toList());
		
		stationsRepository.saveAll(station);
		 System.out.println("Stations saved successfully from Excel file!");

         workbook.close();
         fis.close();
	        return new ResponseEntity<>("Stations saved successfully from " + filePath, HttpStatus.OK);

		
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
	        return new ResponseEntity<>("Error occurred: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);

		}
	
	
	

}

private Stations mapRowToStation(Row  row)
{
	Stations stations = new Stations();
	
	stations.setStationCode(getCellValue(row.getCell(0)));
	stations.setStationName(getCellValue(row.getCell(1)));
	stations.setDistance(parseInt(getCellValue(row.getCell(2))));
	stations.setStationType(getCellValue(row.getCell(3)));
	stations.setIsHaltOrBlock(getCellValue(row.getCell(4)));
	stations.setLoops(parseInt(getCellValue(row.getCell(5))));
	return stations;
	
}

private String getCellValue(Cell cell) {
	
	return Optional.ofNullable(cell)
			.map(c->{
				switch (c.getCellType()) {
				
				case STRING: return c.getStringCellValue();
				case NUMERIC: return String.valueOf((int) c.getNumericCellValue());
				case BOOLEAN: return String.valueOf(c.getBooleanCellValue());
				case FORMULA: return c.getCellFormula();
				default: return "";

				}
				
			}).orElse("");
}

private int parseInt(String value) {
    try {
        return Integer.parseInt(value.trim());
    } catch (Exception e) {
        return 0;
    }
}*/

}
