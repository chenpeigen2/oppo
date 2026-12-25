package com.android.systemui.statusbar.gesture;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarLongPressGestureDetector {
    private final Context context;
    private final DeviceProvisionedController deviceProvisionedController;
    private final GestureDetector gestureDetector;
    private final ShadeController shadeController;
    private final ShadeViewController shadeViewController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        StatusBarLongPressGestureDetector create(Context context);
    }

    public StatusBarLongPressGestureDetector(Context context, ShadeViewController shadeViewController, ShadeController shadeController, DeviceProvisionedController deviceProvisionedController) {
        this.context = context;
        this.shadeViewController = shadeViewController;
        this.shadeController = shadeController;
        this.deviceProvisionedController = deviceProvisionedController;
        this.gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.statusbar.gesture.StatusBarLongPressGestureDetector$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                if (this.this$0.getShadeController().isShadeEnabled() && ((DeviceProvisionedControllerImpl) this.this$0.getDeviceProvisionedController()).isDeviceProvisioned()) {
                    this.this$0.getShadeViewController().onStatusBarLongPress(motionEvent);
                }
            }
        });
    }

    public final DeviceProvisionedController getDeviceProvisionedController() {
        return this.deviceProvisionedController;
    }

    public final GestureDetector getGestureDetector() {
        return this.gestureDetector;
    }

    public final ShadeController getShadeController() {
        return this.shadeController;
    }

    public final ShadeViewController getShadeViewController() {
        return this.shadeViewController;
    }

    public final void handleTouch(MotionEvent motionEvent) {
        this.gestureDetector.onTouchEvent(motionEvent);
    }
}
