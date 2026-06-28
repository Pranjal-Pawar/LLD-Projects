package com.example.LoggingFrameworkApplication.appenders;

import com.example.LoggingFrameworkApplication.core.LogAppender;
import com.example.LoggingFrameworkApplication.core.LogFormatter;
import com.example.LoggingFrameworkApplication.core.LogLevel;
import com.example.LoggingFrameworkApplication.core.LogMessage;

import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 * Appender that writes log messages to a database table.
 * Note: This is a simplified implementation. In a real scenario, you'd use a proper connection pool.
 */
public class DatabaseAppender implements LogAppender {
    private LogLevel level;
    private LogFormatter formatter;
    private Connection connection;
    private String tableName;
    private PreparedStatement insertStatement;

    public DatabaseAppender(String tableName){
        this(tableName,LogLevel.DEBUG);
    }

    public DatabaseAppender(String tableName,LogLevel level){
        this.tableName=tableName;
        this.level=level;
        this.formatter= new SimpleFormatter();
        //Note: In a real implementation, you'd get the connection from a pool
        this.connection = null;
    }

    public void setConnection(Connection connection){

    }

    private void initializeStatement(){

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

    public String getTableName(){

    }

    public void close(){

    }




}
