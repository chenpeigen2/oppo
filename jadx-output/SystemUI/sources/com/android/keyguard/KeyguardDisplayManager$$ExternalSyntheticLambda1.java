package com.android.keyguard;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardDisplayManager$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ KeyguardDisplayManager f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        KeyguardDisplayManager keyguardDisplayManager = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        if (keyguardDisplayManager.mShowing) {
            keyguardDisplayManager.hidePresentation(iIntValue);
            keyguardDisplayManager.updateDisplays(true);
        }
    }
}
