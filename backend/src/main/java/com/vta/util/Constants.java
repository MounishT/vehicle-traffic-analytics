package com.vta.util;

public final class Constants {

    private Constants() {}

    public static final String DEFAULT_PAGE_SIZE = "10";
    public static final String DEFAULT_PAGE_NUMBER = "0";
    public static final String DEFAULT_SORT_BY = "createdAt";
    public static final String DEFAULT_SORT_DIRECTION = "desc";

    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_SUPERVISOR = "SUPERVISOR";
    public static final String ROLE_TRAFFIC_OFFICER = "TRAFFIC_OFFICER";
    public static final String ROLE_VIEWER = "VIEWER";

    public static final String PERMISSION_READ = "READ";
    public static final String PERMISSION_CREATE = "CREATE";
    public static final String PERMISSION_UPDATE = "UPDATE";
    public static final String PERMISSION_DELETE = "DELETE";
    public static final String PERMISSION_EXPORT = "EXPORT";
    public static final String PERMISSION_MANAGE_USERS = "MANAGE_USERS";
    public static final String PERMISSION_MANAGE_CAMERAS = "MANAGE_CAMERAS";
    public static final String PERMISSION_MANAGE_REPORTS = "MANAGE_REPORTS";
    public static final String PERMISSION_MANAGE_SETTINGS = "MANAGE_SETTINGS";

    public static final long MAX_FILE_SIZE = 100 * 1024 * 1024; // 100MB
    public static final int MAX_LOGIN_ATTEMPTS = 5;
    public static final int ACCOUNT_LOCK_DURATION_MINUTES = 30;
    public static final int PASSWORD_RESET_TOKEN_EXPIRY_HOURS = 1;
}
