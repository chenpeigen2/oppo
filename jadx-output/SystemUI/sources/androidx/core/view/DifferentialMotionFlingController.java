package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DifferentialMotionFlingController {
    public final Context mContext;
    public final int[] mFlingVelocityThresholds;
    public float mLastFlingVelocity;
    public int mLastProcessedAxis;
    public int mLastProcessedDeviceId;
    public int mLastProcessedSource;
    public final DifferentialMotionFlingTarget mTarget;
    public final DifferentialMotionFlingController$$ExternalSyntheticLambda0 mVelocityProvider;
    public final DifferentialMotionFlingController$$ExternalSyntheticLambda0 mVelocityThresholdCalculator;
    public VelocityTracker mVelocityTracker;

    public DifferentialMotionFlingController(Context context, DifferentialMotionFlingTarget differentialMotionFlingTarget) {
        DifferentialMotionFlingController$$ExternalSyntheticLambda0 differentialMotionFlingController$$ExternalSyntheticLambda0 = new DifferentialMotionFlingController$$ExternalSyntheticLambda0();
        DifferentialMotionFlingController$$ExternalSyntheticLambda0 differentialMotionFlingController$$ExternalSyntheticLambda02 = new DifferentialMotionFlingController$$ExternalSyntheticLambda0();
        this.mLastProcessedAxis = -1;
        this.mLastProcessedSource = -1;
        this.mLastProcessedDeviceId = -1;
        this.mFlingVelocityThresholds = new int[]{Integer.MAX_VALUE, 0};
        this.mContext = context;
        this.mTarget = differentialMotionFlingTarget;
        this.mVelocityThresholdCalculator = differentialMotionFlingController$$ExternalSyntheticLambda0;
        this.mVelocityProvider = differentialMotionFlingController$$ExternalSyntheticLambda02;
    }

    public final void onMotionEvent(MotionEvent motionEvent, int i) {
        boolean z;
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        int i2 = this.mLastProcessedSource;
        int[] iArr = this.mFlingVelocityThresholds;
        if (i2 == source && this.mLastProcessedDeviceId == deviceId && this.mLastProcessedAxis == i) {
            z = false;
        } else {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(this.mContext);
            iArr[0] = viewConfiguration.getScaledMinimumFlingVelocity(motionEvent.getDeviceId(), i, motionEvent.getSource());
            iArr[1] = viewConfiguration.getScaledMaximumFlingVelocity(motionEvent.getDeviceId(), i, motionEvent.getSource());
            this.mLastProcessedSource = source;
            this.mLastProcessedDeviceId = deviceId;
            this.mLastProcessedAxis = i;
            z = true;
        }
        int i3 = iArr[0];
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (i3 == Integer.MAX_VALUE) {
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.mVelocityTracker = null;
                return;
            }
            return;
        }
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.mVelocityTracker;
        Map map = VelocityTrackerCompat.sFallbackTrackers;
        velocityTracker2.addMovement(motionEvent);
        velocityTracker2.computeCurrentVelocity(1000, Float.MAX_VALUE);
        if (VelocityTrackerCompat.sFallbackTrackers.get(velocityTracker2) != null) {
            Status$$ExternalSyntheticBUOutline0.m();
            return;
        }
        float axisVelocity = velocityTracker2.getAxisVelocity(i);
        DifferentialMotionFlingTarget differentialMotionFlingTarget = this.mTarget;
        float scaledScrollFactor = differentialMotionFlingTarget.getScaledScrollFactor() * axisVelocity;
        float fSignum = Math.signum(scaledScrollFactor);
        if (z || (fSignum != Math.signum(this.mLastFlingVelocity) && fSignum != 0.0f)) {
            differentialMotionFlingTarget.stopDifferentialMotionFling();
        }
        if (Math.abs(scaledScrollFactor) < iArr[0]) {
            return;
        }
        float fMax = Math.max(-r9, Math.min(scaledScrollFactor, iArr[1]));
        this.mLastFlingVelocity = differentialMotionFlingTarget.startDifferentialMotionFling(fMax) ? fMax : 0.0f;
    }
}
