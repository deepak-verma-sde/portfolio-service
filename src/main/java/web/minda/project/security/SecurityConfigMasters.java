//package web.minda.project.security;
//
//import java.util.Arrays;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.web.cors.CorsConfiguration;
//
//@Configuration
//public class SecurityConfigMasters {
//	
//	@Value("${app.cors.allowed-origins}")
//	private String allowedOrigins;
//
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        http
//			.cors(cors -> cors.configurationSource(request -> {
//	
//				CorsConfiguration config = new CorsConfiguration();
//	
//				config.setAllowedOrigins(Arrays.asList(allowedOrigins.split(",")));
//	
//				config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
//	
//				config.setAllowedHeaders(List.of("*"));
//				config.setAllowCredentials(true);
//	
//				return config;
//			}))
//
//            .csrf(csrf -> csrf.disable())
//            .authorizeHttpRequests(auth -> auth
//                .anyRequest().permitAll()
//            );
//
//        return http.build();
//    }
//}