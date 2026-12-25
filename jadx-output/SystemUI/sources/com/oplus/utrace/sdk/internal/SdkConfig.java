package com.oplus.utrace.sdk.internal;

import android.content.Context;
import android.os.Bundle;
import com.oplus.utrace.lib.SdkConfigData;
import com.oplus.utrace.sdk.UTraceApp;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.Providers;
import com.oplus.utrace.utils.SharedPreferencesUtil;
import com.oplus.utrace.utils.TimeSupplier;
import com.oplus.utrace.utils.TraceUtil;
import com.oplus.utrace.utils.UtilsKt;
import java.lang.invoke.VarHandle;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SdkConfig {
    public static final SdkConfig INSTANCE = new SdkConfig();
    private static final String KEY_SDK_CONFIG_DATA = "key_sdk_config_data";
    private static final String TAG = "UTrace.Sdk.SdkConfig";
    private static volatile SdkConfigData configData;
    public static boolean coreState;

    /* renamed from: $r8$lambda$UxLQhCuG4Am8spbs-A6YGY714SY, reason: not valid java name */
    public static void m10644$r8$lambda$UxLQhCuG4Am8spbsA6YGY714SY(Context context) {
        Object objM10817constructorimpl;
        SdkConfigData sdkConfigDataCreateFromBundle;
        SdkConfigData sdkConfigData = configData;
        sdkConfigData.getClass();
        SdkConfigData.Companion companion = SdkConfigData.Companion;
        companion.getClass();
        TimeSupplier.Companion.getInstance().getClass();
        if (System.currentTimeMillis() > sdkConfigData.expireTime) {
            INSTANCE.getClass();
            try {
                Bundle bundleCallCoreProvider = Providers.INSTANCE.callCoreProvider(context, SdkConfigData.METHOD_QUERY_SDK_CONFIG, new Bundle());
                Logs.INSTANCE.d(TAG, Intrinsics.stringPlus(bundleCallCoreProvider, "querySdkConfig() result="));
                if (bundleCallCoreProvider != null) {
                    if (bundleCallCoreProvider.isEmpty()) {
                        bundleCallCoreProvider = null;
                    }
                    if (bundleCallCoreProvider == null) {
                        sdkConfigDataCreateFromBundle = null;
                        objM10817constructorimpl = Result.m10817constructorimpl(sdkConfigDataCreateFromBundle);
                    } else {
                        sdkConfigDataCreateFromBundle = companion.createFromBundle(bundleCallCoreProvider);
                        objM10817constructorimpl = Result.m10817constructorimpl(sdkConfigDataCreateFromBundle);
                    }
                } else {
                    sdkConfigDataCreateFromBundle = null;
                    objM10817constructorimpl = Result.m10817constructorimpl(sdkConfigDataCreateFromBundle);
                }
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                Logs.INSTANCE.w(TAG, Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "querySdkConfig() exception="), thM10818exceptionOrNullimpl);
            }
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = null;
            }
            SdkConfigData sdkConfigData2 = (SdkConfigData) objM10817constructorimpl;
            coreState = sdkConfigData2 != null;
            if (sdkConfigData2 == null) {
                sdkConfigData2 = new SdkConfigData(configData.isEnabled, configData.getOverflow(), configData.getOverflowPt(), configData.getLogsDebuggable(), configData.getTraceCacheMetrics(), configData.getTraceLogCtrl(), configData.getHLogCtrl(), configData.getBindWindow(), 256);
            }
            configData = sdkConfigData2;
            Logs logs = Logs.INSTANCE;
            logs.i(TAG, "queryIfExpired() receive=" + configData + " coreState=" + coreState + " expireTime=(" + new Date(configData.getExpireTime()) + ')');
            INSTANCE.getClass();
            SdkConfigData sdkConfigData3 = configData;
            Context context2 = UTraceApp.mContext;
            if (context2 != null) {
                SharedPreferencesUtil.putString(context2, KEY_SDK_CONFIG_DATA, sdkConfigData3.toJSONString());
            }
            Logs.setDebuggable$default(logs, null, Boolean.valueOf(configData.getLogsDebuggable()), 1);
        }
    }

    static {
        String string;
        SdkConfigData sdkConfigDataCreateFromJSONString;
        Context context = UTraceApp.mContext;
        SdkConfigData sdkConfigData = null;
        if (context != null && (string = SharedPreferencesUtil.getString(context, KEY_SDK_CONFIG_DATA)) != null) {
            if (StringsKt__StringsKt.isBlank(string)) {
                string = null;
            }
            if (string != null && (sdkConfigDataCreateFromJSONString = SdkConfigData.Companion.createFromJSONString(string)) != null) {
                Logs.setDebuggable$default(Logs.INSTANCE, null, Boolean.valueOf(sdkConfigDataCreateFromJSONString.getLogsDebuggable()), 1);
                sdkConfigData = sdkConfigDataCreateFromJSONString;
            }
        }
        if (sdkConfigData == null) {
            sdkConfigData = new SdkConfigData(false, (SdkConfigData.FlowCtrl) null, (String) null, false, (SdkConfigData.TraceCacheMetrics) null, (SdkConfigData.TraceLogCtrl) null, (SdkConfigData.HLogCtrl) null, 0L, 255);
        }
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            logs.d(TAG, "loadFromSp() result=" + sdkConfigData + " expireTime=(" + new Date(sdkConfigData.getExpireTime()) + ')');
        }
        configData = sdkConfigData;
    }

    public static /* synthetic */ void getConfigData$utrace_sdk_liteRelease$annotations() {
    }

    public static boolean isEnabled() {
        queryIfExpired();
        return configData.isEnabled;
    }

    public static void queryIfExpired() {
        Context context = UTraceApp.mContext;
        if (context == null) {
            Logs.INSTANCE.d(TAG, "queryIfExpired() context==null ==> coreState=false");
            coreState = false;
            return;
        }
        SdkConfigData sdkConfigData = configData;
        sdkConfigData.getClass();
        SdkConfigData.Companion.getClass();
        TimeSupplier.Companion.getInstance().getClass();
        if (System.currentTimeMillis() > sdkConfigData.expireTime) {
            ExecutorService commonExecutor = TraceUtil.INSTANCE.getCommonExecutor();
            SdkConfig$$ExternalSyntheticLambda0 sdkConfig$$ExternalSyntheticLambda0 = new SdkConfig$$ExternalSyntheticLambda0();
            sdkConfig$$ExternalSyntheticLambda0.f$0 = context;
            VarHandle.storeStoreFence();
            UtilsKt.submitSafe(commonExecutor, sdkConfig$$ExternalSyntheticLambda0);
        }
    }

    public final long getBindWindow() {
        queryIfExpired();
        return configData.getBindWindow();
    }

    public final SdkConfigData getConfigData$utrace_sdk_liteRelease() {
        return configData;
    }

    public final boolean getCoreAvailable() {
        queryIfExpired();
        return coreState;
    }

    public final long getExpireTime() {
        return configData.getExpireTime();
    }

    public final SdkConfigData.HLogCtrl getHLogCtrl() {
        queryIfExpired();
        return configData.getHLogCtrl();
    }

    public final SdkConfigData.FlowCtrl getOverflow() {
        queryIfExpired();
        return configData.getOverflow();
    }

    public final Map<String, SdkConfigData.FlowCtrl> getOverflowPt() {
        queryIfExpired();
        return configData.getFlowCtrlPt();
    }

    public final SdkConfigData.TraceCacheMetrics getTraceCacheMetrics() {
        queryIfExpired();
        return configData.getTraceCacheMetrics();
    }

    public final SdkConfigData.TraceLogCtrl getTraceLogCtrl() {
        queryIfExpired();
        return configData.getTraceLogCtrl();
    }

    public final void setConfigData$utrace_sdk_liteRelease(SdkConfigData sdkConfigData) {
        configData = sdkConfigData;
    }
}
