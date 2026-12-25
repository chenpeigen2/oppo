package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view;

import android.animation.ValueAnimator;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchBaseContainer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuickLaunchBaseContainer$startLongPressAnim$3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QuickLaunchBaseContainer this$0;

    public /* synthetic */ QuickLaunchBaseContainer$startLongPressAnim$3(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                if (((QuickLaunchContainer) this.this$0).getTouchDownOrMove() && valueAnimator.getAnimatedFraction() >= 0.3f) {
                    ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardVibratorHelper().vibrateShort(49);
                    valueAnimator.removeUpdateListener(this);
                    break;
                }
                break;
            case 1:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                QuickLaunchBaseContainer.Companion companion = QuickLaunchBaseContainer.Companion;
                this.this$0.motionBlur((int) (210.0f * fFloatValue));
                break;
            case 2:
                this.this$0.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 3:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                QuickLaunchBaseContainer.Companion companion2 = QuickLaunchBaseContainer.Companion;
                this.this$0.motionBlur((int) (210.0f * fFloatValue2));
                break;
            case 4:
                this.this$0.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 5:
                float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                QuickLaunchBaseContainer.Companion companion3 = QuickLaunchBaseContainer.Companion;
                this.this$0.motionBlur((int) (210.0f * fFloatValue3));
                break;
            default:
                this.this$0.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
        }
    }
}
