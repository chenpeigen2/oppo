package com.android.app.tracing;

import android.os.Trace;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TraceUtils {
    public static final String DEFAULT_TRACK_NAME = "AsyncTraces";
    public static final TraceUtils INSTANCE = new TraceUtils();
    public static final String TAG = "TraceUtils";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.tracing.TraceUtils$traceRunnable$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Function0 $block;
        public /* synthetic */ Object $name;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str;
            boolean z;
            switch (this.$r8$classId) {
                case 0:
                    String str2 = (String) this.$name;
                    Function0 function0 = this.$block;
                    str = Trace.isTagEnabled(4096L) ? str2 : null;
                    z = str != null;
                    if (z) {
                        TraceUtilsKt.beginSlice(4096L, str);
                    }
                    try {
                        function0.invoke();
                        if (z) {
                            Trace.traceEnd(4096L);
                            return;
                        }
                        return;
                    } finally {
                        if (z) {
                            Trace.traceEnd(4096L);
                        }
                    }
                default:
                    Function0 function02 = this.$block;
                    Function0 function03 = (Function0) this.$name;
                    str = Trace.isTagEnabled(4096L) ? (String) function02.invoke() : null;
                    z = str != null;
                    if (z) {
                        TraceUtilsKt.beginSlice(4096L, str);
                    }
                    try {
                        function03.invoke();
                        if (z) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        if (z) {
                            Trace.traceEnd(4096L);
                        }
                    }
            }
        }
    }

    public static final <T> T trace(Function0 function0, Function0 function02) {
        String str = Trace.isTagEnabled(4096L) ? (String) function0.invoke() : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            return (T) function02.invoke();
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public static final <T> T traceAsync(Function0 function0, Function0 function02) {
        int iNextInt = Trace.isEnabled() ? ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE) : -1;
        if (iNextInt != -1) {
            Trace.asyncTraceForTrackBegin(4096L, DEFAULT_TRACK_NAME, (String) function0.invoke(), iNextInt);
        }
        try {
            return (T) function02.invoke();
        } finally {
            if (iNextInt != -1) {
                Trace.asyncTraceForTrackEnd(4096L, DEFAULT_TRACK_NAME, iNextInt);
            }
        }
    }

    public static final Function0 traceAsyncClosable(long j, String str, String str2, String str3) {
        String strTrackGroup = TrackGroupUtils.trackGroup(str, str2);
        int iNextInt = ThreadLocalRandom.current().nextInt();
        Trace.asyncTraceForTrackBegin(j, strTrackGroup, str3, iNextInt);
        TraceUtils$$ExternalSyntheticLambda0 traceUtils$$ExternalSyntheticLambda0 = new TraceUtils$$ExternalSyntheticLambda0(0);
        traceUtils$$ExternalSyntheticLambda0.f$0 = j;
        traceUtils$$ExternalSyntheticLambda0.f$1 = strTrackGroup;
        traceUtils$$ExternalSyntheticLambda0.f$2 = iNextInt;
        VarHandle.storeStoreFence();
        return traceUtils$$ExternalSyntheticLambda0;
    }

    public static final Runnable traceRunnable(String str, Function0 function0) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$name = str;
        anonymousClass1.$block = function0;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final Runnable traceRunnable(Function0 function0, Function0 function02) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.$block = function0;
        anonymousClass1.$name = function02;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final Function0 traceAsyncClosable(String str, String str2, String str3) {
        return traceAsyncClosable(4096L, str, str2, str3);
    }

    public static final Function0 traceAsyncClosable(long j, String str, String str2) {
        int iNextInt = ThreadLocalRandom.current().nextInt();
        Trace.asyncTraceForTrackBegin(j, str, str2, iNextInt);
        TraceUtils$$ExternalSyntheticLambda0 traceUtils$$ExternalSyntheticLambda0 = new TraceUtils$$ExternalSyntheticLambda0(1);
        traceUtils$$ExternalSyntheticLambda0.f$0 = j;
        traceUtils$$ExternalSyntheticLambda0.f$1 = str;
        traceUtils$$ExternalSyntheticLambda0.f$2 = iNextInt;
        VarHandle.storeStoreFence();
        return traceUtils$$ExternalSyntheticLambda0;
    }

    public static final <T> T trace(String str, Function0 function0) {
        if (!Trace.isTagEnabled(4096L)) {
            str = null;
        }
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            return (T) function0.invoke();
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public static final <T> T traceAsync(String str, Function0 function0) {
        int iNextInt = Trace.isEnabled() ? ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE) : -1;
        if (iNextInt != -1) {
            Trace.asyncTraceForTrackBegin(4096L, DEFAULT_TRACK_NAME, str, iNextInt);
        }
        try {
            return (T) function0.invoke();
        } finally {
            if (iNextInt != -1) {
                Trace.asyncTraceForTrackEnd(4096L, DEFAULT_TRACK_NAME, iNextInt);
            }
        }
    }

    public static final <T> T traceAsync(long j, String str, Function0 function0, Function0 function02) {
        int iNextInt = Trace.isEnabled() ? ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE) : -1;
        if (iNextInt != -1) {
            Trace.asyncTraceForTrackBegin(j, str, (String) function0.invoke(), iNextInt);
        }
        try {
            return (T) function02.invoke();
        } finally {
            if (iNextInt != -1) {
                Trace.asyncTraceForTrackEnd(j, str, iNextInt);
            }
        }
    }

    public static final <T> T traceAsync(String str, Function0 function0, Function0 function02) {
        int iNextInt = Trace.isEnabled() ? ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE) : -1;
        if (iNextInt != -1) {
            Trace.asyncTraceForTrackBegin(4096L, str, (String) function0.invoke(), iNextInt);
        }
        try {
            return (T) function02.invoke();
        } finally {
            if (iNextInt != -1) {
                Trace.asyncTraceForTrackEnd(4096L, str, iNextInt);
            }
        }
    }

    public static final <T> T traceAsync(String str, String str2, Function0 function0) {
        int iNextInt = Trace.isEnabled() ? ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE) : -1;
        if (iNextInt != -1) {
            Trace.asyncTraceForTrackBegin(4096L, str, str2, iNextInt);
        }
        try {
            return (T) function0.invoke();
        } finally {
            if (iNextInt != -1) {
                Trace.asyncTraceForTrackEnd(4096L, str, iNextInt);
            }
        }
    }

    public static final <T> T traceAsync(long j, String str, String str2, Function0 function0) {
        int iNextInt = Trace.isEnabled() ? ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE) : -1;
        if (iNextInt != -1) {
            Trace.asyncTraceForTrackBegin(j, str, str2, iNextInt);
        }
        try {
            return (T) function0.invoke();
        } finally {
            if (iNextInt != -1) {
                Trace.asyncTraceForTrackEnd(j, str, iNextInt);
            }
        }
    }
}
