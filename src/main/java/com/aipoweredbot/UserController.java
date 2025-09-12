package com.aipoweredbot;

import com.aipoweredbot.api.CommonProtocol;
import com.aipoweredbot.api.UserProtocol;
import com.google.protobuf.Any;
import com.google.protobuf.util.JsonFormat;
import com.google.protobuf.util.JsonFormat.TypeRegistry;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController  // 组合了 @Controller + @ResponseBody，直接返回字符串
@RequestMapping("/api/users")
public class UserController {
    // 构建一个 TypeRegistry，把你的 UserInfo 注册进去
    private final TypeRegistry registry = TypeRegistry.newBuilder()
            .add(UserProtocol.UserInfo.getDescriptor())
            .build();

    private final JsonFormat.Parser jsonParser = JsonFormat.parser();

    private final JsonFormat.Printer jsonPrinter = JsonFormat.printer().includingDefaultValueFields().usingTypeRegistry(registry);

    @GetMapping("/hello")  // 映射 GET 请求到 /hello 路径
    public String sayHello() {
        return "Hello, Spring Boot 3.5.4! " + new Date().toString();
    }

    @PostMapping("/login")
    public String login(@RequestBody String jsonBody) throws Exception {
        UserProtocol.LoginRequest.Builder requestBuilder = UserProtocol.LoginRequest.newBuilder();
        jsonParser.merge(jsonBody, requestBuilder);

        UserProtocol.LoginRequest loginRequest = requestBuilder.build();

        UserProtocol.UserInfo userInfo = UserProtocol.UserInfo.newBuilder()
                .setId(1)
                .setActive(true)
                .setName("testuser1")
                .build();

        CommonProtocol.ApiResponse response = CommonProtocol.ApiResponse.newBuilder()
                .setCode(CommonProtocol.ApiCode.SUCCESS)
                .setData(Any.pack(userInfo))
                .build();

        // 序列化成 JSON 字符串
        String responseJson = jsonPrinter.print(response);
        return responseJson;
    }
}
