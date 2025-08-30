package com.techpixe.plantmaster.serviceimpl;

import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;

import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.ValueRange;

@Service
public class GoogleSheetsService {

    private static final String SPREADSHEET_ID = "1wExw4PkeetxfBthnoNMucwi8qIzCe_JrzoZBPMJF4AY";
    private static final String RANGE = "Sheet1"; 
    private static final String API_KEY = "AIzaSyBmKL1-P72F0eR84y9roRYI2HJSWt3mU2w";

    private Sheets sheetsService;

    private Sheets getSheetsService() {
        if (sheetsService == null) {
            sheetsService = new Sheets.Builder(
                    new NetHttpTransport(),
                    JacksonFactory.getDefaultInstance(),
                    (HttpRequestInitializer) request -> request.getHeaders().set("key", API_KEY)
            ).setApplicationName("Google Sheets API")
             .build();
        }
        return sheetsService;
    }

    public List<List<Object>> getDataFromSheet() throws IOException {
        Sheets service = getSheetsService();
        ValueRange response = service.spreadsheets().values()
                .get(SPREADSHEET_ID, RANGE)
                .setKey(API_KEY)
                .execute();

        List<List<Object>> values = response.getValues();

        if (values == null || values.isEmpty()) {
            System.out.println("No data found.");
            return values;
        }

        for (List<Object> row : values) {
            for (int i = 0; i < row.size(); i++) {
                System.out.print(row.get(i) + "\t");
            }
            System.out.println();
        }
		return values;
    }
}
