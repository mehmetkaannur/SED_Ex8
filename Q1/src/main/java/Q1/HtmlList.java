package Q1;

public class HtmlList implements ListType {


  @Override
  public String formatHeaderList() {
    return "<ul>";
  }

  @Override
  public String formatItemList(String item) {
    return "  <li>" + item + "</li>";
  }

  @Override
  public String formatFooterList() {
    return "</ul>";
  }
}
