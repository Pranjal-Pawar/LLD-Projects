package com.example.LoggingFrameworkApplication.formatters;

import com.example.LoggingFrameworkApplication.core.LogFormatter;
import com.example.LoggingFrameworkApplication.core.LogMessage;

import java.time.format.DateTimeFormatter;

/**
 * Simple formatter that formats log messages in a basic pattern.
 * Default format: "[LEVEL] TIMESTAMP - MESSAGE"
 */
public class SimpleFormatter implements LogFormatter {
    private String pattern;
    private String dateFormat;
    //Business use can be implemented later
    private DateTimeFormatter dateTimeFormatter;

    public  SimpleFormatter(){
        this("[%LEVEL] %TIMESTAMP - %MESSAGE");
    }

    public SimpleFormatter(String pattern){
        this.pattern=pattern;
        this.dateFormat ="yyyy-mm-dd HH:mm:ss";
        this.dateTimeFormatter=DateTimeFormatter.ofPattern(dateFormat);
    }

    @Override
    public String format(LogMessage message){

    }

    @Override
    public void setPattern(String pattern){

    }

    @Override
    public String getPattern(){

    }

    @Override
    public void setDateFormat(String dateFormat){

    }

}
