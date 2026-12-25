package com.android.wm.shell.hierarchy.experimental.testsplit;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.window.WindowContainerTransaction;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.experimental.testsplit.SplitWindowManager;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SplitDividerController implements SplitWindowManager.DividerDragListener {
    private static final String TAG = "SplitDividerController";
    private final DividerCallback mCallback;
    private final Context mContext;
    private final SplitWindowManager mHorizontalDivider;
    private final SplitWindowManager mVerticalDivider;
    private boolean mIsVerticalDividerInitialized = false;
    private boolean mIsHorizontalDividerInitialized = false;
    private boolean mIsLeftRightSplit = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DividerCallback {
        int getActiveContainerCount();

        Container getSplitRoot();

        boolean isLeftRightSplit();

        void onDismiss(List<Integer> list, WindowContainerTransaction windowContainerTransaction);

        void onLayoutNeeded(boolean z, WindowContainerTransaction windowContainerTransaction);
    }

    public SplitDividerController(Context context, SplitWindowManager splitWindowManager, SplitWindowManager splitWindowManager2, DividerCallback dividerCallback) {
        this.mContext = context;
        this.mVerticalDivider = splitWindowManager;
        this.mHorizontalDivider = splitWindowManager2;
        this.mCallback = dividerCallback;
        splitWindowManager.setDragListener(this);
        splitWindowManager2.setDragListener(this);
    }

    private void handleDismissInteraction(List<Integer> list, int i, boolean z, int i2, Rect rect, WindowContainerTransaction windowContainerTransaction) {
        if (i - list.size() == 2) {
            if (z && i2 == 0) {
                this.mVerticalDivider.setDividerPosition(rect.width() / 2.0f);
            } else if (!z && i2 == 1) {
                this.mHorizontalDivider.setDividerPosition(rect.height() / 2.0f);
            }
        }
        this.mCallback.onDismiss(list, windowContainerTransaction);
    }

    public void cleanup() {
        if (this.mIsVerticalDividerInitialized) {
            this.mVerticalDivider.release();
            this.mIsVerticalDividerInitialized = false;
        }
        if (this.mIsHorizontalDividerInitialized) {
            this.mHorizontalDivider.release();
            this.mIsHorizontalDividerInitialized = false;
        }
    }

    public float getHorizontalDividerPosition() {
        return this.mHorizontalDivider.getDividerPosition();
    }

    public float getVerticalDividerPosition() {
        return this.mVerticalDivider.getDividerPosition();
    }

    @Override // com.android.wm.shell.hierarchy.experimental.testsplit.SplitWindowManager.DividerDragListener
    public void onDividerDragging(int i, int i2, boolean z) {
        Container splitRoot = this.mCallback.getSplitRoot();
        if (splitRoot == null) {
            return;
        }
        RectF bounds = splitRoot.getProps().getBounds();
        Rect rect = new Rect();
        bounds.round(rect);
        SplitWindowManager splitWindowManager = i == 0 ? this.mVerticalDivider : this.mHorizontalDivider;
        splitWindowManager.clampPosition(0.0f, i == 0 ? rect.width() : rect.height());
        int dismissDirection = z ? splitWindowManager.getDismissDirection(rect, i, this.mContext.getResources().getDisplayMetrics().density) : 0;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        int activeContainerCount = this.mCallback.getActiveContainerCount();
        boolean zIsLeftRightSplit = this.mCallback.isLeftRightSplit();
        List<Integer> indicesToDismiss = SplitWindowManager.getIndicesToDismiss(dismissDirection, activeContainerCount, zIsLeftRightSplit, i);
        if (indicesToDismiss.isEmpty()) {
            this.mCallback.onLayoutNeeded(z, windowContainerTransaction);
        } else {
            handleDismissInteraction(indicesToDismiss, activeContainerCount, zIsLeftRightSplit, i, rect, windowContainerTransaction);
        }
    }

    public void updateDividers(int i, Rect rect, boolean z) {
        this.mIsLeftRightSplit = z;
        boolean z2 = i >= 3 || (i == 2 && z);
        boolean z3 = i >= 3 || (i == 2 && !z);
        ChildHelper$$ExternalSyntheticOutline0.m(TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("updateDividers count=", i, " showVert=", " showHoriz=", z2), z3);
        try {
            this.mVerticalDivider.ensureVisible(rect, 0, true, z2);
            this.mIsVerticalDividerInitialized = z2;
        } catch (Exception e) {
            Log.e(TAG, "Failed to update vertical divider", e);
        }
        try {
            this.mHorizontalDivider.ensureVisible(rect, 1, false, z3);
            this.mIsHorizontalDividerInitialized = z3;
        } catch (Exception e2) {
            Log.e(TAG, "Failed to update horizontal divider", e2);
        }
    }

    public void updateLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 * 30;
        Rect rect = null;
        Rect rect2 = (z || i != 3) ? null : new Rect(0, 0, i5, i3);
        if (this.mIsVerticalDividerInitialized) {
            this.mVerticalDivider.updateLayout(true, rect2);
        }
        if (z && i == 3) {
            rect = new Rect(0, 0, i2, i5);
        }
        if (this.mIsHorizontalDividerInitialized) {
            this.mHorizontalDivider.updateLayout(false, rect);
        }
    }
}
