package com.oplus.systemui.aod.utils;

import android.app.UiModeManager;
import com.oplus.systemui.aod.utils.AodDarkModeWaitScreenOffObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AodDarkModeWaitScreenOffObserver$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchMethodException, SecurityException {
        AodDarkModeWaitScreenOffObserver.Companion companion = AodDarkModeWaitScreenOffObserver.Companion;
        try {
            Class[] clsArr = new Class[0];
            Method declaredMethod = UiModeManager.class.getDeclaredMethod("isNeedChangeDarkMode", null);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (NoSuchMethodException e) {
            LogUtil.e$default(AodDarkModeWaitScreenOffObserver.TAG, "Failed to get isNeedChangeDarkMode method", e.toString(), null, 8);
            return null;
        }
    }
}
