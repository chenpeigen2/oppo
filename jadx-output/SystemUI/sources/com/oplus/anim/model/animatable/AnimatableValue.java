package com.oplus.anim.model.animatable;

import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.value.Keyframe;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AnimatableValue {
    BaseKeyframeAnimation createAnimation();

    List<Keyframe> getKeyframes();

    boolean isStatic();
}
