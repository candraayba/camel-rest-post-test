
package id.candra.camel;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class RestPostRoute extends RouteBuilder {

  @Override
  public void configure() {
                String json = "{\n" +
        "  \"message\": \"Hello from Camel REST POST\",\n" +
        "  \"clientRefId\": \"${header.CamelTimerCounter}\",\n" +
        "  \"timestamp\": \"${date:now:yyyy-MM-dd'T'HH:mm:ssXXX}\"\n" +
        "}";

                from("timer:postTicker?period=10000")
                        .routeId("route.rest.post.test")
                        // .setHeader(Exchange.HTTP_METHOD, constant("POST"))
                        // .setHeader(Exchange.CONTENT_TYPE, constant("application/json"))
                        .setBody(simple(json))
                        .log(">> Sending body: ${body}")
                        // .to("{{config_host_port}}")
                        .to("rest:post:?host={{config_host_port}}")
                        .log("<< Received response code: ${header.CamelHttpResponseCode}")
                        .log("<< Response body: ${body}");
  }
}
