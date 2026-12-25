package com.android.systemui.keyguard;

import android.os.RemoteException;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda15 implements Runnable {
    public /* synthetic */ KeyguardViewMediator f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ String f$2;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardViewMediator keyguardViewMediator = this.f$0;
        int i = this.f$1;
        String str = this.f$2;
        try {
            Log.i("KeyguardViewMediator", "disableForUser call flags=" + i + " thread=" + Thread.currentThread().getName());
            keyguardViewMediator.mStatusBarService.disableForUser(i, keyguardViewMediator.mStatusBarDisableToken, keyguardViewMediator.mContext.getPackageName(), keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId());
        } catch (RemoteException e) {
            Log.d("KeyguardViewMediator", str + " " + i, e);
        }
    }
}
