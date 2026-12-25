package com.oplus.systemui.statusbar.phone.dynamic;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.oplus.systemui.statusbar.phone.dynamic.icon.OplusStatusBarIconView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DynamicIconAnimationController$hide$dynamicIconDisappear$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DynamicIconAnimationController this$0;

    public /* synthetic */ DynamicIconAnimationController$hide$dynamicIconDisappear$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                OplusStatusBarIconView oplusStatusBarIconView = this.this$0.icon;
                if (oplusStatusBarIconView != null) {
                    oplusStatusBarIconView.setAlpha(fFloatValue);
                }
                TextView textView = this.this$0.textView;
                if (textView != null) {
                    textView.setAlpha(fFloatValue);
                    break;
                }
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                OplusStatusBarIconView oplusStatusBarIconView2 = this.this$0.icon;
                if (oplusStatusBarIconView2 != null) {
                    oplusStatusBarIconView2.setAlpha(fFloatValue2);
                }
                TextView textView2 = this.this$0.textView;
                if (textView2 != null) {
                    textView2.setAlpha(fFloatValue2);
                    break;
                }
                break;
        }
    }
}
