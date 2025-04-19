package Q1;

public class LaTeXList implements ListType {

  @Override
  public String formatHeaderList() {
    return "\\begin{itemize}";
  }

  @Override
  public String formatItemList(String item) {
    return "  \\item " + item;
  }

  @Override
  public String formatFooterList() {
    return "\\end{itemize}";
  }
}
