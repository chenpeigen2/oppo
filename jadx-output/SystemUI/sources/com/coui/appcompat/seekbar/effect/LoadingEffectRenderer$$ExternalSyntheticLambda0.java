package com.coui.appcompat.seekbar.effect;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LoadingEffectRenderer$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LoadingEffectRenderer f$0;

    public /* synthetic */ LoadingEffectRenderer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int i = this.$r8$classId;
        LoadingEffectRenderer loadingEffectRenderer = this.f$0;
        switch (i) {
            case 0:
                LoadingEffectRenderer.$r8$lambda$ipa1pIQEa2Eb32tlOZLnHdHAkkM(loadingEffectRenderer, f);
                break;
            default:
                LoadingEffectRenderer.$r8$lambda$cNPdElIIwS7mksiI23JUx1co4IA(loadingEffectRenderer, f);
                break;
        }
    }
}
