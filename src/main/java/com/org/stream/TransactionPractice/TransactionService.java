package com.org.stream.TransactionPractice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransactionService {

    @Autowired
    TransactionHelperClass helper;

    @Transactional(propagation = Propagation.REQUIRED)
    public String TempTransaction(){

       return helper.ShowMeaage();

    }

}
