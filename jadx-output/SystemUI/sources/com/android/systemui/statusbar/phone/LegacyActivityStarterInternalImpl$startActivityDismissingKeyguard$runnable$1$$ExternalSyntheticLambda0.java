package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.IApplicationThread;
import android.app.ProfilerInfo;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.camera.CameraIntents;
import com.android.systemui.plugins.ActivityStartOptions;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ActivityStartOptions f$0;
    public /* synthetic */ Intent f$1;
    public /* synthetic */ int[] f$2;
    public /* synthetic */ LegacyActivityStarterInternalImpl f$3;
    public /* synthetic */ UserHandle f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        char c;
        ActivityStartOptions activityStartOptions = this.f$0;
        Intent intent = this.f$1;
        int[] iArr = this.f$2;
        LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl = this.f$3;
        UserHandle userHandle = this.f$4;
        ActivityOptions activityOptions = new ActivityOptions((Bundle) obj);
        if (activityStartOptions.getActivityOptions() != null) {
            activityOptions.update(activityStartOptions.getActivityOptions());
        }
        activityOptions.setDismissKeyguardIfInsecure();
        activityOptions.setDisallowEnterPictureInPictureWhileLaunching(activityStartOptions.getDisallowPipWhileLaunching());
        if (CameraIntents.Companion.isInsecureCameraIntent(intent)) {
            activityOptions.setRotationAnimationHint(3);
        }
        if ("android.settings.panel.action.VOLUME".equals(intent.getAction())) {
            activityOptions.setDisallowEnterPictureInPictureWhileLaunching(true);
        }
        intent.collectExtraIntentKeys();
        try {
            str = "LegacyActivityStarterInternalImpl";
            c = 0;
            try {
                iArr[0] = legacyActivityStarterInternalImpl.activityTaskManager.startActivityAsUser((IApplicationThread) null, legacyActivityStarterInternalImpl.getCurrentShadeContext().getBasePackageName(), legacyActivityStarterInternalImpl.getCurrentShadeContext().getAttributionTag(), intent, intent.resolveTypeIfNeeded(legacyActivityStarterInternalImpl.getCurrentShadeContext().getContentResolver()), (IBinder) null, (String) null, 0, 268435456, (ProfilerInfo) null, activityOptions.toBundle(), userHandle.getIdentifier());
            } catch (RemoteException e) {
                e = e;
                Log.w(str, "Unable to start activity", e);
                return Integer.valueOf(iArr[c]);
            } catch (SecurityException e2) {
                e = e2;
                Log.e(str, "SecurityException while starting activity: " + intent.getComponent(), e);
                return Integer.valueOf(iArr[c]);
            }
        } catch (RemoteException e3) {
            e = e3;
            str = "LegacyActivityStarterInternalImpl";
            c = 0;
        } catch (SecurityException e4) {
            e = e4;
            str = "LegacyActivityStarterInternalImpl";
            c = 0;
        }
        return Integer.valueOf(iArr[c]);
    }
}
