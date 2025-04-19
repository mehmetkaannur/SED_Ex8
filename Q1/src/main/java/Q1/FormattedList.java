package Q1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FormattedList {

  private List<String> content = new ArrayList<>();
  private ListType type;

  public FormattedList(ListType type, String... items) {
    this.type = type;
    content.addAll(Arrays.asList(items));
  }

  public void add(String item) {
    content.add(item);
  }

  public void print() {
    System.out.println(formatHeader());
    for (String item : content) {
      System.out.println(formatItem(item));
    }
    System.out.println(formatFooter());
  }

  protected String formatHeader() {
    return type.formatHeaderList();
  };

    protected String formatItem(String item) {
        return type.formatItemList(item);
    }

    protected String formatFooter() {
        return type.formatFooterList();
    }

}

