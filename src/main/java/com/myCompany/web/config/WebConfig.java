package com.myCompany.web.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// @Configuration 클래스를 빈으로 등록해두고, 클래스를 @Bean이 있는 메서드를 찾아서 빈을 생성
@Configuration
public class WebConfig implements WebMvcConfigurer {

	// 1. 리액트와의 통신 허락 (CORS 에러 방지)
	@Override
	public void addCorsMappings(CorsRegistry registry) { // (Cross-Origin Resource Sharing,CORS) 란 다른 출처의 자원을 공유할 수 있도록 설정하는 권한 체제를 말합니다.
		registry.addMapping("/**") // 모든 API 경로에 대해
				.allowedOrigins("http://localhost:5173") // 리액트 서버 주소 허용
				.allowedMethods("GET","POST","PUT","PATCH","DELETE","OPTIONS")
				.allowedHeaders("*")
				.allowCredentials(true);
	}
	// 2. C드라이브에 저장된 이미지를 리액트에서 볼 수있게 연결 (파일 업로드 조회용)
	@Override
	public void addResourceHandlers(org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry registry) {
		registry.addResourceHandler("/upload/**")
				// 실제 서버 컴퓨터의 "C:/upload/" 폴더 안에서 찾아서 던져준다.
				.addResourceLocations("file:///C:/upload/");
	}
}
// 스프링 부트는 하나의 설정 파일 안에서 CORS 허용과 파일 경로 연결 두가지 역할을 한다.