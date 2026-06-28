package com.example.LoggingFrameworkApplication.core;

import ch.qos.logback.core.ConsoleAppender;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * Main implementation of the Logger interface.
 * Provides thread-safe logging with support for multiple appenders and filters.
 */
public class LoggerImpl implements Logger{
    private final String name;
    private LogLevel level;
    private final List<LogAppender> appenders;
    private final List<LogFilter> filters;

    public LoggerImpl(){
        this("DefaultLogger");
    }

    public LoggerImpl(String name){
        this(name,true); //Default to adding console appender

    }

    public LoggerImpl(String name, boolean addDefaultAppender){
        this.name = name;
        this.level = LogLevel.DEBUG; // Default level-changed to debug to show all messages
        this.appenders = Collections.synchronizedList(new ArrayList<>());
        this.filters = Collections.synchronizedList(new ArrayList<>());

        //Add default console appender only if requested
        if(addDefaultAppender){
            addAppender(new ConsoleAppender());
        }

    }

    public LoggerImpl(String name, LogConfiguration config){
        this(name);
        this.level = config.getRootLevel();

    }

    @Override
    public synchronized void debug(String message){

    }

    @Override
    public synchronized void info(String message){

    }

    @Override
    public synchronized void warning(String message){

    }

    @Override
    public synchronized void error(String message){

    }

    @Override
    public  synchronized void fatal(String message){

    }

    @Override
    public synchronized void log(LogLevel level,String message){

    }

    @Override
    public void setLevel(LogLevel level){

    }

    @Override
    public void addAppender(LogAppender appender){

    }

    @Override
    public void addFilter(LogFilter filter){

    }

    @Override
    public void removeFilter(LogFilter filter){

    }

    @Override
    public List<LogAppender> getAppenders(){

    }

    @Override
    public List<LogFilter> getFilters(){

    }

    public String  getName(){

    }

    public LogLevel getLevel(){

    }

    /**
     * Gets the calling class name for source information.
     * This is a simplified implementation.
     */

    private String getCallingClass(){

    }




}
