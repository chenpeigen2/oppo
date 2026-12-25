package com.android.systemui.statusbar.phone;

import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.concurrency.ExecutorImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LegacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ boolean $deferred;
    public /* synthetic */ boolean $dismissShade;
    public /* synthetic */ Runnable $runnable;
    public /* synthetic */ boolean $willAnimateOnKeyguard;
    public /* synthetic */ LegacyActivityStarterInternalImpl this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        CentralSurfaces centralSurfaces;
        boolean z = this.$dismissShade;
        LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl = this.this$0;
        if (this.$runnable != null) {
            boolean z2 = legacyActivityStarterInternalImpl.communalSettingsInteractor.isCommunalFlagEnabled() && ((Boolean) legacyActivityStarterInternalImpl.communalSceneInteractor.isCommunalVisible().getValue()).booleanValue() && z;
            if (!((KeyguardStateControllerImpl) legacyActivityStarterInternalImpl.keyguardStateController).mShowing || !((KeyguardStateControllerImpl) legacyActivityStarterInternalImpl.keyguardStateController).mOccluded || legacyActivityStarterInternalImpl.isCommunalWidgetLaunch() || z2) {
                ((ExecutorImpl) legacyActivityStarterInternalImpl.mainExecutor).execute(this.$runnable);
            } else {
                ((StatusBarKeyguardViewManager) legacyActivityStarterInternalImpl.statusBarKeyguardViewManagerLazy.get()).mAfterKeyguardGoneRunnables.add(this.$runnable);
            }
        }
        if (z) {
            if (((OplusSeparateNotificationAndQSEx) legacyActivityStarterInternalImpl.separateNotificationAndQSEx.get()).enableSeparateNotificationAndQS()) {
                OplusSeparateNotificationAndQSEx oplusSeparateNotificationAndQSEx = (OplusSeparateNotificationAndQSEx) legacyActivityStarterInternalImpl.separateNotificationAndQSEx.get();
                CentralSurfaces centralSurfaces2 = legacyActivityStarterInternalImpl.getCentralSurfaces();
                oplusSeparateNotificationAndQSEx.collapseQSPanel(true, false, (centralSurfaces2 == null || !((CentralSurfacesImpl) centralSurfaces2).isKeyguardShowing() || (centralSurfaces = legacyActivityStarterInternalImpl.getCentralSurfaces()) == null || ((CentralSurfacesImpl) centralSurfaces).mBouncerShowing) ? false : true);
            }
            ((ShadeController) legacyActivityStarterInternalImpl.shadeControllerLazy.get()).collapseShadeForActivityStart();
        }
        return this.$deferred;
    }

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean willRunAnimationOnKeyguard() {
        return this.$willAnimateOnKeyguard;
    }
}
