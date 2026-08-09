package jp.co.kokou.issuetracker.features.issues.handlers;

import jp.co.kokou.issuetracker.features.issues.dao.IssuesDao;
import jp.co.kokou.issuetracker.features.issues.models.Issue;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GetAll {

    private final IssuesDao issueDao;

    public List<Issue> Execute() {
        return issueDao.selectAll().stream()
                .map(row -> new Issue(row.id(), row.summary(), row.description()))
                .toList();
    }
}
