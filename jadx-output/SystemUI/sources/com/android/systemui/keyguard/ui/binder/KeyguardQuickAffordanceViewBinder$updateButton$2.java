package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import android.widget.ImageView;
import androidx.core.animation.CycleInterpolator;
import androidx.core.animation.ObjectAnimator;
import com.android.systemui.R;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardQuickAffordanceViewBinder$updateButton$2 implements View.OnClickListener {
    public /* synthetic */ KeyguardQuickAffordanceHapticViewModel $hapticsViewModel;
    public /* synthetic */ Function1 $messageDisplayer;
    public /* synthetic */ ImageView $view;
    public /* synthetic */ KeyguardQuickAffordanceViewModel $viewModel;
    public /* synthetic */ KeyguardQuickAffordanceViewBinder this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.$messageDisplayer.invoke(Integer.valueOf(R.string.keyguard_affordance_press_too_short));
        float dimensionPixelSize = this.$view.getContext().getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_shake_amplitude);
        ImageView imageView = this.$view;
        float[] fArr = {(-dimensionPixelSize) / 2.0f, dimensionPixelSize / 2.0f};
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.mAutoCancel = false;
        objectAnimator.setTarget(imageView);
        objectAnimator.setPropertyName(MultiAnimViewDelegate.PROPERTY_TRANSLATION_X);
        objectAnimator.setFloatValues(fArr);
        KeyguardBottomAreaVibrations keyguardBottomAreaVibrations = KeyguardBottomAreaVibrations.INSTANCE;
        objectAnimator.setDuration(Duration.m11083getInWholeMillisecondsimpl(keyguardBottomAreaVibrations.m6028getShakeAnimationDurationUwyO8pc()));
        float shakeAnimationCycles = keyguardBottomAreaVibrations.getShakeAnimationCycles();
        CycleInterpolator cycleInterpolator = new CycleInterpolator();
        cycleInterpolator.mCycles = shakeAnimationCycles;
        objectAnimator.setInterpolator(cycleInterpolator);
        ImageView imageView2 = this.$view;
        KeyguardQuickAffordanceViewBinder$updateButton$2$onClick$$inlined$doOnEnd$1 keyguardQuickAffordanceViewBinder$updateButton$2$onClick$$inlined$doOnEnd$1 = new KeyguardQuickAffordanceViewBinder$updateButton$2$onClick$$inlined$doOnEnd$1();
        keyguardQuickAffordanceViewBinder$updateButton$2$onClick$$inlined$doOnEnd$1.$view$inlined = imageView2;
        VarHandle.storeStoreFence();
        objectAnimator.addListener(keyguardQuickAffordanceViewBinder$updateButton$2$onClick$$inlined$doOnEnd$1);
        objectAnimator.start();
        this.$hapticsViewModel.onQuickAffordanceClick();
        this.this$0.logger.logQuickAffordanceTapped(this.$viewModel.getConfigKey());
    }
}
