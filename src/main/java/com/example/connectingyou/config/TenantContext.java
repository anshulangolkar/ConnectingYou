package com.example.connectingyou.config;



public class TenantContext {
    private TenantContext() {
        /* This utility class should not be instantiated */
    }

    private static final ThreadLocal<String> CURRENT_THREAD=new ThreadLocal<>();

    public static void setCurrentTenant(String tenant){
        CURRENT_THREAD.set(tenant);
    }

    public static String getCurrentTenant(){
        return CURRENT_THREAD.get();
    }


    public static void clear(){
        CURRENT_THREAD.remove();
    }

}
