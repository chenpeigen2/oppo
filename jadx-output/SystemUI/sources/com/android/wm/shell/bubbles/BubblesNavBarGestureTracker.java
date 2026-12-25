package com.android.wm.shell.bubbles;

import android.content.Context;
import android.hardware.input.InputManager;
import android.view.Choreographer;
import android.view.InputChannel;
import android.view.InputEventReceiver;
import android.view.InputMonitor;
import com.android.wm.shell.bubbles.BubblesNavBarMotionEventHandler;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubblesNavBarGestureTracker {
    private static final String GESTURE_MONITOR = "bubbles-gesture";
    private static final String TAG = "Bubbles";
    private final Context mContext;
    private InputEventReceiver mInputEventReceiver;
    private final InputManager mInputManager;
    private InputMonitor mInputMonitor;
    private final BubblePositioner mPositioner;

    public BubblesNavBarGestureTracker(Context context, BubblePositioner bubblePositioner) {
        this.mContext = context;
        this.mInputManager = (InputManager) context.getSystemService(InputManager.class);
        this.mPositioner = bubblePositioner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInterceptTouch() {
        BubbleLog.d("BubblesNavBarGestureTracker.onInterceptTouch() intercept touch event");
        InputEventReceiver inputEventReceiver = this.mInputEventReceiver;
        if (inputEventReceiver != null) {
            this.mInputManager.pilferPointers(inputEventReceiver.getToken());
        }
    }

    private void stopInternal() {
        InputEventReceiver inputEventReceiver = this.mInputEventReceiver;
        if (inputEventReceiver != null) {
            this.mInputEventReceiver = null;
            inputEventReceiver.dispose();
        }
        InputMonitor inputMonitor = this.mInputMonitor;
        if (inputMonitor != null) {
            this.mInputMonitor = null;
            inputMonitor.dispose();
        }
    }

    public void start(BubblesNavBarMotionEventHandler.MotionEventListener motionEventListener) {
        BubbleLog.d("BubblesNavBarGestureTracker.start() start monitoring bubbles swipe up gesture");
        stopInternal();
        InputMonitor inputMonitorMonitorGestureInput = this.mInputManager.monitorGestureInput(GESTURE_MONITOR, this.mContext.getDisplayId());
        this.mInputMonitor = inputMonitorMonitorGestureInput;
        InputChannel inputChannel = inputMonitorMonitorGestureInput.getInputChannel();
        Context context = this.mContext;
        BubblePositioner bubblePositioner = this.mPositioner;
        BubblesNavBarGestureTracker$$ExternalSyntheticLambda0 bubblesNavBarGestureTracker$$ExternalSyntheticLambda0 = new BubblesNavBarGestureTracker$$ExternalSyntheticLambda0();
        bubblesNavBarGestureTracker$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mInputEventReceiver = new BubblesNavBarInputEventReceiver(inputChannel, Choreographer.getInstance(), new BubblesNavBarMotionEventHandler(context, bubblePositioner, bubblesNavBarGestureTracker$$ExternalSyntheticLambda0, motionEventListener));
    }

    public void stop() {
        BubbleLog.d("BubblesNavBarGestureTracker.stop() stop monitoring bubbles swipe up gesture");
        stopInternal();
    }
}
