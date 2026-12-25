package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.Context;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusFlexibleMultiWindowReflectHelper {
    private static final String FWM_CLASS = "com.oplus.flexiblewindow.FlexibleWindowManager";
    public static final OplusFlexibleMultiWindowReflectHelper INSTANCE = new OplusFlexibleMultiWindowReflectHelper();
    private static final String TAG = "FlexibleMultiWindowReflectHelper";

    public final Object getFlexibleWindowManager() {
        Class[] clsArr = new Class[0];
        return Class.forName(FWM_CLASS).getMethod("getInstance", null).invoke(null, null);
    }

    public final boolean invokeBoolean(String str, Context context) {
        Object objM10817constructorimpl;
        Class<?> cls;
        Object flexibleWindowManager;
        try {
            cls = Class.forName(FWM_CLASS);
            flexibleWindowManager = getFlexibleWindowManager();
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (flexibleWindowManager == null) {
            throw new IllegalStateException("FlexibleWindowManager.getInstance() is null");
        }
        boolean z = true;
        Object objInvoke = cls.getMethod(str, Context.class).invoke(flexibleWindowManager, context);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            Log.d("SystemUi--KeyBoard", "FlexibleMultiWindowReflectHelper-->".concat("invokeBoolean methodName:" + str + " ,result :" + objInvoke));
        }
        if (!(objInvoke instanceof Boolean) || !((Boolean) objInvoke).booleanValue()) {
            z = false;
        }
        objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(z));
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w$default(LogUtil.TAG_KEYBOARD, TAG, CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str, " failed: ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
        }
        Boolean bool = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool;
        }
        return ((Boolean) objM10817constructorimpl).booleanValue();
    }

    public final boolean isSplitScreenEnabled(Context context) {
        return invokeBoolean("isSplitScreenEnabled", context);
    }

    public final boolean isZoomWindowEnabled(Context context) {
        return invokeBoolean("isZoomWindowEnabled", context);
    }
}
