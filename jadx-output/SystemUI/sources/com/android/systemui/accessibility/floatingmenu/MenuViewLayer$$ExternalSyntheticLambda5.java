package com.android.systemui.accessibility.floatingmenu;

import android.graphics.PointF;
import android.graphics.Rect;
import androidx.lifecycle.Observer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuViewLayer$$ExternalSyntheticLambda5 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MenuViewLayer f$0;

    public /* synthetic */ MenuViewLayer$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.$r8$classId;
        MenuViewLayer menuViewLayer = this.f$0;
        switch (i) {
            case 0:
                menuViewLayer.mShouldShowDockTooltip = !((Boolean) obj).booleanValue();
                break;
            case 1:
                MenuViewLayer.m5440$r8$lambda$_8a3GjMsPEVxDMzbacNAbGLnA(menuViewLayer, ((Boolean) obj).booleanValue());
                break;
            default:
                MenuPosition menuPosition = (MenuPosition) obj;
                if (menuPosition != null) {
                    int iOrdinal = menuPosition.ordinal();
                    if (iOrdinal == 0) {
                        MenuAnimationController menuAnimationController = menuViewLayer.mMenuAnimationController;
                        MenuView menuView = menuAnimationController.mMenuView;
                        menuView.updateMenuMoveToTucked(false);
                        Rect menuDraggableBounds = menuView.getMenuDraggableBounds();
                        menuAnimationController.moveAndPersistPosition(new PointF(menuDraggableBounds.left, menuDraggableBounds.top));
                        break;
                    } else if (iOrdinal == 1) {
                        MenuAnimationController menuAnimationController2 = menuViewLayer.mMenuAnimationController;
                        MenuView menuView2 = menuAnimationController2.mMenuView;
                        menuView2.updateMenuMoveToTucked(false);
                        Rect menuDraggableBounds2 = menuView2.getMenuDraggableBounds();
                        menuAnimationController2.moveAndPersistPosition(new PointF(menuDraggableBounds2.right, menuDraggableBounds2.top));
                        break;
                    } else if (iOrdinal == 2) {
                        MenuAnimationController menuAnimationController3 = menuViewLayer.mMenuAnimationController;
                        MenuView menuView3 = menuAnimationController3.mMenuView;
                        menuView3.updateMenuMoveToTucked(false);
                        Rect menuDraggableBounds3 = menuView3.getMenuDraggableBounds();
                        menuAnimationController3.moveAndPersistPosition(new PointF(menuDraggableBounds3.left, menuDraggableBounds3.bottom));
                        break;
                    } else if (iOrdinal == 3) {
                        MenuAnimationController menuAnimationController4 = menuViewLayer.mMenuAnimationController;
                        MenuView menuView4 = menuAnimationController4.mMenuView;
                        menuView4.updateMenuMoveToTucked(false);
                        Rect menuDraggableBounds4 = menuView4.getMenuDraggableBounds();
                        menuAnimationController4.moveAndPersistPosition(new PointF(menuDraggableBounds4.right, menuDraggableBounds4.bottom));
                        break;
                    }
                }
                break;
        }
    }
}
