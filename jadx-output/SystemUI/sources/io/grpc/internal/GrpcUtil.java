package io.grpc.internal;

import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.google.common.base.CharMatcher;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.base.Stopwatch;
import com.google.common.base.Supplier;
import com.google.common.base.Ticker;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import io.grpc.CallOptions;
import io.grpc.ClientStreamTracer;
import io.grpc.Metadata;
import io.grpc.Status;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import io.grpc.internal.ProxyDetectorImpl;
import java.lang.Thread;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
import okio.Path$$ExternalSyntheticBUOutline0;
import okio.internal.ByteString$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class GrpcUtil {
    public static final Splitter ACCEPT_ENCODING_SPLITTER;
    public static final CallOptions.Key CALL_OPTIONS_RPC_OWNED_BY_BALANCER;
    public static final Metadata.AsciiKey CONTENT_LENGTH_KEY;
    public static final ProxyDetectorImpl DEFAULT_PROXY_DETECTOR;
    public static final Metadata.TrustedAsciiKey MESSAGE_ACCEPT_ENCODING_KEY;
    public static final Metadata.AsciiKey MESSAGE_ENCODING_KEY;
    public static final AnonymousClass2 NOOP_TRACER = null;
    public static final AnonymousClass3 SHARED_CHANNEL_EXECUTOR;
    public static final AnonymousClass5 STOPWATCH_SUPPLIER;
    public static final AnonymousClass3 TIMER_SERVICE;
    public static final Metadata.AsciiKey USER_AGENT_KEY;
    public static final Logger log = Logger.getLogger(GrpcUtil.class.getName());
    public static final Set INAPPROPRIATE_CONTROL_PLANE_STATUS = Collections.unmodifiableSet(EnumSet.of(Status.Code.OK, Status.Code.INVALID_ARGUMENT, Status.Code.NOT_FOUND, Status.Code.ALREADY_EXISTS, Status.Code.FAILED_PRECONDITION, Status.Code.ABORTED, Status.Code.OUT_OF_RANGE, Status.Code.DATA_LOSS));
    public static final Charset US_ASCII = Charset.forName("US-ASCII");
    public static final Metadata.AsciiKey TIMEOUT_KEY = Metadata.Key.of("grpc-timeout", new AnonymousClass3(3));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.GrpcUtil$2, reason: invalid class name */
    public final class AnonymousClass2 extends ClientStreamTracer {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.GrpcUtil$5, reason: invalid class name */
    public final class AnonymousClass5 implements Supplier {
        @Override // com.google.common.base.Supplier
        public Stopwatch get() {
            Stopwatch stopwatch = new Stopwatch();
            stopwatch.ticker = Ticker.SYSTEM_TICKER;
            VarHandle.storeStoreFence();
            return stopwatch;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GrpcBuildVersion {
        public String getImplementationVersion() {
            return "1.61.0";
        }

        public String getUserAgent() {
            return "gRPC Java";
        }

        public final String toString() {
            return "gRPC Java 1.61.0";
        }
    }

    static {
        Metadata.AnonymousClass2 anonymousClass2 = Metadata.ASCII_STRING_MARSHALLER;
        MESSAGE_ENCODING_KEY = Metadata.Key.of("grpc-encoding", anonymousClass2);
        int i = 2;
        int i2 = 0;
        int i3 = 1;
        MESSAGE_ACCEPT_ENCODING_KEY = Metadata.Key.of("grpc-accept-encoding", "grpc-accept-encoding".charAt(0) == ':', new AnonymousClass3(i));
        Metadata.Key.of("content-encoding", anonymousClass2);
        Metadata.Key.of("accept-encoding", "accept-encoding".charAt(0) == ':', new AnonymousClass3(i));
        CONTENT_LENGTH_KEY = Metadata.Key.of("content-length", anonymousClass2);
        Metadata.Key.of("content-type", anonymousClass2);
        Metadata.Key.of("te", anonymousClass2);
        USER_AGENT_KEY = Metadata.Key.of("user-agent", anonymousClass2);
        CharMatcher.Is is = new CharMatcher.Is();
        VarHandle.storeStoreFence();
        Splitter.AnonymousClass1 anonymousClass1 = new Splitter.AnonymousClass1();
        anonymousClass1.val$separatorMatcher = is;
        VarHandle.storeStoreFence();
        CharMatcher.None none = CharMatcher.None.INSTANCE;
        CharMatcher.Whitespace whitespace = CharMatcher.Whitespace.INSTANCE;
        whitespace.getClass();
        Splitter splitter = new Splitter();
        splitter.strategy = anonymousClass1;
        splitter.trimmer = whitespace;
        VarHandle.storeStoreFence();
        ACCEPT_ENCODING_SPLITTER = splitter;
        ProxyDetectorImpl.AnonymousClass2 anonymousClass22 = ProxyDetectorImpl.DEFAULT_PROXY_SELECTOR;
        ProxyDetectorImpl.AnonymousClass1 anonymousClass12 = ProxyDetectorImpl.DEFAULT_AUTHENTICATOR;
        String str = System.getenv("GRPC_PROXY_EXP");
        ProxyDetectorImpl proxyDetectorImpl = new ProxyDetectorImpl();
        anonymousClass22.getClass();
        proxyDetectorImpl.proxySelector = anonymousClass22;
        anonymousClass12.getClass();
        proxyDetectorImpl.authenticationProvider = anonymousClass12;
        if (str != null) {
            String[] strArrSplit = str.split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR, 2);
            int i4 = strArrSplit.length > 1 ? Integer.parseInt(strArrSplit[1]) : 80;
            ProxyDetectorImpl.log.warning("Detected GRPC_PROXY_EXP and will honor it, but this feature will be removed in a future release. Use the JVM flags \"-Dhttps.proxyHost=HOST -Dhttps.proxyPort=PORT\" to set the https proxy for this JVM.");
            proxyDetectorImpl.overrideProxyAddress = new InetSocketAddress(strArrSplit[0], i4);
        } else {
            proxyDetectorImpl.overrideProxyAddress = null;
        }
        VarHandle.storeStoreFence();
        DEFAULT_PROXY_DETECTOR = proxyDetectorImpl;
        CALL_OPTIONS_RPC_OWNED_BY_BALANCER = new CallOptions.Key("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
        SHARED_CHANNEL_EXECUTOR = new AnonymousClass3(i2);
        TIMER_SERVICE = new AnonymousClass3(i3);
        STOPWATCH_SUPPLIER = new AnonymousClass5();
    }

    public static GrpcBuildVersion getGrpcBuildVersion() {
        GrpcBuildVersion grpcBuildVersion = new GrpcBuildVersion();
        VarHandle.storeStoreFence();
        return grpcBuildVersion;
    }

    public static String getHost(InetSocketAddress inetSocketAddress) {
        try {
            Class[] clsArr = new Class[0];
            return (String) InetSocketAddress.class.getMethod("getHostString", null).invoke(inetSocketAddress, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return inetSocketAddress.getHostName();
        }
    }

    public static ThreadFactoryBuilder.AnonymousClass1 getThreadFactory(String str) {
        ThreadFactoryBuilder threadFactoryBuilder = new ThreadFactoryBuilder();
        threadFactoryBuilder.nameFormat = null;
        threadFactoryBuilder.daemon = null;
        threadFactoryBuilder.priority = null;
        threadFactoryBuilder.uncaughtExceptionHandler = null;
        threadFactoryBuilder.backingThreadFactory = null;
        ThreadFactoryBuilder nameFormat = threadFactoryBuilder.setDaemon(true).setNameFormat(str);
        String str2 = nameFormat.nameFormat;
        Boolean bool = nameFormat.daemon;
        Integer num = nameFormat.priority;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = nameFormat.uncaughtExceptionHandler;
        ThreadFactory threadFactoryDefaultThreadFactory = nameFormat.backingThreadFactory;
        if (threadFactoryDefaultThreadFactory == null) {
            threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        }
        AtomicLong atomicLong = str2 != null ? new AtomicLong(0L) : null;
        ThreadFactoryBuilder.AnonymousClass1 anonymousClass1 = new ThreadFactoryBuilder.AnonymousClass1();
        anonymousClass1.val$backingThreadFactory = threadFactoryDefaultThreadFactory;
        anonymousClass1.val$nameFormat = str2;
        anonymousClass1.val$count = atomicLong;
        anonymousClass1.val$daemon = bool;
        anonymousClass1.val$priority = num;
        anonymousClass1.val$uncaughtExceptionHandler = uncaughtExceptionHandler;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static Status replaceInappropriateControlPlaneStatus(Status status) {
        Preconditions.checkArgument(status != null);
        if (!INAPPROPRIATE_CONTROL_PLANE_STATUS.contains(status.getCode())) {
            return status;
        }
        return Status.INTERNAL.withDescription("Inappropriate status code from control plane: " + status.getCode() + " " + status.getDescription()).withCause(status.getCause());
    }

    public static boolean shouldBeCountedForInUse(CallOptions callOptions) {
        callOptions.getClass();
        CALL_OPTIONS_RPC_OWNED_BY_BALANCER.getClass();
        throw null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.GrpcUtil$3, reason: invalid class name */
    public final class AnonymousClass3 implements Metadata.TrustedAsciiMarshaller, Metadata.AsciiMarshaller {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        public Object create() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            switch (this.$r8$classId) {
                case 0:
                    return Executors.newCachedThreadPool(GrpcUtil.getThreadFactory("grpc-default-executor-%d"));
                default:
                    ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, GrpcUtil.getThreadFactory("grpc-timer-%d"));
                    try {
                        scheduledExecutorServiceNewScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", Boolean.TYPE).invoke(scheduledExecutorServiceNewScheduledThreadPool, Boolean.TRUE);
                    } catch (NoSuchMethodException unused) {
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception e2) {
                        Status$$ExternalSyntheticBUOutline0.m(e2);
                        return null;
                    }
                    return Executors.unconfigurableScheduledExecutorService(scheduledExecutorServiceNewScheduledThreadPool);
            }
        }

        @Override // io.grpc.Metadata.AsciiMarshaller
        public Object parseAsciiString(String str) throws NumberFormatException {
            Preconditions.checkArgument(str.length() > 0, "empty timeout");
            Preconditions.checkArgument(str.length() <= 9, "bad timeout format");
            long j = Long.parseLong(str.substring(0, str.length() - 1));
            char cCharAt = str.charAt(str.length() - 1);
            if (cCharAt == 'H') {
                return Long.valueOf(TimeUnit.HOURS.toNanos(j));
            }
            if (cCharAt == 'M') {
                return Long.valueOf(TimeUnit.MINUTES.toNanos(j));
            }
            if (cCharAt == 'S') {
                return Long.valueOf(TimeUnit.SECONDS.toNanos(j));
            }
            if (cCharAt == 'u') {
                return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(j));
            }
            if (cCharAt == 'm') {
                return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(j));
            }
            if (cCharAt == 'n') {
                return Long.valueOf(j);
            }
            ByteString$$ExternalSyntheticBUOutline0.m(cCharAt, "Invalid timeout unit: ");
            return null;
        }

        @Override // io.grpc.Metadata.AsciiMarshaller
        public String toAsciiString(Object obj) {
            Long l = (Long) obj;
            if (l.longValue() < 0) {
                Path$$ExternalSyntheticBUOutline0.m("Timeout too small");
                return null;
            }
            if (l.longValue() < 100000000) {
                return l + HangViewsConstants.JSON_ITEM_NUMBER;
            }
            if (l.longValue() < 100000000000L) {
                return (l.longValue() / 1000) + "u";
            }
            if (l.longValue() < 100000000000000L) {
                return (l.longValue() / 1000000) + "m";
            }
            if (l.longValue() < 100000000000000000L) {
                return (l.longValue() / 1000000000) + "S";
            }
            if (l.longValue() < 6000000000000000000L) {
                return (l.longValue() / 60000000000L) + "M";
            }
            return (l.longValue() / 3600000000000L) + "H";
        }

        public String toString() {
            switch (this.$r8$classId) {
                case 0:
                    return "grpc-default-executor";
                default:
                    return super.toString();
            }
        }

        @Override // io.grpc.Metadata.TrustedAsciiMarshaller
        public Object parseAsciiString(byte[] bArr) {
            return bArr;
        }

        @Override // io.grpc.Metadata.TrustedAsciiMarshaller
        /* renamed from: toAsciiString, reason: collision with other method in class */
        public byte[] mo10816toAsciiString(Object obj) {
            return (byte[]) obj;
        }
    }
}
