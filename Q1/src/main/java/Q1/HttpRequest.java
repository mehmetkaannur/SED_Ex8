package Q1;

import java.util.List;

public class HttpRequest {

  private final String url;
  private final String body;
  private final List<String> params;
  private final Method method;
  private final List<String> headers;
  public HttpRequest(HttpBuilder builder) {
    this.url = builder.url;
    this.body = builder.body;
    this.params = builder.params;
    this.method = builder.method;
    this.headers = builder.headers;
  }

  public enum Method {
    GET,
    PUT,
    POST,
    HEAD,
    DELETE
  }

  public static class HttpBuilder {

    private String url;
    private String body;
    private List<String> params;
    private Method method;
    private List<String> headers;

    private HttpBuilder() {}

    public HttpBuilder aHttpBuilder() {
      return new HttpBuilder();
    }

    public HttpBuilder withURL(String url) {
      this.url = url;
      return this;
    }

    public HttpBuilder withMethod(Method method) {
      this.method = method;
      return this;
    }

    public HttpBuilder withParams(List<String> params) {
      this.params = params;
      return this;
    }

    public HttpBuilder withBody(String body) {
      this.body = body;
      return this;
    }

    public HttpBuilder withHeaders(List<String> headers) {
      this.headers = headers;
      return this;
    }

    public HttpRequest build(){
      return new HttpRequest(this);
    }

  }

  // more code here - not relevant for exam question

}

