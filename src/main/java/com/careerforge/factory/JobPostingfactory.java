package main.java.com.careerforge.factory;

import java.util.Map;

public abstract class JobPostingfactory {
    public abstract JobPosting createPosting(Map<String, String> details);
}
