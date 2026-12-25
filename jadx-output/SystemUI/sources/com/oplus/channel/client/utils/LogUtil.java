package com.oplus.channel.client.utils;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LogUtil {
    private static final String KEY_DEBUG_SWITCHER = "log_switch_type";
    private static final String ON = "1";
    private static final String PARAM_LOG_SWITCH_STATUS = "log_switch_status";
    private static final String TAG = "ChannelClientLogUtil";
    private static ContentObserver debugSwitchObserver;
    private static boolean debuggable;
    public static final LogUtil INSTANCE = new LogUtil();
    private static final String HEAD = "Channel.Client[1000039]";
    private static String head = HEAD;
    private static final Uri logSwitchStatusUri = Uri.parse("content://com.oplus.pantanal.ums.decision/log_switch_status");
    private static final LogUtil$logInterface$1 logInterface = new LogUtil$logInterface$1();

    private LogUtil() {
    }

    public static final void d(String str, String str2) {
        logInterface.d(str, str2);
    }

    public static final void dynamicUpdateDebugSwitch(Context context, Uri uri) {
        boolean z = Settings.System.getInt(context.getContentResolver(), KEY_DEBUG_SWITCHER, 0) == 1;
        debuggable = z;
        if (uri == null) {
            return;
        }
        debuggable = z || Intrinsics.areEqual(uri.getQueryParameter(PARAM_LOG_SWITCH_STATUS), "1");
    }

    public static final void e(String str, String str2) {
        logInterface.e(str, str2);
    }

    public static final void i(String str, String str2) {
        logInterface.i(str, str2);
    }

    public static final void registerDebugContentObserver(final Context context) {
        Object objM10817constructorimpl;
        Unit unit;
        try {
            Uri uriFor = Settings.System.getUriFor(KEY_DEBUG_SWITCHER);
            dynamicUpdateDebugSwitch(context, uriFor);
            debugSwitchObserver = new ContentObserver() { // from class: com.oplus.channel.client.utils.LogUtil$registerDebugContentObserver$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null);
                }

                @Override // android.database.ContentObserver
                public void onChange(boolean z, Uri uri) {
                    super.onChange(z, uri);
                    LogUtil.dynamicUpdateDebugSwitch(context, uri);
                    LogUtil.i("ChannelClientLogUtil", Intrinsics.stringPlus(Boolean.valueOf(LogUtil.debuggable), "onChange: debuggable = "));
                }
            };
            String packageName = context.getPackageName();
            head = HEAD + packageName.substring(StringsKt__StringsKt.lastIndexOf$default(packageName, ".", 0, 6), packageName.length()) + '.';
            ContentObserver contentObserver = debugSwitchObserver;
            if (contentObserver == null) {
                unit = null;
            } else {
                context.getContentResolver().registerContentObserver(logSwitchStatusUri, false, contentObserver);
                context.getContentResolver().registerContentObserver(uriFor, false, contentObserver);
                unit = Unit.INSTANCE;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(unit);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            e(TAG, "registerContentObserver error", thM10818exceptionOrNullimpl);
        }
    }

    public static final void v(String str, String str2) {
        logInterface.v(str, str2);
    }

    public static final void w(String str, String str2) {
        logInterface.w(str, str2);
    }

    public static final void d(String str, String str2, Throwable th) {
        logInterface.d(str, str2, th);
    }

    public static final void e(String str, String str2, Throwable th) {
        logInterface.e(str, str2, th);
    }

    public static final void i(String str, String str2, Throwable th) {
        logInterface.i(str, str2, th);
    }

    public static final void v(String str, String str2, Throwable th) {
        logInterface.v(str, str2, th);
    }

    public static final void w(String str, String str2, Throwable th) {
        logInterface.w(str, str2, th);
    }
}
