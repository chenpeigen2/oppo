package com.android.keyguard;

import android.app.Presentation;
import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardDisplayManager$$ExternalSyntheticLambda3 implements DialogInterface.OnDismissListener {
    public /* synthetic */ KeyguardDisplayManager f$0;
    public /* synthetic */ Presentation f$1;
    public /* synthetic */ int f$2;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        KeyguardDisplayManager keyguardDisplayManager = this.f$0;
        Presentation presentation = this.f$1;
        int i = this.f$2;
        if (presentation.equals(keyguardDisplayManager.mPresentations.get(i))) {
            keyguardDisplayManager.mPresentations.remove(i);
        }
    }
}
