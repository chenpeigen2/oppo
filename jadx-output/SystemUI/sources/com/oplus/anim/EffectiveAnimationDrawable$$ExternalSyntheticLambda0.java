package com.oplus.anim;

import com.oplus.anim.EffectiveAnimationDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EffectiveAnimationDrawable$$ExternalSyntheticLambda0 implements EffectiveAnimationDrawable.LazyCompositionTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EffectiveAnimationDrawable f$0;
    public /* synthetic */ String f$1;

    @Override // com.oplus.anim.EffectiveAnimationDrawable.LazyCompositionTask
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.setMaxFrame(this.f$1);
                break;
            case 1:
                this.f$0.setMinAndMaxFrame(this.f$1);
                break;
            default:
                this.f$0.setMinFrame(this.f$1);
                break;
        }
    }
}
