package com.example.LoggingFrameworkApplication.appenders;

import com.example.LoggingFrameworkApplication.core.*;

import java.io.PrintStream;
import java.util.logging.SimpleFormatter;

/**
 * Appender that writes log messages to the console (System.out/System.err).
 */
public class ConsoleAppender implements LogAppender {
    private LogLevel level;
    private LogFormatter formatter;
    private PrintStream outputStream;

    public ConsoleAppender(){
       this(LogLevel.DEBUG);
    }

    public ConsoleAppender(LogLevel level){
        this.level = level;
        this.formatter= new SimpleFormatter();
        this.outputStream= System.out;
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
    public void setFormatter(LogFormatter formatter){

    }

    @Override
    public LogFormatter getFormatter(){

    }

    public void setOutputStream(PrintStream outputStream){

    }
}
