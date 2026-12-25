package com.oplus.systemui.notification.aod;

import com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.seedlingservice.utils.SeedlingMediaDataHandleUtils;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusPanoramicAodCoreStartable$smoothTransitionCallback$2$1$onUiStateChanged$1 implements Runnable {
    public /* synthetic */ boolean $isAnim;
    public /* synthetic */ SmoothTransitionController.SmoothTransitionUiState $uiState;
    public /* synthetic */ OplusPanoramicAodCoreStartable this$0;

    @Override // java.lang.Runnable
    public final void run() {
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OplusPanoramicAodCoreStartable", "onUiStateChanged curUiState=" + this.this$0.curUiState + " uiState " + this.$uiState + ", isAnim=" + this.$isAnim, null, 8);
        SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState = this.this$0.curUiState;
        SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState2 = this.$uiState;
        if (smoothTransitionUiState == smoothTransitionUiState2) {
            return;
        }
        this.this$0.setPanoramicAod(SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD == smoothTransitionUiState2);
        OplusPanoramicAodCoreStartable oplusPanoramicAodCoreStartable = this.this$0;
        boolean z = oplusPanoramicAodCoreStartable.isPanoramicAod && !oplusPanoramicAodCoreStartable.needAnimation;
        oplusPanoramicAodCoreStartable.curUiState = this.$uiState;
        OplusPanoramicAodCoreStartable.access$onPanoramicAodChanged(this.this$0, z);
        if (this.this$0.isPanoramicAod) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OplusPanoramicAodCoreStartable", "onUiStateChanged isPanoramicAod change setAnimationsEnabled", null, 8);
            this.this$0.setAnimationsEnabled(true);
        }
        ((VisualStabilityCoordinator) this.this$0.visualStabilityCoordinator.get()).updateAllowedStates(SeedlingMediaDataHandleUtils.KEY_IS_PANORAMIC_AOD, this.this$0.isPanoramicAod, false);
    }
}
