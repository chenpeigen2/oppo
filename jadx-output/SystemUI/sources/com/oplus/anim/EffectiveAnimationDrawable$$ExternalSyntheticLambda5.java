package com.oplus.anim;

import com.oplus.anim.EffectiveAnimationDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class EffectiveAnimationDrawable$$ExternalSyntheticLambda5 implements EffectiveAnimationDrawable.LazyCompositionTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EffectiveAnimationDrawable f$0;

    @Override // com.oplus.anim.EffectiveAnimationDrawable.LazyCompositionTask
    public final void run() {
        int i = this.$r8$classId;
        EffectiveAnimationDrawable effectiveAnimationDrawable = this.f$0;
        switch (i) {
            case 0:
                effectiveAnimationDrawable.playAnimation();
                break;
            default:
                effectiveAnimationDrawable.resumeAnimation();
                break;
        }
    }
}
