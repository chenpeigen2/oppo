package com.coui.appcompat.seekbar.animation;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StandardAnimationHandler$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StandardAnimationHandler f$0;

    public /* synthetic */ StandardAnimationHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int i = this.$r8$classId;
        StandardAnimationHandler standardAnimationHandler = this.f$0;
        switch (i) {
            case 0:
                StandardAnimationHandler.m8923$r8$lambda$xCbzuyzO1yjY7HgY9yxusuba5Y(standardAnimationHandler, f);
                break;
            default:
                StandardAnimationHandler.$r8$lambda$ZLzuP4tuTwggTsv2W6GLOGtRigQ(standardAnimationHandler, f);
                break;
        }
    }
}
