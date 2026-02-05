package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.InterviewFeedback;

public interface InterviewFeedbackService {
    InterviewFeedback create(InterviewFeedback interviewFeedback);
    List<InterviewFeedback> getAll();
}
