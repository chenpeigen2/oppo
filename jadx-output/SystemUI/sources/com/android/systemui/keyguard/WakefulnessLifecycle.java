package com.android.systemui.keyguard;

import android.app.IWallpaperManager;
import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class WakefulnessLifecycle extends Lifecycle implements Dumpable {
    public final Context mContext;
    public final DisplayMetrics mDisplayMetrics;
    public final SystemClock mSystemClock;
    public final IWallpaperManager mWallpaperManagerService;
    public int mWakefulness = 2;
    public int mLastWakeReason = 0;
    public long mLastWakeTime = -1;
    public Point mLastWakeOriginLocation = null;
    public int mLastSleepReason = 0;
    public Point mLastSleepOriginLocation = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public interface Observer {
        default void onFinishedGoingToSleep() {
        }

        default void onFinishedWakingUp() {
        }

        default void onPostFinishedWakingUp() {
        }

        default void onStartedGoingToSleep() {
        }

        default void onStartedWakingUp() {
        }
    }

    public WakefulnessLifecycle(Context context, IWallpaperManager iWallpaperManager, SystemClock systemClock, DumpManager dumpManager) {
        this.mContext = context;
        this.mDisplayMetrics = context.getResources().getDisplayMetrics();
        this.mWallpaperManagerService = iWallpaperManager;
        this.mSystemClock = systemClock;
        dumpManager.registerDumpable(getClass().getSimpleName(), this);
    }

    private Point getDefaultWakeSleepOrigin() {
        DisplayMetrics displayMetrics = this.mDisplayMetrics;
        return new Point(displayMetrics.widthPixels / 2, displayMetrics.heightPixels);
    }

    private Point getPowerButtonOrigin() {
        return this.mContext.getResources().getConfiguration().orientation == 1 ? new Point(this.mDisplayMetrics.widthPixels, this.mContext.getResources().getDimensionPixelSize(R.dimen.physical_power_button_center_screen_location_y)) : new Point(this.mContext.getResources().getDimensionPixelSize(R.dimen.physical_power_button_center_screen_location_y), this.mDisplayMetrics.heightPixels);
    }

    private void setWakefulness(int i) {
        this.mWakefulness = i;
        TrackTracer.instantForGroup("screen", "wakefulness", i);
    }

    public final void dispatchFinishedGoingToSleep$1() {
        if (getWakefulness() == 0) {
            return;
        }
        setWakefulness(0);
        dispatch(new WakefulnessLifecycle$$ExternalSyntheticLambda1(3));
    }

    public final void dispatchFinishedWakingUp() {
        if (getWakefulness() == 2) {
            return;
        }
        setWakefulness(2);
        dispatch(new WakefulnessLifecycle$$ExternalSyntheticLambda1(1));
        dispatch(new WakefulnessLifecycle$$ExternalSyntheticLambda1(2));
    }

    public final void dispatchStartedGoingToSleep(int i) {
        if (getWakefulness() == 3) {
            return;
        }
        setWakefulness(3);
        this.mLastSleepReason = i;
        this.mLastSleepOriginLocation = null;
        if (i != 4) {
            this.mLastSleepOriginLocation = getDefaultWakeSleepOrigin();
        } else {
            this.mLastSleepOriginLocation = getPowerButtonOrigin();
        }
        WakefulnessLifecycle$$ExternalSyntheticLambda0 wakefulnessLifecycle$$ExternalSyntheticLambda0 = new WakefulnessLifecycle$$ExternalSyntheticLambda0(1);
        wakefulnessLifecycle$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardThreadUtil.postOnBackgroundThread(wakefulnessLifecycle$$ExternalSyntheticLambda0);
        dispatch(new WakefulnessLifecycle$$ExternalSyntheticLambda1(4));
    }

    public final void dispatchStartedWakingUp(int i) {
        if (getWakefulness() == 1) {
            return;
        }
        setWakefulness(1);
        this.mLastWakeReason = i;
        ((SystemClockImpl) this.mSystemClock).getClass();
        this.mLastWakeTime = android.os.SystemClock.uptimeMillis();
        this.mLastWakeOriginLocation = null;
        if (this.mLastWakeReason != 1) {
            this.mLastWakeOriginLocation = getDefaultWakeSleepOrigin();
        } else {
            this.mLastWakeOriginLocation = getPowerButtonOrigin();
        }
        WakefulnessLifecycle$$ExternalSyntheticLambda0 wakefulnessLifecycle$$ExternalSyntheticLambda0 = new WakefulnessLifecycle$$ExternalSyntheticLambda0(0);
        wakefulnessLifecycle$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardThreadUtil.postOnBackgroundThread(wakefulnessLifecycle$$ExternalSyntheticLambda0);
        dispatch(new WakefulnessLifecycle$$ExternalSyntheticLambda1(0));
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("WakefulnessLifecycle:", "  mWakefulness=", printWriter), this.mWakefulness, printWriter);
    }

    public int getLastSleepReason() {
        return this.mLastSleepReason;
    }

    public int getLastWakeReason() {
        return this.mLastWakeReason;
    }

    public long getLastWakeTime() {
        return this.mLastWakeTime;
    }

    public int getWakefulness() {
        return this.mWakefulness;
    }
}
