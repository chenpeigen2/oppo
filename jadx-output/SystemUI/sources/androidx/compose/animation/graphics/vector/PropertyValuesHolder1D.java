package androidx.compose.animation.graphics.vector;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PropertyValuesHolder1D extends PropertyValuesHolder {
    private final String propertyName;

    public PropertyValuesHolder1D(String str) {
        this.propertyName = str;
    }

    public abstract List<Keyframe> getAnimatorKeyframes();

    public final String getPropertyName() {
        return this.propertyName;
    }
}
