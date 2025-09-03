package com.common.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.58.0)",
    comments = "Source: message.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CollaborationServiceGrpc {

  private CollaborationServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "collab.CollaborationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.common.proto.CreateSheetRequest,
      com.common.proto.CreateSheetResponse> getCreateSheetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateSheet",
      requestType = com.common.proto.CreateSheetRequest.class,
      responseType = com.common.proto.CreateSheetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.common.proto.CreateSheetRequest,
      com.common.proto.CreateSheetResponse> getCreateSheetMethod() {
    io.grpc.MethodDescriptor<com.common.proto.CreateSheetRequest, com.common.proto.CreateSheetResponse> getCreateSheetMethod;
    if ((getCreateSheetMethod = CollaborationServiceGrpc.getCreateSheetMethod) == null) {
      synchronized (CollaborationServiceGrpc.class) {
        if ((getCreateSheetMethod = CollaborationServiceGrpc.getCreateSheetMethod) == null) {
          CollaborationServiceGrpc.getCreateSheetMethod = getCreateSheetMethod =
              io.grpc.MethodDescriptor.<com.common.proto.CreateSheetRequest, com.common.proto.CreateSheetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateSheet"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.common.proto.CreateSheetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.common.proto.CreateSheetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CollaborationServiceMethodDescriptorSupplier("CreateSheet"))
              .build();
        }
      }
    }
    return getCreateSheetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.common.proto.UpdateCellRequest,
      com.common.proto.UpdateCellResponse> getUpdateCellMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateCell",
      requestType = com.common.proto.UpdateCellRequest.class,
      responseType = com.common.proto.UpdateCellResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.common.proto.UpdateCellRequest,
      com.common.proto.UpdateCellResponse> getUpdateCellMethod() {
    io.grpc.MethodDescriptor<com.common.proto.UpdateCellRequest, com.common.proto.UpdateCellResponse> getUpdateCellMethod;
    if ((getUpdateCellMethod = CollaborationServiceGrpc.getUpdateCellMethod) == null) {
      synchronized (CollaborationServiceGrpc.class) {
        if ((getUpdateCellMethod = CollaborationServiceGrpc.getUpdateCellMethod) == null) {
          CollaborationServiceGrpc.getUpdateCellMethod = getUpdateCellMethod =
              io.grpc.MethodDescriptor.<com.common.proto.UpdateCellRequest, com.common.proto.UpdateCellResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateCell"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.common.proto.UpdateCellRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.common.proto.UpdateCellResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CollaborationServiceMethodDescriptorSupplier("UpdateCell"))
              .build();
        }
      }
    }
    return getUpdateCellMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.common.proto.UpdateCellRequest,
      com.common.proto.UpdateEvent> getSteamUpdatesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SteamUpdates",
      requestType = com.common.proto.UpdateCellRequest.class,
      responseType = com.common.proto.UpdateEvent.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<com.common.proto.UpdateCellRequest,
      com.common.proto.UpdateEvent> getSteamUpdatesMethod() {
    io.grpc.MethodDescriptor<com.common.proto.UpdateCellRequest, com.common.proto.UpdateEvent> getSteamUpdatesMethod;
    if ((getSteamUpdatesMethod = CollaborationServiceGrpc.getSteamUpdatesMethod) == null) {
      synchronized (CollaborationServiceGrpc.class) {
        if ((getSteamUpdatesMethod = CollaborationServiceGrpc.getSteamUpdatesMethod) == null) {
          CollaborationServiceGrpc.getSteamUpdatesMethod = getSteamUpdatesMethod =
              io.grpc.MethodDescriptor.<com.common.proto.UpdateCellRequest, com.common.proto.UpdateEvent>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SteamUpdates"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.common.proto.UpdateCellRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.common.proto.UpdateEvent.getDefaultInstance()))
              .setSchemaDescriptor(new CollaborationServiceMethodDescriptorSupplier("SteamUpdates"))
              .build();
        }
      }
    }
    return getSteamUpdatesMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CollaborationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CollaborationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CollaborationServiceStub>() {
        @java.lang.Override
        public CollaborationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CollaborationServiceStub(channel, callOptions);
        }
      };
    return CollaborationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CollaborationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CollaborationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CollaborationServiceBlockingStub>() {
        @java.lang.Override
        public CollaborationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CollaborationServiceBlockingStub(channel, callOptions);
        }
      };
    return CollaborationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CollaborationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CollaborationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CollaborationServiceFutureStub>() {
        @java.lang.Override
        public CollaborationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CollaborationServiceFutureStub(channel, callOptions);
        }
      };
    return CollaborationServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void createSheet(com.common.proto.CreateSheetRequest request,
        io.grpc.stub.StreamObserver<com.common.proto.CreateSheetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateSheetMethod(), responseObserver);
    }

    /**
     */
    default void updateCell(com.common.proto.UpdateCellRequest request,
        io.grpc.stub.StreamObserver<com.common.proto.UpdateCellResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateCellMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<com.common.proto.UpdateCellRequest> steamUpdates(
        io.grpc.stub.StreamObserver<com.common.proto.UpdateEvent> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getSteamUpdatesMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service CollaborationService.
   */
  public static abstract class CollaborationServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return CollaborationServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service CollaborationService.
   */
  public static final class CollaborationServiceStub
      extends io.grpc.stub.AbstractAsyncStub<CollaborationServiceStub> {
    private CollaborationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CollaborationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CollaborationServiceStub(channel, callOptions);
    }

    /**
     */
    public void createSheet(com.common.proto.CreateSheetRequest request,
        io.grpc.stub.StreamObserver<com.common.proto.CreateSheetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateSheetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateCell(com.common.proto.UpdateCellRequest request,
        io.grpc.stub.StreamObserver<com.common.proto.UpdateCellResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateCellMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.common.proto.UpdateCellRequest> steamUpdates(
        io.grpc.stub.StreamObserver<com.common.proto.UpdateEvent> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getSteamUpdatesMethod(), getCallOptions()), responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service CollaborationService.
   */
  public static final class CollaborationServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<CollaborationServiceBlockingStub> {
    private CollaborationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CollaborationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CollaborationServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.common.proto.CreateSheetResponse createSheet(com.common.proto.CreateSheetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateSheetMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.common.proto.UpdateCellResponse updateCell(com.common.proto.UpdateCellRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateCellMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service CollaborationService.
   */
  public static final class CollaborationServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<CollaborationServiceFutureStub> {
    private CollaborationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CollaborationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CollaborationServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.common.proto.CreateSheetResponse> createSheet(
        com.common.proto.CreateSheetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateSheetMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.common.proto.UpdateCellResponse> updateCell(
        com.common.proto.UpdateCellRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateCellMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_SHEET = 0;
  private static final int METHODID_UPDATE_CELL = 1;
  private static final int METHODID_STEAM_UPDATES = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_SHEET:
          serviceImpl.createSheet((com.common.proto.CreateSheetRequest) request,
              (io.grpc.stub.StreamObserver<com.common.proto.CreateSheetResponse>) responseObserver);
          break;
        case METHODID_UPDATE_CELL:
          serviceImpl.updateCell((com.common.proto.UpdateCellRequest) request,
              (io.grpc.stub.StreamObserver<com.common.proto.UpdateCellResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_STEAM_UPDATES:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.steamUpdates(
              (io.grpc.stub.StreamObserver<com.common.proto.UpdateEvent>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getCreateSheetMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.common.proto.CreateSheetRequest,
              com.common.proto.CreateSheetResponse>(
                service, METHODID_CREATE_SHEET)))
        .addMethod(
          getUpdateCellMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.common.proto.UpdateCellRequest,
              com.common.proto.UpdateCellResponse>(
                service, METHODID_UPDATE_CELL)))
        .addMethod(
          getSteamUpdatesMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              com.common.proto.UpdateCellRequest,
              com.common.proto.UpdateEvent>(
                service, METHODID_STEAM_UPDATES)))
        .build();
  }

  private static abstract class CollaborationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CollaborationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.common.proto.Message.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CollaborationService");
    }
  }

  private static final class CollaborationServiceFileDescriptorSupplier
      extends CollaborationServiceBaseDescriptorSupplier {
    CollaborationServiceFileDescriptorSupplier() {}
  }

  private static final class CollaborationServiceMethodDescriptorSupplier
      extends CollaborationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    CollaborationServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (CollaborationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CollaborationServiceFileDescriptorSupplier())
              .addMethod(getCreateSheetMethod())
              .addMethod(getUpdateCellMethod())
              .addMethod(getSteamUpdatesMethod())
              .build();
        }
      }
    }
    return result;
  }
}
