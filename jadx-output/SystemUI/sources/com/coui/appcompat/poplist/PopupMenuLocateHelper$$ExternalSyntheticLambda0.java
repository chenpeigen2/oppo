package com.coui.appcompat.poplist;

import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PopupMenuLocateHelper$$ExternalSyntheticLambda0 implements PopupMenuControlRule {
    public /* synthetic */ PopupMenuLocateHelper f$0;

    @Override // com.coui.appcompat.poplist.PopupMenuControlRule
    public final void operation(PopupMenuDomain popupMenuDomain) {
        PopupMenuLocateHelper popupMenuLocateHelper = this.f$0;
        popupMenuDomain.getClass();
        int iMin = Math.min(Math.max(popupMenuLocateHelper.mAvailableBounds.left, popupMenuDomain.mMainMenu.left), popupMenuLocateHelper.mAvailableBounds.right - popupMenuDomain.mMainMenu.width());
        int iMin2 = Math.min(Math.max(popupMenuLocateHelper.mAvailableBounds.top, popupMenuDomain.mMainMenu.top), popupMenuLocateHelper.mAvailableBounds.bottom - popupMenuDomain.mMainMenu.height());
        Rect rect = popupMenuDomain.mMainMenu;
        rect.set(iMin, iMin2, rect.width() + iMin, popupMenuDomain.mMainMenu.height() + iMin2);
    }
}
