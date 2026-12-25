package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.content.Mask;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MaskKeyframeAnimation {
    public List maskAnimations;
    public List masks;
    public List opacityAnimations;

    public List<BaseKeyframeAnimation> getMaskAnimations() {
        return this.maskAnimations;
    }

    public List<Mask> getMasks() {
        return this.masks;
    }

    public List<BaseKeyframeAnimation> getOpacityAnimations() {
        return this.opacityAnimations;
    }
}
