package com.android.systemui.shade;

import android.graphics.Point;
import android.hardware.display.AmbientDisplayConfiguration;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dock.DockManager;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.DozeInteractor;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.tuner.TunerService;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PulsingGestureListener extends GestureDetector.SimpleOnGestureListener implements Dumpable {
    private final AmbientDisplayConfiguration ambientDisplayConfiguration;
    private final DockManager dockManager;
    public boolean doubleTapEnabled;
    private final DozeInteractor dozeInteractor;
    private final FalsingManager falsingManager;
    private final PowerInteractor powerInteractor;
    private final ShadeLogger shadeLogger;
    public boolean singleTapEnabled;
    private final StatusBarStateController statusBarStateController;

    public PulsingGestureListener(FalsingManager falsingManager, DockManager dockManager, PowerInteractor powerInteractor, AmbientDisplayConfiguration ambientDisplayConfiguration, StatusBarStateController statusBarStateController, ShadeLogger shadeLogger, DozeInteractor dozeInteractor, UserTracker userTracker, TunerService tunerService, DumpManager dumpManager) {
        this.falsingManager = falsingManager;
        this.dockManager = dockManager;
        this.powerInteractor = powerInteractor;
        this.ambientDisplayConfiguration = ambientDisplayConfiguration;
        this.statusBarStateController = statusBarStateController;
        this.shadeLogger = shadeLogger;
        this.dozeInteractor = dozeInteractor;
        PulsingGestureListener$tunable$1 pulsingGestureListener$tunable$1 = new PulsingGestureListener$tunable$1();
        pulsingGestureListener$tunable$1.this$0 = this;
        pulsingGestureListener$tunable$1.$userTracker = userTracker;
        VarHandle.storeStoreFence();
        tunerService.addTunable(pulsingGestureListener$tunable$1, "doze_pulse_on_double_tap", "doze_tap_gesture");
        dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "singleTapEnabled=", this.singleTapEnabled);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "doubleTapEnabled=", this.doubleTapEnabled);
        this.dockManager.getClass();
        printWriter.println("isDocked=false");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "isProxCovered=", this.falsingManager.isProximityNear());
    }

    public final boolean onDoubleTapEvent() {
        if (!this.statusBarStateController.isDozing()) {
            return false;
        }
        if ((!this.doubleTapEnabled && !this.singleTapEnabled) || this.falsingManager.isProximityNear() || this.falsingManager.isFalseDoubleTap()) {
            return false;
        }
        this.powerInteractor.wakeUpIfDozing("PULSING_DOUBLE_TAP", 15);
        return true;
    }

    public final boolean onSingleTapUp(float f, float f2) {
        this.dockManager.getClass();
        this.shadeLogger.logSingleTapUp(this.statusBarStateController.isDozing(), this.singleTapEnabled);
        if (!this.statusBarStateController.isDozing() || !this.singleTapEnabled) {
            this.shadeLogger.d("onSingleTapUp event ignored");
            return false;
        }
        boolean zIsProximityNear = this.falsingManager.isProximityNear();
        boolean zIsFalseTap = this.falsingManager.isFalseTap(1);
        this.shadeLogger.logSingleTapUpFalsingState(!zIsProximityNear, !zIsFalseTap);
        if (!zIsProximityNear && !zIsFalseTap) {
            this.shadeLogger.d("Single tap handled, requesting centralSurfaces.wakeUpIfDozing");
            this.dozeInteractor.setLastTapToWakePosition(new Point((int) f, (int) f2));
            this.powerInteractor.wakeUpIfDozing("PULSING_SINGLE_TAP", 15);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 1) {
            return false;
        }
        return onDoubleTapEvent();
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return onSingleTapUp(motionEvent.getX(), motionEvent.getY());
    }
}
