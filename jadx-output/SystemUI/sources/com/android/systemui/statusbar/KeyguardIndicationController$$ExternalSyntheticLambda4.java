package com.android.systemui.statusbar;

import android.app.AlarmManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardIndicationController$$ExternalSyntheticLambda4 implements AlarmManager.OnAlarmListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardIndicationController f$0;

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        int i = this.$r8$classId;
        KeyguardIndicationController keyguardIndicationController = this.f$0;
        switch (i) {
            case 0:
                keyguardIndicationController.hideTransientIndication();
                break;
            default:
                keyguardIndicationController.hideBiometricMessage();
                break;
        }
    }
}
