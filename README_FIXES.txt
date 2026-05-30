
IMPORTANT FIXES IN UserServiceImpl

1) IMPORT SHOULD BE:

import com.example.demo.utils.EmailUtils;

2) AUTOWIRE:

@Autowired
private EmailUtils emailUtils;

3) REMOVE OLD IMPORT:

import EmailUtil.EmailUtils;

4) ADD MAIL DEPENDENCY IN pom.xml:

<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-mail</artifactId>
</dependency>

5) ADD SMTP CONFIG IN application.properties

spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=yourgmail@gmail.com
spring.mail.password=your_app_password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
