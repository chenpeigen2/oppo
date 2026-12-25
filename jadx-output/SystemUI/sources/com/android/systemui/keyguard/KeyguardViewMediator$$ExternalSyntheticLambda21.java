package com.android.systemui.keyguard;

import android.os.RemoteException;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda21 implements Runnable {
    public /* synthetic */ KeyguardViewMediator f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ String f$3;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardViewMediator keyguardViewMediator = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        String str = this.f$3;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("updateActivityLockScreenState(", ", ", ", ", z, z2);
        sbM.append(str);
        sbM.append(")");
        Log.d("KeyguardViewMediator", sbM.toString());
        if (z) {
            keyguardViewMediator.notifyLockNowCallback();
        }
        try {
            keyguardViewMediator.mActivityTaskManagerService.setLockScreenShown(z, z2);
        } catch (RemoteException unused) {
        }
    }
}
