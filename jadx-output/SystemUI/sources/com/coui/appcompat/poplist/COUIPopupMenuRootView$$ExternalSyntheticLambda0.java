package com.coui.appcompat.poplist;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIPopupMenuRootView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ COUIPopupMenuRootView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.f$0;
        cOUIPopupMenuRootView.mMainAreaDismissRunnablePosted = false;
        if (cOUIPopupMenuRootView.mSubMenuEntered) {
            cOUIPopupMenuRootView.hideSubMenu(true);
        }
    }
}
