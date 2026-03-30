package main.java.com.careerforge.factory;

import java.util.Map;

public abstract class JobPostingFactory {
    public abstract JobPosting createPosting(Map<String, String> details);
}
