package ge.tbc.testautomation.models.response;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@JsonIgnoreProperties(ignoreUnknown = true)
public record CompanyResponse (
        int id,
        String name
) { }


