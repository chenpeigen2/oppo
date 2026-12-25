package com.android.systemui.clipboardoverlay;

import android.hardware.input.InputManager;
import android.os.Looper;
import android.util.Log;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.InputMonitor;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ClipboardInputEventReceiver {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ClipboardInputEventReceiver";
    private InputEventReceiver inputEventReceiver;
    private final InputManager inputManager;
    private InputMonitor inputMonitor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ClipboardInputEventReceiver(InputManager inputManager) {
        this.inputManager = inputManager;
    }

    public final void dispose() {
        InputMonitor inputMonitor = this.inputMonitor;
        if (inputMonitor != null) {
            inputMonitor.dispose();
        }
        this.inputMonitor = null;
        InputEventReceiver inputEventReceiver = this.inputEventReceiver;
        if (inputEventReceiver != null) {
            inputEventReceiver.dispose();
        }
        this.inputEventReceiver = null;
    }

    public final void monitorOutsideTouches(final Function1 function1) {
        if (this.inputMonitor != null || this.inputEventReceiver != null) {
            Log.wtf(TAG, "monitorOutsideTouches called multiple times without disposal");
            dispose();
        }
        InputMonitor inputMonitorMonitorGestureInput = this.inputManager.monitorGestureInput("clipboard overlay", 0);
        final InputChannel inputChannel = inputMonitorMonitorGestureInput.getInputChannel();
        final Looper mainLooper = Looper.getMainLooper();
        this.inputEventReceiver = new InputEventReceiver(inputChannel, mainLooper) { // from class: com.android.systemui.clipboardoverlay.ClipboardInputEventReceiver$monitorOutsideTouches$1$1
            public final void onInputEvent(InputEvent inputEvent) {
                function1.invoke(inputEvent);
                finishInputEvent(inputEvent, true);
            }
        };
        this.inputMonitor = inputMonitorMonitorGestureInput;
    }
}
