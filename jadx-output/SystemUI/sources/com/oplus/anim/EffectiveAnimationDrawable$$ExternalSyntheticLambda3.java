package com.oplus.anim;

import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.KeyPath;
import com.oplus.anim.value.EffectiveValueCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class EffectiveAnimationDrawable$$ExternalSyntheticLambda3 implements EffectiveAnimationDrawable.LazyCompositionTask {
    public /* synthetic */ EffectiveAnimationDrawable f$0;
    public /* synthetic */ KeyPath f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ EffectiveValueCallback f$3;

    @Override // com.oplus.anim.EffectiveAnimationDrawable.LazyCompositionTask
    public final void run() {
        this.f$0.addValueCallback(this.f$1, this.f$2, this.f$3);
    }
}
