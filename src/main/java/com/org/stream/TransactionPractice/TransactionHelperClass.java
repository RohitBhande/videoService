package com.org.stream.TransactionPractice;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionHelperClass {

    @Transactional(propagation = Propagation.MANDATORY)
    public String ShowMeaage(){
        return "Translation working!!! ";
    }


}
