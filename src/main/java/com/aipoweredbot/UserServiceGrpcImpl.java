package com.aipoweredbot;

import com.aipoweredbot.api.UserProtocol;
import com.aipoweredbot.api.CommonProtocol;
import com.aipoweredbot.api.UserServiceGrpc;
import com.google.protobuf.Any;
import io.grpc.stub.StreamObserver;
import org.springframework.stereotype.Service;

@Service
public class UserServiceGrpcImpl extends UserServiceGrpc.UserServiceImplBase {

    @Override
    public void login(UserProtocol.LoginRequest request,
                      StreamObserver<CommonProtocol.ApiResponse> responseObserver) {

        // 模拟用户信息
        UserProtocol.UserInfo userInfo = UserProtocol.UserInfo.newBuilder()
                .setId(1)
                .setActive(true)
                .setName("testuser1")
                .build();

        CommonProtocol.ApiResponse response = CommonProtocol.ApiResponse.newBuilder()
                .setCode(CommonProtocol.ApiCode.SUCCESS)
                .setData(Any.pack(userInfo))
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
