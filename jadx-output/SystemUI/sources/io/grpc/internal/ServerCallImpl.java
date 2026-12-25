package io.grpc.internal;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.base.Throwables;
import com.google.protobuf.MessageLite;
import com.oplus.ocs.icdf.grpcchannel.inner.i;
import io.grpc.Attributes;
import io.grpc.Codec;
import io.grpc.Compressor;
import io.grpc.CompressorRegistry;
import io.grpc.Context;
import io.grpc.DecompressorRegistry;
import io.grpc.InternalStatus;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.SecurityLevel;
import io.grpc.ServerCall;
import io.grpc.Status;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import io.grpc.StatusRuntimeException;
import io.grpc.stub.ServerCalls;
import io.perfmark.PerfMark;
import io.perfmark.Tag;
import io.perfmark.TaskCloseable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ServerCallImpl extends ServerCall {
    public static final Logger log = Logger.getLogger(ServerCallImpl.class.getName());
    public volatile boolean cancelled;
    public boolean closeCalled;
    public Compressor compressor;
    public CompressorRegistry compressorRegistry;
    public Context.CancellableContext context;
    public DecompressorRegistry decompressorRegistry;
    public byte[] messageAcceptEncoding;
    public boolean messageSent;
    public MethodDescriptor method;
    public boolean sendHeadersCalled;
    public CallTracer serverCallTracer;
    public ServerStream stream;
    public Tag tag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ServerStreamListenerImpl implements ServerStreamListener {
        public ServerCallImpl call;
        public Context.CancellableContext context;
        public ServerCalls.UnaryServerCallHandler.UnaryServerCallListener listener;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: io.grpc.internal.ServerCallImpl$ServerStreamListenerImpl$1, reason: invalid class name */
        public final class AnonymousClass1 implements Context.CancellationListener {
            public /* synthetic */ ServerStreamListenerImpl this$0;

            @Override // io.grpc.Context.CancellationListener
            public final void cancelled(Context.CancellableContext cancellableContext) {
                if (cancellableContext.cancellationCause() != null) {
                    this.this$0.call.cancelled = true;
                }
            }
        }

        @Override // io.grpc.internal.ServerStreamListener
        public final void closed(Status status) {
            PerfMark.traceTask();
            TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
            try {
                PerfMark.attachTag();
                closedInternal(status);
                taskCloseable.close();
            } catch (Throwable th) {
                try {
                    taskCloseable.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public final void closedInternal(Status status) {
            StatusRuntimeException statusRuntimeException = null;
            try {
                if (status.isOk()) {
                    Runnable runnable = this.listener.responseObserver.onCloseHandler;
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    this.call.cancelled = true;
                    ServerCalls.ServerCallStreamObserverImpl serverCallStreamObserverImpl = this.listener.responseObserver;
                    Runnable runnable2 = serverCallStreamObserverImpl.onCancelHandler;
                    if (runnable2 != null) {
                        runnable2.run();
                    } else {
                        serverCallStreamObserverImpl.cancelled = true;
                    }
                    Status statusWithDescription = Status.CANCELLED.withDescription("RPC cancelled");
                    int i = InternalStatus.$r8$clinit;
                    statusRuntimeException = new StatusRuntimeException(statusWithDescription, false);
                }
                this.context.cancel(statusRuntimeException);
            } catch (Throwable th) {
                this.context.cancel(null);
                throw th;
            }
        }

        @Override // io.grpc.internal.ServerStreamListener
        public final void halfClosed() {
            PerfMark.traceTask();
            TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
            try {
                PerfMark.attachTag();
                if (this.call.cancelled) {
                    taskCloseable.close();
                } else {
                    this.listener.onHalfClose();
                    taskCloseable.close();
                }
            } catch (Throwable th) {
                try {
                    taskCloseable.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        @Override // io.grpc.internal.StreamListener
        public final void messagesAvailable(i iVar) {
            PerfMark.traceTask();
            TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
            try {
                PerfMark.attachTag();
                messagesAvailableInternal(iVar);
                taskCloseable.close();
            } catch (Throwable th) {
                try {
                    taskCloseable.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public final void messagesAvailableInternal(i iVar) throws IOException {
            if (this.call.cancelled) {
                Logger logger = GrpcUtil.log;
                while (true) {
                    InputStream next = iVar.next();
                    if (next == null) {
                        return;
                    }
                    try {
                        next.close();
                    } catch (IOException e) {
                        GrpcUtil.log.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e);
                    }
                }
            } else {
                while (true) {
                    try {
                        InputStream next2 = iVar.next();
                        if (next2 == null) {
                            return;
                        }
                        try {
                            ServerCalls.UnaryServerCallHandler.UnaryServerCallListener unaryServerCallListener = this.listener;
                            MessageLite request = this.call.method.parseRequest(next2);
                            if (unaryServerCallListener.request != null) {
                                unaryServerCallListener.call.close(Status.INTERNAL.withDescription("Too many requests"), new Metadata());
                                unaryServerCallListener.canInvoke = false;
                            } else {
                                unaryServerCallListener.request = request;
                            }
                            next2.close();
                        } catch (Throwable th) {
                            Logger logger2 = GrpcUtil.log;
                            try {
                                next2.close();
                            } catch (IOException e2) {
                                GrpcUtil.log.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e2);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        Logger logger3 = GrpcUtil.log;
                        while (true) {
                            InputStream next3 = iVar.next();
                            if (next3 == null) {
                                Throwables.throwIfUnchecked(th2);
                                Status$$ExternalSyntheticBUOutline0.m(th2);
                                return;
                            } else {
                                try {
                                    next3.close();
                                } catch (IOException e3) {
                                    GrpcUtil.log.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e3);
                                }
                            }
                        }
                    }
                }
            }
        }

        @Override // io.grpc.internal.StreamListener
        public final void onReady() {
            PerfMark.traceTask();
            TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
            try {
                PerfMark.attachTag();
                if (this.call.cancelled) {
                    taskCloseable.close();
                    return;
                }
                ServerCalls.UnaryServerCallHandler.UnaryServerCallListener unaryServerCallListener = this.listener;
                unaryServerCallListener.wasReady = true;
                Runnable runnable = unaryServerCallListener.responseObserver.onReadyHandler;
                if (runnable != null) {
                    runnable.run();
                }
                taskCloseable.close();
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

    @Override // io.grpc.ServerCall
    public final void close(Status status, Metadata metadata) {
        PerfMark.traceTask();
        TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
        try {
            PerfMark.attachTag();
            closeInternal(status, metadata);
            taskCloseable.close();
        } catch (Throwable th) {
            try {
                taskCloseable.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void closeInternal(Status status, Metadata metadata) {
        CallTracer callTracer = this.serverCallTracer;
        Preconditions.checkState(!this.closeCalled, "call already closed");
        try {
            this.closeCalled = true;
            if (status.isOk() && this.method.getType().serverSendsOneMessage() && !this.messageSent) {
                handleInternalError(new StatusRuntimeException(Status.INTERNAL.withDescription("Completed without a response"), true));
            } else {
                this.stream.close(status, metadata);
            }
        } finally {
            callTracer.reportCallEnded(status.isOk());
        }
    }

    @Override // io.grpc.ServerCall
    public Attributes getAttributes() {
        return this.stream.getAttributes();
    }

    @Override // io.grpc.ServerCall
    public String getAuthority() {
        return this.stream.getAuthority();
    }

    @Override // io.grpc.ServerCall
    public MethodDescriptor getMethodDescriptor() {
        return this.method;
    }

    @Override // io.grpc.ServerCall
    public SecurityLevel getSecurityLevel() {
        Attributes attributes = getAttributes();
        if (attributes == null) {
            return super.getSecurityLevel();
        }
        SecurityLevel securityLevel = (SecurityLevel) attributes.data.get(GrpcAttributes.ATTR_SECURITY_LEVEL);
        return securityLevel == null ? super.getSecurityLevel() : securityLevel;
    }

    public final void handleInternalError(Throwable th) {
        log.log(Level.WARNING, "Cancelling the stream because of internal error", th);
        this.stream.cancel(th instanceof StatusRuntimeException ? ((StatusRuntimeException) th).getStatus() : Status.INTERNAL.withCause(th).withDescription("Internal error so cancelling stream."));
        this.serverCallTracer.reportCallEnded(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void sendHeadersInternal(Metadata metadata) {
        byte[] bArr;
        ServerStream serverStream = this.stream;
        Preconditions.checkState(!this.sendHeadersCalled, "sendHeaders has already been called");
        Preconditions.checkState(!this.closeCalled, "call is closed");
        metadata.discardAll(GrpcUtil.CONTENT_LENGTH_KEY);
        metadata.discardAll(GrpcUtil.MESSAGE_ENCODING_KEY);
        Compressor compressor = this.compressor;
        Codec.Identity identity = Codec.Identity.NONE;
        if (compressor == null || (bArr = this.messageAcceptEncoding) == null) {
            this.compressor = identity;
        } else {
            Splitter splitter = GrpcUtil.ACCEPT_ENCODING_SPLITTER;
            String str = new String(bArr, GrpcUtil.US_ASCII);
            splitter.getClass();
            Splitter.AnonymousClass5 anonymousClass5 = new Splitter.AnonymousClass5();
            anonymousClass5.this$0 = splitter;
            anonymousClass5.val$sequence = str;
            VarHandle.storeStoreFence();
            String messageEncoding = this.compressor.getMessageEncoding();
            boolean zContains = false;
            if (anonymousClass5 instanceof Collection) {
                try {
                    zContains = ((Collection) anonymousClass5).contains(messageEncoding);
                } catch (ClassCastException | NullPointerException unused) {
                }
            } else {
                Iterator it = anonymousClass5.iterator();
                while (true) {
                    Splitter.AnonymousClass1.C06491 c06491 = (Splitter.AnonymousClass1.C06491) it;
                    if (!c06491.hasNext()) {
                        break;
                    } else if (Objects.equal(c06491.next(), messageEncoding)) {
                        zContains = true;
                        break;
                    }
                }
            }
            if (!zContains) {
                this.compressor = identity;
            }
        }
        metadata.put(GrpcUtil.MESSAGE_ENCODING_KEY, this.compressor.getMessageEncoding());
        serverStream.setCompressor(this.compressor);
        Metadata.Key key = GrpcUtil.MESSAGE_ACCEPT_ENCODING_KEY;
        metadata.discardAll(key);
        byte[] rawAdvertisedMessageEncodings = this.decompressorRegistry.getRawAdvertisedMessageEncodings();
        if (rawAdvertisedMessageEncodings.length != 0) {
            metadata.put(key, rawAdvertisedMessageEncodings);
        }
        this.sendHeadersCalled = true;
        serverStream.writeHeaders(metadata, !getMethodDescriptor().getType().serverSendsOneMessage());
    }

    public final void sendMessageInternal(Object obj) {
        ServerStream serverStream = this.stream;
        Preconditions.checkState(this.sendHeadersCalled, "sendHeaders has not been called");
        Preconditions.checkState(!this.closeCalled, "call is closed");
        MethodDescriptor methodDescriptor = this.method;
        if (methodDescriptor.getType().serverSendsOneMessage() && this.messageSent) {
            handleInternalError(new StatusRuntimeException(Status.INTERNAL.withDescription("Too many responses"), true));
            return;
        }
        this.messageSent = true;
        try {
            serverStream.writeMessage(methodDescriptor.streamResponse(obj));
            if (getMethodDescriptor().getType().serverSendsOneMessage()) {
                return;
            }
            serverStream.flush();
        } catch (Error e) {
            close(Status.CANCELLED.withDescription("Server sendMessage() failed with Error"), new Metadata());
            throw e;
        } catch (RuntimeException e2) {
            handleInternalError(e2);
        }
    }

    @Override // io.grpc.ServerCall
    public void setCompression(String str) {
        Preconditions.checkState(!this.sendHeadersCalled, "sendHeaders has been called");
        Compressor compressor = (Compressor) this.compressorRegistry.compressors.get(str);
        this.compressor = compressor;
        Preconditions.checkArgument(str, compressor != null, "Unable to find compressor by name %s");
    }

    @Override // io.grpc.ServerCall
    public void setMessageCompression(boolean z) {
        this.stream.setMessageCompression(z);
    }
}
