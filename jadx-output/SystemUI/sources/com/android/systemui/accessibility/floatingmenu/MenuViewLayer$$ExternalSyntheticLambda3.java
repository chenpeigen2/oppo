package com.android.systemui.accessibility.floatingmenu;

import android.content.Intent;
import android.os.UserHandle;
import android.view.View;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuViewLayer$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public /* synthetic */ MenuViewLayer f$0;
    public /* synthetic */ Intent f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MenuViewLayer menuViewLayer = this.f$0;
        menuViewLayer.getContext().startActivityAsUser(this.f$1, UserHandle.CURRENT);
        Optional optional = menuViewLayer.mEduTooltipView;
        MenuViewLayer$$ExternalSyntheticLambda11 menuViewLayer$$ExternalSyntheticLambda11 = new MenuViewLayer$$ExternalSyntheticLambda11(0);
        menuViewLayer$$ExternalSyntheticLambda11.f$0 = menuViewLayer;
        VarHandle.storeStoreFence();
        optional.ifPresent(menuViewLayer$$ExternalSyntheticLambda11);
    }
}
