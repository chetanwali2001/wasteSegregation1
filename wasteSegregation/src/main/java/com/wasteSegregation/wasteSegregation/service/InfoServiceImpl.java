package com.wasteSegregation.wasteSegregation.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wasteSegregation.wasteSegregation.Entity.Info;
import com.wasteSegregation.wasteSegregation.service.InfoService;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

@Service
public class InfoServiceImpl implements InfoService {

//	    private List<Info> val = new LinkedList<>();
	    private Queue<Info> val = new LinkedList<>();
	    @Override
	    public void addValue(Info info) {
	        val.add(info);
	    }

	    @Override
	    public Queue<Info> getAllValues() {
	        return val;
	    }

//		@Override
//		public List<Info> getRecentValues() {
//			// TODO Auto-generated method stub
//			return val;
//		}
}
