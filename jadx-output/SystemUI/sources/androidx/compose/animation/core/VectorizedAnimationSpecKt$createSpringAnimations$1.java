package androidx.compose.animation.core;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VectorizedAnimationSpecKt$createSpringAnimations$1 implements Animations {
    public final /* synthetic */ int $r8$classId;
    public Object anims;

    @Override // androidx.compose.animation.core.Animations
    public final FloatAnimationSpec get(int i) {
        switch (this.$r8$classId) {
            case 0:
                return ((FloatSpringSpec[]) this.anims)[i];
            default:
                return (FloatSpringSpec) this.anims;
        }
    }
}
