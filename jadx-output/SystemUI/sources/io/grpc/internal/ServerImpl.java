package io.grpc.internal;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import com.oplus.ocs.icdf.grpcchannel.inner.i;
import com.oplus.ocs.icdf.grpcchannel.inner.m;
import io.grpc.ClientStreamTracer;
import io.grpc.CompressorRegistry;
import io.grpc.Context;
import io.grpc.Deadline;
import io.grpc.Decompressor;
import io.grpc.DecompressorRegistry;
import io.grpc.HandlerRegistry;
import io.grpc.InternalChannelz;
import io.grpc.InternalInstrumented;
import io.grpc.InternalLogId;
import io.grpc.InternalStatus;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.PersistentHashArrayMappedTrie$Leaf;
import io.grpc.PersistentHashArrayMappedTrie$Node;
import io.grpc.Server;
import io.grpc.ServerCallHandler;
import io.grpc.ServerInterceptor;
import io.grpc.ServerMethodDefinition;
import io.grpc.ServerServiceDefinition;
import io.grpc.Status;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import io.grpc.StatusRuntimeException;
import io.grpc.internal.InternalHandlerRegistry;
import io.grpc.internal.ServerCallImpl;
import io.grpc.stub.ServerCalls;
import io.perfmark.Impl;
import io.perfmark.PerfMark;
import io.perfmark.Tag;
import io.perfmark.TaskCloseable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ServerImpl extends Server implements InternalInstrumented {
    public final InternalChannelz channelz;
    public final CompressorRegistry compressorRegistry;
    public final DecompressorRegistry decompressorRegistry;
    public Executor executor;
    public final ObjectPool executorPool;
    public final HandlerRegistry fallbackRegistry;
    public final long handshakeTimeoutMillis;
    public final ServerInterceptor[] interceptors;
    public final InternalLogId logId;
    public final InternalHandlerRegistry registry;
    public final Context rootContext;
    public final CallTracer serverCallTracer;
    public boolean serverShutdownCallbackInvoked;
    public boolean shutdown;
    public Status shutdownNowStatus;
    public boolean started;
    public boolean terminated;
    public final Deadline.Ticker ticker;
    public final List transportFilters;
    public final InternalServer transportServer;
    public boolean transportServersTerminated;
    public static final Logger log = Logger.getLogger(ServerImpl.class.getName());
    public static final NoopListener NOOP_LISTENER = new NoopListener();
    public final Object lock = new Object();
    public final Set transports = new HashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ContextCloser implements Runnable {
        public Throwable cause;
        public Context.CancellableContext context;

        @Override // java.lang.Runnable
        public final void run() {
            this.context.cancel(this.cause);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoopListener implements ServerStreamListener {
        @Override // io.grpc.internal.ServerStreamListener
        public final void closed(Status status) {
        }

        @Override // io.grpc.internal.ServerStreamListener
        public final void halfClosed() {
        }

        @Override // io.grpc.internal.StreamListener
        public final void messagesAvailable(i iVar) throws IOException {
            while (true) {
                InputStream next = iVar.next();
                if (next == null) {
                    return;
                }
                try {
                    next.close();
                } catch (IOException e) {
                    while (true) {
                        InputStream next2 = iVar.next();
                        if (next2 == null) {
                            Status$$ExternalSyntheticBUOutline0.m(e);
                            return;
                        } else {
                            try {
                                next2.close();
                            } catch (IOException e2) {
                                ServerImpl.log.log(Level.WARNING, "Exception closing stream", (Throwable) e2);
                            }
                        }
                    }
                }
            }
        }

        @Override // io.grpc.internal.StreamListener
        public final void onReady() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ServerListenerImpl implements ServerListener, Context.CancellationListener {
        public /* synthetic */ Object this$0;

        @Override // io.grpc.Context.CancellationListener
        public void cancelled(Context.CancellableContext cancellableContext) {
            Status statusWithCause;
            if (cancellableContext.isCancelled()) {
                Throwable thCancellationCause = cancellableContext.cancellationCause();
                if (thCancellationCause == null) {
                    statusWithCause = Status.CANCELLED.withDescription("io.grpc.Context was cancelled without error");
                } else if (thCancellationCause instanceof TimeoutException) {
                    statusWithCause = Status.DEADLINE_EXCEEDED.withDescription(thCancellationCause.getMessage()).withCause(thCancellationCause);
                } else {
                    Status statusFromThrowable = Status.fromThrowable(thCancellationCause);
                    statusWithCause = (Status.Code.UNKNOWN.equals(statusFromThrowable.getCode()) && statusFromThrowable.getCause() == thCancellationCause) ? Status.CANCELLED.withDescription("Context cancelled").withCause(thCancellationCause) : statusFromThrowable.withCause(thCancellationCause);
                }
            } else {
                statusWithCause = null;
            }
            if (Status.DEADLINE_EXCEEDED.getCode().equals(statusWithCause.getCode())) {
                ((ServerTransportListenerImpl.C1HandleServerCall) this.this$0).val$stream.cancel(statusWithCause);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ServerTransportListenerImpl implements ServerTransportListener {
        public Future handshakeTimeoutFuture;
        public /* synthetic */ ServerImpl this$0;
        public m transport;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: io.grpc.internal.ServerImpl$ServerTransportListenerImpl$1, reason: invalid class name */
        public final class AnonymousClass1 implements Runnable {
            @Override // java.lang.Runnable
            public final void run() {
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: io.grpc.internal.ServerImpl$ServerTransportListenerImpl$1HandleServerCall, reason: invalid class name */
        public final class C1HandleServerCall extends ContextRunnable {
            public final /* synthetic */ Context.CancellableContext val$context;
            public final /* synthetic */ SettableFuture val$future;
            public final /* synthetic */ Metadata val$headers;
            public final /* synthetic */ JumpToApplicationThreadServerStreamListener val$jumpListener;
            public final /* synthetic */ String val$methodName;
            public final /* synthetic */ ServerStream val$stream;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1HandleServerCall(Context.CancellableContext cancellableContext, SettableFuture settableFuture, String str, Metadata metadata, ServerStream serverStream, JumpToApplicationThreadServerStreamListener jumpToApplicationThreadServerStreamListener) {
                super(cancellableContext);
                this.val$context = cancellableContext;
                this.val$future = settableFuture;
                this.val$methodName = str;
                this.val$headers = metadata;
                this.val$stream = serverStream;
                this.val$jumpListener = jumpToApplicationThreadServerStreamListener;
            }

            @Override // io.grpc.internal.ContextRunnable
            public final void runInContext() {
                PerfMark.traceTask();
                TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
                try {
                    PerfMark.impl.getClass();
                    PerfMark.attachTag();
                    runInternal();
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

            public final void runInternal() {
                NoopListener noopListener = ServerImpl.NOOP_LISTENER;
                if (this.val$future.value instanceof AbstractFuture.Cancellation) {
                    return;
                }
                try {
                    this.val$jumpListener.setListener(ServerTransportListenerImpl.access$2200(ServerTransportListenerImpl.this, this.val$methodName, (ServerCallParameters) Futures.getDone(this.val$future), this.val$headers));
                    Context.CancellableContext cancellableContext = this.val$context;
                    ServerListenerImpl serverListenerImpl = new ServerListenerImpl();
                    serverListenerImpl.this$0 = this;
                    VarHandle.storeStoreFence();
                    cancellableContext.addListenerInternal(new Context.ExecutableListener(MoreExecutors.directExecutor(), serverListenerImpl, cancellableContext));
                } finally {
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: io.grpc.internal.ServerImpl$ServerTransportListenerImpl$1TransportShutdownNow, reason: invalid class name */
        public final class C1TransportShutdownNow implements Runnable {
            public /* synthetic */ ServerTransportListenerImpl this$1;

            @Override // java.lang.Runnable
            public final void run() {
                this.this$1.transport.shutdownNow(Status.CANCELLED.withDescription("Handshake timeout exceeded"));
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ServerCallParameters {
            public ServerCallImpl call;
            public ServerCallHandler callHandler;
        }

        public static ServerMethodDefinition access$1900(ServerTransportListenerImpl serverTransportListenerImpl, ServerStream serverStream, ServerMethodDefinition serverMethodDefinition, StatsTraceContext statsTraceContext) {
            serverMethodDefinition.getMethodDescriptor();
            serverStream.getAttributes();
            serverStream.getAuthority();
            ClientStreamTracer[] clientStreamTracerArr = statsTraceContext.tracers;
            if (clientStreamTracerArr.length > 0) {
                clientStreamTracerArr[0].getClass();
                Status$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            ServerCallHandler serverCallHandler = serverMethodDefinition.getServerCallHandler();
            ServerInterceptor[] serverInterceptorArr = serverTransportListenerImpl.this$0.interceptors;
            if (serverInterceptorArr.length <= 0) {
                return new ServerMethodDefinition(serverMethodDefinition.method, serverCallHandler);
            }
            ServerInterceptor serverInterceptor = serverInterceptorArr[0];
            throw null;
        }

        public static ServerCallImpl.ServerStreamListenerImpl access$2200(ServerTransportListenerImpl serverTransportListenerImpl, String str, ServerCallParameters serverCallParameters, Metadata metadata) {
            ServerCallHandler serverCallHandler = serverCallParameters.callHandler;
            ServerCallImpl serverCallImpl = serverCallParameters.call;
            ServerCalls.UnaryServerCallHandler.UnaryServerCallListener unaryServerCallListenerStartCall = serverCallHandler.startCall(serverCallImpl);
            if (unaryServerCallListenerStartCall == null) {
                ViewKt$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("startCall() returned a null listener for method ", str));
                return null;
            }
            Context.CancellableContext cancellableContext = serverCallImpl.context;
            ServerCallImpl.ServerStreamListenerImpl serverStreamListenerImpl = new ServerCallImpl.ServerStreamListenerImpl();
            serverStreamListenerImpl.call = serverCallImpl;
            serverStreamListenerImpl.listener = unaryServerCallListenerStartCall;
            serverStreamListenerImpl.context = cancellableContext;
            ServerCallImpl.ServerStreamListenerImpl.AnonymousClass1 anonymousClass1 = new ServerCallImpl.ServerStreamListenerImpl.AnonymousClass1();
            anonymousClass1.this$0 = serverStreamListenerImpl;
            VarHandle.storeStoreFence();
            cancellableContext.addListenerInternal(new Context.ExecutableListener(MoreExecutors.directExecutor(), anonymousClass1, cancellableContext));
            VarHandle.storeStoreFence();
            return serverStreamListenerImpl;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void streamCreatedInternal(ServerStream serverStream, String str, Metadata metadata) {
            SerializeReentrantCallsDirectExecutor serializeReentrantCallsDirectExecutor;
            Context.CancellableContext cancellableContext;
            ServerImpl serverImpl = this.this$0;
            Logger logger = ServerImpl.log;
            serverImpl.getClass();
            if (this.this$0.executor != MoreExecutors.directExecutor()) {
                Executor executor = this.this$0.executor;
                SerializingExecutor serializingExecutor = new SerializingExecutor();
                serializingExecutor.runQueue = new ConcurrentLinkedQueue();
                serializingExecutor.runState = 0;
                executor.getClass();
                serializingExecutor.executor = executor;
                VarHandle.storeStoreFence();
                serializeReentrantCallsDirectExecutor = serializingExecutor;
            } else {
                SerializeReentrantCallsDirectExecutor serializeReentrantCallsDirectExecutor2 = new SerializeReentrantCallsDirectExecutor();
                serverStream.optimizeForDirectExecutor();
                serializeReentrantCallsDirectExecutor = serializeReentrantCallsDirectExecutor2;
            }
            SerializeReentrantCallsDirectExecutor serializeReentrantCallsDirectExecutor3 = serializeReentrantCallsDirectExecutor;
            Metadata.AsciiKey asciiKey = GrpcUtil.MESSAGE_ENCODING_KEY;
            int i = 0;
            while (true) {
                if (i >= metadata.size) {
                    break;
                }
                if (Arrays.equals(asciiKey.nameBytes, metadata.name(i))) {
                    String str2 = (String) metadata.get(GrpcUtil.MESSAGE_ENCODING_KEY);
                    DecompressorRegistry.DecompressorInfo decompressorInfo = (DecompressorRegistry.DecompressorInfo) this.this$0.decompressorRegistry.decompressors.get(str2);
                    Decompressor decompressor = decompressorInfo != null ? decompressorInfo.decompressor : null;
                    if (decompressor == null) {
                        serverStream.setListener(ServerImpl.NOOP_LISTENER);
                        serverStream.close(Status.UNIMPLEMENTED.withDescription("Can't find decompressor for " + str2), new Metadata());
                        return;
                    }
                    serverStream.setDecompressor(decompressor);
                } else {
                    i++;
                }
            }
            StatsTraceContext statsTraceContext = serverStream.statsTraceContext();
            statsTraceContext.getClass();
            Long l = (Long) metadata.get(GrpcUtil.TIMEOUT_KEY);
            Context context = this.this$0.rootContext;
            context.getClass();
            ClientStreamTracer[] clientStreamTracerArr = statsTraceContext.tracers;
            if (clientStreamTracerArr.length > 0) {
                clientStreamTracerArr[0].getClass();
                Status$$ExternalSyntheticBUOutline0.m();
                return;
            }
            Context.Key key = io.grpc.InternalServer.SERVER_CONTEXT_KEY;
            ServerImpl serverImpl2 = this.this$0;
            PersistentHashArrayMappedTrie$Node persistentHashArrayMappedTrie$Node = context.keyValueEntries;
            PersistentHashArrayMappedTrie$Node persistentHashArrayMappedTrie$Leaf = persistentHashArrayMappedTrie$Node == null ? new PersistentHashArrayMappedTrie$Leaf(0, key, serverImpl2) : persistentHashArrayMappedTrie$Node.put(key.hashCode(), key, 0, serverImpl2);
            Context context2 = new Context(context, persistentHashArrayMappedTrie$Leaf);
            if (l == null) {
                Context.CancellableContext cancellableContext2 = new Context.CancellableContext(context2, persistentHashArrayMappedTrie$Leaf);
                cancellableContext2.deadline = context2.getDeadline();
                cancellableContext2.uncancellableSurrogate = new Context(cancellableContext2, persistentHashArrayMappedTrie$Leaf);
                VarHandle.storeStoreFence();
                cancellableContext = cancellableContext2;
            } else {
                long jLongValue = l.longValue();
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                Deadline.Ticker ticker = this.this$0.ticker;
                if (timeUnit == null) {
                    ViewKt$$ExternalSyntheticBUOutline0.m("units");
                    return;
                }
                ((Deadline.SystemTicker) ticker).getClass();
                long jNanoTime = System.nanoTime();
                Deadline deadline = new Deadline();
                deadline.ticker = ticker;
                boolean z = false;
                long jMin = Math.min(3153600000000000000L, Math.max(Deadline.MIN_OFFSET, jLongValue));
                deadline.deadlineNanos = jNanoTime + jMin;
                deadline.expired = jMin <= 0;
                VarHandle.storeStoreFence();
                ScheduledExecutorService scheduledExecutorService = this.transport.getScheduledExecutorService();
                Context.checkNotNull(scheduledExecutorService, KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_ENTRY_POINT_SCHEDULER);
                Deadline deadline2 = context2.getDeadline();
                if (deadline2 == null || deadline2.compareTo(deadline) > 0) {
                    z = true;
                } else {
                    deadline = deadline2;
                }
                Context.CancellableContext cancellableContext3 = new Context.CancellableContext(context2, persistentHashArrayMappedTrie$Leaf);
                cancellableContext3.deadline = deadline;
                cancellableContext3.uncancellableSurrogate = new Context(cancellableContext3, persistentHashArrayMappedTrie$Leaf);
                if (z) {
                    if (deadline.expired) {
                        cancellableContext3.cancel(new TimeoutException("context timed out"));
                    } else {
                        long j = deadline.deadlineNanos;
                        ((Deadline.SystemTicker) deadline.ticker).getClass();
                        if (j - System.nanoTime() <= 0) {
                            deadline.expired = true;
                            cancellableContext3.cancel(new TimeoutException("context timed out"));
                        } else {
                            synchronized (cancellableContext3) {
                                Context.CancellableContext.C1CancelOnExpiration c1CancelOnExpiration = new Context.CancellableContext.C1CancelOnExpiration();
                                c1CancelOnExpiration.this$0 = cancellableContext3;
                                VarHandle.storeStoreFence();
                                long j2 = deadline.deadlineNanos;
                                ((Deadline.SystemTicker) deadline.ticker).getClass();
                                cancellableContext3.pendingDeadline = scheduledExecutorService.schedule(c1CancelOnExpiration, j2 - System.nanoTime(), timeUnit);
                            }
                        }
                    }
                }
                cancellableContext = cancellableContext3;
            }
            PerfMark.impl.getClass();
            Executor executor2 = this.this$0.executor;
            JumpToApplicationThreadServerStreamListener jumpToApplicationThreadServerStreamListener = new JumpToApplicationThreadServerStreamListener();
            jumpToApplicationThreadServerStreamListener.callExecutor = serializeReentrantCallsDirectExecutor3;
            jumpToApplicationThreadServerStreamListener.cancelExecutor = executor2;
            jumpToApplicationThreadServerStreamListener.stream = serverStream;
            jumpToApplicationThreadServerStreamListener.context = cancellableContext;
            VarHandle.storeStoreFence();
            serverStream.setListener(jumpToApplicationThreadServerStreamListener);
            SettableFuture settableFuture = new SettableFuture();
            serializeReentrantCallsDirectExecutor3.execute(new ContextRunnable(cancellableContext, str, serverStream, jumpToApplicationThreadServerStreamListener, settableFuture, statsTraceContext, metadata, serializeReentrantCallsDirectExecutor3) { // from class: io.grpc.internal.ServerImpl.ServerTransportListenerImpl.1MethodLookup
                public final /* synthetic */ Context.CancellableContext val$context;
                public final /* synthetic */ SettableFuture val$future;
                public final /* synthetic */ Metadata val$headers;
                public final /* synthetic */ JumpToApplicationThreadServerStreamListener val$jumpListener;
                public final /* synthetic */ String val$methodName;
                public final /* synthetic */ StatsTraceContext val$statsTraceCtx;
                public final /* synthetic */ ServerStream val$stream;
                public final /* synthetic */ Executor val$wrappedExecutor;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(cancellableContext);
                    this.val$context = cancellableContext;
                    this.val$methodName = str;
                    this.val$stream = serverStream;
                    this.val$jumpListener = jumpToApplicationThreadServerStreamListener;
                    this.val$future = settableFuture;
                    this.val$statsTraceCtx = statsTraceContext;
                    this.val$headers = metadata;
                    this.val$wrappedExecutor = serializeReentrantCallsDirectExecutor3;
                }

                public final ServerCallParameters maySwitchExecutor(ServerMethodDefinition serverMethodDefinition, ServerStream serverStream2, Metadata metadata2, Context.CancellableContext cancellableContext4) {
                    Tag tag = Impl.NO_TAG;
                    MethodDescriptor methodDescriptor = serverMethodDefinition.getMethodDescriptor();
                    ServerImpl serverImpl3 = ServerTransportListenerImpl.this.this$0;
                    DecompressorRegistry decompressorRegistry = serverImpl3.decompressorRegistry;
                    CompressorRegistry compressorRegistry = serverImpl3.compressorRegistry;
                    CallTracer callTracer = serverImpl3.serverCallTracer;
                    ServerCallImpl serverCallImpl = new ServerCallImpl();
                    serverCallImpl.stream = serverStream2;
                    serverCallImpl.method = methodDescriptor;
                    serverCallImpl.context = cancellableContext4;
                    serverCallImpl.messageAcceptEncoding = (byte[]) metadata2.get(GrpcUtil.MESSAGE_ACCEPT_ENCODING_KEY);
                    serverCallImpl.decompressorRegistry = decompressorRegistry;
                    serverCallImpl.compressorRegistry = compressorRegistry;
                    serverCallImpl.serverCallTracer = callTracer;
                    callTracer.callsStarted.add();
                    callTracer.timeProvider.getClass();
                    callTracer.lastCallStartedNanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
                    serverCallImpl.tag = tag;
                    VarHandle.storeStoreFence();
                    ServerTransportListenerImpl.this.this$0.getClass();
                    ServerCallHandler serverCallHandler = serverMethodDefinition.getServerCallHandler();
                    ServerCallParameters serverCallParameters = new ServerCallParameters();
                    serverCallParameters.call = serverCallImpl;
                    serverCallParameters.callHandler = serverCallHandler;
                    return serverCallParameters;
                }

                @Override // io.grpc.internal.ContextRunnable
                public final void runInContext() {
                    PerfMark.traceTask();
                    TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
                    try {
                        PerfMark.attachTag();
                        PerfMark.impl.getClass();
                        runInternal$1();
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

                public final void runInternal$1() {
                    try {
                        ServerMethodDefinition serverMethodDefinitionLookupMethod = ServerTransportListenerImpl.this.this$0.registry.lookupMethod(this.val$methodName);
                        if (serverMethodDefinitionLookupMethod == null) {
                            HandlerRegistry handlerRegistry = ServerTransportListenerImpl.this.this$0.fallbackRegistry;
                            String str3 = this.val$methodName;
                            this.val$stream.getAuthority();
                            serverMethodDefinitionLookupMethod = handlerRegistry.lookupMethod(str3);
                        }
                        if (serverMethodDefinitionLookupMethod != null) {
                            this.val$future.set(maySwitchExecutor(ServerTransportListenerImpl.access$1900(ServerTransportListenerImpl.this, this.val$stream, serverMethodDefinitionLookupMethod, this.val$statsTraceCtx), this.val$stream, this.val$headers, this.val$context));
                            return;
                        }
                        Status statusWithDescription = Status.UNIMPLEMENTED.withDescription("Method not found: " + this.val$methodName);
                        this.val$jumpListener.setListener(ServerImpl.NOOP_LISTENER);
                        this.val$stream.close(statusWithDescription, new Metadata());
                        this.val$context.cancel(null);
                        this.val$future.cancel(false);
                    } catch (Throwable th) {
                        this.val$jumpListener.setListener(ServerImpl.NOOP_LISTENER);
                        this.val$stream.close(Status.fromThrowable(th), new Metadata());
                        this.val$context.cancel(null);
                        this.val$future.cancel(false);
                        throw th;
                    }
                }
            });
            serializeReentrantCallsDirectExecutor3.execute(new C1HandleServerCall(cancellableContext, settableFuture, str, metadata, serverStream, jumpToApplicationThreadServerStreamListener));
        }

        public final void transportTerminated() {
            Future future = this.handshakeTimeoutFuture;
            if (future != null) {
                future.cancel(false);
                this.handshakeTimeoutFuture = null;
            }
            Iterator it = this.this$0.transportFilters.iterator();
            if (it.hasNext()) {
                throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
            }
            ServerImpl serverImpl = this.this$0;
            m mVar = this.transport;
            synchronized (serverImpl.lock) {
                try {
                    if (!serverImpl.transports.remove(mVar)) {
                        throw new AssertionError("Transport already removed");
                    }
                    serverImpl.channelz.removeServerSocket(serverImpl, mVar);
                    serverImpl.checkForTermination();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public ServerImpl(ServerImplBuilder serverImplBuilder, InternalServer internalServer, Context context) {
        ObjectPool objectPool = serverImplBuilder.executorPool;
        objectPool.getClass();
        this.executorPool = objectPool;
        InternalHandlerRegistry.Builder builder = serverImplBuilder.registryBuilder;
        builder.getClass();
        HashMap map = new HashMap();
        Iterator it = builder.services.values().iterator();
        while (it.hasNext()) {
            for (ServerMethodDefinition serverMethodDefinition : ((ServerServiceDefinition) it.next()).getMethods()) {
                map.put(serverMethodDefinition.getMethodDescriptor().getFullMethodName(), serverMethodDefinition);
            }
        }
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(builder.services.values()));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        InternalHandlerRegistry internalHandlerRegistry = new InternalHandlerRegistry();
        internalHandlerRegistry.services = listUnmodifiableList;
        internalHandlerRegistry.methods = mapUnmodifiableMap;
        VarHandle.storeStoreFence();
        this.registry = internalHandlerRegistry;
        HandlerRegistry handlerRegistry = serverImplBuilder.fallbackRegistry;
        handlerRegistry.getClass();
        this.fallbackRegistry = handlerRegistry;
        internalServer.getClass();
        this.transportServer = internalServer;
        this.logId = InternalLogId.allocate("Server", String.valueOf(getListenSocketsIgnoringLifecycle()));
        context.getClass();
        PersistentHashArrayMappedTrie$Node persistentHashArrayMappedTrie$Node = context.keyValueEntries;
        int i = context.generation + 1;
        Context context2 = new Context();
        context2.cancellableAncestor = null;
        context2.keyValueEntries = persistentHashArrayMappedTrie$Node;
        context2.generation = i;
        if (i == 1000) {
            Context.log.log(Level.SEVERE, "Context ancestry chain length is abnormally long. This suggests an error in application code. Length exceeded: 1000", (Throwable) new Exception());
        }
        this.rootContext = context2;
        this.decompressorRegistry = serverImplBuilder.decompressorRegistry;
        this.compressorRegistry = serverImplBuilder.compressorRegistry;
        this.transportFilters = Collections.unmodifiableList(new ArrayList(serverImplBuilder.transportFilters));
        List list = serverImplBuilder.interceptors;
        this.interceptors = (ServerInterceptor[]) list.toArray(new ServerInterceptor[((ArrayList) list).size()]);
        this.handshakeTimeoutMillis = serverImplBuilder.handshakeTimeoutMillis;
        InternalChannelz internalChannelz = serverImplBuilder.channelz;
        this.channelz = internalChannelz;
        this.serverCallTracer = serverImplBuilder.callTracerFactory.create();
        Deadline.Ticker ticker = serverImplBuilder.ticker;
        ticker.getClass();
        this.ticker = ticker;
        internalChannelz.addServer(this);
    }

    private List<SocketAddress> getListenSocketsIgnoringLifecycle() {
        List<SocketAddress> listUnmodifiableList;
        synchronized (this.lock) {
            listUnmodifiableList = Collections.unmodifiableList(this.transportServer.getListenSocketAddresses());
        }
        return listUnmodifiableList;
    }

    public final void checkForTermination() {
        synchronized (this.lock) {
            try {
                if (this.shutdown && this.transports.isEmpty() && this.transportServersTerminated) {
                    if (this.terminated) {
                        throw new AssertionError("Server already terminated");
                    }
                    this.terminated = true;
                    this.channelz.removeServer(this);
                    Executor executor = this.executor;
                    if (executor != null) {
                        this.executorPool.returnObject(executor);
                        this.executor = null;
                    }
                    this.lock.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.grpc.Server
    public List<ServerServiceDefinition> getImmutableServices() {
        return this.registry.getServices();
    }

    @Override // io.grpc.Server
    public List<SocketAddress> getListenSockets() {
        List<SocketAddress> listenSocketsIgnoringLifecycle;
        synchronized (this.lock) {
            Preconditions.checkState(this.started, "Not started");
            Preconditions.checkState(!this.terminated, "Already terminated");
            listenSocketsIgnoringLifecycle = getListenSocketsIgnoringLifecycle();
        }
        return listenSocketsIgnoringLifecycle;
    }

    @Override // io.grpc.InternalInstrumented, io.grpc.InternalWithLogId
    public InternalLogId getLogId() {
        return this.logId;
    }

    @Override // io.grpc.Server
    public List<ServerServiceDefinition> getMutableServices() {
        return Collections.unmodifiableList(this.fallbackRegistry.getServices());
    }

    @Override // io.grpc.Server
    public int getPort() {
        synchronized (this.lock) {
            try {
                Preconditions.checkState(this.started, "Not started");
                Preconditions.checkState(!this.terminated, "Already terminated");
                for (SocketAddress socketAddress : this.transportServer.getListenSocketAddresses()) {
                    if (socketAddress instanceof InetSocketAddress) {
                        return ((InetSocketAddress) socketAddress).getPort();
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.grpc.Server
    public List<ServerServiceDefinition> getServices() {
        List<ServerServiceDefinition> services = this.fallbackRegistry.getServices();
        boolean zIsEmpty = services.isEmpty();
        InternalHandlerRegistry internalHandlerRegistry = this.registry;
        if (zIsEmpty) {
            return internalHandlerRegistry.getServices();
        }
        List<ServerServiceDefinition> services2 = internalHandlerRegistry.getServices();
        ArrayList arrayList = new ArrayList(services.size() + services2.size());
        arrayList.addAll(services2);
        arrayList.addAll(services);
        return Collections.unmodifiableList(arrayList);
    }

    @Override // io.grpc.InternalInstrumented
    public ListenableFuture getStats() {
        InternalChannelz.ServerStats.Builder builder = new InternalChannelz.ServerStats.Builder();
        builder.listenSockets = new ArrayList();
        List<InternalInstrumented> listenSocketStatsList = this.transportServer.getListenSocketStatsList();
        if (listenSocketStatsList != null) {
            for (InternalInstrumented internalInstrumented : listenSocketStatsList) {
                List list = builder.listenSockets;
                internalInstrumented.getClass();
                list.add(internalInstrumented);
            }
        }
        CallTracer callTracer = this.serverCallTracer;
        builder.setCallsStarted(callTracer.callsStarted.value()).setCallsSucceeded(callTracer.callsSucceeded.value()).setCallsFailed(callTracer.callsFailed.value()).setLastCallStartedNanos(callTracer.lastCallStartedNanos);
        SettableFuture settableFuture = new SettableFuture();
        List list2 = builder.listenSockets;
        InternalChannelz.ServerStats serverStats = new InternalChannelz.ServerStats();
        list2.getClass();
        serverStats.listenSockets = list2;
        VarHandle.storeStoreFence();
        settableFuture.set(serverStats);
        return settableFuture;
    }

    @Override // io.grpc.Server
    public final ServerImpl shutdownNow() {
        synchronized (this.lock) {
            try {
                if (!this.shutdown) {
                    this.shutdown = true;
                    boolean z = this.started;
                    if (!z) {
                        this.transportServersTerminated = true;
                        checkForTermination();
                    }
                    if (z) {
                        this.transportServer.shutdown();
                    }
                }
            } finally {
            }
        }
        Status statusWithDescription = Status.UNAVAILABLE.withDescription("Server shutdownNow invoked");
        synchronized (this.lock) {
            try {
                if (this.shutdownNowStatus != null) {
                    return this;
                }
                this.shutdownNowStatus = statusWithDescription;
                ArrayList arrayList = new ArrayList(this.transports);
                boolean z2 = this.serverShutdownCallbackInvoked;
                if (z2) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((ServerTransport) obj).shutdownNow(statusWithDescription);
                    }
                }
                return this;
            } finally {
            }
        }
    }

    @Override // io.grpc.Server
    public final ServerImpl start() {
        synchronized (this.lock) {
            Preconditions.checkState(!this.started, "Already started");
            Preconditions.checkState(!this.shutdown, "Shutting down");
            ServerListenerImpl serverListenerImpl = new ServerListenerImpl();
            serverListenerImpl.this$0 = this;
            VarHandle.storeStoreFence();
            this.transportServer.start(serverListenerImpl);
            Executor executor = (Executor) this.executorPool.getObject();
            executor.getClass();
            this.executor = executor;
            this.started = true;
        }
        return this;
    }

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(this.logId.getId(), "logId");
        stringHelper.add(this.transportServer, "transportServer");
        return stringHelper.toString();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class JumpToApplicationThreadServerStreamListener implements ServerStreamListener {
        public Executor callExecutor;
        public Executor cancelExecutor;
        public Context.CancellableContext context;
        public ServerStreamListener listener;
        public ServerStream stream;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: io.grpc.internal.ServerImpl$JumpToApplicationThreadServerStreamListener$1OnReady, reason: invalid class name */
        public final class C1OnReady extends ContextRunnable {
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ JumpToApplicationThreadServerStreamListener this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1OnReady(JumpToApplicationThreadServerStreamListener jumpToApplicationThreadServerStreamListener, int i) {
                super(jumpToApplicationThreadServerStreamListener.context);
                this.$r8$classId = i;
                switch (i) {
                    case 1:
                        this.this$0 = jumpToApplicationThreadServerStreamListener;
                        super(jumpToApplicationThreadServerStreamListener.context);
                        break;
                    default:
                        this.this$0 = jumpToApplicationThreadServerStreamListener;
                        break;
                }
            }

            @Override // io.grpc.internal.ContextRunnable
            public final void runInContext() {
                TaskCloseable taskCloseable;
                switch (this.$r8$classId) {
                    case 0:
                        try {
                            PerfMark.traceTask();
                            taskCloseable = TaskCloseable.INSTANCE;
                            try {
                                PerfMark.attachTag();
                                PerfMark.impl.getClass();
                                this.this$0.getListener().onReady();
                                taskCloseable.close();
                                return;
                            } finally {
                                try {
                                    taskCloseable.close();
                                } catch (Throwable th) {
                                    th.addSuppressed(th);
                                }
                            }
                        } finally {
                        }
                    default:
                        try {
                            PerfMark.traceTask();
                            taskCloseable = TaskCloseable.INSTANCE;
                            try {
                                PerfMark.attachTag();
                                PerfMark.impl.getClass();
                                this.this$0.getListener().halfClosed();
                                taskCloseable.close();
                                return;
                            } finally {
                            }
                        } finally {
                        }
                }
            }
        }

        public static void access$3100(JumpToApplicationThreadServerStreamListener jumpToApplicationThreadServerStreamListener, Throwable th) {
            jumpToApplicationThreadServerStreamListener.stream.close(Status.UNKNOWN.withDescription("Application error processing RPC").withCause(th), new Metadata());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ServerStreamListener getListener() {
            ServerStreamListener serverStreamListener = this.listener;
            if (serverStreamListener != null) {
                return serverStreamListener;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("listener unset");
            return null;
        }

        @Override // io.grpc.internal.ServerStreamListener
        public final void closed(Status status) {
            PerfMark.traceTask();
            TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
            try {
                PerfMark.attachTag();
                closedInternal$1(status);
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

        public final void closedInternal$1(Status status) {
            if (!status.isOk()) {
                Throwable cause = status.getCause();
                if (cause == null) {
                    Status statusWithDescription = Status.CANCELLED.withDescription("RPC cancelled");
                    int i = InternalStatus.$r8$clinit;
                    cause = new StatusRuntimeException(statusWithDescription, false);
                }
                Executor executor = this.cancelExecutor;
                Context.CancellableContext cancellableContext = this.context;
                ContextCloser contextCloser = new ContextCloser();
                contextCloser.context = cancellableContext;
                contextCloser.cause = cause;
                VarHandle.storeStoreFence();
                executor.execute(contextCloser);
            }
            PerfMark.impl.getClass();
            this.callExecutor.execute(new C1Closed(status));
        }

        @Override // io.grpc.internal.ServerStreamListener
        public final void halfClosed() {
            PerfMark.traceTask();
            TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
            try {
                PerfMark.attachTag();
                PerfMark.impl.getClass();
                this.callExecutor.execute(new C1OnReady(this, 1));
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

        @Override // io.grpc.internal.StreamListener
        public final void messagesAvailable(i iVar) {
            PerfMark.traceTask();
            TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
            try {
                PerfMark.attachTag();
                PerfMark.impl.getClass();
                this.callExecutor.execute(new C1Closed(iVar));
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

        @Override // io.grpc.internal.StreamListener
        public final void onReady() {
            PerfMark.traceTask();
            TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
            try {
                PerfMark.attachTag();
                PerfMark.impl.getClass();
                this.callExecutor.execute(new C1OnReady(this, 0));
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

        public void setListener(ServerStreamListener serverStreamListener) {
            serverStreamListener.getClass();
            Preconditions.checkState(this.listener == null, "Listener already set");
            this.listener = serverStreamListener;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: io.grpc.internal.ServerImpl$JumpToApplicationThreadServerStreamListener$1Closed, reason: invalid class name */
        public final class C1Closed extends ContextRunnable {
            public final /* synthetic */ int $r8$classId = 1;
            public final /* synthetic */ Object val$status;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1Closed(i iVar) {
                super(JumpToApplicationThreadServerStreamListener.this.context);
                this.val$status = iVar;
            }

            @Override // io.grpc.internal.ContextRunnable
            public final void runInContext() {
                switch (this.$r8$classId) {
                    case 0:
                        PerfMark.traceTask();
                        TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
                        try {
                            PerfMark.attachTag();
                            PerfMark.impl.getClass();
                            JumpToApplicationThreadServerStreamListener.this.getListener().closed((Status) this.val$status);
                            taskCloseable.close();
                            return;
                        } catch (Throwable th) {
                            try {
                                taskCloseable.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    default:
                        try {
                            PerfMark.traceTask();
                            TaskCloseable taskCloseable2 = TaskCloseable.INSTANCE;
                            try {
                                PerfMark.attachTag();
                                PerfMark.impl.getClass();
                                JumpToApplicationThreadServerStreamListener.this.getListener().messagesAvailable((i) this.val$status);
                                taskCloseable2.close();
                                return;
                            } finally {
                            }
                        } catch (Throwable th3) {
                            JumpToApplicationThreadServerStreamListener.access$3100(JumpToApplicationThreadServerStreamListener.this, th3);
                            throw th3;
                        }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1Closed(Status status) {
                super(JumpToApplicationThreadServerStreamListener.this.context);
                this.val$status = status;
            }
        }
    }
}
