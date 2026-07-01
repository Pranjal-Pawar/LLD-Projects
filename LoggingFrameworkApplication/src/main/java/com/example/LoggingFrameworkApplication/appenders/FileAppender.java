package com.example.LoggingFrameworkApplication.appenders;

import com.example.LoggingFrameworkApplication.core.LogAppender;
import com.example.LoggingFrameworkApplication.core.LogFormatter;
import com.example.LoggingFrameworkApplication.core.LogLevel;
import com.example.LoggingFrameworkApplication.core.LogMessage;
import com.example.LoggingFrameworkApplication.formatters.SimpleFormatter;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;


/**
 * Appender that writes log messages to a file.
 */
public class FileAppender implements LogAppender {
    private LogLevel level;
    private LogFormatter formatter;
    private String filepath;
    private PrintWriter writer;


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
       try{
           this.writer = new PrintWriter(new FileWriter(filepath,true),true);
       }catch (IOException e){
           System.out.println("Failed to initialize FileAppender for "+ filepath +": "+e.getMessage());
       }

    }

    @Override
    public void append(LogMessage message){
        if(!isEnabled(message.getLevel()) || writer ==null){
            return;
        }

        try {
            String formattedMessage = formatter.format(message);
            writer.println(formattedMessage);
            writer.flush();
        }catch (Exception e){
            System.out.println("Failed to write to file" +filepath+" : "+ e.getMessage());
        }
    }

    @Override
    public void setLevel(LogLevel level){
        this.level = level;
    }

    @Override
    public LogLevel getLevel(){
        return level;
    }

    @Override
    public boolean isEnabled(LogLevel level){
    return level.isGreaterOrEqual(this.level);
    }

    @Override
    public void setFormatter(LogFormatter formatter){
        this.formatter =formatter;

    }

    @Override
    public LogFormatter getFormatter(){
        return formatter;
    }

    public String getFilepath(){
        return filepath;
    }

    public void close(){
        if(writer != null){
            writer.close();
        }
    }
}
