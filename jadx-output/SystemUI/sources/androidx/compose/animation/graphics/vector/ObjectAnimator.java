package androidx.compose.animation.graphics.vector;

import androidx.collection.MutableScatterMap;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.RepeatMode;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ObjectAnimator extends Animator {
    public final int duration;
    private final List<PropertyValuesHolder> holders;
    public final int repeatCount;
    private final RepeatMode repeatMode;
    public final int startDelay;
    public final int totalDuration;

    /* JADX WARN: Multi-variable type inference failed */
    public ObjectAnimator(int i, int i2, int i3, RepeatMode repeatMode, List<? extends PropertyValuesHolder> list) {
        this.duration = i;
        this.startDelay = i2;
        this.repeatCount = i3;
        this.repeatMode = repeatMode;
        this.holders = list;
        this.totalDuration = i3 == -1 ? Integer.MAX_VALUE : ((i3 + 1) * i) + i2;
    }

    @Override // androidx.compose.animation.graphics.vector.Animator
    public void collectPropertyValues(MutableScatterMap mutableScatterMap, int i, int i2) {
        List<PropertyValuesHolder> list = this.holders;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            PropertyValuesHolder propertyValuesHolder = list.get(i3);
            if (!(propertyValuesHolder instanceof PropertyValuesHolder2D)) {
                boolean z = propertyValuesHolder instanceof PropertyValuesHolderFloat;
                int i4 = this.startDelay;
                if (z) {
                    PropertyValuesHolderFloat propertyValuesHolderFloat = (PropertyValuesHolderFloat) propertyValuesHolder;
                    FloatPropertyValues floatPropertyValues = (FloatPropertyValues) mutableScatterMap.get(propertyValuesHolderFloat.getPropertyName());
                    if (floatPropertyValues == null) {
                        floatPropertyValues = new FloatPropertyValues();
                    }
                    FloatPropertyValues floatPropertyValues2 = floatPropertyValues;
                    floatPropertyValues2.getTimestamps().add(new Timestamp(i4 + i2, this.duration, this.repeatCount, this.repeatMode, propertyValuesHolder));
                    mutableScatterMap.set(propertyValuesHolderFloat.getPropertyName(), floatPropertyValues2);
                } else if (propertyValuesHolder instanceof PropertyValuesHolderColor) {
                    PropertyValuesHolderColor propertyValuesHolderColor = (PropertyValuesHolderColor) propertyValuesHolder;
                    ColorPropertyValues colorPropertyValues = (ColorPropertyValues) mutableScatterMap.get(propertyValuesHolderColor.getPropertyName());
                    if (colorPropertyValues == null) {
                        colorPropertyValues = new ColorPropertyValues();
                    }
                    ColorPropertyValues colorPropertyValues2 = colorPropertyValues;
                    colorPropertyValues2.getTimestamps().add(new Timestamp(i4 + i2, this.duration, this.repeatCount, this.repeatMode, propertyValuesHolder));
                    mutableScatterMap.set(propertyValuesHolderColor.getPropertyName(), colorPropertyValues2);
                } else if (propertyValuesHolder instanceof PropertyValuesHolderPath) {
                    PropertyValuesHolderPath propertyValuesHolderPath = (PropertyValuesHolderPath) propertyValuesHolder;
                    PathPropertyValues pathPropertyValues = (PathPropertyValues) mutableScatterMap.get(propertyValuesHolderPath.getPropertyName());
                    if (pathPropertyValues == null) {
                        pathPropertyValues = new PathPropertyValues();
                    }
                    PathPropertyValues pathPropertyValues2 = pathPropertyValues;
                    pathPropertyValues2.getTimestamps().add(new Timestamp(i4 + i2, this.duration, this.repeatCount, this.repeatMode, propertyValuesHolder));
                    mutableScatterMap.set(propertyValuesHolderPath.getPropertyName(), pathPropertyValues2);
                } else if (!(propertyValuesHolder instanceof PropertyValuesHolderInt)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
            }
        }
    }

    public final RepeatMode component4() {
        return this.repeatMode;
    }

    public final List<PropertyValuesHolder> component5() {
        return this.holders;
    }

    public final ObjectAnimator copy(int i, int i2, int i3, RepeatMode repeatMode, List<? extends PropertyValuesHolder> list) {
        return new ObjectAnimator(i, i2, i3, repeatMode, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ObjectAnimator)) {
            return false;
        }
        ObjectAnimator objectAnimator = (ObjectAnimator) obj;
        return this.duration == objectAnimator.duration && this.startDelay == objectAnimator.startDelay && this.repeatCount == objectAnimator.repeatCount && this.repeatMode == objectAnimator.repeatMode && Intrinsics.areEqual(this.holders, objectAnimator.holders);
    }

    public final int getDuration() {
        return this.duration;
    }

    public final List<PropertyValuesHolder> getHolders() {
        return this.holders;
    }

    public final int getRepeatCount() {
        return this.repeatCount;
    }

    public final RepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    public final int getStartDelay() {
        return this.startDelay;
    }

    @Override // androidx.compose.animation.graphics.vector.Animator
    public int getTotalDuration() {
        return this.totalDuration;
    }

    public final int hashCode() {
        return this.holders.hashCode() + ((this.repeatMode.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.repeatCount, MonoSpline$$ExternalSyntheticOutline0.m(this.startDelay, Integer.hashCode(this.duration) * 31, 31), 31)) * 31);
    }

    public String toString() {
        return "ObjectAnimator(duration=" + this.duration + ", startDelay=" + this.startDelay + ", repeatCount=" + this.repeatCount + ", repeatMode=" + this.repeatMode + ", holders=" + this.holders + ')';
    }
}
