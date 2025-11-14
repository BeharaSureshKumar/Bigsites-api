package com.bs.smartjobs.securohr.util;

import java.util.List;

public final class AppConstants {
    public static final String DBDRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String DBURL = "jdbc:mysql://localhost:3306/securohr";
    public static final String DBUSER = "root";
    public static final String DBPASS = "U3ViU3ViQDE2";
    public static final String PACKAGETOSCAN = "com.bs.smartjobs.securohr";
    public static final String HIBDIAL = "hibernate.dialect";
    public static final String HIBSQLSTATUS = "hibernate.show_sql";
    public static final List<String> DATEPATTERNS = List.of(
            "dd/MM/yy",
            "dd/MM/yyyy",
            "d/MM/yy",
            "d/MM/yyyy",
            "dd-MM-yy",
            "dd-MM-yyyy",
            "d-MM-yy",
            "d-MM-yyyy",
            "yyyy-MM-dd",
            "yy-MM-dd"
    );
    public static final String YES_FLAG = "Y";
    public static final String NO_FLAG = "N";
    public static final String DUE_FLAG = "D";
    public static final String PAID_FLAG = "P";
}
