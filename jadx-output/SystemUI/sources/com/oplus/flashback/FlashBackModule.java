package com.oplus.flashback;

import android.app.Application;
import android.os.Handler;
import com.oplus.flashback.base.BgHandlerThread;
import com.oplus.flashback.observer.TaskSwitchObserver;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.utils.LogUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FlashBackModule {
    public static final FlashBackModule INSTANCE = new FlashBackModule();
    public static final String TAG = "FlashBackModule";
    public static boolean featureEnable = false;
    public static boolean isInitSuccess = false;
    public static boolean isTablet = true;

    public final boolean getFeatureEnable() {
        return featureEnable;
    }

    public final void load(Application application, boolean z, int i, boolean z2, boolean z3) {
        LogUtils.i(TAG, "load " + z + ' ' + i + ' ' + z2 + ' ' + z3);
        featureEnable = z;
        if (z) {
            boolean zHasOplusFeature = SettingsUtils.hasOplusFeature("oplus.software.support_fluid_entry");
            LogUtils.i(TAG, "load hasFluidFeature : " + zHasOplusFeature);
            if (!zHasOplusFeature) {
                featureEnable = false;
                LogUtils.i(TAG, "fluid feature disable");
                return;
            }
            isTablet = z3;
            Handler handler = BgHandlerThread.getInstance().getHandler();
            FlashBackModule$$ExternalSyntheticLambda0 flashBackModule$$ExternalSyntheticLambda0 = new FlashBackModule$$ExternalSyntheticLambda0();
            flashBackModule$$ExternalSyntheticLambda0.f$0 = i;
            flashBackModule$$ExternalSyntheticLambda0.f$1 = z2;
            flashBackModule$$ExternalSyntheticLambda0.f$2 = application;
            VarHandle.storeStoreFence();
            handler.post(flashBackModule$$ExternalSyntheticLambda0);
        }
    }

    public final void onTaskStackChanged(Runnable runnable) {
        BgHandlerThread.getInstance().getHandler().post(runnable);
    }

    public final void setInitSuccess(boolean z) {
        isInitSuccess = z;
    }

    public final void onTaskStackChanged(String str, String str2) {
        TaskSwitchObserver.INSTANCE.onTaskStackChanged(str, str2);
    }
}
