package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RegionBasedLongPressDetector {
    public boolean mAnchorSlopExceeded;
    public float mAnchorSlopOriginX;
    public float mAnchorSlopOriginY;
    public CancelPredicate mCancelPredicate;
    public OnDetectionStateListener mDetectionStateListener;
    public boolean mEnabled;
    public boolean mLastTriggeredIsSubMenuAnchor;
    public ViewParent mLastTriggeredParent;
    public int mLastTriggeredPositionDataIndex;
    public OnLongPressListener mListener;
    public long mLongPressTimeout;
    public RegionBasedLongPressDetector$$ExternalSyntheticLambda0 mPendingLongPress;
    public COUIPopupListWindow$$ExternalSyntheticLambda0 mResolver;
    public int[] mRootLocation;
    public View mRootView;
    public int mState;
    public boolean mSubMenuJustEnteredNoMoveYet;
    public boolean mTargetIsSubMenuAnchor;
    public int[] mTargetLocation;
    public int mTargetPositionDataIndex;
    public Rect mTargetRect;
    public View mTargetView;
    public int mTouchSlop;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface CancelPredicate {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnDetectionStateListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnLongPressListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Target {
        public final boolean hasSubMenu;
        public final boolean isSubMenuAnchor;
        public final int positionDataIndex;
        public final View view;

        public Target(View view, int i, boolean z, boolean z2) {
            this.view = view;
            this.positionDataIndex = i;
            this.hasSubMenu = z;
            this.isSubMenuAnchor = z2;
        }
    }

    public long getLongPressTimeout() {
        return this.mLongPressTimeout;
    }

    public final boolean isPointInTargetView(float f, float f2) {
        int[] iArr = this.mRootLocation;
        int[] iArr2 = this.mTargetLocation;
        if (this.mTargetView == null) {
            return false;
        }
        this.mRootView.getLocationOnScreen(iArr);
        this.mTargetView.getLocationOnScreen(iArr2);
        float f3 = f + iArr[0];
        float f4 = f2 + iArr[1];
        Rect rect = this.mTargetRect;
        int i = iArr2[0];
        rect.set(i, iArr2[1], this.mTargetView.getWidth() + i, this.mTargetView.getHeight() + iArr2[1]);
        return this.mTargetRect.contains((int) f3, (int) f4);
    }

    public final void scheduleLongPress() {
        if (!this.mTargetIsSubMenuAnchor || this.mLastTriggeredParent == null || this.mLastTriggeredIsSubMenuAnchor || this.mAnchorSlopExceeded) {
            RegionBasedLongPressDetector$$ExternalSyntheticLambda0 regionBasedLongPressDetector$$ExternalSyntheticLambda0 = this.mPendingLongPress;
            if (regionBasedLongPressDetector$$ExternalSyntheticLambda0 != null) {
                this.mRootView.removeCallbacks(regionBasedLongPressDetector$$ExternalSyntheticLambda0);
                this.mPendingLongPress = null;
            }
            View view = this.mTargetView;
            int i = this.mTargetPositionDataIndex;
            boolean z = this.mTargetIsSubMenuAnchor;
            RegionBasedLongPressDetector$$ExternalSyntheticLambda0 regionBasedLongPressDetector$$ExternalSyntheticLambda02 = new RegionBasedLongPressDetector$$ExternalSyntheticLambda0();
            regionBasedLongPressDetector$$ExternalSyntheticLambda02.f$0 = this;
            regionBasedLongPressDetector$$ExternalSyntheticLambda02.f$1 = view;
            regionBasedLongPressDetector$$ExternalSyntheticLambda02.f$2 = i;
            regionBasedLongPressDetector$$ExternalSyntheticLambda02.f$3 = z;
            VarHandle.storeStoreFence();
            this.mPendingLongPress = regionBasedLongPressDetector$$ExternalSyntheticLambda02;
            this.mRootView.postDelayed(regionBasedLongPressDetector$$ExternalSyntheticLambda02, this.mLongPressTimeout);
        }
    }

    public void setCancelPredicate(CancelPredicate cancelPredicate) {
        this.mCancelPredicate = cancelPredicate;
    }

    public void setEnabled(boolean z) {
        if (!z) {
            stopDetection();
        }
        this.mEnabled = z;
    }

    public void setLongPressTimeout(long j) {
        if (j <= 0) {
            j = ViewConfiguration.getLongPressTimeout();
        }
        this.mLongPressTimeout = j;
    }

    public void setOnDetectionStateListener(OnDetectionStateListener onDetectionStateListener) {
        this.mDetectionStateListener = onDetectionStateListener;
    }

    public void setOnLongPressListener(OnLongPressListener onLongPressListener) {
        this.mListener = onLongPressListener;
    }

    public void setSubMenuJustEntered(boolean z) {
        if (z && this.mLastTriggeredParent == null) {
            return;
        }
        this.mSubMenuJustEnteredNoMoveYet = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startDetection(float r12, float r13) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.poplist.RegionBasedLongPressDetector.startDetection(float, float):void");
    }

    public final void stopDetection() {
        this.mAnchorSlopExceeded = false;
        OnDetectionStateListener onDetectionStateListener = this.mDetectionStateListener;
        if (onDetectionStateListener != null) {
            ((COUIPopupListWindow.AnonymousClass6) onDetectionStateListener).this$0.mListUnderDetectionForLongPress = null;
        }
        RegionBasedLongPressDetector$$ExternalSyntheticLambda0 regionBasedLongPressDetector$$ExternalSyntheticLambda0 = this.mPendingLongPress;
        if (regionBasedLongPressDetector$$ExternalSyntheticLambda0 != null) {
            this.mRootView.removeCallbacks(regionBasedLongPressDetector$$ExternalSyntheticLambda0);
            this.mPendingLongPress = null;
        }
        this.mState = 0;
        this.mTargetView = null;
        this.mTargetIsSubMenuAnchor = false;
    }
}
