package com.example.upi.importdata;
import org.springframework.http.MediaType; import org.springframework.web.bind.annotation.*; import org.springframework.web.multipart.MultipartFile; import java.util.UUID;
@RestController @RequestMapping("/api/v1/transactions/import") public class CsvImportController {
 private final CsvImportService service; public CsvImportController(CsvImportService service){this.service=service;}
 @PostMapping(value="/csv",consumes=MediaType.MULTIPART_FORM_DATA_VALUE) public CsvImportResult importCsv(@RequestParam UUID userId,@RequestPart("file") MultipartFile file){return service.importFile(userId,file);}
}
