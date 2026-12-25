package com.oplus.anim;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class EffectiveAnimationView$$ExternalSyntheticLambda0 implements EffectiveAnimationListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EffectiveAnimationView f$0;

    public /* synthetic */ EffectiveAnimationView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplus.anim.EffectiveAnimationListener
    public final void onResult(Object obj) {
        int i = this.$r8$classId;
        EffectiveAnimationView effectiveAnimationView = this.f$0;
        switch (i) {
            case 0:
                EffectiveAnimationView.$r8$lambda$AYd7lVGNBdBgFHKRNPz6a41o15I(effectiveAnimationView, (Throwable) obj);
                break;
            default:
                effectiveAnimationView.setComposition((EffectiveAnimationComposition) obj);
                break;
        }
    }
}
