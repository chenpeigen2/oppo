package com.android.wm.shell.onehanded;

import android.graphics.Rect;
import android.hardware.input.InputManagerGlobal;
import android.os.Looper;
import android.util.Log;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.InputMonitor;
import android.view.MotionEvent;
import com.android.wm.shell.common.ShellExecutor;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OneHandedTouchHandler implements OneHandedTransitionCallback {
    private static final String TAG = "OneHandedTouchHandler";
    InputEventReceiver mInputEventReceiver;
    InputMonitor mInputMonitor;
    private boolean mIsEnabled;
    private boolean mIsInOutsideRegion;
    private boolean mIsOnStopTransitioning;
    private final Rect mLastUpdatedBounds = new Rect();
    private final ShellExecutor mMainExecutor;
    private final OneHandedTimeoutHandler mTimeoutHandler;
    OneHandedTouchEventCallback mTouchEventCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class EventReceiver extends InputEventReceiver {
        public EventReceiver(InputChannel inputChannel, Looper looper) {
            super(inputChannel, looper);
        }

        public void onInputEvent(InputEvent inputEvent) {
            OneHandedTouchHandler.this.onInputEvent(inputEvent);
            finishInputEvent(inputEvent, true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OneHandedTouchEventCallback {
        void onStop();
    }

    public OneHandedTouchHandler(OneHandedTimeoutHandler oneHandedTimeoutHandler, ShellExecutor shellExecutor) {
        this.mTimeoutHandler = oneHandedTimeoutHandler;
        this.mMainExecutor = shellExecutor;
        updateIsEnabled();
    }

    private void disposeInputChannel() {
        InputEventReceiver inputEventReceiver = this.mInputEventReceiver;
        if (inputEventReceiver != null) {
            inputEventReceiver.dispose();
            this.mInputEventReceiver = null;
        }
        InputMonitor inputMonitor = this.mInputMonitor;
        if (inputMonitor != null) {
            inputMonitor.dispose();
            this.mInputMonitor = null;
        }
    }

    private boolean isWithinTouchOutsideRegion(float f, float f2) {
        return Math.round(f2) < this.mLastUpdatedBounds.top;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateIsEnabled$0() {
        this.mInputEventReceiver = new EventReceiver(this.mInputMonitor.getInputChannel(), Looper.myLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInputEvent(InputEvent inputEvent) {
        if (inputEvent instanceof MotionEvent) {
            onMotionEvent((MotionEvent) inputEvent);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != 3) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean onMotionEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            float r0 = r5.getRawY()
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            java.lang.String r2 = "OneHandedTouchHandler"
            r3 = 1
            if (r1 >= 0) goto L1f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "touch event error, rawY = "
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            android.util.Log.w(r2, r4)
            return r3
        L1f:
            float r1 = r5.getRawX()
            boolean r0 = r4.isWithinTouchOutsideRegion(r1, r0)
            r4.mIsInOutsideRegion = r0
            int r0 = r5.getAction()
            if (r0 == 0) goto L80
            if (r0 == r3) goto L38
            r1 = 2
            if (r0 == r1) goto L80
            r1 = 3
            if (r0 == r1) goto L38
            goto L89
        L38:
            com.android.wm.shell.onehanded.OneHandedTimeoutHandler r0 = r4.mTimeoutHandler
            r0.resetTimer()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onMotionEvent: mIsInOutsideRegion = "
            r0.<init>(r1)
            boolean r1 = r4.mIsInOutsideRegion
            r0.append(r1)
            java.lang.String r1 = ", mIsOnStopTransitioning = "
            r0.append(r1)
            boolean r1 = r4.mIsOnStopTransitioning
            r0.append(r1)
            java.lang.String r1 = ", rawY = "
            r0.append(r1)
            float r5 = r5.getRawY()
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            android.util.Log.d(r2, r5)
            boolean r5 = r4.mIsInOutsideRegion
            if (r5 == 0) goto L7c
            boolean r5 = r4.mIsOnStopTransitioning
            if (r5 != 0) goto L7c
            java.lang.String r5 = "stop one handed mode when touch outside region"
            android.util.Log.d(r2, r5)
            com.android.wm.shell.onehanded.OneHandedTouchHandler$OneHandedTouchEventCallback r5 = r4.mTouchEventCallback
            r5.onStop()
            r4.mIsOnStopTransitioning = r3
        L7c:
            r5 = 0
            r4.mIsInOutsideRegion = r5
            return r3
        L80:
            boolean r5 = r4.mIsInOutsideRegion
            if (r5 != 0) goto L89
            com.android.wm.shell.onehanded.OneHandedTimeoutHandler r4 = r4.mTimeoutHandler
            r4.resetTimer()
        L89:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.onehanded.OneHandedTouchHandler.onMotionEvent(android.view.MotionEvent):boolean");
    }

    private void updateIsEnabled() {
        disposeInputChannel();
        if (this.mIsEnabled) {
            this.mInputMonitor = InputManagerGlobal.getInstance().monitorGestureInput("onehanded-touch", 0);
            try {
                ShellExecutor shellExecutor = this.mMainExecutor;
                OneHandedTouchHandler$$ExternalSyntheticLambda0 oneHandedTouchHandler$$ExternalSyntheticLambda0 = new OneHandedTouchHandler$$ExternalSyntheticLambda0();
                oneHandedTouchHandler$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.executeBlocking(oneHandedTouchHandler$$ExternalSyntheticLambda0);
            } catch (InterruptedException e) {
                Status$$ExternalSyntheticBUOutline0.m("Failed to create input event receiver", e);
            }
        }
    }

    public void dump(PrintWriter printWriter) {
        printWriter.println(TAG);
        printWriter.print("  mLastUpdatedBounds=");
        printWriter.println(this.mLastUpdatedBounds);
    }

    public void onOneHandedEnabled(boolean z) {
        this.mIsEnabled = z;
        updateIsEnabled();
    }

    @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
    public void onStartFinished(Rect rect) {
        Log.d(TAG, "onStartFinished: mLastUpdatedBounds = " + this.mLastUpdatedBounds + ", bounds = " + rect);
        this.mLastUpdatedBounds.set(rect);
    }

    @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
    public void onStopFinished(Rect rect) {
        Log.d(TAG, "onStopFinished: mLastUpdatedBounds = " + this.mLastUpdatedBounds + ", bounds = " + rect);
        this.mLastUpdatedBounds.set(rect);
        this.mIsOnStopTransitioning = false;
    }

    public void registerTouchEventListener(OneHandedTouchEventCallback oneHandedTouchEventCallback) {
        this.mTouchEventCallback = oneHandedTouchEventCallback;
    }
}
