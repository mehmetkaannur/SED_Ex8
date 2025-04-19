package Q1;

import com.dailymail.DailyMail;
import com.dailymail.DailyMailArticle;

import java.util.List;

public class DailyMailAdapter implements NewsInterface {

    @Override
    public List<Article> articles() {
        List<DailyMailArticle> mailArticles = DailyMail.getArticles();
        return mailArticles.stream().map(article ->
                new Article(article.timestamp(), article.author(),
                        article.hline(), article.body())).toList();
    }

}
