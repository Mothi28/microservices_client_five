package com.client.five;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
@RefreshScope
/*Spring Cloud offers @RefreshScope annotation to implement it in the project.
It is used to load the configuration properties value from the Config server.
*/
public class ProductRestController {
   
   @Value("${my.app.title}")
   private String title;
 
   @GetMapping("/data")
   public ResponseEntity showProductMsg() {
      return new ResponseEntity("Value of title from Config Server: "+title, HttpStatus.OK);
   }
}