package com.oplus.anim.model.layer;

import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class BaseLayer$$ExternalSyntheticLambda0 implements BaseKeyframeAnimation.AnimationListener {
    public /* synthetic */ BaseLayer f$0;

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void onValueChanged() {
        BaseLayer baseLayer = this.f$0;
        baseLayer.setVisible(baseLayer.inOutAnimation.getFloatValue() == 1.0f);
    }
}
