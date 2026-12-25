package com.oplus.systemui.media.output;

import com.oplus.anim.EffectiveAnimationView;
import com.oplus.anim.EffectiveOnCompositionLoadedListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputAdapter$MediaDeviceViewHolder$updateAnimation$1 implements EffectiveOnCompositionLoadedListener {
    public /* synthetic */ EffectiveAnimationView $view;

    @Override // com.oplus.anim.EffectiveOnCompositionLoadedListener
    public final void onCompositionLoaded() {
        EffectiveAnimationView effectiveAnimationView = this.$view;
        effectiveAnimationView.setSpeed(1.0f);
        effectiveAnimationView.playAnimation();
    }
}
