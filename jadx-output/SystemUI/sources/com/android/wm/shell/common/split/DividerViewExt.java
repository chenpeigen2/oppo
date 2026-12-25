package com.android.wm.shell.common.split;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.split.DividerSnapAlgorithm;
import com.android.wm.shell.splitscreen.DividerOrientation;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.oplus.splitscreen.DividerUtils;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.SplitToggleHelper$$ExternalSyntheticLambda1;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.splitscreen.util.StackDividerSharedPreferenceHelper;
import com.oplus.splitscreen.util.StackDividerStatisticUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class DividerViewExt {
    private static final String TAG = "DividerViewExt";
    private DividerView mDividerView;
    private boolean mForceHidden;
    private boolean mHasActionDown = false;
    private final boolean mEnable = SplitToggleHelper.getInstance().mHasColorSplitFeature;

    public DividerViewExt(DividerView dividerView) {
        this.mDividerView = dividerView;
    }

    public boolean disableDoubleTap() {
        return this.mEnable;
    }

    public void initDividerBackgroundWidth(View view) {
        if (this.mEnable) {
            Context context = view.getContext();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int dividerSize = DividerUtils.getDividerSize(context.getResources());
            if (DividerOrientation.isHorizontalDivision(context)) {
                layoutParams.height = dividerSize;
            } else {
                layoutParams.width = dividerSize;
            }
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean interceptOnTouchIfNeeded(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            int r6 = r7.getAction()
            r6 = r6 & 255(0xff, float:3.57E-43)
            r7 = 0
            r0 = 1
            if (r6 == 0) goto L20
            if (r6 == r0) goto L18
            r1 = 2
            if (r6 == r1) goto L13
            r1 = 3
            if (r6 == r1) goto L18
            goto L6e
        L13:
            boolean r5 = r5.mHasActionDown
            if (r5 != 0) goto L6e
            return r0
        L18:
            boolean r6 = r5.mHasActionDown
            if (r6 != 0) goto L1d
            return r0
        L1d:
            r5.mHasActionDown = r7
            goto L6e
        L20:
            com.oplus.splitscreen.SplitToggleHelper r6 = com.oplus.splitscreen.SplitToggleHelper.getInstance()
            com.android.wm.shell.splitscreen.SplitScreenController r1 = r6.mDivider
            if (r1 == 0) goto L31
            com.android.wm.shell.splitscreen.SplitScreenControllerExt r1 = r1.getExtImpl()
            boolean r1 = r1.isSplitDecorManagerIdle(r0)
            goto L32
        L31:
            r1 = r0
        L32:
            com.android.wm.shell.splitscreen.SplitScreenController r6 = r6.mDivider
            if (r6 == 0) goto L3f
            com.android.wm.shell.splitscreen.SplitScreenControllerExt r6 = r6.getExtImpl()
            boolean r6 = r6.isSplitDecorManagerIdle(r7)
            goto L40
        L3f:
            r6 = r0
        L40:
            if (r1 == 0) goto L46
            if (r6 == 0) goto L46
            r2 = r0
            goto L47
        L46:
            r2 = r7
        L47:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "isSplitDecorManagerIdle  main="
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = ",side="
            r3.append(r1)
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            java.lang.String r1 = "SplitToggleHelper"
            com.oplus.splitscreen.util.LogUtil.debugD(r1, r6)
            if (r2 != 0) goto L6c
            java.lang.String r5 = "DividerViewExt"
            java.lang.String r6 = "interceptOnTouchIfNeeded-ACTION_DOWN  busy"
            com.oplus.splitscreen.util.LogUtil.debugD(r5, r6)
            return r0
        L6c:
            r5.mHasActionDown = r0
        L6e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.split.DividerViewExt.interceptOnTouchIfNeeded(android.view.View, android.view.MotionEvent):boolean");
    }

    public boolean isEnable() {
        return this.mEnable;
    }

    public boolean isForceHidden() {
        return this.mForceHidden;
    }

    public boolean isLandscape(Context context) {
        return !DividerOrientation.isHorizontalDivision(context);
    }

    public void onDividerDragging(Context context, int i, SplitLayout splitLayout) {
    }

    public void onDividerEndDrag(DividerSnapAlgorithm.SnapTarget snapTarget, DividerSnapAlgorithm dividerSnapAlgorithm) {
        if (snapTarget.snapPosition != 10) {
            SplitToggleHelper.getInstance().setExitType(5);
            SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
            splitToggleHelper.mIsSnappingToDismiss = true;
            LogUtil.debugD("SplitToggleHelper", "setIsSnappingToDismiss -> true");
            splitToggleHelper.mMainExecutor.executeDelayed(splitToggleHelper.mResetIsSnappingToDismiss, 800L);
            return;
        }
        if (SplitToggleHelper.getInstance().mHasLargeScreenFeature) {
            SplitToggleHelper splitToggleHelper2 = SplitToggleHelper.getInstance();
            if (StackDividerSharedPreferenceHelper.getInstance(splitToggleHelper2.mContext).mSharedPreference.getBoolean("adjust_to_max_width", false)) {
                return;
            }
            if (snapTarget.position == dividerSnapAlgorithm.getFirstSplitTarget().position || snapTarget.position == dividerSnapAlgorithm.getLastSplitTarget().position) {
                ShellExecutor shellExecutor = splitToggleHelper2.mMainExecutor;
                SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda1 = new SplitToggleHelper$$ExternalSyntheticLambda1(1);
                splitToggleHelper$$ExternalSyntheticLambda1.f$0 = splitToggleHelper2;
                VarHandle.storeStoreFence();
                shellExecutor.execute(splitToggleHelper$$ExternalSyntheticLambda1);
            }
        }
    }

    public void onDividerStartDrag() {
        StackDividerStatisticUtils.getSplitScreenMenuOperationInfo().mDragSplitLine = 1;
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController != null) {
            splitScreenController.getExtImpl().onDividerStartDrag();
        }
    }

    public boolean onSingleTapUp(SplitLayout splitLayout) {
        return this.mEnable;
    }

    public boolean releaseTouching() {
        return this.mEnable;
    }

    public void setForceHidden(boolean z) {
        if (z == this.mForceHidden) {
            return;
        }
        this.mForceHidden = z;
    }

    public boolean setTouching() {
        return this.mEnable;
    }
}
