package androidx.core.animation;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface Keyframes extends Cloneable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface FloatKeyframes extends Keyframes {
        @Override // androidx.core.animation.Keyframes
        /* synthetic */ List getKeyframes();

        /* synthetic */ Class getType();

        @Override // androidx.core.animation.Keyframes
        /* synthetic */ void setEvaluator(TypeEvaluator typeEvaluator);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface IntKeyframes extends Keyframes {
        @Override // androidx.core.animation.Keyframes
        /* synthetic */ List getKeyframes();

        @Override // androidx.core.animation.Keyframes, androidx.core.animation.Keyframes.FloatKeyframes
        /* synthetic */ Class getType();

        @Override // androidx.core.animation.Keyframes
        /* synthetic */ void setEvaluator(TypeEvaluator typeEvaluator);
    }

    Keyframes clone();

    List<Keyframe> getKeyframes();

    Class<?> getType();

    Object getValue(float f);

    void setEvaluator(TypeEvaluator typeEvaluator);
}
