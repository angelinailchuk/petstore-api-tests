package filters;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggingFilter implements Filter {

    private static final Logger logger = LogManager.getLogger(LoggingFilter.class);

    @Override
    public Response filter(FilterableRequestSpecification requestSpec,
                           FilterableResponseSpecification responseSpec,
                           FilterContext ctx) {

        logger.info("-> [{}] {}{}", requestSpec.getMethod(), requestSpec.getBaseUri(), requestSpec.getURI());

        if (!requestSpec.getHeaders().asList().isEmpty()) {
            logger.debug("Headers: {}", requestSpec.getHeaders());
        }

        if (!requestSpec.getCookies().asList().isEmpty()) {
            logger.debug("Cookies: {}", requestSpec.getCookies());
        }

        if (requestSpec.getBody() != null) {
            try {
                Object body = requestSpec.getBody();
                String bodyString = (body instanceof String) ? (String) body : String.valueOf(body);
                logger.debug("Request body: {}", bodyString);
            } catch (Exception e) {
                logger.warn("Could not log request body", e);
            }
        }

        Response response = ctx.next(requestSpec, responseSpec);

        logger.info("<- Status: {}", response.getStatusCode());
        logger.info("Response time: {}ms", response.getTime());

        if (response.getBody() != null) {
            String responseBody = response.getBody().asString();
            if (!responseBody.isEmpty()) {
                logger.debug("Response body:\n{}", responseBody);
            }
        }

        return response;
    }
}