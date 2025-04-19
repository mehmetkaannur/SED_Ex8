package Q1;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class Article {

    private final long time;
    private final String string;
    private final String h;
    private final List<String> paras;

    public Article(Long time, String string, String h, List<String> paras) {
        this.time = time;
        this.string = string;
        this.h = h;
        this.paras = paras;
    }

    public String hline() {
        return h;
    }

    public Long timestamp() {
        return time;
    }

    public String author() {
        return string;
    }

    public List<String> body() {
        return paras;
    }

}
