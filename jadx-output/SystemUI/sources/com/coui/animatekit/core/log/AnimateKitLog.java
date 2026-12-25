package com.coui.animatekit.core.log;

import android.util.Log;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AnimateKitLog {
    private static final String DEBUG_CURVE_TAG = "AnimateKitDebugCurve";
    public static final AnimateKitLog INSTANCE = new AnimateKitLog();
    public static volatile boolean debugEnabled = false;
    public static volatile boolean fallbackToPlatformLoggable = true;
    private static volatile String gateTag = "AnimateKit";

    public static final boolean getDebugEnabled() {
        return debugEnabled;
    }

    public static /* synthetic */ void getDebugEnabled$annotations() {
    }

    public static final boolean getFallbackToPlatformLoggable() {
        return fallbackToPlatformLoggable;
    }

    public static /* synthetic */ void getFallbackToPlatformLoggable$annotations() {
    }

    public static final String getGlobalGateTag() {
        return gateTag;
    }

    public static boolean isPlatformEnabled(int i, String str) {
        if (fallbackToPlatformLoggable) {
            return Log.isLoggable(gateTag, i) || Log.isLoggable(str, i);
        }
        return false;
    }

    public static final void setDebugEnabled(boolean z) {
        debugEnabled = z;
    }

    public static final void setFallbackToPlatformLoggable(boolean z) {
        fallbackToPlatformLoggable = z;
    }

    public static final void setGlobalGateTag(String str) {
        if (StringsKt__StringsKt.isBlank(str)) {
            return;
        }
        gateTag = str;
    }

    public final void d(String str, Function0 function0) {
        if (isDebug(str)) {
            Log.d(str, (String) function0.invoke());
        }
    }

    public final void debugCurve(Object obj, String str, float f) {
        if (isDebug(DEBUG_CURVE_TAG)) {
            Log.d(DEBUG_CURVE_TAG, AnimationLogFormatterKt.buildStructuredEvent("debugCurveSample", TuplesKt.to("scene", "debugCurve"), TuplesKt.to("targetHash", Integer.valueOf(obj.hashCode())), TuplesKt.to("targetLabel", AnimationLogFormatterKt.targetLabelOf(obj)), TuplesKt.to("propertyName", str), TuplesKt.to("animatorId", "observed"), TuplesKt.to("value", Float.valueOf(f))));
        }
    }

    public final void e(String str, Function0 function0) {
        Log.e(str, (String) function0.invoke());
    }

    public final void i(String str, Function0 function0) {
        if (isInfo(str)) {
            Log.i(str, (String) function0.invoke());
        }
    }

    public final boolean isDebug(String str) {
        return debugEnabled || isPlatformEnabled(3, str);
    }

    public final boolean isInfo(String str) {
        return debugEnabled || isPlatformEnabled(4, str);
    }

    public final boolean isVerbose(String str) {
        return debugEnabled || isPlatformEnabled(2, str);
    }

    public final boolean isWarn(String str) {
        return debugEnabled || isPlatformEnabled(5, str);
    }

    public final void setDebug(boolean z) {
        debugEnabled = z;
    }

    public final void v(String str, Function0 function0) {
        if (isVerbose(str)) {
        }
    }

    public final void w(String str, Function0 function0) {
        if (isWarn(str)) {
            Log.w(str, (String) function0.invoke());
        }
    }

    public final void e(String str, String str2) {
        Log.e(str, str2);
    }

    public final void e(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }

    public final void d(String str, String str2) {
        if (isDebug(str)) {
            Log.d(str, str2);
        }
    }

    public final void i(String str, String str2) {
        if (isInfo(str)) {
            Log.i(str, str2);
        }
    }

    public final void w(String str, String str2) {
        if (isWarn(str)) {
            Log.w(str, str2);
        }
    }

    public final void w(String str, String str2, Throwable th) {
        if (isWarn(str)) {
            Log.w(str, str2, th);
        }
    }
}
