package main.java.com.careerforge.iterator;

import main.java.com.careerforge.factory.JobPosting;

public interface JobIterator {
    boolean hasNext();
    JobPosting next();
    void reset();
}
