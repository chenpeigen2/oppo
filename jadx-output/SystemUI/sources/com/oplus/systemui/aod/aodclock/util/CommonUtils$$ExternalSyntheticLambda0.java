package com.oplus.systemui.aod.aodclock.util;

import android.content.Context;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewRootImpl;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CommonUtils$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Context f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Context context = this.f$0;
        int i = this.f$1;
        if (i == 1) {
            try {
                int screenState = ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).getScreenState();
                if (screenState != 0 && screenState != 3) {
                    LogUtil.w(LogUtil.TAG_AOD, "CommonUtils", "notifyAodMode skip ENTER_AOD: screen hasn't turned off, state=" + screenState + "invalid aod mode setting");
                    return;
                }
            } catch (Exception e) {
                LogUtil.e(LogUtil.TAG_AOD, "CommonUtils", "notifyAodMode error: " + e.getMessage());
                return;
            }
        }
        View notificationShadeWindowView = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().getNotificationShadeWindowView();
        OplusSubDisplayUtils companion = OplusSubDisplayUtils.Companion.getInstance(context);
        if (companion.getSubDisplayShow()) {
            notificationShadeWindowView = companion.getSubDisplayAodRoot();
        }
        if (notificationShadeWindowView == null) {
            LogUtil.w(LogUtil.TAG_AOD, "CommonUtils", "notifyAodMode view is null");
            return;
        }
        ViewRootImpl viewRootImpl = notificationShadeWindowView.getViewRootImpl();
        if (viewRootImpl == null) {
            LogUtil.w(LogUtil.TAG_AOD, "CommonUtils", "notifyAodMode viewRootImpl is null");
            return;
        }
        SurfaceControl surfaceControl = viewRootImpl.getSurfaceControl();
        if (surfaceControl != null && surfaceControl.isValid()) {
            CommonUtils.sAodMode = i;
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            Method declaredMethod = SurfaceControl.Transaction.class.getDeclaredMethod("setAodFlags", SurfaceControl.class, Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(transaction, surfaceControl, Integer.valueOf(i));
            transaction.apply();
            LogUtil.i(LogUtil.TAG_AOD, "CommonUtils", "notifyAodMode=" + i + ", sf=" + surfaceControl + "#" + surfaceControl.getLayerId());
            return;
        }
        LogUtil.w(LogUtil.TAG_AOD, "CommonUtils", "notifyAodMode surface not valid");
    }
}
