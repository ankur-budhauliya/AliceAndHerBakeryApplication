package com.aliceandherbakery.aliceandherbakery;

import org.springframework.stereotype.Component;

@Component
public class ChocholateSyrup implements Syrup {

    @Override
    public String getSyrupType(){
        return "Chocholate Syrup";
    }
}
