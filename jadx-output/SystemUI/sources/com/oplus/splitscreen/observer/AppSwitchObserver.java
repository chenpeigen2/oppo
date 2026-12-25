package com.oplus.splitscreen.observer;

import android.content.Context;
import android.util.Log;
import com.oplus.app.OplusAppEnterInfo;
import com.oplus.app.OplusAppExitInfo;
import com.oplus.app.OplusAppSwitchManager;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AppSwitchObserver implements OplusAppSwitchManager.OnAppSwitchObserver {
    public Context mContext;
    public Executor mMainExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class LazyHolder {
        public static final AppSwitchObserver INSTANCE = new AppSwitchObserver();
    }

    public final void onActivityEnter(OplusAppEnterInfo oplusAppEnterInfo) {
    }

    public final void onActivityExit(OplusAppExitInfo oplusAppExitInfo) {
    }

    public final void onAppEnter(OplusAppEnterInfo oplusAppEnterInfo) {
        Executor executor = this.mMainExecutor;
        if (executor == null) {
            Log.e("Split-AppSwitchObserver", "onAppEnter, null executor");
            return;
        }
        AppSwitchObserver$$ExternalSyntheticLambda0 appSwitchObserver$$ExternalSyntheticLambda0 = new AppSwitchObserver$$ExternalSyntheticLambda0();
        appSwitchObserver$$ExternalSyntheticLambda0.f$0 = this;
        appSwitchObserver$$ExternalSyntheticLambda0.f$1 = oplusAppEnterInfo;
        VarHandle.storeStoreFence();
        executor.execute(appSwitchObserver$$ExternalSyntheticLambda0);
    }

    public final void onAppExit(OplusAppExitInfo oplusAppExitInfo) {
        Executor executor = this.mMainExecutor;
        if (executor == null) {
            Log.e("Split-AppSwitchObserver", "onAppExit, null executor");
            return;
        }
        AppSwitchObserver$$ExternalSyntheticLambda1 appSwitchObserver$$ExternalSyntheticLambda1 = new AppSwitchObserver$$ExternalSyntheticLambda1();
        appSwitchObserver$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(appSwitchObserver$$ExternalSyntheticLambda1);
    }
}
