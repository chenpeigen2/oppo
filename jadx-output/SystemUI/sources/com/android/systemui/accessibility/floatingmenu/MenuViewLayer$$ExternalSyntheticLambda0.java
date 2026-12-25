package com.android.systemui.accessibility.floatingmenu;

import java.lang.invoke.VarHandle;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuViewLayer$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MenuViewLayer f$0;

    public /* synthetic */ MenuViewLayer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        MenuViewLayer menuViewLayer = this.f$0;
        switch (i) {
            case 0:
                menuViewLayer.mMenuView.setVisibility(8);
                break;
            case 1:
                menuViewLayer.mShouldLoopDockDemo = false;
                break;
            case 2:
                Optional optional = menuViewLayer.mEduTooltipView;
                MenuViewLayer$$ExternalSyntheticLambda11 menuViewLayer$$ExternalSyntheticLambda11 = new MenuViewLayer$$ExternalSyntheticLambda11(0);
                menuViewLayer$$ExternalSyntheticLambda11.f$0 = menuViewLayer;
                VarHandle.storeStoreFence();
                optional.ifPresent(menuViewLayer$$ExternalSyntheticLambda11);
                break;
            case 3:
                menuViewLayer.mMenuView.setVisibility(8);
                break;
            default:
                MenuViewLayer.$r8$lambda$hJVOPKG3uKij0Zkewl6JRXHaXWw(menuViewLayer);
                break;
        }
    }
}
