package com.coui.appcompat.animation.touchanimation;

import android.util.Log;
import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.rt.RtViewWrites;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class COUIViewTouchAnimator$$ExternalSyntheticLambda2 implements COUIComposeMotionAnimator.OnAnimationUpdateCallback {
    public /* synthetic */ COUIViewTouchAnimator f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator.OnAnimationUpdateCallback
    public final void onAnimationUpdate(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        COUIViewTouchAnimator cOUIViewTouchAnimator = this.f$0;
        View view = cOUIViewTouchAnimator.mTarget;
        if (view != null) {
            COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
            RtViewWrites.setScaleXY(view, touchMotionCollector.getScaleX(), touchMotionCollector.getScaleY(), false);
            if (!cOUIViewTouchAnimator.mTranslationCollectorOnly) {
                RtViewWrites.setTranslationXY(cOUIViewTouchAnimator.mTarget, touchMotionCollector.getTranslateX(), touchMotionCollector.getTranslateY(), false);
            }
        }
        if (COUIViewTouchAnimator.DEBUG) {
            StringBuilder sb = new StringBuilder("onAnimationUpdate: getScaleX=");
            COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector2 = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
            sb.append(touchMotionCollector2.getScaleX());
            sb.append(" getScaleY=");
            sb.append(touchMotionCollector2.getScaleY());
            sb.append(" getTranslateX=");
            sb.append(touchMotionCollector2.getTranslateX());
            sb.append(" getTranslateY=");
            sb.append(touchMotionCollector2.getTranslateY());
            Log.d("COUIViewTouchAnimator", sb.toString());
        }
    }
}
