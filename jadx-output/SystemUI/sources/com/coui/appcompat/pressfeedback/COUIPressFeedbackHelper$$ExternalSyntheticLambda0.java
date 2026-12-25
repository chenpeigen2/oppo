package com.coui.appcompat.pressfeedback;

import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class COUIPressFeedbackHelper$$ExternalSyntheticLambda0 implements COUIComposeMotionAnimator.OnAnimationUpdateCallback {
    public /* synthetic */ COUIPressFeedbackHelper f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator.OnAnimationUpdateCallback
    public final void onAnimationUpdate(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        COUIPressFeedbackHelper cOUIPressFeedbackHelper = this.f$0;
        COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
        float scaleX = touchMotionCollector.getScaleX();
        float scaleY = touchMotionCollector.getScaleY();
        View view = cOUIPressFeedbackHelper.mTarget;
        if (view == null && cOUIPressFeedbackHelper.mCallback == null) {
            scaleX = 1.0f;
            scaleY = 1.0f;
        }
        if (view == null) {
            COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback cOUIPressFeedbackHelperCallback = cOUIPressFeedbackHelper.mCallback;
            if (cOUIPressFeedbackHelperCallback != null) {
                cOUIPressFeedbackHelperCallback.onScaleUpdate(scaleX);
                return;
            }
            return;
        }
        view.setPivotX(view.getWidth() / 2.0f);
        cOUIPressFeedbackHelper.mTarget.setPivotY(r1.getHeight() / 2.0f);
        cOUIPressFeedbackHelper.mTarget.setScaleX(scaleX);
        cOUIPressFeedbackHelper.mTarget.setScaleY(scaleY);
    }
}
