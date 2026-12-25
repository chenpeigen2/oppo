package com.android.systemui.classifier;

import android.provider.DeviceConfig;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.android.systemui.classifier.FalsingClassifier;
import com.android.systemui.util.DeviceConfigProxy;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class DistanceClassifier extends FalsingClassifier {
    public DistanceVectors mCachedDistance;
    public boolean mDistanceDirty;
    public final float mHorizontalFlingThresholdPx;
    public final float mHorizontalSwipeThresholdPx;
    public final boolean mVelocityFeatureSupport;
    public final float mVelocityToDistanceMultiplier;
    public final float mVerticalFlingThresholdPx;
    public final float mVerticalSwipeThresholdPx;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DistanceVectors {
        public final float mDx;
        public final float mDy;
        public final float mVx;
        public final float mVy;

        public DistanceVectors(float f, float f2, float f3, float f4) {
            this.mDx = f;
            this.mDy = f2;
            this.mVx = f3;
            this.mVy = f4;
        }

        public final String toString() {
            return String.format(null, "{dx=%f, vx=%f, dy=%f, vy=%f}", Float.valueOf(this.mDx), Float.valueOf(this.mVx), Float.valueOf(this.mDy), Float.valueOf(this.mVy));
        }
    }

    public DistanceClassifier(FalsingDataProvider falsingDataProvider, DeviceConfigProxy deviceConfigProxy) {
        super(falsingDataProvider);
        deviceConfigProxy.getClass();
        this.mVelocityToDistanceMultiplier = DeviceConfig.getFloat("systemui", "brightline_falsing_distance_velcoity_to_distance", 30.0f);
        float f = DeviceConfig.getFloat("systemui", "brightline_falsing_distance_horizontal_fling_threshold_in", 1.0f);
        float f2 = DeviceConfig.getFloat("systemui", "brightline_falsing_distance_vertical_fling_threshold_in", 1.5f);
        float f3 = DeviceConfig.getFloat("systemui", "brightline_falsing_distance_horizontal_swipe_threshold_in", 3.0f);
        float f4 = DeviceConfig.getFloat("systemui", "brightline_falsing_distance_horizontal_swipe_threshold_in", 3.0f);
        float f5 = DeviceConfig.getFloat("systemui", "brightline_falsing_distance_screen_fraction_max_distance", 0.8f);
        this.mHorizontalFlingThresholdPx = Math.min(getWidthPixels() * f5, getXdpi() * f);
        this.mVerticalFlingThresholdPx = Math.min(getHeightPixels() * f5, getYdpi() * f2);
        this.mHorizontalSwipeThresholdPx = Math.min(getWidthPixels() * f5, getXdpi() * f3);
        this.mVerticalSwipeThresholdPx = Math.min(getHeightPixels() * f5, getYdpi() * f4);
        this.mDistanceDirty = true;
        FeatureOption.INSTANCE.getClass();
        this.mVelocityFeatureSupport = FeatureOption.isVelocityFeatureSupport();
    }

    private DistanceVectors getDistances() {
        DistanceVectors distanceVectors;
        if (this.mDistanceDirty) {
            List<MotionEvent> recentMotionEvents = getRecentMotionEvents();
            if (recentMotionEvents.size() < 3) {
                BrightLineFalsingManager.logDebug("Only " + recentMotionEvents.size() + " motion events recorded.");
                distanceVectors = new DistanceVectors(0.0f, 0.0f, 0.0f, 0.0f);
            } else {
                VelocityTracker velocityTrackerObtain = this.mVelocityFeatureSupport ? VelocityTracker.obtain(0) : VelocityTracker.obtain();
                Iterator<MotionEvent> it = recentMotionEvents.iterator();
                while (it.hasNext()) {
                    velocityTrackerObtain.addMovement(it.next());
                }
                velocityTrackerObtain.computeCurrentVelocity(1);
                float xVelocity = velocityTrackerObtain.getXVelocity();
                float yVelocity = velocityTrackerObtain.getYVelocity();
                velocityTrackerObtain.recycle();
                distanceVectors = new DistanceVectors(getLastMotionEvent().getX() - getFirstMotionEvent().getX(), getLastMotionEvent().getY() - getFirstMotionEvent().getY(), xVelocity, yVelocity);
            }
            this.mCachedDistance = distanceVectors;
            this.mDistanceDirty = false;
        }
        return this.mCachedDistance;
    }

    private boolean getPassedDistanceThreshold() {
        DistanceVectors distances = getDistances();
        if (this.mDataProvider.isHorizontal()) {
            BrightLineFalsingManager.logDebug("Horizontal swipe distance: " + Math.abs(distances.mDx));
            StringBuilder sb = new StringBuilder("Threshold: ");
            float f = this.mHorizontalSwipeThresholdPx;
            sb.append(f);
            BrightLineFalsingManager.logDebug(sb.toString());
            return Math.abs(distances.mDx) >= f;
        }
        BrightLineFalsingManager.logDebug("Vertical swipe distance: " + Math.abs(distances.mDy));
        StringBuilder sb2 = new StringBuilder("Threshold: ");
        float f2 = this.mVerticalSwipeThresholdPx;
        sb2.append(f2);
        BrightLineFalsingManager.logDebug(sb2.toString());
        return Math.abs(distances.mDy) >= f2;
    }

    private boolean getPassedFlingThreshold() {
        DistanceVectors distances = getDistances();
        float f = distances.mDx;
        float f2 = distances.mVx;
        float f3 = this.mVelocityToDistanceMultiplier;
        float f4 = (f2 * f3) + f;
        float f5 = distances.mDy;
        float f6 = distances.mVy;
        float f7 = (f6 * f3) + f5;
        if (this.mDataProvider.isHorizontal()) {
            BrightLineFalsingManager.logDebug("Horizontal swipe and fling distance: " + distances.mDx + ", " + (f2 * f3));
            StringBuilder sb = new StringBuilder("Threshold: ");
            float f8 = this.mHorizontalFlingThresholdPx;
            sb.append(f8);
            BrightLineFalsingManager.logDebug(sb.toString());
            return Math.abs(f4) >= f8;
        }
        BrightLineFalsingManager.logDebug("Vertical swipe and fling distance: " + f5 + ", " + (f6 * f3));
        StringBuilder sb2 = new StringBuilder("Threshold: ");
        float f9 = this.mVerticalFlingThresholdPx;
        sb2.append(f9);
        BrightLineFalsingManager.logDebug(sb2.toString());
        return Math.abs(f7) >= f9;
    }

    @Override // com.android.systemui.classifier.FalsingClassifier
    public final FalsingClassifier.Result calculateFalsingResult(int i) {
        return (i == 10 || i == 18 || i == 21 || i == 11 || i == 12 || i == 13 || i == 15 || i == 17 || i == 19 || i == 20 || i == 22) ? FalsingClassifier.Result.passed(0.0d) : !getPassedFlingThreshold() ? falsed(getReason(), 0.5d) : FalsingClassifier.Result.passed(0.5d);
    }

    public String getReason() {
        return String.format(null, "{distanceVectors=%s, isHorizontal=%s, velocityToDistanceMultiplier=%f, horizontalFlingThreshold=%f, verticalFlingThreshold=%f, horizontalSwipeThreshold=%f, verticalSwipeThreshold=%s}", getDistances(), Boolean.valueOf(this.mDataProvider.isHorizontal()), Float.valueOf(this.mVelocityToDistanceMultiplier), Float.valueOf(this.mHorizontalFlingThresholdPx), Float.valueOf(this.mVerticalFlingThresholdPx), Float.valueOf(this.mHorizontalSwipeThresholdPx), Float.valueOf(this.mVerticalSwipeThresholdPx));
    }

    public final FalsingClassifier.Result isLongSwipe() {
        boolean passedDistanceThreshold = getPassedDistanceThreshold();
        BrightLineFalsingManager.logDebug("Is longSwipe? " + passedDistanceThreshold);
        return passedDistanceThreshold ? FalsingClassifier.Result.passed(0.5d) : falsed(getReason(), 0.5d);
    }

    @Override // com.android.systemui.classifier.FalsingClassifier
    public final void onTouchEvent(MotionEvent motionEvent) {
        this.mDistanceDirty = true;
    }
}
