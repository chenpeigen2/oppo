package com.android.keyguard;

import android.graphics.drawable.Drawable;
import com.android.keyguard.KeyguardSecurityContainer;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        KeyguardSecurityContainer.UserSwitcherViewMode userSwitcherViewMode = this.f$0;
        KeyguardSecurityContainer keyguardSecurityContainer = userSwitcherViewMode.mView;
        KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda4 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda4 = new KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda4();
        keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda4.f$0 = userSwitcherViewMode;
        keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda4.f$1 = (Drawable) obj;
        VarHandle.storeStoreFence();
        keyguardSecurityContainer.post(keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda4);
    }
}
