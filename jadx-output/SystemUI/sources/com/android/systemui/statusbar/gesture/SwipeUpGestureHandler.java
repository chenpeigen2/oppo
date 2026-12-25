package com.android.systemui.statusbar.gesture;

import android.content.Context;
import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.settings.DisplayTracker;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class SwipeUpGestureHandler extends GenericGestureDetector {
    private final SwipeUpGestureLogger logger;
    private final String loggerTag;
    public boolean monitoringCurrentTouch;
    public long startTime;
    public float startY;
    public final int swipeDistanceThreshold;

    /* JADX WARN: Illegal instructions before constructor call */
    public SwipeUpGestureHandler(Context context, DisplayTracker displayTracker, SwipeUpGestureLogger swipeUpGestureLogger, String str) {
        String simpleName = Reflection.getOrCreateKotlinClass(SwipeUpGestureHandler.class).getSimpleName();
        simpleName.getClass();
        super(simpleName, context.getDisplayId());
        this.logger = swipeUpGestureLogger;
        this.loggerTag = str;
        this.swipeDistanceThreshold = context.getResources().getDimensionPixelSize(17105810);
    }

    @Override // com.android.systemui.statusbar.gesture.GenericGestureDetector
    public void onInputEvent(InputEvent inputEvent) {
        if (inputEvent instanceof MotionEvent) {
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (!startOfGestureIsWithinBounds(motionEvent)) {
                    this.monitoringCurrentTouch = false;
                    return;
                }
                this.logger.logGestureDetectionStarted(this.loggerTag, (int) motionEvent.getY());
                this.startY = motionEvent.getY();
                this.startTime = motionEvent.getEventTime();
                this.monitoringCurrentTouch = true;
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.monitoringCurrentTouch) {
                        float y = motionEvent.getY();
                        float f = this.startY;
                        if (y >= f || f - motionEvent.getY() < this.swipeDistanceThreshold || motionEvent.getEventTime() - this.startTime >= 500) {
                            return;
                        }
                        this.monitoringCurrentTouch = false;
                        this.logger.logGestureDetected(this.loggerTag, (int) motionEvent.getY());
                        onGestureDetected$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(motionEvent);
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    return;
                }
            }
            if (this.monitoringCurrentTouch) {
                this.logger.logGestureDetectionEndedWithoutTriggering(this.loggerTag, (int) motionEvent.getY());
            }
            this.monitoringCurrentTouch = false;
        }
    }

    @Override // com.android.systemui.statusbar.gesture.GenericGestureDetector
    public final void startGestureListening$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        super.startGestureListening$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        this.logger.logInputListeningStarted(this.loggerTag);
    }

    public abstract boolean startOfGestureIsWithinBounds(MotionEvent motionEvent);

    @Override // com.android.systemui.statusbar.gesture.GenericGestureDetector
    public final void stopGestureListening$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        super.stopGestureListening$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        this.logger.logInputListeningStopped(this.loggerTag);
    }
}
