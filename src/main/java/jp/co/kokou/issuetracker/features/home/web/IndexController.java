package jp.co.kokou.issuetracker.features.home.web;

import jp.co.kokou.issuetracker.features.home.viewmodel.TitleViewModel;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class IndexController {

    @GetMapping
    public ModelAndView index() {
        return new ModelAndView("index", "model", new TitleViewModel("home", "Issue Tracker App"));
    }
}
