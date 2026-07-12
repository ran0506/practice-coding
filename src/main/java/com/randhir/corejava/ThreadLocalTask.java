package com.randhir.corejava;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class ThreadLocalTask implements Runnable {

    // This is just for ThreadLocal learning purpose , in real for Dates ,we should use thread safe java 8 classes like LocalDate
    private ThreadLocal<SimpleDateFormat> sdf = ThreadLocal.withInitial(() -> new SimpleDateFormat("dd-MM-yyyy"));
    private ThreadLocal<Date> birthdate = new ThreadLocal();

    @Override
    public void run() {
        birthDate();
    }

    public void birthDate(){
        Random r = new Random();
        birthdate.set(new Date(r.nextInt(84,124) , r.nextInt(1,12) + 1 , r.nextInt(1,30) + 1));
        System.out.println(sdf.get().format(birthdate.get()));
        birthdate.remove();
        sdf.remove();
    }
}
