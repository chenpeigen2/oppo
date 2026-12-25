package com.oplus.systemui.volume;

import android.os.Trace;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import com.android.systemui.topui.TopUiController;
import com.oplus.systemui.volume.OplusVolumeDialogImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusVolumeDialogImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusVolumeDialogImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                OplusVolumeDialogImpl oplusVolumeDialogImpl = (OplusVolumeDialogImpl) obj;
                oplusVolumeDialogImpl.mShowA11yStream = oplusVolumeDialogImpl.mAccessibilityMgr.mAccessibilityManager.isAccessibilityVolumeStreamActive();
                return;
            case 1:
                ((OplusVolumeDialogImpl) obj).mOplusVolumeDialogView.tryFlushPendingSideStructuralUpdate();
                return;
            case 2:
                ((OplusVolumeDialogImpl) obj).expandPanelFromExternal(true);
                return;
            case 3:
                OplusVolumeDialogImpl oplusVolumeDialogImpl2 = (OplusVolumeDialogImpl) obj;
                if (!oplusVolumeDialogImpl2.isShowing() || oplusVolumeDialogImpl2.mPreventSeekBar) {
                    return;
                }
                if (!oplusVolumeDialogImpl2.mOplusVolumeDialogView.isSliderShowing() || oplusVolumeDialogImpl2.mOplusVolumeDialogView.isDismissing()) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "completeUserSwitchDelayedSliderShow");
                    }
                    oplusVolumeDialogImpl2.mOplusVolumeDialogView.showSliderVolume(oplusVolumeDialogImpl2.getActiveRow());
                    VolumeDialogController volumeDialogController = oplusVolumeDialogImpl2.mController;
                    volumeDialogController.notifyVisible(true);
                    volumeDialogController.getCaptionsComponentState(false);
                    return;
                }
                return;
            case 4:
                OplusVolumeDialogImpl oplusVolumeDialogImpl3 = (OplusVolumeDialogImpl) obj;
                AccessibilityManagerWrapper accessibilityManagerWrapper = oplusVolumeDialogImpl3.mAccessibilityMgr;
                boolean z = accessibilityManagerWrapper != null && accessibilityManagerWrapper.mAccessibilityManager.isAccessibilityVolumeStreamActive();
                if (LogUtil.getNormalDebug()) {
                    ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", RowView$$ExternalSyntheticOutline0.m("onA11yServicesStateChanged#isA11yStreamActive=", ", mShowA11yStream=", z), oplusVolumeDialogImpl3.mShowA11yStream);
                }
                if (z != oplusVolumeDialogImpl3.mShowA11yStream) {
                    oplusVolumeDialogImpl3.onAccessibilityModeChanged(Boolean.valueOf(z));
                    return;
                }
                return;
            case 5:
                OplusVolumeDialogImpl oplusVolumeDialogImpl4 = (OplusVolumeDialogImpl) obj;
                OplusVolumeDialogImpl$$ExternalSyntheticLambda0 oplusVolumeDialogImpl$$ExternalSyntheticLambda0 = new OplusVolumeDialogImpl$$ExternalSyntheticLambda0(2);
                oplusVolumeDialogImpl$$ExternalSyntheticLambda0.f$0 = oplusVolumeDialogImpl4;
                VarHandle.storeStoreFence();
                oplusVolumeDialogImpl4.showH(0, false, oplusVolumeDialogImpl$$ExternalSyntheticLambda0);
                return;
            case 6:
                ((OplusVolumeDialogImpl) obj).expandPanelFromExternal(false);
                return;
            default:
                OplusVolumeDialogImpl.SetTopUiRunnable setTopUiRunnable = (OplusVolumeDialogImpl.SetTopUiRunnable) obj;
                Trace.traceBegin(8L, "setHasTopUi:" + setTopUiRunnable.mHasTopUi);
                try {
                    TopUiController topUiController = setTopUiRunnable.mTopUiController;
                    if (topUiController != null) {
                        topUiController.setRequestTopUi(setTopUiRunnable.mHasTopUi, "OplusVolumeDialogImpl");
                    }
                    return;
                } finally {
                    Trace.traceEnd(8L);
                }
        }
    }
}
