package androidx.compose.animation.core;

import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import kotlin.Deprecated;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyframesSpec implements DurationBasedAnimationSpec {
    private final KeyframesSpecConfig config;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeyframeEntity extends KeyframeBaseEntity {
        public int arcMode;

        /* JADX WARN: Illegal instructions before constructor call */
        public KeyframeEntity(Object obj) {
            Easing linearEasing = EasingKt.getLinearEasing();
            int iM101getArcLinear9TMq4 = ArcMode.Companion.m101getArcLinear9TMq4();
            super(obj, linearEasing);
            this.arcMode = iM101getArcLinear9TMq4;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof KeyframeEntity)) {
                return false;
            }
            KeyframeEntity keyframeEntity = (KeyframeEntity) obj;
            return Intrinsics.areEqual(keyframeEntity.getValue$animation_core(), getValue$animation_core()) && Intrinsics.areEqual(keyframeEntity.getEasing$animation_core(), getEasing$animation_core()) && keyframeEntity.arcMode == this.arcMode;
        }

        /* renamed from: getArcMode--9T-Mq4$animation_core, reason: not valid java name */
        public final int m103getArcMode9TMq4$animation_core() {
            return this.arcMode;
        }

        public final int hashCode() {
            Object value$animation_core = getValue$animation_core();
            return getEasing$animation_core().hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.arcMode, (value$animation_core != null ? value$animation_core.hashCode() : 0) * 31, 31);
        }

        /* renamed from: setArcMode-Rur9ykg$animation_core, reason: not valid java name */
        public final void m104setArcModeRur9ykg$animation_core(int i) {
            this.arcMode = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeyframesSpecConfig extends KeyframesSpecBaseConfig {
        @Override // androidx.compose.animation.core.KeyframesSpecBaseConfig
        public KeyframeEntity at(Object obj, int i) {
            KeyframeEntity keyframeEntity = new KeyframeEntity(obj);
            getKeyframes$animation_core().set(i, keyframeEntity);
            return keyframeEntity;
        }

        @Override // androidx.compose.animation.core.KeyframesSpecBaseConfig
        public KeyframeEntity atFraction(Object obj, float f) {
            return at(obj, Math.round(getDurationMillis() * f));
        }

        @Override // androidx.compose.animation.core.KeyframesSpecBaseConfig
        public KeyframeEntity createEntityFor$animation_core(Object obj) {
            return new KeyframeEntity(obj);
        }

        /* renamed from: using-ngzHuyU, reason: not valid java name */
        public final KeyframeEntity m105usingngzHuyU(KeyframeEntity keyframeEntity, int i) {
            keyframeEntity.m104setArcModeRur9ykg$animation_core(i);
            return keyframeEntity;
        }

        @Deprecated
        public final void with(KeyframeEntity keyframeEntity, Easing easing) {
            keyframeEntity.setEasing$animation_core(easing);
        }
    }

    public KeyframesSpec(KeyframesSpecConfig keyframesSpecConfig) {
        this.config = keyframesSpecConfig;
    }

    public final KeyframesSpecConfig getConfig() {
        return this.config;
    }

    @Override // androidx.compose.animation.core.DurationBasedAnimationSpec, androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public <V extends AnimationVector> VectorizedKeyframesSpec vectorize(TwoWayConverter twoWayConverter) {
        long[] jArr;
        long[] jArr2;
        int i;
        MutableIntList mutableIntList = new MutableIntList(this.config.getKeyframes$animation_core().getSize() + 2);
        MutableIntObjectMap mutableIntObjectMap = new MutableIntObjectMap(this.config.getKeyframes$animation_core().getSize());
        MutableIntObjectMap keyframes$animation_core = this.config.getKeyframes$animation_core();
        int[] iArr = keyframes$animation_core.keys;
        Object[] objArr = keyframes$animation_core.values;
        long[] jArr3 = keyframes$animation_core.metadata;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr3[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr[i6];
                            KeyframeEntity keyframeEntity = (KeyframeEntity) objArr[i6];
                            mutableIntList.add(i7);
                            i = i3;
                            jArr2 = jArr3;
                            mutableIntObjectMap.set(i7, new VectorizedKeyframeSpecElementInfo((AnimationVector) twoWayConverter.getConvertToVector().invoke(keyframeEntity.getValue$animation_core()), keyframeEntity.getEasing$animation_core(), keyframeEntity.m103getArcMode9TMq4$animation_core()));
                        } else {
                            jArr2 = jArr3;
                            i = i3;
                        }
                        j >>= i;
                        i5++;
                        i3 = i;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                jArr3 = jArr;
            }
        }
        if (!this.config.getKeyframes$animation_core().containsKey(0)) {
            mutableIntList.add();
        }
        if (!this.config.getKeyframes$animation_core().containsKey(this.config.getDurationMillis())) {
            mutableIntList.add(this.config.getDurationMillis());
        }
        int i8 = mutableIntList._size;
        if (i8 != 0) {
            ArraysKt___ArraysJvmKt.sort(mutableIntList.content, 0, i8);
        }
        return new VectorizedKeyframesSpec(mutableIntList, mutableIntObjectMap, this.config.getDurationMillis(), this.config.getDelayMillis(), EasingKt.getLinearEasing(), ArcMode.Companion.m101getArcLinear9TMq4());
    }
}
