package jp.co.kokou.issuetracker.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.Map;

@Controller
public class IndexController {

    @GetMapping
    public ModelAndView index() {
        return new ModelAndView(
                "index",
                Map.of(
                        "currentMenu", "home",
                        "title", "Issue Tracker App"));
    }
}
