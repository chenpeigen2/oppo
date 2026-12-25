package com.oplus.drs.statistics.record;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.oplus.drs.statistics.storage.PreferenceHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    public boolean hasInit;
    public int mActivityCount;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Holder {
        public static final AppLifecycleCallbacks INSTANCE;

        static {
            AppLifecycleCallbacks appLifecycleCallbacks = new AppLifecycleCallbacks();
            appLifecycleCallbacks.mActivityCount = 0;
            INSTANCE = appLifecycleCallbacks;
        }
    }

    public static AppLifecycleCallbacks getInstance() {
        return Holder.INSTANCE;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (this.mActivityCount == 1) {
            StatIdManager statIdManager = StatIdManager.getInstance();
            activity.getApplicationContext();
            statIdManager.refreshAppSessionIdIfNeed();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.mActivityCount++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i = this.mActivityCount - 1;
        this.mActivityCount = i;
        if (i == 0) {
            StatIdManager statIdManager = StatIdManager.getInstance();
            activity.getApplicationContext();
            statIdManager.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            statIdManager.mExitAppTime = jCurrentTimeMillis;
            PreferenceHandler.sMemoryPref.mMemoryPref.put("AppExitTime", String.valueOf(jCurrentTimeMillis));
        }
    }
}
