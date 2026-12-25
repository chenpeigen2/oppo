package com.android.keyguard;

import android.os.PowerManager;
import android.os.SystemClock;
import android.view.View;
import com.google.android.msdl.data.model.MSDLToken;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class EmergencyButtonController$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public /* synthetic */ EmergencyButtonController f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EmergencyButtonController emergencyButtonController = this.f$0;
        emergencyButtonController.mMetricsLogger.action(200);
        emergencyButtonController.mMSDLPlayer.playToken(MSDLToken.KEYPRESS_RETURN, null);
        PowerManager powerManager = emergencyButtonController.mPowerManager;
        if (powerManager != null) {
            powerManager.userActivity(SystemClock.uptimeMillis(), true);
        }
        emergencyButtonController.mActivityTaskManager.stopSystemLockTaskMode();
        emergencyButtonController.mShadeController.collapseShade(false);
        Executor executor = emergencyButtonController.mBackgroundExecutor;
        EmergencyButtonController$$ExternalSyntheticLambda0 emergencyButtonController$$ExternalSyntheticLambda0 = new EmergencyButtonController$$ExternalSyntheticLambda0(2);
        emergencyButtonController$$ExternalSyntheticLambda0.f$0 = emergencyButtonController;
        VarHandle.storeStoreFence();
        executor.execute(emergencyButtonController$$ExternalSyntheticLambda0);
    }
}
