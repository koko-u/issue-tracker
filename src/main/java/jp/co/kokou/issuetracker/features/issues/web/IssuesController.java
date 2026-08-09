package jp.co.kokou.issuetracker.features.issues.web;

import jp.co.kokou.issuetracker.features.issues.handlers.GetAll;
import jp.co.kokou.issuetracker.features.issues.viewmodel.AllIssuesViewModel;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/issues")
@RequiredArgsConstructor
public class IssuesController {

    private final GetAll getAllIssues;

    @GetMapping
    public ModelAndView showIssues() {
        var issues = getAllIssues.Execute();
        return new ModelAndView("issues/list", "model", new AllIssuesViewModel("issues", issues));
    }
}
