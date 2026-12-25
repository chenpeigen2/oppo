package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.StartOffsetType;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Timestamp {
    public final int durationMillis;
    private final PropertyValuesHolder holder;
    public final int repeatCount;
    private final RepeatMode repeatMode;
    public final int timeMillis;

    public Timestamp(int i, int i2, int i3, RepeatMode repeatMode, PropertyValuesHolder propertyValuesHolder) {
        this.timeMillis = i;
        this.durationMillis = i2;
        this.repeatCount = i3;
        this.repeatMode = repeatMode;
        this.holder = propertyValuesHolder;
    }

    public final FiniteAnimationSpec asAnimationSpec() {
        KeyframesSpec keyframesSpecAsKeyframeSpec;
        PropertyValuesHolder propertyValuesHolder = this.holder;
        boolean z = propertyValuesHolder instanceof PropertyValuesHolderFloat;
        int i = this.durationMillis;
        if (z) {
            keyframesSpecAsKeyframeSpec = ((PropertyValuesHolderFloat) propertyValuesHolder).asKeyframeSpec(i);
        } else {
            if (!(propertyValuesHolder instanceof PropertyValuesHolderColor)) {
                throw new RuntimeException("Unexpected value type: " + this.holder);
            }
            keyframesSpecAsKeyframeSpec = ((PropertyValuesHolderColor) propertyValuesHolder).asKeyframeSpec(i);
        }
        int i2 = this.repeatCount;
        if (i2 == 0) {
            return keyframesSpecAsKeyframeSpec;
        }
        int i3 = i2 == -1 ? Integer.MAX_VALUE : i2 + 1;
        RepeatMode repeatMode = this.repeatMode;
        StartOffsetType.Companion.m108getDelayEo1U57Q();
        return AnimationSpecKt.m98repeatable91I0pcU(i3, keyframesSpecAsKeyframeSpec, repeatMode, 0L);
    }

    public final int getDurationMillis() {
        return this.durationMillis;
    }

    public final PropertyValuesHolder getHolder() {
        return this.holder;
    }

    public final int getRepeatCount() {
        return this.repeatCount;
    }

    public final RepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    public final int getTimeMillis() {
        return this.timeMillis;
    }
}
