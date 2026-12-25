package com.oplus.glcomponent.utils;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.database.ContentObserver;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Debugger {
    private static final String ASSERT_ENABLE_LOG = "persist.sys.assert.enable";
    private static final String ASSERT_PANIC_LOG = "persist.sys.assert.panic";
    public static final Debugger INSTANCE;
    private static final String TAG = "EffectsEngine_Debugger";
    private static final String TAG_HEAD = "EffectsEngine_";
    private static boolean sIsDevelopMode;
    private static boolean sObserverRegister;

    static {
        Debugger debugger = new Debugger();
        INSTANCE = debugger;
        debugger.initDebugState();
    }

    private Debugger() {
    }

    private final String getCaller(StackTraceElement[] stackTraceElementArr, int i) {
        int i2 = i + 4;
        if (i2 >= stackTraceElementArr.length) {
            return "<bottom of call stack>";
        }
        StackTraceElement stackTraceElement = stackTraceElementArr[i2];
        return stackTraceElement.getClassName() + '.' + ((Object) stackTraceElement.getMethodName()) + ':' + stackTraceElement.getLineNumber();
    }

    private final String getGLErrorString(int i) {
        return GLUtils.getEGLErrorString(i);
    }

    private final void initDebugState() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean zIsAssertPanicLog = isAssertPanicLog(ASSERT_PANIC_LOG);
        boolean zIsAssertPanicLog2 = isAssertPanicLog(ASSERT_ENABLE_LOG);
        StringBuilder sb = new StringBuilder();
        sb.append(zIsAssertPanicLog);
        sb.append(' ');
        sb.append(zIsAssertPanicLog2);
        Log.i(TAG_HEAD, sb.toString());
        sIsDevelopMode = zIsAssertPanicLog || zIsAssertPanicLog2;
    }

    @SuppressLint({"PrivateApi"})
    private final boolean isAssertPanicLog(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getDeclaredMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, str, Boolean.FALSE);
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue();
            }
        } catch (Exception e) {
            Log.e(TAG, Intrinsics.stringPlus(e, "isAssertPanicLog():"));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshLogSwitch() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        initDebugState();
    }

    public final String checkGlError() {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            return getGLErrorString(iGlGetError);
        }
        return null;
    }

    public final void d(String str, String str2) {
        if (sIsDevelopMode) {
            Log.d(Intrinsics.stringPlus(str, TAG_HEAD), str2);
        }
    }

    public final void dd(String str, String str2) {
        Log.d(Intrinsics.stringPlus(str, TAG_HEAD), str2);
    }

    public final void e(String str, String str2) {
        Log.e(Intrinsics.stringPlus(str, TAG_HEAD), str2);
    }

    public final String getCallers(int i, String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                sb.append(str);
                sb.append(getCaller(stackTrace, i2));
                sb.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
                if (i3 >= i) {
                    break;
                }
                i2 = i3;
            }
        }
        return sb.toString();
    }

    public final void i(String str, String str2) {
        if (sIsDevelopMode) {
            Log.i(Intrinsics.stringPlus(str, TAG_HEAD), str2);
        }
    }

    public final boolean isDevelopMode() {
        return sIsDevelopMode;
    }

    public final void printTrace(String str) {
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, "\n ");
        sbM16m.append(Log.getStackTraceString(new Throwable()));
        e(sbM16m.toString());
    }

    public final void registerLogSwitchObserver(Context context) {
        if (sObserverRegister) {
            w(TAG, "registerLogSwitchObserver() Already registered");
            return;
        }
        if (!(context instanceof Application)) {
            e(TAG, "registerLogSwitchObserver() Context Must Be APPLICATION");
            return;
        }
        final Handler handler = new Handler();
        ((Application) context).getContentResolver().registerContentObserver(Settings.System.getUriFor("log_switch_type"), true, new ContentObserver(handler) { // from class: com.oplus.glcomponent.utils.Debugger$registerLogSwitchObserver$logSwitchObserver$1
            @Override // android.database.ContentObserver
            public void onChange(boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                Debugger.INSTANCE.refreshLogSwitch();
            }
        });
        sObserverRegister = true;
    }

    public final void v(String str, String str2) {
        if (sIsDevelopMode) {
            Intrinsics.stringPlus(str, TAG_HEAD);
        }
    }

    public final void w(String str, String str2) {
        if (sIsDevelopMode) {
            Log.w(Intrinsics.stringPlus(str, TAG_HEAD), str2);
        }
    }

    public final void dd(String str) {
        Log.d(TAG_HEAD, str);
    }

    public final void e(String str) {
        Log.e(TAG_HEAD, str);
    }

    public final void v(String str) {
    }

    public final void d(String str) {
        if (sIsDevelopMode) {
            Log.d(TAG_HEAD, str);
        }
    }

    public final void i(String str) {
        if (sIsDevelopMode) {
            Log.i(TAG_HEAD, str);
        }
    }

    public final void w(String str) {
        if (sIsDevelopMode) {
            Log.w(TAG_HEAD, str);
        }
    }
}
