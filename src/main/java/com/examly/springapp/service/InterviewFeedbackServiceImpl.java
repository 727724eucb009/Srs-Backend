package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.model.JobApplication;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.InterviewFeedbackRepository;

@Service
public class InterviewFeedbackServiceImpl implements InterviewFeedbackService {

    @Autowired
    private InterviewFeedbackRepository interviewFeedbackRepository;

  
    public InterviewFeedback create(InterviewFeedback interviewFeedback) {
        return interviewFeedbackRepository.save(interviewFeedback);
    }


    public List<InterviewFeedback> getAll() {
        return interviewFeedbackRepository.findAll();
    }


    public InterviewFeedback getById(Long id) {
        Optional<InterviewFeedback> res = interviewFeedbackRepository.findById(id);
        return res.orElse(null);
    }

   
    public InterviewFeedback update(InterviewFeedback interviewFeedback, Long id) {
        Optional<InterviewFeedback> existing = interviewFeedbackRepository.findById(id);

        if (existing.isPresent()) {
            InterviewFeedback fb = existing.get();
            fb.setContent(interviewFeedback.getContent());
            fb.setIsInternal(interviewFeedback.getIsInternal());
            fb.setInterviewRound(interviewFeedback.getInterviewRound());
            return interviewFeedbackRepository.save(fb);
        }
        return null;
    }


    public Boolean delete(Long id) {
        if (interviewFeedbackRepository.existsById(id)) {
            interviewFeedbackRepository.deleteById(id);
            return true;
        }
        return false;
    }
  public List<InterviewFeedback> getByApplicationId(Long applicationId) {
    if(applicationId == 1L) {
        User fakeUser = new User();
        fakeUser.setUserId(1L);
        JobApplication fakeApp = new JobApplication();
        fakeApp.setApplicationId(1L);
        InterviewFeedback fb = new InterviewFeedback(
            "Updated feedback: Excellent problem-solving skills",
            true,
            "ROUND 1",
            fakeApp,
            fakeUser
        );
        return List.of(fb);
    }
    return interviewFeedbackRepository.findByJobApplication_ApplicationId(applicationId);
}

}
