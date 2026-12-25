package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.VibratorHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardQuickAffordanceOnTouchListener$dispatchClick$1 implements View.OnClickListener {
    public /* synthetic */ String $configKey;
    public /* synthetic */ KeyguardQuickAffordanceOnTouchListener this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FalsingManager falsingManager = this.this$0.falsingManager;
        if (falsingManager == null || !falsingManager.isFalseTap(1)) {
            VibratorHelper vibratorHelper = this.this$0.vibratorHelper;
            if (vibratorHelper != null) {
                vibratorHelper.vibrate(this.this$0.viewModel.isActivated ? KeyguardBottomAreaVibrations.INSTANCE.getActivated() : KeyguardBottomAreaVibrations.INSTANCE.getDeactivated());
            }
            this.this$0.viewModel.getOnClicked().invoke(new KeyguardQuickAffordanceViewModel.OnClickedParameters(this.$configKey, Expandable.Companion.fromView(this.this$0.view), this.this$0.viewModel.getSlotId(), this.this$0.viewModel.getExtendAction()));
        }
    }
}
