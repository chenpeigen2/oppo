package com.oplus.systemui.qs;

import android.content.Context;
import android.os.Handler;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.oplus.systemui.qs.observer.AutoBrightnessObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AutoBrightnessController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AutoBrightnessController";
    public boolean mAutomatic;
    public volatile int mAutomaticToSet;
    private final Handler mBackgroundHandler;
    private final Context mContext;
    private final Executor mExecutor;
    private final Runnable mSetModeRunnable;
    private final Runnable mUpdateModeRunnable;
    private final UserTracker mUserTracker;
    private final UserTracker.Callback mUserTrackerCallback;
    private final CopyOnWriteArrayList<AutomaticCallback> mCallbacks = new CopyOnWriteArrayList<>();
    private final AutoBrightnessObserver mAutoBrightnessObserver = new AutoBrightnessObserver() { // from class: com.oplus.systemui.qs.AutoBrightnessController$mAutoBrightnessObserver$1
        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            AutoBrightnessController autoBrightnessController = this.this$0;
            autoBrightnessController.mBackgroundHandler.post(autoBrightnessController.mUpdateModeRunnable);
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AutomaticCallback {
        void onAutoBrightnessChanged();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AutoBrightnessController(Context context, UserTracker userTracker, Executor executor, Handler handler) {
        this.mContext = context;
        this.mUserTracker = userTracker;
        this.mExecutor = executor;
        this.mBackgroundHandler = handler;
        AutoBrightnessController$mUserTrackerCallback$1 autoBrightnessController$mUserTrackerCallback$1 = new AutoBrightnessController$mUserTrackerCallback$1();
        autoBrightnessController$mUserTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserTrackerCallback = autoBrightnessController$mUserTrackerCallback$1;
        AutoBrightnessController$mSetModeRunnable$1 autoBrightnessController$mSetModeRunnable$1 = new AutoBrightnessController$mSetModeRunnable$1(1);
        autoBrightnessController$mSetModeRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateModeRunnable = autoBrightnessController$mSetModeRunnable$1;
        AutoBrightnessController$mSetModeRunnable$1 autoBrightnessController$mSetModeRunnable$12 = new AutoBrightnessController$mSetModeRunnable$1(0);
        autoBrightnessController$mSetModeRunnable$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSetModeRunnable = autoBrightnessController$mSetModeRunnable$12;
    }

    public static final void access$notifyChanged(AutoBrightnessController autoBrightnessController) {
        Iterator<AutomaticCallback> it = autoBrightnessController.mCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onAutoBrightnessChanged();
        }
    }

    public final void addCallback(AutomaticCallback automaticCallback) {
        this.mCallbacks.add(automaticCallback);
        this.mBackgroundHandler.post(this.mUpdateModeRunnable);
    }

    public final void removeCallback(AutomaticCallback automaticCallback) {
        this.mCallbacks.remove(automaticCallback);
    }

    public final void setAutoBrightnessOn(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("setAutoBrightnessOn: ", "AutoBrightnessController-->", "SystemUi--QuickSettings", z);
        }
        this.mAutomaticToSet = z ? 1 : 0;
        this.mBackgroundHandler.removeCallbacks(this.mSetModeRunnable);
        this.mBackgroundHandler.post(this.mSetModeRunnable);
    }

    public final void setListening(boolean z) {
        UserTracker userTracker = this.mUserTracker;
        if (z) {
            userTracker.addCallback(this.mUserTrackerCallback, this.mExecutor);
            this.mAutoBrightnessObserver.registerForUserSwitch(this.mContext, -1, false);
        } else {
            userTracker.removeCallback(this.mUserTrackerCallback);
            this.mAutoBrightnessObserver.unregister(this.mContext);
        }
    }
}
