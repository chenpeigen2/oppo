package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.KeyframesSpec;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PropertyValuesHolderFloat extends PropertyValuesHolder1D {
    private final List<Keyframe> animatorKeyframes;

    public PropertyValuesHolderFloat(String str, List<Keyframe> list) {
        super(str);
        this.animatorKeyframes = list;
    }

    public final KeyframesSpec asKeyframeSpec(int i) {
        PropertyValuesHolderFloat$$ExternalSyntheticLambda0 propertyValuesHolderFloat$$ExternalSyntheticLambda0 = new PropertyValuesHolderFloat$$ExternalSyntheticLambda0();
        propertyValuesHolderFloat$$ExternalSyntheticLambda0.f$0 = i;
        propertyValuesHolderFloat$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return AnimationSpecKt.keyframes(propertyValuesHolderFloat$$ExternalSyntheticLambda0);
    }

    @Override // androidx.compose.animation.graphics.vector.PropertyValuesHolder1D
    public List<Keyframe> getAnimatorKeyframes() {
        return this.animatorKeyframes;
    }
}
