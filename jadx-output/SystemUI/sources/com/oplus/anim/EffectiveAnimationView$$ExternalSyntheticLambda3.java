package com.oplus.anim;

import android.content.Context;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EffectiveAnimationView$$ExternalSyntheticLambda3 implements Callable {
    public /* synthetic */ EffectiveAnimationView f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        EffectiveAnimationView effectiveAnimationView = this.f$0;
        int i = this.f$1;
        if (!effectiveAnimationView.cacheComposition) {
            return EffectiveCompositionFactory.fromRawResSync(effectiveAnimationView.getContext(), i, null);
        }
        Context context = effectiveAnimationView.getContext();
        return EffectiveCompositionFactory.fromRawResSync(context, i, EffectiveCompositionFactory.rawResCacheKey(i, context));
    }
}
