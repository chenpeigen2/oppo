package com.android.wm.shell.common.split;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.Surface;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.internal.os.SomeArgs;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.split.DividerSnapAlgorithm;
import com.android.wm.shell.splitscreen.MinimalTaskOverlay;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.oplus.splitscreen.DividerUtils;
import com.oplus.splitscreen.SplitScreenStateChangedDispatcher;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SplitLayoutExt {
    private DisplayLayout mDisplayLayout;
    private ShellExecutor mMainExecutor;
    private final SplitLayout mSplitLayout;
    private final Rect mSnapAlgorithmInsets = new Rect();
    private int mLastImeTargetPosition = -1;

    public SplitLayoutExt(SplitLayout splitLayout) {
        this.mSplitLayout = splitLayout;
    }

    private static Rect getDisplayInsets(Context context) {
        return ((WindowManager) context.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout()).toRect();
    }

    private Rect getStableInsetsInner(Context context, Rect rect) {
        if (rect != null) {
            return rect;
        }
        if (!useDisplayStableInsets()) {
            return getDisplayInsets(context);
        }
        Rect rect2 = new Rect(this.mDisplayLayout.stableInsets());
        if (context.getResources().getConfiguration().windowConfiguration.getRotation() != 3) {
            rect2.left = 0;
        }
        rect2.top = 0;
        return rect2;
    }

    private boolean useDisplayStableInsets() {
        return this.mDisplayLayout != null && MinimalTaskOverlay.isDeviceSupport() && MinimalTaskOverlay.isDisplaySupport();
    }

    public boolean atFirstSplitTarget() {
        return this.mSplitLayout.getDividerPosition() == this.mSplitLayout.mDividerSnapAlgorithm.getFirstSplitTarget().position;
    }

    public boolean atLastSplitTarget() {
        return this.mSplitLayout.getDividerPosition() == this.mSplitLayout.mDividerSnapAlgorithm.getLastSplitTarget().position;
    }

    public DisplayLayout getDisplayLayout() {
        return this.mDisplayLayout;
    }

    public int getDividerCurrentMotionPosition(Rect rect, Rect rect2, int i) {
        int i2;
        int i3;
        if (this.mSplitLayout.isLeftRightSplit()) {
            i2 = rect.left + i;
            i3 = rect2.left;
        } else {
            i2 = rect.top + i;
            i3 = rect2.top;
        }
        return i2 - i3;
    }

    public int getDividerInsets(Resources resources) {
        return DividerUtils.sHasColorSplitFeature ? resources.getDimensionPixelSize(R.dimen.oplus_docked_stack_divider_insets) : resources.getDimensionPixelSize(android.R.dimen.indeterminate_progress_alpha_14);
    }

    public int getDividerSize(Resources resources) {
        return DividerUtils.getDividerSize(resources);
    }

    public int getMiddleTargetPosition() {
        return this.mSplitLayout.mDividerSnapAlgorithm.getMiddleTarget().position;
    }

    public Rect getSnapAlgorithmInsets() {
        return new Rect(this.mSnapAlgorithmInsets);
    }

    public Rect getStableInsets(Context context, Rect rect) {
        Rect stableInsetsInner = getStableInsetsInner(context, rect);
        this.mSnapAlgorithmInsets.set(stableInsetsInner);
        return stableInsetsInner;
    }

    public int hookImePositionIfNeeded(int i, boolean z, boolean z2, boolean z3) {
        SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
        int i2 = this.mLastImeTargetPosition;
        if (i != -1) {
            splitToggleHelper.getClass();
        } else {
            SplitScreenController splitScreenController = splitToggleHelper.mDivider;
            boolean zHasChildTask = splitScreenController != null ? splitScreenController.getExtImpl().hasChildTask(true) : false;
            SplitScreenController splitScreenController2 = splitToggleHelper.mDivider;
            boolean zHasChildTask2 = splitScreenController2 != null ? splitScreenController2.getExtImpl().hasChildTask(false) : false;
            if (zHasChildTask && zHasChildTask2 && !z2 && !z3) {
                i = i2 != -1 ? i2 : 1;
            }
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("hookImePositionIfNeeded  newImePos=", i, i2, ",lastPos=", ",mainHasChild=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(",sideHasChild=", ",isLand=", sbM, zHasChildTask, zHasChildTask2);
            KeyguardLogger$$ExternalSyntheticOutline0.m(",showing=", ", isFloating=", sbM, z, z2);
            sbM.append(z3);
            LogUtil.debugD("SplitToggleHelper", sbM.toString());
        }
        this.mLastImeTargetPosition = i;
        return i;
    }

    public SomeArgs hookImeTargetYOffsetWhenBeyondScreen(SplitLayout splitLayout, int i, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
        boolean z = splitToggleHelper.mHasLargeScreenFeature;
        SomeArgs someArgsObtain = SomeArgs.obtain();
        SplitScreenController splitScreenController = splitToggleHelper.mDivider;
        boolean z2 = false;
        boolean zIsSplitScreenVisible = splitScreenController != null ? splitScreenController.isSplitScreenVisible() : false;
        Rect rootBounds = splitLayout != null ? splitLayout.getRootBounds() : null;
        boolean z3 = rootBounds != null && rootBounds.width() < rootBounds.height();
        SplitScreenController splitScreenController2 = splitToggleHelper.mDivider;
        ActivityManager.RunningTaskInfo targetPosTask = splitScreenController2 != null ? splitScreenController2.getExtImpl().getTargetPosTask(true) : null;
        int displayRotation = targetPosTask != null ? targetPosTask.configuration.windowConfiguration.getDisplayRotation() : -1;
        Rect bounds = targetPosTask != null ? targetPosTask.configuration.windowConfiguration.getBounds() : null;
        SplitScreenController splitScreenController3 = splitToggleHelper.mDivider;
        ActivityManager.RunningTaskInfo targetPosTask2 = splitScreenController3 != null ? splitScreenController3.getExtImpl().getTargetPosTask(false) : null;
        int displayRotation2 = targetPosTask2 != null ? targetPosTask2.configuration.windowConfiguration.getDisplayRotation() : -1;
        Rect bounds2 = targetPosTask2 != null ? targetPosTask2.configuration.windowConfiguration.getBounds() : null;
        if ((z || i == 0 || !zIsSplitScreenVisible || displayRotation != 0 || displayRotation2 != 0 || !z3 || i3 != 1 || bounds == null || bounds.isEmpty() || bounds.bottom + i > 0) && (z || !zIsSplitScreenVisible || i >= 0 || !z3 || i3 != 1 || rootBounds == null || rootBounds.isEmpty() || bounds == null || bounds.isEmpty() || bounds2 == null || bounds2.isEmpty() || (i5 = rootBounds.left) != bounds.top || i5 != bounds2.top || (i6 = rootBounds.right) != bounds.bottom || i6 != bounds2.bottom)) {
            i4 = i;
        } else {
            i4 = i2;
            z2 = true;
        }
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("hookImeTargetYOffsetWhenBeyondScreen  beyond=", i4, ",res=", ",targetYOffset=", z2);
        RectList$$ExternalSyntheticOutline0.m(i, i2, ",last=", ",isNormal=", sbM);
        PromptIconState$$ExternalSyntheticOutline0.m(i3, ",layout{orient=", ",isPortal=", sbM, zIsSplitScreenVisible);
        sbM.append(z3);
        sbM.append(",rootBounds=");
        sbM.append(rootBounds);
        sbM.append("},task{top=");
        sbM.append(Surface.rotationToString(displayRotation));
        sbM.append(",bottom=");
        sbM.append(Surface.rotationToString(displayRotation2));
        sbM.append(",topRect=");
        sbM.append(bounds);
        sbM.append(",bottomRect=");
        sbM.append(bounds2);
        sbM.append("},mHasLargeScreen=");
        sbM.append(z);
        LogUtil.debugD("SplitToggleHelper", sbM.toString());
        someArgsObtain.arg1 = Boolean.valueOf(z2);
        someArgsObtain.argi3 = i4;
        return someArgsObtain;
    }

    public void notifySplitRatioChange() {
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        float f = rect2.right - rect.left;
        float fWidth = rect.width() / f;
        float fHeight = rect.height() / (rect2.bottom - rect.top);
        if (rect2.top > rect.top) {
            fWidth = fHeight;
        }
        SplitScreenStateChangedDispatcher.getInstance().getClass();
        LogUtil.debugD("SplitScreenStateChangedDispatcher", "notifySplitRatioChanged splitRatio: " + fWidth);
        Bundle bundle = new Bundle();
        bundle.putFloat("splitRatio", fWidth);
        SplitScreenStateChangedDispatcher.notifySplitScreenManager("splitRatioChange", bundle, Boolean.FALSE);
    }

    public void runOnMainThread(Runnable runnable) {
        ShellExecutor shellExecutor = this.mMainExecutor;
        if (shellExecutor == null) {
            runnable.run();
        } else {
            shellExecutor.execute(runnable);
        }
    }

    public void setDisplayLayout(DisplayLayout displayLayout) {
        this.mDisplayLayout = displayLayout;
    }

    public void setMainExecutor(ShellExecutor shellExecutor) {
        this.mMainExecutor = shellExecutor;
    }

    public void snapToDismissTarget(boolean z) {
        SplitLayout splitLayout = this.mSplitLayout;
        if (z) {
            splitLayout.snapToTarget(splitLayout.getDividerPosition(), this.mSplitLayout.mDividerSnapAlgorithm.getDismissStartTarget());
        } else {
            splitLayout.snapToTarget(splitLayout.getDividerPosition(), this.mSplitLayout.mDividerSnapAlgorithm.getDismissEndTarget());
        }
    }

    public void toggleFirstLastSplitTarget(boolean z) {
        DividerSnapAlgorithm.SnapTarget lastSplitTarget = atFirstSplitTarget() ? this.mSplitLayout.mDividerSnapAlgorithm.getLastSplitTarget() : atLastSplitTarget() ? this.mSplitLayout.mDividerSnapAlgorithm.getFirstSplitTarget() : null;
        if (lastSplitTarget != null) {
            SplitLayout splitLayout = this.mSplitLayout;
            if (z) {
                splitLayout.snapToTarget(splitLayout.getDividerPosition(), lastSplitTarget);
            } else {
                splitLayout.setDividerPosition(lastSplitTarget.position, true);
            }
        }
    }

    public void updateFoldDividerPositionIfNeed(ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2, boolean z) {
        int i;
        Configuration configuration = runningTaskInfo.configuration;
        int[] iArr = DividerUtils.HOME_AND_RECENTS;
        boolean zIsLargeScreen = DividerUtils.isLargeScreen(configuration.smallestScreenWidthDp);
        boolean zIsLargeScreen2 = DividerUtils.isLargeScreen(runningTaskInfo2.configuration.smallestScreenWidthDp);
        if (zIsLargeScreen != zIsLargeScreen2) {
            if (zIsLargeScreen2) {
                i = this.mSplitLayout.mDividerSnapAlgorithm.getMiddleTarget().position;
            } else {
                SplitLayout splitLayout = this.mSplitLayout;
                i = z ? splitLayout.mDividerSnapAlgorithm.getLastSplitTarget().position : splitLayout.mDividerSnapAlgorithm.getFirstSplitTarget().position;
            }
            this.mSplitLayout.setDividerPosition(i, false);
        }
    }
}
