package io.grpc.stub;

import com.google.common.base.Preconditions;
import com.google.protobuf.Empty;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLite;
import com.google.protobuf.StringValue;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerGrpc;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfAction;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ReplyMsg;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.ServerCall;
import io.grpc.ServerCallHandler;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.grpc.internal.ServerCallImpl;
import io.perfmark.PerfMark;
import io.perfmark.TaskCloseable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ServerCalls {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ServerCallStreamObserverImpl extends ServerCallStreamObserver {
        public ServerCall call;
        public volatile boolean cancelled;
        public boolean completed;
        public boolean frozen;
        public Runnable onCancelHandler;
        public Runnable onCloseHandler;
        public Runnable onReadyHandler;
        public boolean sentHeaders;
        public boolean serverStreamingOrBidi;

        public final void onCompleted() {
            this.call.close(Status.OK, new Metadata());
            this.completed = true;
        }

        public final void onNext(GeneratedMessageLite generatedMessageLite) {
            TaskCloseable taskCloseable;
            if (this.cancelled && this.serverStreamingOrBidi) {
                throw new StatusRuntimeException(Status.CANCELLED.withDescription("call already cancelled. Use ServerCallStreamObserver.setOnCancelHandler() to disable this exception"), true);
            }
            Preconditions.checkState(!this.completed, "Stream is already completed, no further calls are allowed");
            if (!this.sentHeaders) {
                ServerCall serverCall = this.call;
                Metadata metadata = new Metadata();
                ServerCallImpl serverCallImpl = (ServerCallImpl) serverCall;
                PerfMark.traceTask();
                taskCloseable = TaskCloseable.INSTANCE;
                try {
                    PerfMark.attachTag();
                    serverCallImpl.sendHeadersInternal(metadata);
                    taskCloseable.close();
                    this.sentHeaders = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            ServerCallImpl serverCallImpl2 = (ServerCallImpl) this.call;
            PerfMark.traceTask();
            taskCloseable = TaskCloseable.INSTANCE;
            try {
                PerfMark.attachTag();
                serverCallImpl2.sendMessageInternal(generatedMessageLite);
                taskCloseable.close();
            } finally {
                try {
                    taskCloseable.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
        }

        @Override // io.grpc.stub.ServerCallStreamObserver
        public void setCompression(String str) {
            this.call.setCompression(str);
        }

        @Override // io.grpc.stub.ServerCallStreamObserver, io.grpc.stub.CallStreamObserver
        public void setMessageCompression(boolean z) {
            this.call.setMessageCompression(z);
        }

        @Override // io.grpc.stub.ServerCallStreamObserver
        public void setOnCancelHandler(Runnable runnable) {
            Preconditions.checkState(!this.frozen, "Cannot alter onCancelHandler after initialization. May only be called during the initial call to the application, before the service returns its StreamObserver");
            this.onCancelHandler = runnable;
        }

        @Override // io.grpc.stub.ServerCallStreamObserver
        public void setOnCloseHandler(Runnable runnable) {
            Preconditions.checkState(!this.frozen, "Cannot alter onCloseHandler after initialization. May only be called during the initial call to the application, before the service returns its StreamObserver");
            this.onCloseHandler = runnable;
        }

        @Override // io.grpc.stub.ServerCallStreamObserver, io.grpc.stub.CallStreamObserver
        public void setOnReadyHandler(Runnable runnable) {
            Preconditions.checkState(!this.frozen, "Cannot alter onReadyHandler after initialization. May only be called during the initial call to the application, before the service returns its StreamObserver");
            this.onReadyHandler = runnable;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UnaryServerCallHandler implements ServerCallHandler {
        public final IcdfNotificationManagerGrpc.MethodHandlers method;
        public final boolean serverStreaming;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class UnaryServerCallListener {
            public ServerCall call;
            public boolean canInvoke;
            public MessageLite request;
            public ServerCallStreamObserverImpl responseObserver;
            public /* synthetic */ UnaryServerCallHandler this$0;
            public boolean wasReady;

            public final void onHalfClose() {
                ServerCallStreamObserverImpl serverCallStreamObserverImpl = this.responseObserver;
                if (this.canInvoke) {
                    MessageLite messageLite = this.request;
                    if (messageLite == null) {
                        this.call.close(Status.INTERNAL.withDescription("Half-closed without a request"), new Metadata());
                        return;
                    }
                    IcdfNotificationManagerGrpc.MethodHandlers methodHandlers = this.this$0.method;
                    IcdfNotificationManagerGrpc.IcdfNotificationManagerImplBase icdfNotificationManagerImplBase = methodHandlers.serviceImpl;
                    switch (methodHandlers.methodId) {
                        case 0:
                            icdfNotificationManagerImplBase.icdfUpdateRankingMap((Empty) messageLite, serverCallStreamObserverImpl);
                            break;
                        case 1:
                            icdfNotificationManagerImplBase.icdfAddNotification((Empty) messageLite, serverCallStreamObserverImpl);
                            break;
                        case 2:
                            icdfNotificationManagerImplBase.icdfDeleteNotification((Empty) messageLite, serverCallStreamObserverImpl);
                            break;
                        case 3:
                            icdfNotificationManagerImplBase.icdfError((Empty) messageLite, serverCallStreamObserverImpl);
                            break;
                        case 4:
                            icdfNotificationManagerImplBase.icdfConsumerDelete((StringValue) messageLite, serverCallStreamObserverImpl);
                            break;
                        case 5:
                            icdfNotificationManagerImplBase.icdfConsumerDeleteAll((Empty) messageLite, serverCallStreamObserverImpl);
                            break;
                        case 6:
                            icdfNotificationManagerImplBase.icdfNotificationClicked((StringValue) messageLite, serverCallStreamObserverImpl);
                            break;
                        case 7:
                            icdfNotificationManagerImplBase.icdfActionClicked((IcdfNotificationManagerOuterClass$IcdfAction) messageLite, serverCallStreamObserverImpl);
                            break;
                        case 8:
                            icdfNotificationManagerImplBase.icdfReplyMessage((IcdfNotificationManagerOuterClass$ReplyMsg) messageLite, serverCallStreamObserverImpl);
                            break;
                        case 9:
                            icdfNotificationManagerImplBase.icdfHeadsUpUnpinned((StringValue) messageLite, serverCallStreamObserverImpl);
                            break;
                        case 10:
                            icdfNotificationManagerImplBase.icdfNotifyAlive((Empty) messageLite, serverCallStreamObserverImpl);
                            break;
                        default:
                            throw new AssertionError();
                    }
                    this.request = null;
                    serverCallStreamObserverImpl.frozen = true;
                    if (this.wasReady) {
                        this.wasReady = true;
                        Runnable runnable = serverCallStreamObserverImpl.onReadyHandler;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
            }
        }

        public UnaryServerCallHandler(IcdfNotificationManagerGrpc.MethodHandlers methodHandlers, boolean z) {
            this.method = methodHandlers;
            this.serverStreaming = z;
        }

        @Override // io.grpc.ServerCallHandler
        public final UnaryServerCallListener startCall(ServerCall serverCall) {
            MethodDescriptor.MethodType type = serverCall.getMethodDescriptor().getType();
            type.getClass();
            Preconditions.checkArgument(type == MethodDescriptor.MethodType.UNARY || type == MethodDescriptor.MethodType.SERVER_STREAMING, "asyncUnaryRequestCall is only for clientSendsOneMessage methods");
            ServerCallStreamObserverImpl serverCallStreamObserverImpl = new ServerCallStreamObserverImpl();
            serverCallStreamObserverImpl.completed = false;
            serverCallStreamObserverImpl.call = serverCall;
            serverCallStreamObserverImpl.serverStreamingOrBidi = this.serverStreaming;
            VarHandle.storeStoreFence();
            ServerCallImpl serverCallImpl = (ServerCallImpl) serverCall;
            PerfMark.traceTask();
            TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
            try {
                PerfMark.attachTag();
                serverCallImpl.stream.request(2);
                taskCloseable.close();
                UnaryServerCallListener unaryServerCallListener = new UnaryServerCallListener();
                unaryServerCallListener.this$0 = this;
                unaryServerCallListener.canInvoke = true;
                unaryServerCallListener.call = serverCall;
                unaryServerCallListener.responseObserver = serverCallStreamObserverImpl;
                VarHandle.storeStoreFence();
                return unaryServerCallListener;
            } catch (Throwable th) {
                try {
                    taskCloseable.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static UnaryServerCallHandler asyncUnaryCall(IcdfNotificationManagerGrpc.MethodHandlers methodHandlers) {
        return new UnaryServerCallHandler(methodHandlers, false);
    }
}
