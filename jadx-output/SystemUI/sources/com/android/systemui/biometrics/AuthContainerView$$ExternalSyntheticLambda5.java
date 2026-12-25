package com.android.systemui.biometrics;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AuthContainerView$$ExternalSyntheticLambda5 implements DialogInterface.OnDismissListener {
    public /* synthetic */ AuthContainerView f$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f$0.animateAway(5, true);
    }
}
