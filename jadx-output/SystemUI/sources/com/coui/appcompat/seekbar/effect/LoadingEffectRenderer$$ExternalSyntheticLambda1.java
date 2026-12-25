package com.coui.appcompat.seekbar.effect;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LoadingEffectRenderer$$ExternalSyntheticLambda1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LoadingEffectRenderer f$0;

    public /* synthetic */ LoadingEffectRenderer$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        int i = this.$r8$classId;
        LoadingEffectRenderer loadingEffectRenderer = this.f$0;
        switch (i) {
            case 0:
                LoadingEffectRenderer.$r8$lambda$F_9v_67Nlwpv4D0_36BOHJk2JGo(loadingEffectRenderer, z);
                break;
            default:
                LoadingEffectRenderer.m8927$r8$lambda$Zp2QF5kVnoi7gJyCCK687FAgj4(loadingEffectRenderer, z);
                break;
        }
    }
}
