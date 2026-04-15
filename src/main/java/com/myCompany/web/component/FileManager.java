package com.myCompany.web.component;

/*
* 파일관리 전담
* - 파일 저장, 이름 변경, 폴더 생성 인프라 로직 담당
* java.io : 레거시
* nio : newIO 사용
* @Resource : 스프링 자원관리
* */


/*
1. 파일을 서버에 저장
2. 서버에 있는 파일을 사용자에게 보여주거나 다운로드
* */



import org.springframework.stereotype.Component; // 스프링 빈 등록 new 안써도 된다.
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Component
public class FileManager {

    // 저잗 경로를 변수로 관리 (나중에 설정파일로 분리)
    private final String uploadPath = "C:/upload/";

    // 파일을 물리적 저장, 저장된 경로 반환
    public String uploadFile(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            return null;
        }

        // 1. 폴더 생성 (없으면 자동 생성)
        createFolder();

        // 2. 고유한 파일명 생성 (UUID_원본명)
        String savedFileName = createSavedName(file.getOriginalFilename());

        // 3. 파일 물리 저장
        File targetFile = new File(uploadPath, savedFileName);
        file.transferTo(targetFile);

        // 4. DB에 저장될 가상 경로 반환
        return "/upload/" + savedFileName;
    }
    private void createFolder() {
        File folder = new File(uploadPath);
        if (!folder.exists()) {
            boolean isFolderCreated = folder.mkdirs();
        // 결과가 무시된 이유 : 이 메서드가 성공했는지 실패했는지 확인 안함
        }
    }
    private String createSavedName(String originalFileName) {
        String uuid = UUID.randomUUID().toString();
        return uuid + "_" + originalFileName;
    }
}