package com.android.keyguard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class EmergencyButtonController$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ EmergencyButtonController f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        EmergencyButtonController emergencyButtonController = this.f$0;
        ((EmergencyButton) emergencyButtonController.mView).updateEmergencyCallButton(this.f$1, emergencyButtonController.getContext().getPackageManager().hasSystemFeature("android.hardware.telephony.calling"), emergencyButtonController.mKeyguardUpdateMonitor.isSimPinSecure(), this.f$2);
    }
}
