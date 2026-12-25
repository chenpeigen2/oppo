package com.oplus.anim.model.animatable;

import com.oplus.anim.value.Keyframe;
import java.util.Arrays;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class BaseAnimatableValue implements AnimatableValue {
    public final List keyframes;

    public BaseAnimatableValue(List list) {
        this.keyframes = list;
    }

    @Override // com.oplus.anim.model.animatable.AnimatableValue
    public List<Keyframe> getKeyframes() {
        return this.keyframes;
    }

    @Override // com.oplus.anim.model.animatable.AnimatableValue
    public final boolean isStatic() {
        return this.keyframes.isEmpty() || (this.keyframes.size() == 1 && ((Keyframe) this.keyframes.get(0)).isStatic());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.keyframes.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.keyframes.toArray()));
        }
        return sb.toString();
    }
}
