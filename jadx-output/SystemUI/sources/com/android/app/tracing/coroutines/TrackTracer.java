package com.android.app.tracing.coroutines;

import android.os.Trace;
import com.android.app.tracing.TraceUtilsKt;
import com.android.app.tracing.TrackGroupUtils;
import java.io.Closeable;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TrackTracer {
    public static final Companion Companion = new Companion();
    public final long traceTag;
    private final String trackGroup;
    private final String trackName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.tracing.coroutines.TrackTracer$traceAsyncBegin$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements Closeable {
        public /* synthetic */ int $cookie;
        public /* synthetic */ TrackTracer this$0;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            Trace.asyncTraceForTrackEnd(this.this$0.getTraceTag(), this.this$0.getTrackName(), this.$cookie);
        }
    }

    public TrackTracer(String str, long j, String str2) {
        this.traceTag = j;
        this.trackGroup = str2;
        this.trackName = str2 != null ? TrackGroupUtils.trackGroup(str2, str) : str;
    }

    public static final void instantForGroup(String str, String str2, float f) {
        Companion.instantForGroup(str, str2, f);
    }

    public final long getTraceTag() {
        return this.traceTag;
    }

    public final String getTrackGroup() {
        return this.trackGroup;
    }

    public final String getTrackName() {
        return this.trackName;
    }

    public final void instant(Function0 function0) {
        if (Trace.isEnabled()) {
            Trace.instantForTrack(getTraceTag(), getTrackName(), (String) function0.invoke());
        }
    }

    public final <T> T traceAsync(Function0 function0, Function0 function02) {
        long traceTag = getTraceTag();
        String trackName = getTrackName();
        int iNextInt = Trace.isEnabled() ? ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE) : -1;
        if (iNextInt != -1) {
            Trace.asyncTraceForTrackBegin(traceTag, trackName, (String) function0.invoke(), iNextInt);
        }
        try {
            return (T) function02.invoke();
        } finally {
            if (iNextInt != -1) {
                Trace.asyncTraceForTrackEnd(traceTag, trackName, iNextInt);
            }
        }
    }

    public final Closeable traceAsyncBegin(String str) {
        int iNextInt = ThreadLocalRandom.current().nextInt();
        Trace.asyncTraceForTrackBegin(this.traceTag, this.trackName, str, iNextInt);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$cookie = iNextInt;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final <T> T traceSyncAndAsync(Function0 function0, Function0 function02) {
        if (!Trace.isEnabled()) {
            return (T) function02.invoke();
        }
        String str = (String) function0.invoke();
        String str2 = Trace.isTagEnabled(4096L) ? str : null;
        boolean z = str2 != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str2);
        }
        try {
            long traceTag = getTraceTag();
            String trackName = getTrackName();
            int iNextInt = Trace.isEnabled() ? ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE) : -1;
            if (iNextInt != -1) {
                Trace.asyncTraceForTrackBegin(traceTag, trackName, str, iNextInt);
            }
            try {
                T t = (T) function02.invoke();
                if (z) {
                    Trace.traceEnd(4096L);
                }
                return t;
            } finally {
                if (iNextInt != -1) {
                    Trace.asyncTraceForTrackEnd(traceTag, trackName, iNextInt);
                }
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public static final void instantForGroup(String str, String str2, int i) {
        Companion.instantForGroup(str, str2, i);
    }

    public static final void instantForGroup(String str, String str2, Function0 function0) {
        Companion.instantForGroup(str, str2, function0);
    }

    public static final void instantForGroup(String str, Function0 function0, int i) {
        Companion.instantForGroup(str, function0, i);
    }

    public /* synthetic */ TrackTracer(String str, String str2, int i) {
        this(str, 4096L, (i & 4) != 0 ? null : str2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void instantForGroup(String str, String str2, Function0 function0) {
            if (Trace.isEnabled()) {
                Trace.instantForTrack(4096L, TrackGroupUtils.trackGroup(str, str2), (String) function0.invoke());
            }
        }

        public final void instantForGroup(String str, String str2, int i) {
            Trace.traceCounter(4096L, TrackGroupUtils.trackGroup(str, str2), i);
        }

        public final void instantForGroup(String str, Function0 function0, int i) {
            if (Trace.isEnabled()) {
                instantForGroup(str, (String) function0.invoke(), i);
            }
        }

        public final void instantForGroup(String str, String str2, float f) {
            instantForGroup(str, str2, (int) (f * 100.0f));
        }
    }

    public final <T> T traceAsync(String str, Function0 function0) {
        long traceTag = getTraceTag();
        String trackName = getTrackName();
        int iNextInt = Trace.isEnabled() ? ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE) : -1;
        if (iNextInt != -1) {
            Trace.asyncTraceForTrackBegin(traceTag, trackName, str, iNextInt);
        }
        try {
            return (T) function0.invoke();
        } finally {
            if (iNextInt != -1) {
                Trace.asyncTraceForTrackEnd(traceTag, trackName, iNextInt);
            }
        }
    }
}
