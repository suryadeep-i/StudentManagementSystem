package com.StudentManagement.Backend.constants;

public final class CONSTANTS {

    private CONSTANTS(){

    }

    //HTTP Request API's
    public static final String USER="/users";
    public static final String SEARCH_USER_BY_ID="/users/{id:\\d+}";
    public static final String SEARCH_USER_BY_USERNAME="/users/{username:\\[a-zA-Z]+}";
    //EnumsArray
    public static final String[] TEACHERS_ROLES={"ADMIN","PRINCIPAL","TEACHER"};
    public static final String STUDENT_ROLE="STUDENT";
    public static final String GUEST_ROLE="GUEST";
}
