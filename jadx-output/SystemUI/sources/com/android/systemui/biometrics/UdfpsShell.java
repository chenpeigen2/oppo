package com.android.systemui.biometrics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.biometrics.UdfpsController;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UdfpsShell implements Command {
    private Context context;
    private LayoutInflater inflater;
    private UdfpsController.UdfpsOverlayController udfpsOverlayController;

    public UdfpsShell(CommandRegistry commandRegistry) {
        UdfpsShell$$ExternalSyntheticLambda0 udfpsShell$$ExternalSyntheticLambda0 = new UdfpsShell$$ExternalSyntheticLambda0();
        udfpsShell$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("udfps", udfpsShell$$ExternalSyntheticLambda0);
    }

    public static MotionEvent obtainMotionEvent(float f, float f2, int i) {
        MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
        pointerProperties.id = 1;
        MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
        pointerCoords.x = f;
        pointerCoords.y = f2;
        pointerCoords.touchMinor = 10.0f;
        pointerCoords.touchMajor = 10.0f;
        return MotionEvent.obtain(0L, 0L, i, 1, new MotionEvent.PointerProperties[]{pointerProperties}, new MotionEvent.PointerCoords[]{pointerCoords}, 0, 0, 1.0f, 1.0f, 0, 0, 0, 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048 A[PHI: r1
  0x0048: PHI (r1v2 int) = 
  (r1v0 int)
  (r1v0 int)
  (r1v3 int)
  (r1v0 int)
  (r1v0 int)
  (r1v4 int)
  (r1v0 int)
  (r1v5 int)
  (r1v0 int)
  (r1v0 int)
  (r1v6 int)
 binds: [B:15:0x003a, B:39:0x007c, B:41:0x007f, B:35:0x0071, B:31:0x0066, B:33:0x0069, B:27:0x005b, B:29:0x005e, B:23:0x0050, B:18:0x0044, B:20:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.android.systemui.statusbar.commandline.Command
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void execute(java.io.PrintWriter r9, java.util.List<java.lang.String> r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.UdfpsShell.execute(java.io.PrintWriter, java.util.List):void");
    }

    public final Context getContext() {
        return this.context;
    }

    public final LayoutInflater getInflater() {
        return this.inflater;
    }

    public final UdfpsController.UdfpsOverlayController getUdfpsOverlayController() {
        return this.udfpsOverlayController;
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void help(PrintWriter printWriter) {
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "Usage: adb shell cmd statusbar udfps <cmd>", "Supported commands:", "  - show <reason>", "    -> supported reasons: [enroll-find-sensor, enroll-enrolling, auth-bp, auth-keyguard, auth-other, auth-settings]");
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "    -> reason otherwise defaults to unknown", "  - hide", "  - onUiReady", "  - simFingerDown");
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "    -> Simulates onFingerDown on sensor", "  - simFingerUp", "    -> Simulates onFingerUp on sensor", "  - biometricPrompt");
        printWriter.println("    -> Shows Biometric Prompt");
    }

    @VisibleForTesting
    public final void onUiReady() {
        UdfpsController.UdfpsOverlayController udfpsOverlayController = this.udfpsOverlayController;
        if (udfpsOverlayController != null) {
            udfpsOverlayController.debugOnUiReady(0);
        }
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    @VisibleForTesting
    public final void setIgnoreDisplayTouches(boolean z) {
        UdfpsController.UdfpsOverlayController udfpsOverlayController = this.udfpsOverlayController;
        if (udfpsOverlayController != null) {
            udfpsOverlayController.debugSetIgnoreDisplayTouches(z);
        }
    }

    public final void setInflater(LayoutInflater layoutInflater) {
        this.inflater = layoutInflater;
    }

    public final void setUdfpsOverlayController(UdfpsController.UdfpsOverlayController udfpsOverlayController) {
        this.udfpsOverlayController = udfpsOverlayController;
    }

    @VisibleForTesting
    public final void simFingerDown() throws Resources.NotFoundException {
        UdfpsController.UdfpsOverlayController udfpsOverlayController = this.udfpsOverlayController;
        udfpsOverlayController.getClass();
        Rect sensorBounds = udfpsOverlayController.getSensorBounds();
        MotionEvent motionEventObtainMotionEvent = obtainMotionEvent(sensorBounds.exactCenterX(), sensorBounds.exactCenterY(), 0);
        UdfpsController.UdfpsOverlayController udfpsOverlayController2 = this.udfpsOverlayController;
        if (udfpsOverlayController2 != null) {
            udfpsOverlayController2.debugOnTouch(motionEventObtainMotionEvent);
        }
        MotionEvent motionEventObtainMotionEvent2 = obtainMotionEvent(sensorBounds.exactCenterX(), sensorBounds.exactCenterY(), 2);
        UdfpsController.UdfpsOverlayController udfpsOverlayController3 = this.udfpsOverlayController;
        if (udfpsOverlayController3 != null) {
            udfpsOverlayController3.debugOnTouch(motionEventObtainMotionEvent2);
        }
        if (motionEventObtainMotionEvent != null) {
            motionEventObtainMotionEvent.recycle();
        }
        if (motionEventObtainMotionEvent2 != null) {
            motionEventObtainMotionEvent2.recycle();
        }
    }

    @VisibleForTesting
    public final void simFingerUp() throws Resources.NotFoundException {
        UdfpsController.UdfpsOverlayController udfpsOverlayController = this.udfpsOverlayController;
        udfpsOverlayController.getClass();
        Rect sensorBounds = udfpsOverlayController.getSensorBounds();
        MotionEvent motionEventObtainMotionEvent = obtainMotionEvent(sensorBounds.exactCenterX(), sensorBounds.exactCenterY(), 1);
        UdfpsController.UdfpsOverlayController udfpsOverlayController2 = this.udfpsOverlayController;
        if (udfpsOverlayController2 != null) {
            udfpsOverlayController2.debugOnTouch(motionEventObtainMotionEvent);
        }
        if (motionEventObtainMotionEvent != null) {
            motionEventObtainMotionEvent.recycle();
        }
    }
}
