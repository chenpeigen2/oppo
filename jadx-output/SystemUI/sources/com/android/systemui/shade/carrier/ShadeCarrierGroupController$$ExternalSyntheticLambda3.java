package com.android.systemui.shade.carrier;

import android.content.Intent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ShadeCarrierGroupController$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public /* synthetic */ ShadeCarrierGroupController f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ShadeCarrierGroupController shadeCarrierGroupController = this.f$0;
        if (view.isVisibleToUser()) {
            shadeCarrierGroupController.mActivityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.WIRELESS_SETTINGS"), 0);
        }
    }
}
