package androidx.compose.animation.graphics.vector;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PropertyValuesHolderInt extends PropertyValuesHolder1D {
    private final List<Keyframe> animatorKeyframes;

    public PropertyValuesHolderInt(String str, List<Keyframe> list) {
        super(str);
        this.animatorKeyframes = list;
    }

    @Override // androidx.compose.animation.graphics.vector.PropertyValuesHolder1D
    public List<Keyframe> getAnimatorKeyframes() {
        return this.animatorKeyframes;
    }
}
