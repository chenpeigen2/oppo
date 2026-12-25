package com.android.systemui.keyguard;

import com.android.app.tracing.coroutines.TrackTracer;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ScreenLifecycle extends Lifecycle implements Dumpable {
    public int mScreenState = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public interface Observer {
        default void onScreenTurnedOff() {
        }

        default void onScreenTurnedOn() {
        }

        default void onScreenTurningOff() {
        }

        default void onScreenTurningOn() {
        }
    }

    public ScreenLifecycle(DumpManager dumpManager) {
        dumpManager.registerDumpable(getClass().getSimpleName(), this);
    }

    private void setScreenState(int i) {
        this.mScreenState = i;
        TrackTracer.instantForGroup("screen", "screenState", i);
    }

    public final void dispatchScreenTurnedOff() {
        setScreenState(0);
        dispatch(new ScreenLifecycle$$ExternalSyntheticLambda0(3));
    }

    public final void dispatchScreenTurnedOn() {
        setScreenState(2);
        dispatch(new ScreenLifecycle$$ExternalSyntheticLambda0(0));
    }

    public final void dispatchScreenTurningOff() {
        setScreenState(3);
        dispatch(new ScreenLifecycle$$ExternalSyntheticLambda0(2));
    }

    public final void dispatchScreenTurningOn() {
        setScreenState(1);
        dispatch(new ScreenLifecycle$$ExternalSyntheticLambda0(1));
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("ScreenLifecycle:", "  mScreenState=", printWriter), this.mScreenState, printWriter);
    }

    public int getScreenState() {
        return this.mScreenState;
    }
}
