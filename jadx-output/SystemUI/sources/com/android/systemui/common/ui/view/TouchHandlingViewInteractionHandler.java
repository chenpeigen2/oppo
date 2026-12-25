package com.android.systemui.common.ui.view;

import android.content.Context;
import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.log.TouchHandlingViewLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TouchHandlingViewInteractionHandler {
    public final int allowedTouchSlop;
    private final Context context;
    public boolean doubleTapAwaitingUp;
    public final int doubleTapTimeoutMillis;
    private final GestureDetector gestureDetector;
    private final Function0 isAttachedToWindow;
    public boolean isDoubleTapHandlingEnabled;
    public boolean isLongPressHandlingEnabled;
    private Long lastDoubleTapDownEventTime;
    private final Point lastEventDownCoordinate = new Point(-1, -1);
    private final TouchHandlingViewLogger logger;
    private Function0 longPressDuration;
    private final Function0 onDoubleTapDetected;
    private final Function2 onLongPressDetected;
    private final Function2 onSingleTapDetected;
    private final Function2 postDelayed;
    private DisposableHandle scheduledLongPressHandle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract class MotionEventModel {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Cancel extends MotionEventModel {
            public static final Cancel INSTANCE = new Cancel();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Down extends MotionEventModel {
            public final int x;
            public final int y;

            public Down(int i, int i2) {
                this.x = i;
                this.y = i2;
            }

            public final Down copy(int i, int i2) {
                return new Down(i, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Down)) {
                    return false;
                }
                Down down = (Down) obj;
                return this.x == down.x && this.y == down.y;
            }

            public final int getX() {
                return this.x;
            }

            public final int getY() {
                return this.y;
            }

            public final int hashCode() {
                return Integer.hashCode(this.y) + (Integer.hashCode(this.x) * 31);
            }

            public String toString() {
                return MutableVectorKt$$ExternalSyntheticOutline0.m("Down(x=", this.x, this.y, ", y=", ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Move extends MotionEventModel {
            public final float distanceMoved;

            public Move(float f) {
                this.distanceMoved = f;
            }

            public final Move copy(float f) {
                return new Move(f);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Move) && Float.compare(this.distanceMoved, ((Move) obj).distanceMoved) == 0;
            }

            public final float getDistanceMoved() {
                return this.distanceMoved;
            }

            public final int hashCode() {
                return Float.hashCode(this.distanceMoved);
            }

            public String toString() {
                return ListPopupWindow$$ExternalSyntheticOutline0.m(this.distanceMoved, "Move(distanceMoved=", ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Other extends MotionEventModel {
            public static final Other INSTANCE = new Other();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Up extends MotionEventModel {
            public final float distanceMoved;
            public final long gestureDuration;

            public Up(float f, long j) {
                this.distanceMoved = f;
                this.gestureDuration = j;
            }

            public final Up copy(float f, long j) {
                return new Up(f, j);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Up)) {
                    return false;
                }
                Up up = (Up) obj;
                return Float.compare(this.distanceMoved, up.distanceMoved) == 0 && this.gestureDuration == up.gestureDuration;
            }

            public final float getDistanceMoved() {
                return this.distanceMoved;
            }

            public final long getGestureDuration() {
                return this.gestureDuration;
            }

            public final int hashCode() {
                return Long.hashCode(this.gestureDuration) + (Float.hashCode(this.distanceMoved) * 31);
            }

            public String toString() {
                return "Up(distanceMoved=" + this.distanceMoved + ", gestureDuration=" + this.gestureDuration + ")";
            }
        }
    }

    public TouchHandlingViewInteractionHandler(Context context, Function2 function2, Function0 function0, Function2 function22, Function2 function23, Function0 function02, Function0 function03, int i, TouchHandlingViewLogger touchHandlingViewLogger) {
        this.context = context;
        this.postDelayed = function2;
        this.isAttachedToWindow = function0;
        this.onLongPressDetected = function22;
        this.onSingleTapDetected = function23;
        this.onDoubleTapDetected = function02;
        this.longPressDuration = function03;
        this.allowedTouchSlop = i;
        this.logger = touchHandlingViewLogger;
        this.gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.common.ui.view.TouchHandlingViewInteractionHandler$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                TouchHandlingViewInteractionHandler touchHandlingViewInteractionHandler = this.this$0;
                if (!touchHandlingViewInteractionHandler.isDoubleTapHandlingEnabled) {
                    return false;
                }
                touchHandlingViewInteractionHandler.doubleTapAwaitingUp = true;
                touchHandlingViewInteractionHandler.lastDoubleTapDownEventTime = Long.valueOf(motionEvent.getEventTime());
                return true;
            }
        });
        this.doubleTapTimeoutMillis = ViewConfiguration.get(context).getDoubleTapTimeoutMillis();
    }

    public static final void access$dispatchLongPress(TouchHandlingViewInteractionHandler touchHandlingViewInteractionHandler, int i, int i2) {
        if (((Boolean) touchHandlingViewInteractionHandler.isAttachedToWindow.invoke()).booleanValue()) {
            touchHandlingViewInteractionHandler.onLongPressDetected.invoke(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    public static float distanceMoved(MotionEvent motionEvent) {
        if (motionEvent.getHistorySize() > 0) {
            return (float) Math.sqrt(((float) Math.pow(motionEvent.getX() - motionEvent.getHistoricalX(0), 2.0d)) + ((float) Math.pow(motionEvent.getY() - motionEvent.getHistoricalY(0), 2.0d)));
        }
        return 0.0f;
    }

    public final int getAllowedTouchSlop() {
        return this.allowedTouchSlop;
    }

    public final Point getLastEventDownCoordinate() {
        return this.lastEventDownCoordinate;
    }

    public final TouchHandlingViewLogger getLogger() {
        return this.logger;
    }

    public final Function0 getLongPressDuration() {
        return this.longPressDuration;
    }

    public final DisposableHandle getScheduledLongPressHandle() {
        return this.scheduledLongPressHandle;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.ui.view.TouchHandlingViewInteractionHandler.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setDoubleTapHandlingEnabled(boolean z) {
        this.isDoubleTapHandlingEnabled = z;
    }

    public final void setLongPressDuration(Function0 function0) {
        this.longPressDuration = function0;
    }

    public final void setLongPressHandlingEnabled(boolean z) {
        this.isLongPressHandlingEnabled = z;
    }

    public final void setScheduledLongPressHandle(DisposableHandle disposableHandle) {
        this.scheduledLongPressHandle = disposableHandle;
    }
}
