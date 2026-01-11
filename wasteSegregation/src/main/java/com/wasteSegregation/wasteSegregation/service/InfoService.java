package com.wasteSegregation.wasteSegregation.service;

import java.util.List;
import java.util.Queue;

import com.wasteSegregation.wasteSegregation.Entity.Info;

public interface InfoService {
    
    // Method to fetch the 5 most recent records
//    List<Info> getRecentValues();
    
    // Method to add a new record
//    void addValue(Info info);
    
    // Method to fetch all records (if needed for other functionality)
//    List<Info> getAllValues();
    void addValue(Info info);

   Queue<Info> getAllValues();
}
