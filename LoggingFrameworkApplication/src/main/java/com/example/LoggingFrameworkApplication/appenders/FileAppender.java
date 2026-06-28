package com.example.LoggingFrameworkApplication.appenders;

import com.example.LoggingFrameworkApplication.core.LogAppender;
import com.example.LoggingFrameworkApplication.core.LogFormatter;
import com.example.LoggingFrameworkApplication.core.LogLevel;
import com.example.LoggingFrameworkApplication.core.LogMessage;

import java.io.PrintStream;

/**
 * Appender that writes log messages to a file.
 */
public class FileAppender implements LogAppender {
    private LogLevel level;
    private LogFormatter formatter;
    private String filepath;
    private PrintStream writer;


    public FileAppender(String filepath){
        this(filepath,LogLevel.DEBUG);
    }

    public FileAppender(String filepath, LogLevel level){
        this.filepath=filepath;
        this.level=level;
        this.formatter = new SimpleFormatter();
        initializeWriter();
    }

    private void initializeWriter(){

    }

    @Override
    public void append(LogMessage message){

    }

    @Override
    public void setLevel(LogLevel level){

    }

    @Override
    public LogLevel getLevel(){

    }

    @Override
    public boolean isEnabled(LogLevel level){

    }

    @Override
    public void setFormatter(){

    }

    @Override
    public LogFormatter getFormatter(){

    }

    public String getFilepath(){

    }

    public void close(){

    }
}
