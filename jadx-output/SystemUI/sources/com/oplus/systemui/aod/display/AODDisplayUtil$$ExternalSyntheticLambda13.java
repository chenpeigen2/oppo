package com.oplus.systemui.aod.display;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.doze.DozeLogger$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.OplusNotificationShadeWindowControllerEx;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AODDisplayUtil$$ExternalSyntheticLambda13 implements Runnable {
    public /* synthetic */ AODDisplayUtil f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ String f$4;

    @Override // java.lang.Runnable
    public final void run() {
        AODDisplayUtil aODDisplayUtil = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        boolean z3 = this.f$3;
        String str = this.f$4;
        boolean zIsScreenTurningOnOrTurnedOn = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().isScreenTurningOnOrTurnedOn();
        if (!z && z2 && zIsScreenTurningOnOrTurnedOn && !z3) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "refreshRealPowerBlock is screen turning on, not block");
            }
        } else if (aODDisplayUtil.mRealPowerBlock != z2) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", DozeLogger$$ExternalSyntheticOutline0.m("refreshRealPowerBlock, block-show:", ", reason:", str, z2));
            }
            NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) Dependency.sDependency.getDependencyInner(NotificationShadeWindowController.class));
            ((OplusNotificationShadeWindowControllerEx) notificationShadeWindowControllerImpl.mExt.get()).refreshRealPowerBlock(z2, notificationShadeWindowControllerImpl);
            aODDisplayUtil.mRealPowerBlock = z2 && ((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) Dependency.sDependency.getDependencyInner(NotificationShadeWindowController.class))).isPowerBlock();
        }
    }
}
