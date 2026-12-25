package com.android.systemui.flags;

import android.os.PowerManager;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RestartDozeListener {
    public static final Companion Companion = new Companion();
    private static final String RESTART_SLEEP_KEY = "restart_nap_after_start";
    private final DelayableExecutor bgExecutor;
    public boolean inited;
    private final StatusBarStateController.StateListener listener;
    private final PowerManager powerManager;
    private final SecureSettings settings;
    private final StatusBarStateController statusBarStateController;
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        @VisibleForTesting
        public static /* synthetic */ void getRESTART_SLEEP_KEY$annotations() {
        }

        public final String getRESTART_SLEEP_KEY() {
            return RestartDozeListener.RESTART_SLEEP_KEY;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.flags.RestartDozeListener$maybeRestartSleep$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ RestartDozeListener this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.settings.getBool(RestartDozeListener.Companion.getRESTART_SLEEP_KEY(), false)) {
                if (this.this$0.settings.getBool("is_silent_reboot", false)) {
                    Log.i("RestartDozeListener", "silent reboot, ignore");
                    return;
                }
                Log.d("RestartDozeListener", "Restarting sleep state");
                PowerManager powerManager = this.this$0.powerManager;
                ((SystemClockImpl) this.this$0.systemClock).getClass();
                powerManager.wakeUp(android.os.SystemClock.uptimeMillis(), 2, "RestartDozeListener");
                PowerManager powerManager2 = this.this$0.powerManager;
                ((SystemClockImpl) this.this$0.systemClock).getClass();
                powerManager2.goToSleep(android.os.SystemClock.uptimeMillis());
            }
        }
    }

    public RestartDozeListener(SecureSettings secureSettings, StatusBarStateController statusBarStateController, PowerManager powerManager, SystemClock systemClock, DelayableExecutor delayableExecutor) {
        this.settings = secureSettings;
        this.statusBarStateController = statusBarStateController;
        this.powerManager = powerManager;
        this.systemClock = systemClock;
        this.bgExecutor = delayableExecutor;
        RestartDozeListener$listener$1 restartDozeListener$listener$1 = new RestartDozeListener$listener$1();
        restartDozeListener$listener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.listener = restartDozeListener$listener$1;
    }

    public static final void access$storeSleepState(RestartDozeListener restartDozeListener, boolean z) {
        DelayableExecutor delayableExecutor = restartDozeListener.bgExecutor;
        RestartDozeListener$storeSleepState$1 restartDozeListener$storeSleepState$1 = new RestartDozeListener$storeSleepState$1();
        restartDozeListener$storeSleepState$1.this$0 = restartDozeListener;
        restartDozeListener$storeSleepState$1.$sleeping = z;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(restartDozeListener$storeSleepState$1);
    }

    public final DelayableExecutor getBgExecutor() {
        return this.bgExecutor;
    }

    public final StatusBarStateController.StateListener getListener() {
        return this.listener;
    }

    public final void init() {
        if (this.inited) {
            return;
        }
        this.inited = true;
        this.statusBarStateController.addCallback(this.listener);
    }

    public final void maybeRestartSleep() {
        DelayableExecutor delayableExecutor = this.bgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        delayableExecutor.executeDelayed(anonymousClass1, 1000L);
    }
}
