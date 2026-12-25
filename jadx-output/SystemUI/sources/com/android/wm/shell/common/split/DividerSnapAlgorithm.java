package com.android.wm.shell.common.split;

import android.R;
import android.content.res.Resources;
import android.graphics.Rect;
import android.window.DesktopExperienceFlags;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.mechanics.spec.MotionSpec;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DividerSnapAlgorithm {
    private static final int MIN_DISMISS_VELOCITY_DP_PER_SECOND = 600;
    private static final int MIN_FLING_VELOCITY_DP_PER_SECOND = 400;
    static final int SNAP_FIXED_RATIO = 1;
    static final int SNAP_FLEXIBLE_HYBRID = 5;
    static final int SNAP_MODE_16_9 = 0;
    static final int SNAP_MODE_MINIMIZED = 3;
    static final int SNAP_ONLY_1_1 = 2;
    private final boolean mAllowOffscreenRatios;
    private final boolean mCalculateRatiosBasedOnAvailableSpace;
    private final SnapTarget mDismissEndTarget;
    private final SnapTarget mDismissStartTarget;
    private final int mDisplayHeight;
    private final int mDisplayWidth;
    private final int mDividerSize;
    private final int mDockSide;
    private final SnapTarget mFirstSplitTarget;
    private final float mFixedRatio;
    private final boolean mFreeSnapMode;
    private final Rect mInsets;
    private final boolean mIsLeftRightSplit;
    private final SnapTarget mLastSplitTarget;
    private final SnapTarget mMiddleTarget;
    private final float mMinDismissVelocityPxPerSecond;
    private final float mMinFlingVelocityPxPerSecond;
    private final int mMinimalSizeResizableTask;
    private MotionSpec mMotionSpec;
    private final Rect mPinnedTaskbarInsets;
    private final SnapTarget mSecondLastSplitTarget;
    private final SnapTarget mSecondSplitTarget;
    private final int mSnapMode;
    private final ArrayList<SnapTarget> mTargets;
    private final int mTaskHeightInMinimizedMode;

    public DividerSnapAlgorithm(Resources resources, int i, int i2, int i3, boolean z, Rect rect, Rect rect2, int i4, int i5, boolean z2, boolean z3) {
        ArrayList<SnapTarget> arrayList = new ArrayList<>();
        this.mTargets = arrayList;
        Rect rect3 = new Rect();
        this.mInsets = rect3;
        Rect rect4 = new Rect();
        this.mPinnedTaskbarInsets = rect4;
        this.mMinFlingVelocityPxPerSecond = resources.getDisplayMetrics().density * 400.0f;
        this.mMinDismissVelocityPxPerSecond = resources.getDisplayMetrics().density * 600.0f;
        this.mDividerSize = i3;
        this.mDisplayWidth = i;
        this.mDisplayHeight = i2;
        this.mIsLeftRightSplit = z;
        this.mDockSide = i4;
        rect3.set(rect);
        rect4.set(rect2);
        if (!DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT_BUGFIX.isTrue() || i5 == 0) {
            this.mSnapMode = 5;
        } else {
            this.mSnapMode = z2 ? 3 : resources.getInteger(R.integer.config_jobSchedulerUserGracePeriod);
        }
        this.mFreeSnapMode = resources.getBoolean(R.bool.config_enableActivityRecognitionHardwareOverlay);
        this.mFixedRatio = resources.getFraction(R.fraction.docked_stack_divider_fixed_ratio, 1, 1);
        this.mMinimalSizeResizableTask = resources.getDimensionPixelSize(R.dimen.harmful_app_name_padding_left);
        this.mCalculateRatiosBasedOnAvailableSpace = resources.getBoolean(R.bool.config_mms_content_disposition_support);
        this.mAllowOffscreenRatios = SplitScreenUtils.allowOffscreenRatios(resources);
        this.mTaskHeightInMinimizedMode = z3 ? resources.getDimensionPixelSize(17105812) : 0;
        calculateTargets();
        SnapTarget snapTarget = arrayList.get(arrayList.size() / 2);
        this.mMiddleTarget = snapTarget;
        snapTarget.isMiddleTarget = true;
        this.mDismissStartTarget = arrayList.get(0);
        this.mFirstSplitTarget = arrayList.get(1);
        int size = arrayList.size();
        int size2 = SplitSpec.ONE_TARGET.size();
        List<Integer> list = SplitSpec.DISMISS_TARGETS;
        if (size == list.size() + size2) {
            this.mSecondLastSplitTarget = null;
            this.mSecondSplitTarget = null;
        } else {
            if (arrayList.size() == list.size() + SplitSpec.THREE_TARGETS_ONSCREEN.size()) {
                this.mSecondLastSplitTarget = snapTarget;
                this.mSecondSplitTarget = snapTarget;
            } else {
                this.mSecondSplitTarget = arrayList.get(2);
                this.mSecondLastSplitTarget = (SnapTarget) OpaqueKey$$ExternalSyntheticOutline0.m(arrayList, 3);
            }
        }
        this.mLastSplitTarget = (SnapTarget) OpaqueKey$$ExternalSyntheticOutline0.m(arrayList, 2);
        this.mDismissEndTarget = (SnapTarget) OpaqueKey$$ExternalSyntheticOutline0.m(arrayList, 1);
    }

    private void addFixedDivisionTargets(int i) {
        int i2;
        int i3;
        boolean z = this.mIsLeftRightSplit;
        Rect rect = this.mInsets;
        int i4 = z ? rect.left : rect.top;
        if (z) {
            i2 = this.mDisplayWidth;
            i3 = this.mInsets.right;
        } else {
            i2 = this.mDisplayHeight;
            i3 = this.mInsets.bottom;
        }
        int i5 = i2 - i3;
        int iMax = ((int) (this.mFixedRatio * (i5 - i4))) - (this.mDividerSize / 2);
        if (this.mCalculateRatiosBasedOnAvailableSpace) {
            iMax = Math.max(iMax, this.mMinimalSizeResizableTask);
        }
        int i6 = i4 + iMax;
        int i7 = (i5 - iMax) - this.mDividerSize;
        boolean z2 = iMax >= this.mMinimalSizeResizableTask;
        List<Integer> snapTargetLayout = SplitSpec.getSnapTargetLayout(1, areOffscreenRatiosSupported(), z2);
        if (z2) {
            addNonDismissingTargets(List.of(Integer.valueOf(i6), Integer.valueOf(getMiddleTargetPos()), Integer.valueOf(i7)), snapTargetLayout);
        } else {
            addNonDismissingTargets(List.of(Integer.valueOf(getMiddleTargetPos())), snapTargetLayout);
        }
    }

    private void addFlexHybridSplitTargets(int i) {
        int i2;
        int i3;
        boolean z = this.mIsLeftRightSplit;
        Rect rect = this.mInsets;
        int i4 = z ? rect.left : rect.top;
        if (z) {
            i2 = this.mDisplayWidth;
            i3 = this.mInsets.right;
        } else {
            i2 = this.mDisplayHeight;
            i3 = this.mInsets.bottom;
        }
        int i5 = i2 - i3;
        Rect rect2 = this.mPinnedTaskbarInsets;
        int i6 = z ? rect2.left : rect2.top;
        Rect rect3 = this.mPinnedTaskbarInsets;
        int i7 = z ? rect3.right : rect3.bottom;
        if (!areOffscreenRatiosSupported()) {
            int iMax = Math.max(((int) ((i5 - i4) * 0.33f)) - (this.mDividerSize / 2), this.mMinimalSizeResizableTask);
            addNonDismissingTargets(List.of(Integer.valueOf(i4 + iMax), Integer.valueOf(getMiddleTargetPos()), Integer.valueOf((i5 - iMax) - this.mDividerSize)), SplitSpec.getSnapTargetLayout(5, areOffscreenRatiosSupported(), true));
            return;
        }
        int asInt = ((int) (i * 0.1f)) + IntStream.of(getStartInset(), getEndInset(), i6, i7).max().getAsInt();
        int i8 = this.mDividerSize;
        int i9 = asInt - (i8 / 2);
        int iMax2 = Math.max(((int) ((i5 - i4) * 0.33f)) - (i8 / 2), this.mMinimalSizeResizableTask);
        int i10 = this.mDividerSize;
        addNonDismissingTargets(List.of(Integer.valueOf(i9), Integer.valueOf(i4 + iMax2), Integer.valueOf(getMiddleTargetPos()), Integer.valueOf((i5 - iMax2) - i10), Integer.valueOf((i - i9) - i10)), SplitSpec.getSnapTargetLayout(5, areOffscreenRatiosSupported(), true));
    }

    private void addMinimizedTarget(int i) {
        int i2 = this.mTaskHeightInMinimizedMode;
        Rect rect = this.mInsets;
        int i3 = i2 + rect.top;
        if (this.mIsLeftRightSplit) {
            if (i == 1) {
                i3 += rect.left;
            } else if (i == 3) {
                i3 = ((this.mDisplayWidth - i3) - rect.right) - this.mDividerSize;
            }
        }
        this.mTargets.add(new SnapTarget(i3, 13));
    }

    private void addNonDismissingTargets(List<Integer> list, List<Integer> list2) {
        if (list.size() != list2.size()) {
            Path$$ExternalSyntheticBUOutline0.m$1("unexpected number of snap positions");
            return;
        }
        for (int i = 0; i < list2.size(); i++) {
            this.mTargets.add(new SnapTarget(list.get(i).intValue(), list2.get(i).intValue()));
        }
    }

    private void addRatio16_9Targets(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z = this.mIsLeftRightSplit;
        Rect rect = this.mInsets;
        int i6 = z ? rect.left : rect.top;
        if (z) {
            i2 = this.mDisplayWidth;
            i3 = this.mInsets.right;
        } else {
            i2 = this.mDisplayHeight;
            i3 = this.mInsets.bottom;
        }
        int i7 = i2 - i3;
        Rect rect2 = this.mInsets;
        int i8 = z ? rect2.top : rect2.left;
        if (z) {
            i4 = this.mDisplayHeight;
            i5 = this.mInsets.bottom;
        } else {
            i4 = this.mDisplayWidth;
            i5 = this.mInsets.right;
        }
        int iFloor = (int) Math.floor(((i4 - i5) - i8) * 0.5625f);
        int i9 = i6 + iFloor;
        int i10 = (i7 - iFloor) - this.mDividerSize;
        boolean z2 = iFloor >= this.mMinimalSizeResizableTask;
        List<Integer> snapTargetLayout = SplitSpec.getSnapTargetLayout(0, areOffscreenRatiosSupported(), z2);
        if (z2) {
            addNonDismissingTargets(List.of(Integer.valueOf(i9), Integer.valueOf(getMiddleTargetPos()), Integer.valueOf(i10)), snapTargetLayout);
        } else {
            addNonDismissingTargets(List.of(Integer.valueOf(getMiddleTargetPos())), snapTargetLayout);
        }
    }

    private void calculateTargets() {
        this.mTargets.clear();
        int i = this.mIsLeftRightSplit ? this.mDisplayWidth : this.mDisplayHeight;
        int i2 = -this.mDividerSize;
        if (this.mDockSide == 3) {
            i2 += this.mInsets.left;
        }
        this.mTargets.add(new SnapTarget(i2, 11, 0.35f));
        int i3 = this.mSnapMode;
        if (i3 == 0) {
            addRatio16_9Targets(i);
        } else if (i3 == 1) {
            addFixedDivisionTargets(i);
        } else if (i3 == 2) {
            this.mTargets.add(new SnapTarget(getMiddleTargetPos(), 1));
        } else if (i3 == 3) {
            addMinimizedTarget(this.mDockSide);
        } else if (i3 == 5) {
            addFlexHybridSplitTargets(i);
        }
        this.mTargets.add(new SnapTarget(i, 12, 0.35f));
    }

    private int getEndInset() {
        boolean z = this.mIsLeftRightSplit;
        Rect rect = this.mInsets;
        return z ? rect.right : rect.bottom;
    }

    private int getMiddleTargetPos() {
        return DockedDividerUtils.calculateMiddlePosition(this.mIsLeftRightSplit, this.mInsets, this.mDisplayWidth, this.mDisplayHeight, this.mDividerSize);
    }

    private int getStartInset() {
        boolean z = this.mIsLeftRightSplit;
        Rect rect = this.mInsets;
        return z ? rect.left : rect.top;
    }

    private boolean shouldApplyFreeSnapMode(int i) {
        return this.mFreeSnapMode && isFirstSplitTargetAvailable() && isLastSplitTargetAvailable() && this.mFirstSplitTarget.position < i && i < this.mLastSplitTarget.position;
    }

    private SnapTarget snap(int i, boolean z) {
        if (shouldApplyFreeSnapMode(i)) {
            return new SnapTarget(i, 10);
        }
        int size = this.mTargets.size();
        int i2 = -1;
        float f = Float.MAX_VALUE;
        int i3 = 0;
        while (true) {
            ArrayList<SnapTarget> arrayList = this.mTargets;
            if (i3 >= size) {
                return arrayList.get(i2);
            }
            SnapTarget snapTarget = arrayList.get(i3);
            float fAbs = Math.abs(i - snapTarget.position);
            if (z) {
                fAbs /= snapTarget.distanceMultiplier;
            }
            if (fAbs < f) {
                i2 = i3;
                f = fAbs;
            }
            i3++;
        }
    }

    public boolean areOffscreenRatiosSupported() {
        return this.mAllowOffscreenRatios;
    }

    public float calculateDismissingFraction(int i) {
        if (i < this.mFirstSplitTarget.position) {
            return 1.0f - ((i - getStartInset()) / (this.mFirstSplitTarget.position - getStartInset()));
        }
        if (i > this.mLastSplitTarget.position) {
            return (i - r0) / ((this.mDismissEndTarget.position - r0) - this.mDividerSize);
        }
        return 0.0f;
    }

    public int calculateNearestSnapPosition(int i) {
        return snap(i, true).snapPosition;
    }

    public SnapTarget calculateNonDismissingSnapTarget(int i) {
        SnapTarget snapTargetSnap = snap(i, false);
        return snapTargetSnap == this.mDismissStartTarget ? this.mFirstSplitTarget : snapTargetSnap == this.mDismissEndTarget ? this.mLastSplitTarget : snapTargetSnap;
    }

    public SnapTarget calculateSnapTarget(int i, float f, boolean z) {
        return (i >= this.mFirstSplitTarget.position || f >= (-this.mMinDismissVelocityPxPerSecond)) ? (i <= this.mLastSplitTarget.position || f <= this.mMinDismissVelocityPxPerSecond) ? Math.abs(f) < this.mMinFlingVelocityPxPerSecond ? snap(i, z) : f < 0.0f ? snapToPrev(i) : snapToNext(i) : this.mDismissEndTarget : this.mDismissStartTarget;
    }

    public SnapTarget findSnapTarget(@SplitScreenConstants.SnapPosition int i) {
        ArrayList<SnapTarget> arrayList = this.mTargets;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            SnapTarget snapTarget = arrayList.get(i2);
            i2++;
            SnapTarget snapTarget2 = snapTarget;
            if (snapTarget2.snapPosition == i) {
                return snapTarget2;
            }
        }
        return null;
    }

    public SnapTarget getDismissEndTarget() {
        return this.mDismissEndTarget;
    }

    public SnapTarget getDismissStartTarget() {
        return this.mDismissStartTarget;
    }

    public SnapTarget getFirstSplitTarget() {
        return this.mFirstSplitTarget;
    }

    public SnapTarget getLastSplitTarget() {
        return this.mLastSplitTarget;
    }

    public SnapTarget getMiddleTarget() {
        return this.mMiddleTarget;
    }

    public MotionSpec getMotionSpec(Resources resources) {
        if (this.mMotionSpec == null) {
            this.mMotionSpec = MagneticDividerUtils.generateMotionSpec(this.mTargets, resources);
        }
        return this.mMotionSpec;
    }

    public Integer getPositionBySnapPosition(@SplitScreenConstants.SnapPosition int i) {
        ArrayList<SnapTarget> arrayList = this.mTargets;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            SnapTarget snapTarget = arrayList.get(i2);
            i2++;
            SnapTarget snapTarget2 = snapTarget;
            if (snapTarget2.snapPosition == i) {
                return Integer.valueOf(snapTarget2.getPosition());
            }
        }
        return null;
    }

    public SnapTarget getSecondLastSplitTarget() {
        return this.mSecondLastSplitTarget;
    }

    public SnapTarget getSecondSplitTarget() {
        return this.mSecondSplitTarget;
    }

    public int getSnapMode() {
        return this.mSnapMode;
    }

    public boolean isFirstSplitTargetAvailable() {
        return this.mFirstSplitTarget != this.mMiddleTarget;
    }

    public boolean isLastSplitTargetAvailable() {
        return this.mLastSplitTarget != this.mMiddleTarget;
    }

    public boolean isSecondLastSplitTargetAvailable() {
        SnapTarget snapTarget = this.mSecondLastSplitTarget;
        return (snapTarget == this.mMiddleTarget || snapTarget == null) ? false : true;
    }

    public boolean isSecondSplitTargetAvailable() {
        SnapTarget snapTarget = this.mSecondSplitTarget;
        return (snapTarget == this.mMiddleTarget || snapTarget == null) ? false : true;
    }

    public boolean showMiddleSplitTargetForAccessibility() {
        return this.mTargets.size() + (-2) > 1;
    }

    public SnapTarget snapToNext(int i) {
        for (int i2 = 0; i2 < this.mTargets.size(); i2++) {
            SnapTarget snapTarget = this.mTargets.get(i2);
            if (snapTarget.getPosition() > i) {
                return snapTarget;
            }
        }
        return this.mDismissEndTarget;
    }

    public SnapTarget snapToPrev(int i) {
        for (int size = this.mTargets.size() - 1; size >= 0; size--) {
            SnapTarget snapTarget = this.mTargets.get(size);
            if (snapTarget.getPosition() < i) {
                return snapTarget;
            }
        }
        return this.mDismissStartTarget;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class SnapTarget {
        private final float distanceMultiplier;
        public boolean isMiddleTarget;
        public final int position;

        @SplitScreenConstants.SnapPosition
        public final int snapPosition;

        public SnapTarget(int i, @SplitScreenConstants.SnapPosition int i2, float f) {
            this.position = i;
            this.snapPosition = i2;
            this.distanceMultiplier = f;
        }

        public int getPosition() {
            return this.position;
        }

        public SnapTarget(int i, @SplitScreenConstants.SnapPosition int i2) {
            this(i, i2, 1.0f);
        }
    }

    public DividerSnapAlgorithm(Resources resources, int i, int i2, int i3, boolean z, Rect rect, Rect rect2, int i4, int i5) {
        this(resources, i, i2, i3, z, rect, rect2, i4, i5, false, true);
    }
}
