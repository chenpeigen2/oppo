package com.oplus.systemui.qs.base.seek;

import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsSliderTouchAnimationDelegate$animationUpdateCallback$1 implements COUIComposeMotionAnimator.OnAnimationUpdateCallback {
    public /* synthetic */ OplusQsSliderTouchAnimationDelegate this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator.OnAnimationUpdateCallback
    public final void onAnimationUpdate(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        OplusQsSliderTouchAnimationDelegate oplusQsSliderTouchAnimationDelegate = this.this$0;
        if (LogUtil.getNormalDebug()) {
            String str = oplusQsSliderTouchAnimationDelegate.tag;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
                float translateX = touchMotionCollector.getTranslateX();
                float translateY = touchMotionCollector.getTranslateY();
                float scaleX = touchMotionCollector.getScaleX();
                float scaleY = touchMotionCollector.getScaleY();
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("OnAnimationUpdateCallback: translationX=", translateX, ", translationY= ", translateY, ", scaleX=");
                sbM.append(scaleX);
                sbM.append(", scaleY=");
                sbM.append(scaleY);
                sbM16m.append(sbM.toString());
                Log.d("SystemUi--QuickSettings", sbM16m.toString());
            }
        }
        Function3 touchAnimationCallback = oplusQsSliderTouchAnimationDelegate.getTouchAnimationCallback();
        if (touchAnimationCallback != null) {
            COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector2 = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
            touchAnimationCallback.invoke(Float.valueOf(touchMotionCollector2.getTranslateY()), Float.valueOf(touchMotionCollector2.getScaleX()), Float.valueOf(touchMotionCollector2.getScaleY()));
        }
    }
}
