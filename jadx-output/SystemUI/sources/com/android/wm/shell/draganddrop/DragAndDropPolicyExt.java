package com.android.wm.shell.draganddrop;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Message;
import android.util.TypedValue;
import android.view.DragEvent;
import android.view.SurfaceControl;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.splitscreen.SplitScreenControllerExt;
import com.oplus.splitscreen.DividerUtils;
import com.oplus.splitscreen.OplusRunningTaskInfo;
import com.oplus.splitscreen.SplitScreenDragIconPanel;
import com.oplus.splitscreen.SplitScreenDragIconPanel$$ExternalSyntheticLambda0;
import com.oplus.splitscreen.SplitScreenDragIconPanel.DropAnimationListener;
import com.oplus.splitscreen.SplitScreenDragIconPanel.ScalePaneListener;
import com.oplus.splitscreen.SplitScreenStateChangedDispatcher;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.zoom.OplusZoomFeature;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DragAndDropPolicyExt {
    private static final float LEFT_OR_TOP = 0.325f;
    private static final float RIGHT_OR_BOTTOM = 0.675f;
    private static final int SIZE_NUM_1 = 1;
    private static final String TAG = "DragAndDropPolicyExt";
    private final Context mContext;
    private SplitScreenDragIconPanel mDragIconPanel;
    private SplitScreenController mSplitScreen;
    private SplitScreenControllerExt mSplitScreenControllerExt;

    public DragAndDropPolicyExt(SplitScreenController splitScreenController, Context context) throws Resources.NotFoundException {
        this.mDragIconPanel = null;
        this.mContext = context;
        this.mSplitScreen = splitScreenController;
        SplitScreenDragIconPanel splitScreenDragIconPanel = new SplitScreenDragIconPanel();
        splitScreenDragIconPanel.mTransaction = new SurfaceControl.Transaction();
        splitScreenDragIconPanel.new DropAnimationListener();
        splitScreenDragIconPanel.new ScalePaneListener();
        splitScreenDragIconPanel.mZoomTextPanelSurface = null;
        splitScreenDragIconPanel.mIsDragToSplitMiniZed = false;
        SplitScreenDragIconPanel.AnonymousClass1 anonymousClass1 = new SplitScreenDragIconPanel.AnonymousClass1();
        anonymousClass1.this$0 = splitScreenDragIconPanel;
        VarHandle.storeStoreFence();
        SplitScreenDragIconPanel.AnonymousClass2 anonymousClass2 = new SplitScreenDragIconPanel.AnonymousClass2();
        VarHandle.storeStoreFence();
        splitScreenDragIconPanel.mDropTimeoutRunnable = anonymousClass2;
        SplitScreenDragIconPanel$$ExternalSyntheticLambda0 splitScreenDragIconPanel$$ExternalSyntheticLambda0 = new SplitScreenDragIconPanel$$ExternalSyntheticLambda0();
        splitScreenDragIconPanel$$ExternalSyntheticLambda0.f$0 = splitScreenDragIconPanel;
        VarHandle.storeStoreFence();
        splitScreenDragIconPanel.mTimeOutRunnable = splitScreenDragIconPanel$$ExternalSyntheticLambda0;
        splitScreenDragIconPanel.mDragItemInfo = null;
        splitScreenDragIconPanel.mContext = context;
        splitScreenDragIconPanel.mSplitScreen = splitScreenController;
        boolean z = SplitToggleHelper.getInstance().mHasLargeScreenFeature;
        Resources resources = context.getResources();
        DividerUtils.dpToPx(132.0f, resources);
        TypedValue.applyDimension(1, 235.0f, resources.getDisplayMetrics());
        context.getResources().getDimensionPixelSize(R.dimen.oplus_split_minimized_portrait_visible_size);
        context.getResources().getDimensionPixelSize(R.dimen.oplus_split_minimized_landscape_visible_size);
        splitScreenDragIconPanel.mHandler = new Handler() { // from class: com.oplus.splitscreen.SplitScreenDragIconPanel.3
            public AnonymousClass3() {
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what != 1) {
                    return;
                }
                SplitScreenDragIconPanel.this.releaseSurface("handmessage");
            }
        };
        SplitScreenStateChangedDispatcher.getInstance().addListener(anonymousClass1);
        LogUtil.debugD("SplitScreenDragIconPanel", "SplitScreenDragIconPanel()  feature:" + z);
        this.mDragIconPanel = splitScreenDragIconPanel;
        SplitScreenController splitScreenController2 = this.mSplitScreen;
        this.mSplitScreenControllerExt = splitScreenController2 != null ? splitScreenController2.getExtImpl() : null;
        OplusZoomFeature.getInstance().injectDragAndDropControllerEx(this);
    }

    private boolean isDragAppSupportSplitScreen(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo == null || new OplusRunningTaskInfo().getIsSupportSplitScreenMultiWindow()) {
            return true;
        }
        LogUtil.debugD(TAG, "isDragAppSupportSplitScreen(), don't support split screen. DragTaskInfo=" + runningTaskInfo);
        return false;
    }

    public SplitScreenDragIconPanel.DragItemInfo getDragItemInfo() {
        SplitScreenDragIconPanel splitScreenDragIconPanel = this.mDragIconPanel;
        if (splitScreenDragIconPanel != null) {
            return splitScreenDragIconPanel.getDragItemInfo();
        }
        return null;
    }

    public boolean hookAllowSplit(boolean z) {
        if (isSideBarDragging()) {
            return true;
        }
        return z;
    }

    public boolean isDirectToNormal(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return !this.mSplitScreen.isInSplitScreenMode() && (runningTaskInfo != null ? runningTaskInfo.getActivityType() : 0) == 1;
    }

    public boolean isInSideBarRegion(DragEvent dragEvent) {
        SplitScreenDragIconPanel splitScreenDragIconPanel = this.mDragIconPanel;
        if (splitScreenDragIconPanel != null) {
            splitScreenDragIconPanel.isInSideBarRegion(dragEvent);
        }
        return false;
    }

    public boolean isSideBarDragging() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isSupportApkCalled(android.view.DragEvent r13) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.draganddrop.DragAndDropPolicyExt.isSupportApkCalled(android.view.DragEvent):boolean");
    }

    public boolean onHandleDrop(ActivityManager.RunningTaskInfo runningTaskInfo, DragEvent dragEvent, int i, boolean z) {
        SplitScreenControllerExt splitScreenControllerExt;
        boolean zIsInSideBarRegion = isInSideBarRegion(dragEvent);
        if (z) {
            SplitScreenDragIconPanel splitScreenDragIconPanel = this.mDragIconPanel;
            splitScreenDragIconPanel.getClass();
            splitScreenDragIconPanel.mIsDragToSplitMiniZed = false;
            splitScreenDragIconPanel.releasePanelSurface("releaseWhenEndNoDrop");
            LogUtil.debugD(TAG, "onHandleDrop() in NoSupportMode,don't start app");
            return false;
        }
        if (zIsInSideBarRegion) {
            LogUtil.debugD(TAG, "onHandleDrop() in sidebar region,don't start app");
            return false;
        }
        SplitScreenControllerExt splitScreenControllerExt2 = this.mSplitScreenControllerExt;
        if (splitScreenControllerExt2 != null && !splitScreenControllerExt2.canDropAtPosition(i)) {
            LogUtil.debugD(TAG, "onHandleDrop() in invalid area,don't start app");
            return false;
        }
        SplitScreenControllerExt splitScreenControllerExt3 = this.mSplitScreenControllerExt;
        if (splitScreenControllerExt3 != null && splitScreenControllerExt3.isKeyguardShowing()) {
            LogUtil.debugD(TAG, "onHandleDrop() keyguard showing,don't start app");
            return false;
        }
        SplitScreenController splitScreenController = this.mSplitScreen;
        if (splitScreenController != null) {
            boolean zIsInSplitScreenMode = splitScreenController.isInSplitScreenMode();
            int activityType = runningTaskInfo != null ? runningTaskInfo.getActivityType() : 0;
            SplitScreenDragIconPanel splitScreenDragIconPanel2 = this.mDragIconPanel;
            SplitScreenDragIconPanel.DragItemInfo dragItemInfo = splitScreenDragIconPanel2.mDragItemInfo;
            boolean z2 = dragItemInfo != null ? dragItemInfo.isMirageBackgroundTask : false;
            boolean zIsDragAppSupportSplitScreen = isDragAppSupportSplitScreen(splitScreenDragIconPanel2.getDragTaskinfo());
            String str = TAG;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("onHandleDrop() activityType= ", activityType, ",inSplit=", ",position=", zIsInSplitScreenMode);
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i, ",isMirage=", ", isDragSupportSplit=", sbM, z2);
            sbM.append(zIsDragAppSupportSplitScreen);
            LogUtil.debugD(str, sbM.toString());
            if (!z2 && !zIsInSplitScreenMode && (splitScreenControllerExt = this.mSplitScreenControllerExt) != null && zIsDragAppSupportSplitScreen) {
                if (activityType == 1) {
                    splitScreenControllerExt.prepareEnterNormal(true);
                } else if (activityType == 2) {
                    splitScreenControllerExt.prepareEnterMinimize(true);
                    this.mSplitScreen.getExtImpl().onStartTaskToSplit();
                    this.mSplitScreen.getExtImpl().setDropAnimalStatus(true);
                    SplitToggleHelper.getInstance().setEnterMinimizedType(5);
                }
            }
        }
        SplitToggleHelper.getInstance().setStartType(5);
        return true;
    }

    public void releaseSurface() {
        SplitScreenDragIconPanel splitScreenDragIconPanel = this.mDragIconPanel;
        if (splitScreenDragIconPanel != null) {
            splitScreenDragIconPanel.releaseSurface(TAG);
        }
    }

    public boolean startZoomWindowFromDrag(DragEvent dragEvent) {
        SplitScreenDragIconPanel splitScreenDragIconPanel;
        if (dragEvent != null && (splitScreenDragIconPanel = this.mDragIconPanel) != null) {
            splitScreenDragIconPanel.isInSideBarRegion(dragEvent);
            SplitScreenDragIconPanel.DragItemInfo dragItemInfo = splitScreenDragIconPanel.mDragItemInfo;
            if (dragItemInfo != null && dragItemInfo.pendingIntent != null) {
                LogUtil.debugD("SplitScreenDragIconPanel", "startZoomWindow is zoom");
                return false;
            }
            LogUtil.debugD("SplitScreenDragIconPanel", "startZoomWindow null " + splitScreenDragIconPanel.mDragItemInfo);
        }
        return false;
    }
}
