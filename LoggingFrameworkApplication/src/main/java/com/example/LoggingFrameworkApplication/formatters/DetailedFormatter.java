package com.example.LoggingFrameworkApplication.formatters;

import com.example.LoggingFrameworkApplication.core.LogFormatter;
import com.example.LoggingFrameworkApplication.core.LogMessage;

import java.time.format.DateTimeFormatter;

public class DetailedFormatter implements LogFormatter {
    private String pattern;
    private String dateFormat;
    private DateTimeFormatter dateTimeFormatter;

    public DetailedFormatter(){
        this("[LEVEL] %TIMESTAMP [%SOURCE] - %MESSAGE");
    }

    public DetailedFormatter(String pattern){
        this.pattern=pattern;
        this.dateFormat= "yyyy-MM-dd HH:mm:ss";
        this.dateTimeFormatter= DateTimeFormatter.ofPattern(dateFormat);
    }

    @Override
    public String format(LogMessage message){

    }

    @Override
    public void setPattern(String  pattern){

    }

    @Override
    public String getPattern(){

    }

    @Override
    public void setDateFormat(String dateFormat){

    }
}
