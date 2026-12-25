package com.android.systemui.statusbar.phone;

import android.util.Log;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StatusBarKeyguardViewManager$$ExternalSyntheticLambda6 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarKeyguardViewManager f$0;

    public /* synthetic */ StatusBarKeyguardViewManager$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i) {
            case 0:
                if (!zBooleanValue) {
                    Log.d("StatusBarKeyguardViewManager", "canShowAlternateBouncer turned false, maybe try hiding the alternate bouncer if it is already visible");
                    AlternateBouncerInteractor alternateBouncerInteractor = statusBarKeyguardViewManager.mAlternateBouncerInteractor;
                    if (alternateBouncerInteractor.isVisibleState() && !((Boolean) alternateBouncerInteractor.getCanShowAlternateBouncer().getValue()).booleanValue()) {
                        alternateBouncerInteractor.hide();
                        break;
                    }
                }
                break;
            case 1:
                statusBarKeyguardViewManager.notifySecureLockDeviceEnabledChange(zBooleanValue);
                break;
            case 2:
                statusBarKeyguardViewManager.onFullyUnlockedAndReadyToDismissInSecureLockDevice(zBooleanValue);
                break;
            default:
                statusBarKeyguardViewManager.notifySecureLockDeviceBiometricAuthVisibilityChange(zBooleanValue);
                break;
        }
    }
}
