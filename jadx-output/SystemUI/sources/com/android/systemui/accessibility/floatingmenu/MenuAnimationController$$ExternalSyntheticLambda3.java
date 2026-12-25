package com.android.systemui.accessibility.floatingmenu;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuAnimationController$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ MenuAnimationController f$0;
    public /* synthetic */ float f$1;

    @Override // java.lang.Runnable
    public final void run() {
        MenuAnimationController menuAnimationController = this.f$0;
        float f = this.f$1;
        MenuView menuView = menuAnimationController.mMenuView;
        if (!menuAnimationController.mIsFadeEffectEnabled) {
            f = 1.0f;
        }
        menuView.setAlpha(f);
    }
}
