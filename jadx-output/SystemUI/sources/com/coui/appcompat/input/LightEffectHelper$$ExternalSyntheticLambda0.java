package com.coui.appcompat.input;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.input.LightEffectHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LightEffectHelper$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LightEffectHelper f$0;

    public /* synthetic */ LightEffectHelper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int i = this.$r8$classId;
        LightEffectHelper lightEffectHelper = this.f$0;
        switch (i) {
            case 0:
                lightEffectHelper.mInnerLightAlpha = f;
                LightEffectHelper.LightEffectHelperCallback lightEffectHelperCallback = lightEffectHelper.mCallback;
                if (lightEffectHelperCallback != null) {
                    ((COUILockScreenPwdInputLayout.AnonymousClass2) lightEffectHelperCallback).this$0.mLightEffectAlpha = f;
                }
                lightEffectHelper.mTargetView.invalidate();
                break;
            default:
                lightEffectHelper.mOuterLightAlpha = f;
                lightEffectHelper.mTargetView.invalidate();
                break;
        }
    }
}
