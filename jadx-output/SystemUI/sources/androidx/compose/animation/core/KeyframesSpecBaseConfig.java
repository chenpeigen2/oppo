package androidx.compose.animation.core;

import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class KeyframesSpecBaseConfig {
    public int delayMillis;
    public int durationMillis = 300;
    private final MutableIntObjectMap keyframes = IntObjectMapKt.mutableIntObjectMapOf();

    public KeyframeBaseEntity at(Object obj, int i) {
        KeyframeBaseEntity keyframeBaseEntityCreateEntityFor$animation_core = createEntityFor$animation_core(obj);
        this.keyframes.set(i, keyframeBaseEntityCreateEntityFor$animation_core);
        return keyframeBaseEntityCreateEntityFor$animation_core;
    }

    public KeyframeBaseEntity atFraction(Object obj, float f) {
        return at(obj, Math.round(this.durationMillis * f));
    }

    public abstract KeyframeBaseEntity createEntityFor$animation_core(Object obj);

    public final int getDelayMillis() {
        return this.delayMillis;
    }

    public final int getDurationMillis() {
        return this.durationMillis;
    }

    public final MutableIntObjectMap getKeyframes$animation_core() {
        return this.keyframes;
    }

    public final void setDelayMillis(int i) {
        this.delayMillis = i;
    }

    public final void setDurationMillis(int i) {
        this.durationMillis = i;
    }

    public final KeyframeBaseEntity using(KeyframeBaseEntity keyframeBaseEntity, Easing easing) {
        keyframeBaseEntity.setEasing$animation_core(easing);
        return keyframeBaseEntity;
    }
}
