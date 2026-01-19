
package com.bankingsystem.utils;

import java.time.LocalDateTime;

public class DateUtils {
    public static String now() {
        return LocalDateTime.now().toString();
    }
}
