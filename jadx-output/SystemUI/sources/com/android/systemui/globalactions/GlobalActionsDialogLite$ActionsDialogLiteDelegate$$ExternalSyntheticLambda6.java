package com.android.systemui.globalactions;

import android.animation.ValueAnimator;
import android.view.Window;
import com.android.systemui.globalactions.GlobalActionsDialogLite;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda6 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ GlobalActionsDialogLite.ActionsDialogLiteDelegate f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Window f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ int f$4;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        GlobalActionsDialogLite.ActionsDialogLiteDelegate actionsDialogLiteDelegate = this.f$0;
        boolean z = this.f$1;
        Window window = this.f$2;
        float f = this.f$3;
        int i = this.f$4;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = z ? fFloatValue : 1.0f - fFloatValue;
        actionsDialogLiteDelegate.mGlobalActionsLayout.setAlpha(f2);
        window.setDimAmount(actionsDialogLiteDelegate.mInitialWindowDimAmount * f2);
        float f3 = z ? (1.0f - fFloatValue) * f : f * fFloatValue;
        if (i == 0) {
            actionsDialogLiteDelegate.mGlobalActionsLayout.setTranslationX(f3);
            return;
        }
        if (i == 1) {
            actionsDialogLiteDelegate.mGlobalActionsLayout.setTranslationY(-f3);
        } else if (i == 2) {
            actionsDialogLiteDelegate.mGlobalActionsLayout.setTranslationX(-f3);
        } else {
            if (i != 3) {
                return;
            }
            actionsDialogLiteDelegate.mGlobalActionsLayout.setTranslationY(f3);
        }
    }
}
