package com.oplus.systemui.qs.base.widget.recyclerview;

import android.util.Log;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimationHolder;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMultiSpringAnimation$endListenerWrapper$1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ OplusMultiSpringAnimation this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        OplusMultiSpringAnimation oplusMultiSpringAnimation = this.this$0;
        if (z) {
            oplusMultiSpringAnimation.animationConfig.clear();
            oplusMultiSpringAnimation.removeUpdateListener();
            COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener = oplusMultiSpringAnimation.endListener;
            if (onAnimationEndListener != null) {
                onAnimationEndListener.onAnimationEnd(cOUIDynamicAnimation, z, f, f2);
                return;
            }
            return;
        }
        if (oplusMultiSpringAnimation.animationConfig.isEmpty()) {
            oplusMultiSpringAnimation.removeUpdateListener();
            COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener2 = oplusMultiSpringAnimation.endListener;
            if (onAnimationEndListener2 != null) {
                onAnimationEndListener2.onAnimationEnd(cOUIDynamicAnimation, z, f, f2);
                return;
            }
            return;
        }
        OplusItemSpringAnimationHolder.AnimationConfig animationConfig = (OplusItemSpringAnimationHolder.AnimationConfig) CollectionsKt__MutableCollectionsKt.removeFirst(oplusMultiSpringAnimation.animationConfig);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusMultiSpringAnimation-->onAnimationEnd, start");
        }
        OplusMultiSpringAnimation.setAnimationParams(oplusMultiSpringAnimation.getSpringAnimation(), animationConfig);
        oplusMultiSpringAnimation.getSpringAnimation().animateToFinalPosition(animationConfig.getFinalPosition());
        oplusMultiSpringAnimation.currentConfig = animationConfig;
    }
}
