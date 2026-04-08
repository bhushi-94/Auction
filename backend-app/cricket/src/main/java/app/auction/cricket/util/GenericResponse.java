package app.auction.cricket.util;

import lombok.*;
import org.springframework.http.HttpStatus;
import java.util.Date;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class GenericResponse {
    private HttpStatus status;
    private String message;
    private Date date;
    private Object data;
}
