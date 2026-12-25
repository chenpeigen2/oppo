package com.android.systemui.statusbar.policy;

import android.app.IActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.RemoteException;
import android.telephony.TelephonyManager;
import android.util.ArraySet;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ SensitiveNotificationProtectionControllerImpl f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ IActivityManager f$2;
    public /* synthetic */ TelephonyManager f$3;
    public /* synthetic */ Handler f$4;

    @Override // java.lang.Runnable
    public final void run() {
        SensitiveNotificationProtectionControllerImpl sensitiveNotificationProtectionControllerImpl = this.f$0;
        Context context = this.f$1;
        IActivityManager iActivityManager = this.f$2;
        TelephonyManager telephonyManager = this.f$3;
        Handler handler = this.f$4;
        List list = SensitiveNotificationProtectionControllerImpl.SENSITIVE_EXEMPT_PACKAGES;
        ArraySet arraySet = new ArraySet();
        arraySet.add(context.getPackageName());
        try {
            arraySet.addAll(iActivityManager.getBugreportWhitelistedPackages());
            arraySet.addAll(SensitiveNotificationProtectionControllerImpl.SENSITIVE_EXEMPT_PACKAGES);
        } catch (RemoteException e) {
            Log.w("SNPC", "Error adding bug report handlers to exemption, continuing without", e);
        }
        ArraySet arraySet2 = new ArraySet();
        try {
            String emergencyAssistancePackageName = telephonyManager.getEmergencyAssistancePackageName();
            if (emergencyAssistancePackageName != null) {
                arraySet2.add(emergencyAssistancePackageName);
            }
        } catch (IllegalStateException e2) {
            Log.w("SNPC", "Error adding emergency assistance package to exemption", e2);
        }
        SensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda2 sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda2 = new SensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda2();
        sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda2.f$0 = sensitiveNotificationProtectionControllerImpl;
        sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda2.f$1 = arraySet;
        sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda2.f$2 = arraySet2;
        VarHandle.storeStoreFence();
        handler.post(sensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda2);
    }
}
