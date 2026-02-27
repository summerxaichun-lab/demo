# Kids English (Spring Boot + JDK 1.8)

这是一个面向 **6岁小朋友** 的英语启蒙教学示例项目，基于 Spring Boot 构建。

## 功能
- 单词卡片展示（英文、音标、中文、emoji）
- 简单友好的教学页面
- 提供 JSON 接口：`/lessons/api/words`

## 技术栈
- JDK 1.8
- Spring Boot 2.7.18
- Thymeleaf

## 运行方式
```bash
mvn spring-boot:run
```

启动后访问：
- 页面：<http://localhost:8080/lessons>
- API：<http://localhost:8080/lessons/api/words>
