package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.Empty;
import com.google.protobuf.Int32Value;
import com.google.protobuf.StringValue;
import io.grpc.BindableService;
import io.grpc.MethodDescriptor;
import io.grpc.ServerMethodDefinition;
import io.grpc.ServerServiceDefinition;
import io.grpc.ServiceDescriptor;
import io.grpc.internal.JsonUtil$$ExternalSyntheticBUOutline0;
import io.grpc.protobuf.lite.ProtoLiteUtils;
import io.grpc.stub.ServerCalls;
import io.grpc.stub.StreamObserver;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.properties.NotNullVar$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class IcdfNotificationManagerGrpc {
    public static volatile MethodDescriptor getIcdfActionClickedMethod;
    public static volatile MethodDescriptor getIcdfAddNotificationMethod;
    public static volatile MethodDescriptor getIcdfConsumerDeleteAllMethod;
    public static volatile MethodDescriptor getIcdfConsumerDeleteMethod;
    public static volatile MethodDescriptor getIcdfDeleteNotificationMethod;
    public static volatile MethodDescriptor getIcdfErrorMethod;
    public static volatile MethodDescriptor getIcdfHeadsUpUnpinnedMethod;
    public static volatile MethodDescriptor getIcdfNotificationClickedMethod;
    public static volatile MethodDescriptor getIcdfNotifyAliveMethod;
    public static volatile MethodDescriptor getIcdfReplyMessageMethod;
    public static volatile MethodDescriptor getIcdfUpdateRankingMapMethod;
    public static volatile ServiceDescriptor serviceDescriptor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class IcdfNotificationManagerImplBase implements BindableService {
        @Override // io.grpc.BindableService
        public final ServerServiceDefinition bindService() {
            ServiceDescriptor serviceDescriptor = IcdfNotificationManagerGrpc.getServiceDescriptor();
            ServerServiceDefinition.Builder builder = new ServerServiceDefinition.Builder();
            HashMap map = new HashMap();
            builder.methods = map;
            serviceDescriptor.getClass();
            builder.serviceName = serviceDescriptor.getName();
            VarHandle.storeStoreFence();
            builder.addMethod(IcdfNotificationManagerGrpc.getIcdfUpdateRankingMapMethod(), new ServerCalls.UnaryServerCallHandler(new MethodHandlers(this, 0), true));
            builder.addMethod(IcdfNotificationManagerGrpc.getIcdfAddNotificationMethod(), new ServerCalls.UnaryServerCallHandler(new MethodHandlers(this, 1), true));
            builder.addMethod(IcdfNotificationManagerGrpc.getIcdfDeleteNotificationMethod(), new ServerCalls.UnaryServerCallHandler(new MethodHandlers(this, 2), true));
            builder.addMethod(IcdfNotificationManagerGrpc.getIcdfErrorMethod(), new ServerCalls.UnaryServerCallHandler(new MethodHandlers(this, 3), true));
            builder.addMethod(IcdfNotificationManagerGrpc.getIcdfConsumerDeleteMethod(), ServerCalls.asyncUnaryCall(new MethodHandlers(this, 4)));
            builder.addMethod(IcdfNotificationManagerGrpc.getIcdfConsumerDeleteAllMethod(), ServerCalls.asyncUnaryCall(new MethodHandlers(this, 5)));
            builder.addMethod(IcdfNotificationManagerGrpc.getIcdfNotificationClickedMethod(), ServerCalls.asyncUnaryCall(new MethodHandlers(this, 6)));
            builder.addMethod(IcdfNotificationManagerGrpc.getIcdfActionClickedMethod(), ServerCalls.asyncUnaryCall(new MethodHandlers(this, 7)));
            builder.addMethod(IcdfNotificationManagerGrpc.getIcdfReplyMessageMethod(), ServerCalls.asyncUnaryCall(new MethodHandlers(this, 8)));
            builder.addMethod(IcdfNotificationManagerGrpc.getIcdfHeadsUpUnpinnedMethod(), ServerCalls.asyncUnaryCall(new MethodHandlers(this, 9)));
            builder.addMethod(IcdfNotificationManagerGrpc.getIcdfNotifyAliveMethod(), ServerCalls.asyncUnaryCall(new MethodHandlers(this, 10)));
            HashMap map2 = new HashMap(map);
            for (MethodDescriptor methodDescriptor : serviceDescriptor.getMethods()) {
                ServerMethodDefinition serverMethodDefinition = (ServerMethodDefinition) map2.remove(methodDescriptor.getFullMethodName());
                if (serverMethodDefinition == null) {
                    JsonUtil$$ExternalSyntheticBUOutline0.m(methodDescriptor.getFullMethodName(), "No method bound for descriptor entry ");
                    return null;
                }
                if (serverMethodDefinition.getMethodDescriptor() != methodDescriptor) {
                    NotNullVar$$ExternalSyntheticBUOutline0.m("Bound method for ", methodDescriptor.getFullMethodName(), " not same instance as method in service descriptor");
                    return null;
                }
            }
            if (map2.size() > 0) {
                JsonUtil$$ExternalSyntheticBUOutline0.m(((ServerMethodDefinition) map2.values().iterator().next()).getMethodDescriptor().getFullMethodName(), "No entry in descriptor matching bound method ");
                return null;
            }
            Map map3 = builder.methods;
            ServerServiceDefinition serverServiceDefinition = new ServerServiceDefinition();
            serverServiceDefinition.serviceDescriptor = serviceDescriptor;
            serverServiceDefinition.methods = Collections.unmodifiableMap(new HashMap(map3));
            VarHandle.storeStoreFence();
            return serverServiceDefinition;
        }

        public abstract void icdfActionClicked(IcdfNotificationManagerOuterClass$IcdfAction icdfNotificationManagerOuterClass$IcdfAction, StreamObserver streamObserver);

        public abstract void icdfAddNotification(Empty empty, StreamObserver streamObserver);

        public abstract void icdfConsumerDelete(StringValue stringValue, StreamObserver streamObserver);

        public abstract void icdfConsumerDeleteAll(Empty empty, StreamObserver streamObserver);

        public abstract void icdfDeleteNotification(Empty empty, StreamObserver streamObserver);

        public abstract void icdfError(Empty empty, StreamObserver streamObserver);

        public abstract void icdfHeadsUpUnpinned(StringValue stringValue, StreamObserver streamObserver);

        public abstract void icdfNotificationClicked(StringValue stringValue, StreamObserver streamObserver);

        public abstract void icdfNotifyAlive(Empty empty, StreamObserver streamObserver);

        public abstract void icdfReplyMessage(IcdfNotificationManagerOuterClass$ReplyMsg icdfNotificationManagerOuterClass$ReplyMsg, StreamObserver streamObserver);

        public abstract void icdfUpdateRankingMap(Empty empty, StreamObserver streamObserver);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MethodHandlers {
        public final int methodId;
        public final IcdfNotificationManagerImplBase serviceImpl;

        public MethodHandlers(IcdfNotificationManagerImplBase icdfNotificationManagerImplBase, int i) {
            this.serviceImpl = icdfNotificationManagerImplBase;
            this.methodId = i;
        }
    }

    public static MethodDescriptor getIcdfActionClickedMethod() {
        MethodDescriptor methodDescriptorBuild;
        MethodDescriptor methodDescriptor = getIcdfActionClickedMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (IcdfNotificationManagerGrpc.class) {
            try {
                methodDescriptorBuild = getIcdfActionClickedMethod;
                if (methodDescriptorBuild == null) {
                    methodDescriptorBuild = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.UNARY).setFullMethodName(MethodDescriptor.generateFullMethodName("IcdfNotificationManager", "icdfActionClicked")).setSampledToLocalTracing(true).setRequestMarshaller(ProtoLiteUtils.marshaller(IcdfNotificationManagerOuterClass$IcdfAction.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).build();
                    getIcdfActionClickedMethod = methodDescriptorBuild;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodDescriptorBuild;
    }

    public static MethodDescriptor getIcdfAddNotificationMethod() {
        MethodDescriptor methodDescriptorBuild;
        MethodDescriptor methodDescriptor = getIcdfAddNotificationMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (IcdfNotificationManagerGrpc.class) {
            try {
                methodDescriptorBuild = getIcdfAddNotificationMethod;
                if (methodDescriptorBuild == null) {
                    methodDescriptorBuild = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.SERVER_STREAMING).setFullMethodName(MethodDescriptor.generateFullMethodName("IcdfNotificationManager", "icdfAddNotification")).setSampledToLocalTracing(true).setRequestMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(IcdfNotificationManagerOuterClass$IcdfNotification.getDefaultInstance())).build();
                    getIcdfAddNotificationMethod = methodDescriptorBuild;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodDescriptorBuild;
    }

    public static MethodDescriptor getIcdfConsumerDeleteAllMethod() {
        MethodDescriptor methodDescriptorBuild;
        MethodDescriptor methodDescriptor = getIcdfConsumerDeleteAllMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (IcdfNotificationManagerGrpc.class) {
            try {
                methodDescriptorBuild = getIcdfConsumerDeleteAllMethod;
                if (methodDescriptorBuild == null) {
                    methodDescriptorBuild = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.UNARY).setFullMethodName(MethodDescriptor.generateFullMethodName("IcdfNotificationManager", "icdfConsumerDeleteAll")).setSampledToLocalTracing(true).setRequestMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).build();
                    getIcdfConsumerDeleteAllMethod = methodDescriptorBuild;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodDescriptorBuild;
    }

    public static MethodDescriptor getIcdfConsumerDeleteMethod() {
        MethodDescriptor methodDescriptorBuild;
        MethodDescriptor methodDescriptor = getIcdfConsumerDeleteMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (IcdfNotificationManagerGrpc.class) {
            try {
                methodDescriptorBuild = getIcdfConsumerDeleteMethod;
                if (methodDescriptorBuild == null) {
                    methodDescriptorBuild = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.UNARY).setFullMethodName(MethodDescriptor.generateFullMethodName("IcdfNotificationManager", "icdfConsumerDelete")).setSampledToLocalTracing(true).setRequestMarshaller(ProtoLiteUtils.marshaller(StringValue.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).build();
                    getIcdfConsumerDeleteMethod = methodDescriptorBuild;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodDescriptorBuild;
    }

    public static MethodDescriptor getIcdfDeleteNotificationMethod() {
        MethodDescriptor methodDescriptorBuild;
        MethodDescriptor methodDescriptor = getIcdfDeleteNotificationMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (IcdfNotificationManagerGrpc.class) {
            try {
                methodDescriptorBuild = getIcdfDeleteNotificationMethod;
                if (methodDescriptorBuild == null) {
                    methodDescriptorBuild = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.SERVER_STREAMING).setFullMethodName(MethodDescriptor.generateFullMethodName("IcdfNotificationManager", "icdfDeleteNotification")).setSampledToLocalTracing(true).setRequestMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(StringValue.getDefaultInstance())).build();
                    getIcdfDeleteNotificationMethod = methodDescriptorBuild;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodDescriptorBuild;
    }

    public static MethodDescriptor getIcdfErrorMethod() {
        MethodDescriptor methodDescriptorBuild;
        MethodDescriptor methodDescriptor = getIcdfErrorMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (IcdfNotificationManagerGrpc.class) {
            try {
                methodDescriptorBuild = getIcdfErrorMethod;
                if (methodDescriptorBuild == null) {
                    methodDescriptorBuild = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.SERVER_STREAMING).setFullMethodName(MethodDescriptor.generateFullMethodName("IcdfNotificationManager", "icdfError")).setSampledToLocalTracing(true).setRequestMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Int32Value.getDefaultInstance())).build();
                    getIcdfErrorMethod = methodDescriptorBuild;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodDescriptorBuild;
    }

    public static MethodDescriptor getIcdfHeadsUpUnpinnedMethod() {
        MethodDescriptor methodDescriptorBuild;
        MethodDescriptor methodDescriptor = getIcdfHeadsUpUnpinnedMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (IcdfNotificationManagerGrpc.class) {
            try {
                methodDescriptorBuild = getIcdfHeadsUpUnpinnedMethod;
                if (methodDescriptorBuild == null) {
                    methodDescriptorBuild = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.UNARY).setFullMethodName(MethodDescriptor.generateFullMethodName("IcdfNotificationManager", "icdfHeadsUpUnpinned")).setSampledToLocalTracing(true).setRequestMarshaller(ProtoLiteUtils.marshaller(StringValue.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).build();
                    getIcdfHeadsUpUnpinnedMethod = methodDescriptorBuild;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodDescriptorBuild;
    }

    public static MethodDescriptor getIcdfNotificationClickedMethod() {
        MethodDescriptor methodDescriptorBuild;
        MethodDescriptor methodDescriptor = getIcdfNotificationClickedMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (IcdfNotificationManagerGrpc.class) {
            try {
                methodDescriptorBuild = getIcdfNotificationClickedMethod;
                if (methodDescriptorBuild == null) {
                    methodDescriptorBuild = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.UNARY).setFullMethodName(MethodDescriptor.generateFullMethodName("IcdfNotificationManager", "icdfNotificationClicked")).setSampledToLocalTracing(true).setRequestMarshaller(ProtoLiteUtils.marshaller(StringValue.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).build();
                    getIcdfNotificationClickedMethod = methodDescriptorBuild;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodDescriptorBuild;
    }

    public static MethodDescriptor getIcdfNotifyAliveMethod() {
        MethodDescriptor methodDescriptorBuild;
        MethodDescriptor methodDescriptor = getIcdfNotifyAliveMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (IcdfNotificationManagerGrpc.class) {
            try {
                methodDescriptorBuild = getIcdfNotifyAliveMethod;
                if (methodDescriptorBuild == null) {
                    methodDescriptorBuild = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.UNARY).setFullMethodName(MethodDescriptor.generateFullMethodName("IcdfNotificationManager", "icdfNotifyAlive")).setSampledToLocalTracing(true).setRequestMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Int32Value.getDefaultInstance())).build();
                    getIcdfNotifyAliveMethod = methodDescriptorBuild;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodDescriptorBuild;
    }

    public static MethodDescriptor getIcdfReplyMessageMethod() {
        MethodDescriptor methodDescriptorBuild;
        MethodDescriptor methodDescriptor = getIcdfReplyMessageMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (IcdfNotificationManagerGrpc.class) {
            try {
                methodDescriptorBuild = getIcdfReplyMessageMethod;
                if (methodDescriptorBuild == null) {
                    methodDescriptorBuild = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.UNARY).setFullMethodName(MethodDescriptor.generateFullMethodName("IcdfNotificationManager", "icdfReplyMessage")).setSampledToLocalTracing(true).setRequestMarshaller(ProtoLiteUtils.marshaller(IcdfNotificationManagerOuterClass$ReplyMsg.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).build();
                    getIcdfReplyMessageMethod = methodDescriptorBuild;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodDescriptorBuild;
    }

    public static MethodDescriptor getIcdfUpdateRankingMapMethod() {
        MethodDescriptor methodDescriptorBuild;
        MethodDescriptor methodDescriptor = getIcdfUpdateRankingMapMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (IcdfNotificationManagerGrpc.class) {
            try {
                methodDescriptorBuild = getIcdfUpdateRankingMapMethod;
                if (methodDescriptorBuild == null) {
                    methodDescriptorBuild = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.SERVER_STREAMING).setFullMethodName(MethodDescriptor.generateFullMethodName("IcdfNotificationManager", "icdfUpdateRankingMap")).setSampledToLocalTracing(true).setRequestMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(IcdfNotificationManagerOuterClass$IcdfRankingMap.getDefaultInstance())).build();
                    getIcdfUpdateRankingMapMethod = methodDescriptorBuild;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodDescriptorBuild;
    }

    public static ServiceDescriptor getServiceDescriptor() {
        ServiceDescriptor serviceDescriptor2;
        ServiceDescriptor serviceDescriptor3 = serviceDescriptor;
        if (serviceDescriptor3 != null) {
            return serviceDescriptor3;
        }
        synchronized (IcdfNotificationManagerGrpc.class) {
            try {
                serviceDescriptor2 = serviceDescriptor;
                if (serviceDescriptor2 == null) {
                    ServiceDescriptor.Builder builder = new ServiceDescriptor.Builder();
                    builder.methods = new ArrayList();
                    builder.setName("IcdfNotificationManager");
                    builder.addMethod(getIcdfUpdateRankingMapMethod());
                    builder.addMethod(getIcdfAddNotificationMethod());
                    builder.addMethod(getIcdfDeleteNotificationMethod());
                    builder.addMethod(getIcdfErrorMethod());
                    builder.addMethod(getIcdfConsumerDeleteMethod());
                    builder.addMethod(getIcdfConsumerDeleteAllMethod());
                    builder.addMethod(getIcdfNotificationClickedMethod());
                    builder.addMethod(getIcdfActionClickedMethod());
                    builder.addMethod(getIcdfReplyMessageMethod());
                    builder.addMethod(getIcdfHeadsUpUnpinnedMethod());
                    builder.addMethod(getIcdfNotifyAliveMethod());
                    serviceDescriptor2 = new ServiceDescriptor(builder);
                    serviceDescriptor = serviceDescriptor2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return serviceDescriptor2;
    }
}
