package com.example.LoggingFrameworkApplication.filter;

import com.example.LoggingFrameworkApplication.core.LogFilter;
import com.example.LoggingFrameworkApplication.core.LogLevel;
import com.example.LoggingFrameworkApplication.core.LogMessage;

/**
 * Filter that filters messages based on source/class name.
 * Can include or exclude specific packages/classes.
 */
public class SourceFilter implements LogFilter {
    private String sourcePattern;
    private boolean include;  // true to include matching sources, false to exclude
    private LogLevel level;

    public SourceFilter(String sourcePattern, boolean include){
        this.sourcePattern= sourcePattern;
        this.include= include;
        this.level= LogLevel.DEBUG;// Default level;
    }

    @Override
    public boolean shouldLog(LogMessage message){

    }

    @Override
    public void setLevel(LogLevel level){
    }

    @Override
    public LogLevel getLevel(){

    }

    public String getSourcePattern(){

    }

    public void setSourcePattern(String sourcePattern){

    }

    public boolean isInclude(){

    }

    public void setInclude(boolean include){

    }

}

