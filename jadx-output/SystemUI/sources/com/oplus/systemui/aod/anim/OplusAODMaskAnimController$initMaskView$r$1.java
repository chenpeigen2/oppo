package com.oplus.systemui.aod.anim;

import android.util.Log;
import android.view.View;
import com.android.systemui.Dependency;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.OplusNotificationShadeWindowControllerEx;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusAODMaskAnimController$initMaskView$r$1 implements Runnable {
    public /* synthetic */ OplusAODMaskAnimController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (AODDisplayUtil.getInstance(this.this$0.getMContext()).reshowDreamWhileDreaming) {
            if (!AODDisplayUtil.getInstance(this.this$0.getMContext()).isDreaming()) {
                return;
            }
            SmoothTransitionController.Companion.getClass();
            if (SmoothTransitionController.isScreenON) {
                return;
            }
        }
        this.this$0.showAodBlackLayout();
        if (!AODDisplayUtil.getInstance(this.this$0.getMContext()).isOffWhileDreaming() || this.this$0.mAODMask == null) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->initMaskView, show mask while offWhileDreaming scene");
        }
        this.this$0.setMaskBlackFirstFrameDrawn(false);
        View view = this.this$0.mAODMask;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.this$0.mAODMask;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        if (AodManager.getInstance(this.this$0.getMContext()).isPortraitWhilePowerOff()) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isFactoryMode()) {
                LogUtil.i$default(LogUtil.TAG_AOD, "OplusAODMaskAnimController", "aod mask visible refresh relayout status when portrait", null, 8);
                ((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) Dependency.sDependency.getDependencyInner(NotificationShadeWindowController.class))).reapplyCurrentState();
            }
        }
        ((OplusNotificationShadeWindowControllerEx) ((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) Dependency.sDependency.getDependencyInner(NotificationShadeWindowController.class))).mExt.get()).hideViewIfNeeded();
        this.this$0.notifyMaskShownForPendingDraw();
    }
}
