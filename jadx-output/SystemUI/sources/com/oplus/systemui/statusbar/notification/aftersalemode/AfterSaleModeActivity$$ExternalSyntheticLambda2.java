package com.oplus.systemui.statusbar.notification.aftersalemode;

import android.content.Context;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AfterSaleModeActivity$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ AfterSaleModeActivity f$0;

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        AfterSaleModeActivity afterSaleModeActivity = this.f$0;
        int i = AfterSaleModeActivity.$r8$clinit;
        try {
            Class<?> cls = Class.forName("com.oplus.exfunction.ExFunctionManager");
            Class[] clsArr = new Class[0];
            cls.getMethod("endRepairMode", Context.class).invoke(cls.getDeclaredConstructor(null).newInstance(null), afterSaleModeActivity);
        } catch (Exception unused) {
            LogUtil.e(LogUtil.TAG_COMMON, "AfterSaleModeActivity", "exception");
        }
    }
}
