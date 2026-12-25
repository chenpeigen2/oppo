package androidx.compose.animation.core;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FiniteAnimationSpec extends AnimationSpec {
    @Override // androidx.compose.animation.core.AnimationSpec
    /* synthetic */ VectorizedAnimationSpec vectorize(TwoWayConverter twoWayConverter);

    @Override // androidx.compose.animation.core.AnimationSpec
    <V extends AnimationVector> VectorizedFiniteAnimationSpec vectorize(TwoWayConverter twoWayConverter);
}
