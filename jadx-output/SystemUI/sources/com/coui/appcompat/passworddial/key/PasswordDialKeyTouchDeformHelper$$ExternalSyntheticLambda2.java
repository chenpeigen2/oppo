package com.coui.appcompat.passworddial.key;

import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.OnAnimationEndListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class PasswordDialKeyTouchDeformHelper$$ExternalSyntheticLambda2 implements OnAnimationEndListener {
    public /* synthetic */ PasswordDialKeyTouchDeformHelper f$0;

    @Override // com.coui.appcompat.animation.touchanimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIIComposeMotionUnit cOUIIComposeMotionUnit, boolean z, float f, float f2) {
        PasswordDialKeyTouchDeformHelper passwordDialKeyTouchDeformHelper = this.f$0;
        passwordDialKeyTouchDeformHelper.ensureViewPivotCenter();
        if (passwordDialKeyTouchDeformHelper.pointerDown) {
            return;
        }
        passwordDialKeyTouchDeformHelper.dispatchTouchScaleSettledIfReady();
        passwordDialKeyTouchDeformHelper.dispatchTouchMotionLayoutReleasedIfReady();
    }
}
