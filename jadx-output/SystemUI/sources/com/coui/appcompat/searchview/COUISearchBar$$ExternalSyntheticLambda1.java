package com.coui.appcompat.searchview;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUISearchBar$$ExternalSyntheticLambda1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ COUISearchBar f$0;

    public /* synthetic */ COUISearchBar$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        int i = this.$r8$classId;
        COUISearchBar cOUISearchBar = this.f$0;
        switch (i) {
            case 0:
                cOUISearchBar.mLastStateAnimEndValue = f;
                cOUISearchBar.mStateAnimEnded = true;
                cOUISearchBar.checkAllStateAnimationsEnded();
                break;
            case 1:
                COUISearchBar.m8922$r8$lambda$mA1t2V8z87LzP0l6C2KMRsUfyc(cOUISearchBar, f);
                break;
            case 2:
                COUISearchBar.m8921$r8$lambda$F0AWWp7JHDB72u1idYzv82t9EE(cOUISearchBar);
                break;
            case 3:
                cOUISearchBar.mFunBtnAnimEnded = true;
                cOUISearchBar.checkAllStateAnimationsEnded();
                break;
            default:
                cOUISearchBar.mOuterBtnAnimEnded = true;
                cOUISearchBar.checkAllStateAnimationsEnded();
                break;
        }
    }
}
