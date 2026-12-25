package com.coui.appcompat.poplist;

import com.coui.appcompat.anim.ability.SubMenuTransitionUnit;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.OnAnimationEndListener;
import com.coui.appcompat.poplist.BasePopupMenuAnimationController;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SmallScreenAnimationController$$ExternalSyntheticLambda0 implements SubMenuTransitionUnit.OnProgressUpdateCallback, OnAnimationEndListener {
    public /* synthetic */ SmallScreenAnimationController f$0;

    @Override // com.coui.appcompat.animation.touchanimation.OnAnimationEndListener
    public void onAnimationEnd(COUIIComposeMotionUnit cOUIIComposeMotionUnit, boolean z, float f, float f2) {
        COUIPopupMenuRootView.OnMenuStateChangedListener onMenuStateChangedListener;
        SmallScreenAnimationController smallScreenAnimationController = this.f$0;
        if (z) {
            BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener2 = smallScreenAnimationController.mMenuStateChangedListener;
            if (onMenuStateChangedListener2 == null || (onMenuStateChangedListener = ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener2).this$0.mMenuStateChangedListener) == null) {
                return;
            }
            ((COUIPopupListWindow.AnonymousClass6) onMenuStateChangedListener).this$0.setSubMenuGroupItemActivation(false);
            return;
        }
        if (f != 0.0f) {
            BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener3 = smallScreenAnimationController.mMenuStateChangedListener;
            if (onMenuStateChangedListener3 != null) {
                ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener3).onSubMenuEntered();
                return;
            }
            return;
        }
        smallScreenAnimationController.mMainMenuSubTranslation = 0.0f;
        smallScreenAnimationController.syncMainMenuEnterPivotFromDomain();
        smallScreenAnimationController.syncPivotToAnimator$1();
        BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener4 = smallScreenAnimationController.mMenuStateChangedListener;
        if (onMenuStateChangedListener4 != null) {
            ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener4).onSubMenuExited();
        }
    }
}
