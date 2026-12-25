package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.util.Log;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.plugins.ActivityStarter;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class StatusBarRemoteInputCallbackEx {
    public void showBouncer(ActivityStarter activityStarter, Context context, StatusBarKeyguardViewManager statusBarKeyguardViewManager, Function0 function0) {
        if (statusBarKeyguardViewManager != null) {
            AlternateBouncerInteractor alternateBouncerInteractor = statusBarKeyguardViewManager.mAlternateBouncerInteractor;
            if (!((Boolean) alternateBouncerInteractor.getCanShowAlternateBouncer().getValue()).booleanValue()) {
                statusBarKeyguardViewManager.showPrimaryBouncer("StatusBarRemoteInputCallback#onLockedRemoteInput", true);
                return;
            }
            Log.d("StatusBarKeyguardViewManager", "showBouncer:alternateBouncer.forceShow()");
            alternateBouncerInteractor.forceShow();
            statusBarKeyguardViewManager.updateAlternateBouncerShowing(alternateBouncerInteractor.isVisibleState());
        }
    }
}
