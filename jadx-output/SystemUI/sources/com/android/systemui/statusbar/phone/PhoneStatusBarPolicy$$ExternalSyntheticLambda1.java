package com.android.systemui.statusbar.phone;

import android.app.ActivityTaskManager;
import android.os.RemoteException;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class PhoneStatusBarPolicy$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PhoneStatusBarPolicy f$0;

    public /* synthetic */ PhoneStatusBarPolicy$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PhoneStatusBarPolicy phoneStatusBarPolicy = this.f$0;
        switch (i) {
            case 0:
                boolean z = PhoneStatusBarPolicy.DEBUG;
                try {
                    int lastResumedActivityUserId = ActivityTaskManager.getService().getLastResumedActivityUserId();
                    int userStatusBarIconResId = phoneStatusBarPolicy.mUserManager.isProfile(lastResumedActivityUserId) ? phoneStatusBarPolicy.mUserManager.getUserStatusBarIconResId(lastResumedActivityUserId) : 0;
                    Executor executor = phoneStatusBarPolicy.mMainExecutor;
                    PhoneStatusBarPolicy$$ExternalSyntheticLambda2 phoneStatusBarPolicy$$ExternalSyntheticLambda2 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda2();
                    phoneStatusBarPolicy$$ExternalSyntheticLambda2.f$0 = phoneStatusBarPolicy;
                    phoneStatusBarPolicy$$ExternalSyntheticLambda2.f$1 = userStatusBarIconResId;
                    phoneStatusBarPolicy$$ExternalSyntheticLambda2.f$2 = lastResumedActivityUserId;
                    VarHandle.storeStoreFence();
                    executor.execute(phoneStatusBarPolicy$$ExternalSyntheticLambda2);
                    break;
                } catch (RemoteException e) {
                    Log.w("PhoneStatusBarPolicy", "updateProfileIcon: ", e);
                    return;
                }
            default:
                boolean z2 = PhoneStatusBarPolicy.DEBUG;
                phoneStatusBarPolicy.updateVolumeZen();
                break;
        }
    }
}
