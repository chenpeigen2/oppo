package com.oplus.systemui.qs.detail.flashlight.viewmodel;

import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.FlashlightController;
import com.oplus.systemui.qs.detail.flashlight.ProgressRenderMode;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightDetailViewModel$flashlightCallback$1 implements FlashlightController.FlashlightListener {
    public /* synthetic */ FlashlightDetailViewModel this$0;

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightAvailabilityChanged(boolean z) {
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightChanged(boolean z) {
        this.this$0._flashlightEnabled.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightError() {
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightLevelChanged(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "onFlashlightLevelChanged level=", "FlashlightDetailViewModel-->", "SystemUi--QuickSettings");
        }
        this.this$0.updateShowLevel(i);
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightTorchValueChanged(int i) {
        FlashlightDetailViewModel flashlightDetailViewModel = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "onFlashlightTorchValueChanged torch=", "FlashlightDetailViewModel-->", "SystemUi--QuickSettings");
        }
        if (i >= 11) {
            flashlightDetailViewModel._torchRestrict.setValue(0);
        } else {
            flashlightDetailViewModel._torchRestrict.setValue(Integer.valueOf(i));
        }
        if (i == 1) {
            return;
        }
        float fCurrentVerticalMaxProgress = flashlightDetailViewModel.currentVerticalMaxProgress();
        if (i <= 0 || flashlightDetailViewModel.getVerticalProgress() <= fCurrentVerticalMaxProgress) {
            return;
        }
        flashlightDetailViewModel.syncProgressToUi(flashlightDetailViewModel.getHorizontalProgress(), fCurrentVerticalMaxProgress, ProgressRenderMode.Immediate.INSTANCE, false);
        flashlightDetailViewModel.getCardSwipeTouchHelper().setInitialProgress(flashlightDetailViewModel.getHorizontalProgress(), flashlightDetailViewModel.getVerticalProgress());
    }
}
