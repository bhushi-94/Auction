//package app.auction.cricket.filter;
//
//import javax.servlet.FilterChain;
//import javax.servlet.ServletException;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpEntity;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.MediaType;
//import org.springframework.stereotype.Component;
//import org.springframework.web.client.RestTemplate;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//
//@Component
//public class AuthFilter extends OncePerRequestFilter {
//
//    @Autowired
//    RestTemplate restTemplate;
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        String jwt = request.getHeader("Authorization");
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        HttpEntity<String> entity = new HttpEntity<>(jwt,headers);
//        System.out.println(entity);
//        String message2 = restTemplate.exchange("http://localhost:8082/auth/checkJwtWithParam", HttpMethod.POST, entity, String.class).toString();
//        System.out.println(message2);
//        if(message2.contains("true")) {
//            filterChain.doFilter(request,response);
//        } else {
//            try {
//                throw new RuntimeException("jwt is expired");
//            } catch (Exception e) {
//                throw new RuntimeException(e);
//            }
//        }
//
//    }
//}
