package com.smartcity.emergency.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Service de gestion des urgences
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class EmergencyServiceGrpc {

  private EmergencyServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "com.smartcity.emergency.EmergencyService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.EmergencyAlert,
      com.smartcity.emergency.grpc.AlertResponse> getSendAlertMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendAlert",
      requestType = com.smartcity.emergency.grpc.EmergencyAlert.class,
      responseType = com.smartcity.emergency.grpc.AlertResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.EmergencyAlert,
      com.smartcity.emergency.grpc.AlertResponse> getSendAlertMethod() {
    io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.EmergencyAlert, com.smartcity.emergency.grpc.AlertResponse> getSendAlertMethod;
    if ((getSendAlertMethod = EmergencyServiceGrpc.getSendAlertMethod) == null) {
      synchronized (EmergencyServiceGrpc.class) {
        if ((getSendAlertMethod = EmergencyServiceGrpc.getSendAlertMethod) == null) {
          EmergencyServiceGrpc.getSendAlertMethod = getSendAlertMethod =
              io.grpc.MethodDescriptor.<com.smartcity.emergency.grpc.EmergencyAlert, com.smartcity.emergency.grpc.AlertResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendAlert"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.smartcity.emergency.grpc.EmergencyAlert.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.smartcity.emergency.grpc.AlertResponse.getDefaultInstance()))
              .setSchemaDescriptor(new EmergencyServiceMethodDescriptorSupplier("SendAlert"))
              .build();
        }
      }
    }
    return getSendAlertMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.AlertStatusRequest,
      com.smartcity.emergency.grpc.AlertStatus> getGetAlertStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAlertStatus",
      requestType = com.smartcity.emergency.grpc.AlertStatusRequest.class,
      responseType = com.smartcity.emergency.grpc.AlertStatus.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.AlertStatusRequest,
      com.smartcity.emergency.grpc.AlertStatus> getGetAlertStatusMethod() {
    io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.AlertStatusRequest, com.smartcity.emergency.grpc.AlertStatus> getGetAlertStatusMethod;
    if ((getGetAlertStatusMethod = EmergencyServiceGrpc.getGetAlertStatusMethod) == null) {
      synchronized (EmergencyServiceGrpc.class) {
        if ((getGetAlertStatusMethod = EmergencyServiceGrpc.getGetAlertStatusMethod) == null) {
          EmergencyServiceGrpc.getGetAlertStatusMethod = getGetAlertStatusMethod =
              io.grpc.MethodDescriptor.<com.smartcity.emergency.grpc.AlertStatusRequest, com.smartcity.emergency.grpc.AlertStatus>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAlertStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.smartcity.emergency.grpc.AlertStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.smartcity.emergency.grpc.AlertStatus.getDefaultInstance()))
              .setSchemaDescriptor(new EmergencyServiceMethodDescriptorSupplier("GetAlertStatus"))
              .build();
        }
      }
    }
    return getGetAlertStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.ActiveAlertsRequest,
      com.smartcity.emergency.grpc.AlertList> getListActiveAlertsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListActiveAlerts",
      requestType = com.smartcity.emergency.grpc.ActiveAlertsRequest.class,
      responseType = com.smartcity.emergency.grpc.AlertList.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.ActiveAlertsRequest,
      com.smartcity.emergency.grpc.AlertList> getListActiveAlertsMethod() {
    io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.ActiveAlertsRequest, com.smartcity.emergency.grpc.AlertList> getListActiveAlertsMethod;
    if ((getListActiveAlertsMethod = EmergencyServiceGrpc.getListActiveAlertsMethod) == null) {
      synchronized (EmergencyServiceGrpc.class) {
        if ((getListActiveAlertsMethod = EmergencyServiceGrpc.getListActiveAlertsMethod) == null) {
          EmergencyServiceGrpc.getListActiveAlertsMethod = getListActiveAlertsMethod =
              io.grpc.MethodDescriptor.<com.smartcity.emergency.grpc.ActiveAlertsRequest, com.smartcity.emergency.grpc.AlertList>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListActiveAlerts"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.smartcity.emergency.grpc.ActiveAlertsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.smartcity.emergency.grpc.AlertList.getDefaultInstance()))
              .setSchemaDescriptor(new EmergencyServiceMethodDescriptorSupplier("ListActiveAlerts"))
              .build();
        }
      }
    }
    return getListActiveAlertsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.UpdateAlertRequest,
      com.smartcity.emergency.grpc.AlertStatus> getUpdateAlertStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateAlertStatus",
      requestType = com.smartcity.emergency.grpc.UpdateAlertRequest.class,
      responseType = com.smartcity.emergency.grpc.AlertStatus.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.UpdateAlertRequest,
      com.smartcity.emergency.grpc.AlertStatus> getUpdateAlertStatusMethod() {
    io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.UpdateAlertRequest, com.smartcity.emergency.grpc.AlertStatus> getUpdateAlertStatusMethod;
    if ((getUpdateAlertStatusMethod = EmergencyServiceGrpc.getUpdateAlertStatusMethod) == null) {
      synchronized (EmergencyServiceGrpc.class) {
        if ((getUpdateAlertStatusMethod = EmergencyServiceGrpc.getUpdateAlertStatusMethod) == null) {
          EmergencyServiceGrpc.getUpdateAlertStatusMethod = getUpdateAlertStatusMethod =
              io.grpc.MethodDescriptor.<com.smartcity.emergency.grpc.UpdateAlertRequest, com.smartcity.emergency.grpc.AlertStatus>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateAlertStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.smartcity.emergency.grpc.UpdateAlertRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.smartcity.emergency.grpc.AlertStatus.getDefaultInstance()))
              .setSchemaDescriptor(new EmergencyServiceMethodDescriptorSupplier("UpdateAlertStatus"))
              .build();
        }
      }
    }
    return getUpdateAlertStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.AlertStreamRequest,
      com.smartcity.emergency.grpc.EmergencyAlert> getStreamAlertsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamAlerts",
      requestType = com.smartcity.emergency.grpc.AlertStreamRequest.class,
      responseType = com.smartcity.emergency.grpc.EmergencyAlert.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.AlertStreamRequest,
      com.smartcity.emergency.grpc.EmergencyAlert> getStreamAlertsMethod() {
    io.grpc.MethodDescriptor<com.smartcity.emergency.grpc.AlertStreamRequest, com.smartcity.emergency.grpc.EmergencyAlert> getStreamAlertsMethod;
    if ((getStreamAlertsMethod = EmergencyServiceGrpc.getStreamAlertsMethod) == null) {
      synchronized (EmergencyServiceGrpc.class) {
        if ((getStreamAlertsMethod = EmergencyServiceGrpc.getStreamAlertsMethod) == null) {
          EmergencyServiceGrpc.getStreamAlertsMethod = getStreamAlertsMethod =
              io.grpc.MethodDescriptor.<com.smartcity.emergency.grpc.AlertStreamRequest, com.smartcity.emergency.grpc.EmergencyAlert>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamAlerts"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.smartcity.emergency.grpc.AlertStreamRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.smartcity.emergency.grpc.EmergencyAlert.getDefaultInstance()))
              .setSchemaDescriptor(new EmergencyServiceMethodDescriptorSupplier("StreamAlerts"))
              .build();
        }
      }
    }
    return getStreamAlertsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static EmergencyServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EmergencyServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EmergencyServiceStub>() {
        @java.lang.Override
        public EmergencyServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EmergencyServiceStub(channel, callOptions);
        }
      };
    return EmergencyServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static EmergencyServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EmergencyServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EmergencyServiceBlockingV2Stub>() {
        @java.lang.Override
        public EmergencyServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EmergencyServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return EmergencyServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static EmergencyServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EmergencyServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EmergencyServiceBlockingStub>() {
        @java.lang.Override
        public EmergencyServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EmergencyServiceBlockingStub(channel, callOptions);
        }
      };
    return EmergencyServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static EmergencyServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EmergencyServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EmergencyServiceFutureStub>() {
        @java.lang.Override
        public EmergencyServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EmergencyServiceFutureStub(channel, callOptions);
        }
      };
    return EmergencyServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Service de gestion des urgences
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Envoyer une alerte d'urgence
     * </pre>
     */
    default void sendAlert(com.smartcity.emergency.grpc.EmergencyAlert request,
        io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.AlertResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendAlertMethod(), responseObserver);
    }

    /**
     * <pre>
     * Obtenir le statut d'une alerte
     * </pre>
     */
    default void getAlertStatus(com.smartcity.emergency.grpc.AlertStatusRequest request,
        io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.AlertStatus> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAlertStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * Lister toutes les alertes actives
     * </pre>
     */
    default void listActiveAlerts(com.smartcity.emergency.grpc.ActiveAlertsRequest request,
        io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.AlertList> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListActiveAlertsMethod(), responseObserver);
    }

    /**
     * <pre>
     * Mettre à jour le statut d'une alerte
     * </pre>
     */
    default void updateAlertStatus(com.smartcity.emergency.grpc.UpdateAlertRequest request,
        io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.AlertStatus> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateAlertStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * Stream des alertes en temps réel
     * </pre>
     */
    default void streamAlerts(com.smartcity.emergency.grpc.AlertStreamRequest request,
        io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.EmergencyAlert> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamAlertsMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service EmergencyService.
   * <pre>
   * Service de gestion des urgences
   * </pre>
   */
  public static abstract class EmergencyServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return EmergencyServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service EmergencyService.
   * <pre>
   * Service de gestion des urgences
   * </pre>
   */
  public static final class EmergencyServiceStub
      extends io.grpc.stub.AbstractAsyncStub<EmergencyServiceStub> {
    private EmergencyServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EmergencyServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EmergencyServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Envoyer une alerte d'urgence
     * </pre>
     */
    public void sendAlert(com.smartcity.emergency.grpc.EmergencyAlert request,
        io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.AlertResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendAlertMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Obtenir le statut d'une alerte
     * </pre>
     */
    public void getAlertStatus(com.smartcity.emergency.grpc.AlertStatusRequest request,
        io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.AlertStatus> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAlertStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Lister toutes les alertes actives
     * </pre>
     */
    public void listActiveAlerts(com.smartcity.emergency.grpc.ActiveAlertsRequest request,
        io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.AlertList> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListActiveAlertsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Mettre à jour le statut d'une alerte
     * </pre>
     */
    public void updateAlertStatus(com.smartcity.emergency.grpc.UpdateAlertRequest request,
        io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.AlertStatus> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateAlertStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Stream des alertes en temps réel
     * </pre>
     */
    public void streamAlerts(com.smartcity.emergency.grpc.AlertStreamRequest request,
        io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.EmergencyAlert> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamAlertsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service EmergencyService.
   * <pre>
   * Service de gestion des urgences
   * </pre>
   */
  public static final class EmergencyServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<EmergencyServiceBlockingV2Stub> {
    private EmergencyServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EmergencyServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EmergencyServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * Envoyer une alerte d'urgence
     * </pre>
     */
    public com.smartcity.emergency.grpc.AlertResponse sendAlert(com.smartcity.emergency.grpc.EmergencyAlert request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSendAlertMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Obtenir le statut d'une alerte
     * </pre>
     */
    public com.smartcity.emergency.grpc.AlertStatus getAlertStatus(com.smartcity.emergency.grpc.AlertStatusRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetAlertStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lister toutes les alertes actives
     * </pre>
     */
    public com.smartcity.emergency.grpc.AlertList listActiveAlerts(com.smartcity.emergency.grpc.ActiveAlertsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListActiveAlertsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Mettre à jour le statut d'une alerte
     * </pre>
     */
    public com.smartcity.emergency.grpc.AlertStatus updateAlertStatus(com.smartcity.emergency.grpc.UpdateAlertRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUpdateAlertStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Stream des alertes en temps réel
     * </pre>
     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    public io.grpc.stub.BlockingClientCall<?, com.smartcity.emergency.grpc.EmergencyAlert>
        streamAlerts(com.smartcity.emergency.grpc.AlertStreamRequest request) {
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
          getChannel(), getStreamAlertsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service EmergencyService.
   * <pre>
   * Service de gestion des urgences
   * </pre>
   */
  public static final class EmergencyServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<EmergencyServiceBlockingStub> {
    private EmergencyServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EmergencyServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EmergencyServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Envoyer une alerte d'urgence
     * </pre>
     */
    public com.smartcity.emergency.grpc.AlertResponse sendAlert(com.smartcity.emergency.grpc.EmergencyAlert request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendAlertMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Obtenir le statut d'une alerte
     * </pre>
     */
    public com.smartcity.emergency.grpc.AlertStatus getAlertStatus(com.smartcity.emergency.grpc.AlertStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAlertStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lister toutes les alertes actives
     * </pre>
     */
    public com.smartcity.emergency.grpc.AlertList listActiveAlerts(com.smartcity.emergency.grpc.ActiveAlertsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListActiveAlertsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Mettre à jour le statut d'une alerte
     * </pre>
     */
    public com.smartcity.emergency.grpc.AlertStatus updateAlertStatus(com.smartcity.emergency.grpc.UpdateAlertRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateAlertStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Stream des alertes en temps réel
     * </pre>
     */
    public java.util.Iterator<com.smartcity.emergency.grpc.EmergencyAlert> streamAlerts(
        com.smartcity.emergency.grpc.AlertStreamRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamAlertsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service EmergencyService.
   * <pre>
   * Service de gestion des urgences
   * </pre>
   */
  public static final class EmergencyServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<EmergencyServiceFutureStub> {
    private EmergencyServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EmergencyServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EmergencyServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Envoyer une alerte d'urgence
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.smartcity.emergency.grpc.AlertResponse> sendAlert(
        com.smartcity.emergency.grpc.EmergencyAlert request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendAlertMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Obtenir le statut d'une alerte
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.smartcity.emergency.grpc.AlertStatus> getAlertStatus(
        com.smartcity.emergency.grpc.AlertStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAlertStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Lister toutes les alertes actives
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.smartcity.emergency.grpc.AlertList> listActiveAlerts(
        com.smartcity.emergency.grpc.ActiveAlertsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListActiveAlertsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Mettre à jour le statut d'une alerte
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.smartcity.emergency.grpc.AlertStatus> updateAlertStatus(
        com.smartcity.emergency.grpc.UpdateAlertRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateAlertStatusMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SEND_ALERT = 0;
  private static final int METHODID_GET_ALERT_STATUS = 1;
  private static final int METHODID_LIST_ACTIVE_ALERTS = 2;
  private static final int METHODID_UPDATE_ALERT_STATUS = 3;
  private static final int METHODID_STREAM_ALERTS = 4;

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
        case METHODID_SEND_ALERT:
          serviceImpl.sendAlert((com.smartcity.emergency.grpc.EmergencyAlert) request,
              (io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.AlertResponse>) responseObserver);
          break;
        case METHODID_GET_ALERT_STATUS:
          serviceImpl.getAlertStatus((com.smartcity.emergency.grpc.AlertStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.AlertStatus>) responseObserver);
          break;
        case METHODID_LIST_ACTIVE_ALERTS:
          serviceImpl.listActiveAlerts((com.smartcity.emergency.grpc.ActiveAlertsRequest) request,
              (io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.AlertList>) responseObserver);
          break;
        case METHODID_UPDATE_ALERT_STATUS:
          serviceImpl.updateAlertStatus((com.smartcity.emergency.grpc.UpdateAlertRequest) request,
              (io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.AlertStatus>) responseObserver);
          break;
        case METHODID_STREAM_ALERTS:
          serviceImpl.streamAlerts((com.smartcity.emergency.grpc.AlertStreamRequest) request,
              (io.grpc.stub.StreamObserver<com.smartcity.emergency.grpc.EmergencyAlert>) responseObserver);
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
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getSendAlertMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.smartcity.emergency.grpc.EmergencyAlert,
              com.smartcity.emergency.grpc.AlertResponse>(
                service, METHODID_SEND_ALERT)))
        .addMethod(
          getGetAlertStatusMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.smartcity.emergency.grpc.AlertStatusRequest,
              com.smartcity.emergency.grpc.AlertStatus>(
                service, METHODID_GET_ALERT_STATUS)))
        .addMethod(
          getListActiveAlertsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.smartcity.emergency.grpc.ActiveAlertsRequest,
              com.smartcity.emergency.grpc.AlertList>(
                service, METHODID_LIST_ACTIVE_ALERTS)))
        .addMethod(
          getUpdateAlertStatusMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.smartcity.emergency.grpc.UpdateAlertRequest,
              com.smartcity.emergency.grpc.AlertStatus>(
                service, METHODID_UPDATE_ALERT_STATUS)))
        .addMethod(
          getStreamAlertsMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.smartcity.emergency.grpc.AlertStreamRequest,
              com.smartcity.emergency.grpc.EmergencyAlert>(
                service, METHODID_STREAM_ALERTS)))
        .build();
  }

  private static abstract class EmergencyServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    EmergencyServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.smartcity.emergency.grpc.Emergency.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("EmergencyService");
    }
  }

  private static final class EmergencyServiceFileDescriptorSupplier
      extends EmergencyServiceBaseDescriptorSupplier {
    EmergencyServiceFileDescriptorSupplier() {}
  }

  private static final class EmergencyServiceMethodDescriptorSupplier
      extends EmergencyServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    EmergencyServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (EmergencyServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new EmergencyServiceFileDescriptorSupplier())
              .addMethod(getSendAlertMethod())
              .addMethod(getGetAlertStatusMethod())
              .addMethod(getListActiveAlertsMethod())
              .addMethod(getUpdateAlertStatusMethod())
              .addMethod(getStreamAlertsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
