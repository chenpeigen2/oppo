package com.coui.appcompat.passworddial;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.passworddial.COUIPasswordDial;
import com.coui.appcompat.passworddial.key.PasswordDialIconKeyView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class COUIPasswordDial$$ExternalSyntheticLambda1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ PasswordDialIconKeyView f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        PasswordDialIconKeyView passwordDialIconKeyView = this.f$0;
        COUIPasswordDial.Companion companion = COUIPasswordDial.Companion;
        passwordDialIconKeyView.setAlpha(f);
    }
}
