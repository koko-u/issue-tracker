package jp.co.kokou.issuetracker.shared.advices;

import lombok.RequiredArgsConstructor;

import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalModelAttribute {
    private final Environment env;

    @ModelAttribute("livereload")
    public boolean isLivereload() {
        return env.matchesProfiles("dev");
    }
}
