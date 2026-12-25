package io.grpc.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CallTracer {
    public static final AnonymousClass1 DEFAULT_FACTORY = new AnonymousClass1();
    public volatile long lastCallStartedNanos;
    public final LongCounter callsStarted = LongCounterFactory.create();
    public final LongCounter callsSucceeded = LongCounterFactory.create();
    public final LongCounter callsFailed = LongCounterFactory.create();
    public final TimeProvider$1 timeProvider = TimeProvider$1.SYSTEM_TIME_PROVIDER;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.CallTracer$1, reason: invalid class name */
    public final class AnonymousClass1 implements Factory {
        @Override // io.grpc.internal.CallTracer.Factory
        public final CallTracer create() {
            return new CallTracer();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        CallTracer create();
    }

    public static Factory getDefaultFactory() {
        return DEFAULT_FACTORY;
    }

    public final void reportCallEnded(boolean z) {
        if (z) {
            this.callsSucceeded.add();
        } else {
            this.callsFailed.add();
        }
    }
}
