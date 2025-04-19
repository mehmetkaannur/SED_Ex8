package Q1;

import java.util.*;

import static java.util.Comparator.comparing;

public class NewsApp {

  DailyMailAdapter adapter = new DailyMailAdapter();

  public static void main(String[] args) {
    new NewsApp().latestStories().forEach(a -> System.out.println(a.hline()));
  }

  public List<Article> latestStories() {

    List<Article> articles = adapter.articles();

    articles.sort(comparing(Article::timestamp).reversed());

    return articles;
  }
}


