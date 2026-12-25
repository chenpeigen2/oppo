package com.oplus.systemui.separate.event;

import android.util.Log;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class QueueEventProcesser {
    public static final String TAG = "QueueEventProcesser";
    public static final Companion Companion = new Companion();
    private static final Queue<MotionEvent> queueGuideList = new ConcurrentLinkedQueue();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void add(MotionEvent motionEvent, String str) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                int actionMasked = motionEvent.getActionMasked();
                Log.d("SystemUi--QuickSettings", KeyguardVFXController$$ExternalSyntheticOutline0.m(ConstraintSet$$ExternalSyntheticOutline0.m4621m(actionMasked, "add caller =", str, " event.actionMasked=", " x="), motionEvent.getX(), " y=", motionEvent.getY(), "QueueEventProcesser-->"));
            }
            QueueEventProcesser.queueGuideList.offer(motionEvent);
        }

        public final void process(MotionEventProcesser motionEventProcesser, String str) {
            LogUtil.i$default(LogUtil.TAG_QS, QueueEventProcesser.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("process caller =", str, " queueGuideList.size=", QueueEventProcesser.queueGuideList.size()), null, 8);
            if (QueueEventProcesser.queueGuideList.isEmpty()) {
                return;
            }
            while (!QueueEventProcesser.queueGuideList.isEmpty()) {
                MotionEvent motionEvent = (MotionEvent) QueueEventProcesser.queueGuideList.poll();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    int actionMasked = motionEvent.getActionMasked();
                    float x = motionEvent.getX();
                    KeyguardVFXController$$ExternalSyntheticOutline0.m(NormalizedTouchData$$ExternalSyntheticOutline0.m(x, actionMasked, "process event.actionMasked=", " x=", " y="), motionEvent.getY(), "QueueEventProcesser-->", "SystemUi--QuickSettings");
                }
                motionEvent.getClass();
                motionEventProcesser.dispatchTouchEvent();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MotionEventProcesser {
        void dispatchTouchEvent();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class OplusQueueMotionEvent {
        public boolean dispatchDownEvent;
        public boolean isValid;
        public int pointerIndex = -1;
        private MotionEvent downEvent = MotionEvent.obtain(0, 0, 0, 0.0f, 0.0f, 0);

        public final boolean getDispatchDownEvent() {
            return this.dispatchDownEvent;
        }

        public final MotionEvent getDownEvent() {
            return this.downEvent;
        }

        public final int getPointerIndex() {
            return this.pointerIndex;
        }

        public final void setDispatchDownEvent(boolean z) {
            this.dispatchDownEvent = z;
        }

        public final void setDownEvent(MotionEvent motionEvent) {
            this.downEvent = motionEvent;
        }

        public final void setPointerIndex(int i) {
            this.pointerIndex = i;
        }

        public final void setValid(boolean z) {
            this.isValid = z;
        }
    }
}
