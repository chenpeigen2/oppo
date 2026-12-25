package com.oplus.utrace.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.util.Base64;
import com.oplus.utrace.sdk.UTraceApp;
import com.oplus.utrace.sdk.internal.SdkConfig;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TraceUtil {
    public static final TraceUtil INSTANCE = new TraceUtil();
    private static final AtomicInteger entryCounter = new AtomicInteger((int) (Math.random() * 32767.0d));
    private static final Lazy pid$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.utrace.utils.TraceUtil$pid$2
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(Process.myPid());
        }
    });
    private static final Lazy defaultSpanId$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.utrace.utils.TraceUtil$defaultSpanId$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return TraceUtil.access$generateSpanId();
        }
    });
    private static final Lazy commonExecutor$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.utrace.utils.TraceUtil$commonExecutor$2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Executors.newSingleThreadExecutor(new TraceUtil$commonExecutor$2$$ExternalSyntheticLambda0());
        }
    });
    private static final Lazy commonLooper$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.utrace.utils.TraceUtil$commonLooper$2
        @Override // kotlin.jvm.functions.Function0
        public final Looper invoke() {
            Object objM10817constructorimpl;
            TraceUtil traceUtil = TraceUtil.INSTANCE;
            Object mainLooper = Looper.getMainLooper();
            try {
                HandlerThread handlerThread = new HandlerThread("UTrace.Sdk.CommonLooper");
                handlerThread.start();
                objM10817constructorimpl = Result.m10817constructorimpl(handlerThread.getLooper());
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                Logs.INSTANCE.e("UTrace.Sdk.Utils", "startNewLooper(UTrace.Sdk.CommonLooper): " + thM10818exceptionOrNullimpl);
            }
            if (!(objM10817constructorimpl instanceof Result.Failure)) {
                mainLooper = objM10817constructorimpl;
            }
            return (Looper) mainLooper;
        }
    });
    private static final Lazy commonThreadHandler$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.utrace.utils.TraceUtil$commonThreadHandler$2
        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(TraceUtil.INSTANCE.getCommonLooper());
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.ClassLoader] */
    public static final String access$generateSpanId() {
        TraceUtil traceUtil = INSTANCE;
        Class<?> cls = traceUtil.getClass();
        ?? classLoader = cls.getClassLoader();
        if (classLoader != 0) {
            cls = classLoader;
        }
        return "p_" + traceUtil.getPid() + '_' + ((Object) Integer.toHexString(System.identityHashCode(cls)));
    }

    public static final byte[] decodeToBytes(String str) {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Base64.decode(str, 0));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        byte[] bArr = new byte[0];
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bArr;
        }
        return (byte[]) objM10817constructorimpl;
    }

    public static final String encodeToString(byte[] bArr) {
        return Base64.encodeToString(bArr, 0);
    }

    public static final String genSpanId(String str) {
        return str == null ? INSTANCE.getDefaultSpanId() : Intrinsics.stringPlus(str, "s_");
    }

    public static final String genTraceId() {
        return String.format(Locale.ENGLISH, "7f000001%d%d%05d", Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis()), Integer.valueOf((entryCounter.getAndIncrement() & 4095) + 1000), Integer.valueOf(INSTANCE.getPid())}, 3));
    }

    public static final String generateLogPrefix$utrace_sdk_liteRelease(Object obj) {
        return "[" + UTraceApp.moduleName + '|' + UtilsKt.getProcessName(UTraceApp.mContext) + ']';
    }

    private final String getDefaultSpanId() {
        return (String) defaultSpanId$delegate.getValue();
    }

    private final int getPid() {
        return ((Number) pid$delegate.getValue()).intValue();
    }

    public static final boolean isTraceId(String str) {
        return StringsKt__StringsJVMKt.startsWith(str, "7f000001", false);
    }

    public static final byte[] marshall(Parcelable parcelable) {
        Parcel parcelObtain = Parcel.obtain();
        parcelable.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    public static final boolean switchOn$utrace_sdk_liteRelease() {
        if (!UTraceApp.INSTANCE.getMEnabled$utrace_sdk_liteRelease() || UTraceApp.mContext == null) {
            return false;
        }
        return SdkConfig.INSTANCE.getCoreAvailable() ? SdkConfig.isEnabled() : ExceptionProtectUtil.checkUserSwitch();
    }

    public static final <T> T unmarshall(Parcelable.Creator<T> creator, byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        T tCreateFromParcel = creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return tCreateFromParcel;
    }

    public final ExecutorService getCommonExecutor() {
        return (ExecutorService) commonExecutor$delegate.getValue();
    }

    public final Looper getCommonLooper() {
        return (Looper) commonLooper$delegate.getValue();
    }

    public final Handler getCommonThreadHandler() {
        return (Handler) commonThreadHandler$delegate.getValue();
    }

    public static final String genSpanId() {
        return INSTANCE.getDefaultSpanId();
    }
}
