package com.oplus.compatui;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemProperties;
import android.util.Log;
import android.util.Slog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.compatui.CompatUIControllerExt;
import com.android.wm.shell.compatui.CompatUIWindowManagerAbstract;
import com.android.wm.shell.fullscreen.OplusFlexibleWindowAnimationUtils;
import com.oplus.compactwindow.OplusCompactWindowInfo;
import com.oplus.compatmode.OplusCompatModeManager;
import com.oplus.compatui.OplusCompatUILayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusCompatUIWindowManager extends CompatUIWindowManagerAbstract {
    private static final String COMPAT_ORIENTATION_KEY = "orientation";
    private static final String COMPAT_RATIO_KEY = "compat_ratio";
    private static final String CURRENT_AREA = SystemProperties.get("ro.oplus.image.system_ext.area");
    private static final String DOMESTIC_AREA = "domestic";
    private static final String IS_EXTERNAL_DISPLAY = "is_external_display";
    private static final String IS_GAME_KEY = "is_game";
    private static final int POSITION_INVALID = -1;
    private static final int POSITION_LEFT = 0;
    private static final int POSITION_MIDDLE = 1;
    private static final int POSITION_RIGHT = 2;
    private static final float RATIO_16_9 = 1.7777778f;
    private static final float RATIO_21_9 = 2.34f;
    private static final float RATIO_4_3 = 1.3333334f;
    private static final float RATIO_8_7 = 1.14f;
    private static final int SW_LARGE_SCREEN = 600;
    private static final String TAG = "OplusCompatUIWindowManager";
    private static final int Z_ORDER = Integer.MAX_VALUE;
    private OplusCompactWindowInfo mCompatInfo;
    private CompatUIControllerExt mCompatUIControllerExt;
    private DisplayLayout mDisplayLayout;
    private OplusFullscreenSwitchController mFSSController;
    boolean mHasCompat;
    OplusCompatUILayout mLayout;
    private LayoutInfoParams mLayoutParams;
    OplusCompatUILayout.OnBtnClickListener mOnBtnClickListener;
    private TaskInfo mTaskInfo;
    private boolean mTopInFullScreen;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    class LayoutInfoParams {
        int bottomMargin;
        int compatPosition;
        float compatRatio;
        boolean isExternalDisplay;
        boolean isGame;
        int orientation;
        boolean showButton;
        boolean topInFullScreen;
        int topMargin;
        boolean updateLayout;

        public String toString() {
            StringBuilder sb = new StringBuilder("LayoutInfoParams{showButton=");
            sb.append(this.showButton);
            sb.append(", orientation=");
            sb.append(OplusCompatUIWindowManager.orientationToString(this.orientation));
            sb.append(", compatPosition=");
            sb.append(OplusCompatUIWindowManager.positionToString(this.compatPosition));
            sb.append(", compatRatio=");
            sb.append(this.compatRatio);
            sb.append(", updateLayout=");
            sb.append(this.updateLayout);
            sb.append(", topMargin=");
            sb.append(this.topMargin);
            sb.append(", bottomMargin=");
            sb.append(this.bottomMargin);
            sb.append(", topInFullScreen=");
            sb.append(this.topInFullScreen);
            sb.append(", isGame=");
            sb.append(this.isGame);
            sb.append(", isExternalDisplay=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.isExternalDisplay, '}');
        }
    }

    public OplusCompatUIWindowManager(Context context, TaskInfo taskInfo, SyncTransactionQueue syncTransactionQueue, ShellTaskOrganizer.TaskListener taskListener, DisplayLayout displayLayout, CompatUIControllerExt compatUIControllerExt) {
        super(context, taskInfo, syncTransactionQueue, taskListener, displayLayout);
        this.mLayoutParams = new LayoutInfoParams();
        this.mOnBtnClickListener = new OplusCompatUILayout.OnBtnClickListener() { // from class: com.oplus.compatui.OplusCompatUIWindowManager.1
            @Override // com.oplus.compatui.OplusCompatUILayout.OnBtnClickListener
            public void onFullscreenClick(String str) {
                OplusCompatUIWindowManager.this.mFSSController.showSwitchFullscreenDialog(str);
                OplusCompatDcsUtils.reportCompatibleDcs(((CompatUIWindowManagerAbstract) OplusCompatUIWindowManager.this).mContext, OplusCompatUIWindowManager.this.mCompatInfo, "3");
            }

            @Override // com.oplus.compatui.OplusCompatUILayout.OnBtnClickListener
            public void onMoveBottomClick() {
                onMoveRightClick();
            }

            @Override // com.oplus.compatui.OplusCompatUILayout.OnBtnClickListener
            public void onMoveLeftClick() {
                try {
                    OplusCompatUIWindowManager.this.updateVisibilityOfViews(OplusCompatModeManager.getInstance().moveCompatModeWindowToLeft(((CompatUIWindowManagerAbstract) OplusCompatUIWindowManager.this).mTaskId));
                    OplusCompatDcsUtils.reportCompatibleDcs(((CompatUIWindowManagerAbstract) OplusCompatUIWindowManager.this).mContext, OplusCompatUIWindowManager.this.mCompatInfo, "1");
                } catch (Throwable th) {
                    Log.d(OplusCompatUIWindowManager.TAG, "onMoveLeftClick ", th);
                }
            }

            @Override // com.oplus.compatui.OplusCompatUILayout.OnBtnClickListener
            public void onMoveRightClick() {
                try {
                    OplusCompatUIWindowManager.this.updateVisibilityOfViews(OplusCompatModeManager.getInstance().moveCompatModeWindowToRight(((CompatUIWindowManagerAbstract) OplusCompatUIWindowManager.this).mTaskId));
                    OplusCompatDcsUtils.reportCompatibleDcs(((CompatUIWindowManagerAbstract) OplusCompatUIWindowManager.this).mContext, OplusCompatUIWindowManager.this.mCompatInfo, "2");
                } catch (Throwable th) {
                    Log.d(OplusCompatUIWindowManager.TAG, "onMoveRightClick ", th);
                }
            }

            @Override // com.oplus.compatui.OplusCompatUILayout.OnBtnClickListener
            public void onMoveTopClick() {
                onMoveLeftClick();
            }
        };
        this.mHasCompat = ReflectionHelper.RunningTaskInfo_inOplusCompatMode((ActivityManager.RunningTaskInfo) taskInfo);
        this.mTaskInfo = taskInfo;
        this.mDisplayLayout = displayLayout;
        this.mCompatUIControllerExt = compatUIControllerExt;
        this.mCompatInfo = getCompactWindowInfo(this.mTaskId);
        OplusFullscreenSwitchController fullscreenSwitchController = this.mCompatUIControllerExt.getFullscreenSwitchController();
        this.mFSSController = fullscreenSwitchController;
        OplusCompactWindowInfo oplusCompactWindowInfo = this.mCompatInfo;
        if (oplusCompactWindowInfo != null) {
            fullscreenSwitchController.cancelSwitchFullscreenNotification(oplusCompactWindowInfo.compactPkg);
        }
        updateLayoutInfoParams();
        Log.d(TAG, "ctor mCompatInfo " + this.mCompatInfo);
    }

    private OplusCompactWindowInfo getCompactWindowInfo(int i) {
        try {
            return OplusCompatModeManager.getInstance().getCompactWindowInfo(i);
        } catch (Throwable th) {
            Log.d(TAG, "getCompactWindowInfo ", th);
            return null;
        }
    }

    private static boolean isDomesticRegion() {
        return DOMESTIC_AREA.equals(CURRENT_AREA);
    }

    private void logD(String str) {
        if (LogUtil.getTagWithClassName()) {
            LogUtil.logD(TAG, str);
        } else {
            LogUtil.logD(str);
        }
    }

    private void logV(String str) {
        if (LogUtil.getTagWithClassName()) {
            LogUtil.logV(TAG, str);
        } else {
            LogUtil.logV(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String orientationToString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "unknown" : "land" : "port" : "?orien";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String positionToString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "unknown" : "right" : "middle" : "left";
    }

    private void setLayoutAlpha(boolean z) {
        if (this.mLayout == null) {
            return;
        }
        logD(KeyguardLogger$$ExternalSyntheticOutline0.m("setLayoutAlpha ", z));
        if (!z) {
            this.mLayout.setAlpha(0.0f);
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(166L);
        this.mLayout.startAnimation(alphaAnimation);
        this.mLayout.setAlpha(1.0f);
    }

    private boolean shouldShowInfoBtn(LayoutInfoParams layoutInfoParams) {
        if (FantasyWindowDBConstants.IS_TABLET || !layoutInfoParams.showButton) {
            return false;
        }
        int i = layoutInfoParams.orientation;
        if (i != 2 && i != 1) {
            return false;
        }
        int i2 = layoutInfoParams.compatPosition;
        if (i2 == 0 || i2 == 1) {
            return Math.abs(layoutInfoParams.compatRatio - RATIO_21_9) == 0.0f || ((double) Math.abs(layoutInfoParams.compatRatio - 1.7777778f)) <= 0.1d;
        }
        return false;
    }

    private boolean shouldShowMoveBtn(LayoutInfoParams layoutInfoParams) {
        if (!layoutInfoParams.showButton) {
            return false;
        }
        if (Math.abs(layoutInfoParams.compatRatio - 1.7777778f) < 0.1d || Math.abs(layoutInfoParams.compatRatio - RATIO_4_3) < 0.1d || Math.abs(layoutInfoParams.compatRatio - RATIO_8_7) < 0.1d || Math.abs(layoutInfoParams.compatRatio - RATIO_21_9) < 0.1d) {
            int i = layoutInfoParams.orientation;
            if (i == 1) {
                return true;
            }
            if (i == 2) {
                return layoutInfoParams.topInFullScreen;
            }
        }
        return false;
    }

    private boolean shouldShowToFullBtn(LayoutInfoParams layoutInfoParams) {
        boolean z = FantasyWindowDBConstants.IS_TABLET;
        if ((z && (!isDomesticRegion() || layoutInfoParams.isGame)) || layoutInfoParams.isExternalDisplay || !layoutInfoParams.showButton) {
            return false;
        }
        int i = layoutInfoParams.orientation;
        if (i != 2 && i != 1) {
            return false;
        }
        if (Math.abs(layoutInfoParams.compatRatio - 1.7777778f) < 0.1d || z || Math.abs(layoutInfoParams.compatRatio - RATIO_4_3) < 0.1d) {
            int i2 = layoutInfoParams.orientation;
            if (i2 == 1) {
                return true;
            }
            if (i2 == 2) {
                return layoutInfoParams.topInFullScreen;
            }
        }
        return false;
    }

    private void updateLayoutInfoParams() {
        if (this.mCompatInfo == null) {
            return;
        }
        int i = this.mTaskInfo.getConfiguration().orientation;
        if (this.mCompatInfo.extension.containsKey(COMPAT_ORIENTATION_KEY)) {
            i = this.mCompatInfo.extension.getInt(COMPAT_ORIENTATION_KEY);
        }
        float f = this.mCompatInfo.extension.containsKey(COMPAT_RATIO_KEY) ? this.mCompatInfo.extension.getFloat(COMPAT_RATIO_KEY) : RATIO_4_3;
        boolean z = this.mCompatInfo.extension.containsKey(IS_GAME_KEY) ? this.mCompatInfo.extension.getBoolean(IS_GAME_KEY) : false;
        boolean z2 = this.mCompatInfo.extension.containsKey(IS_EXTERNAL_DISPLAY) ? this.mCompatInfo.extension.getBoolean(IS_EXTERNAL_DISPLAY) : false;
        Rect taskBounds = getTaskBounds();
        Rect taskStableBounds = getTaskStableBounds();
        LayoutInfoParams layoutInfoParams = this.mLayoutParams;
        OplusCompactWindowInfo oplusCompactWindowInfo = this.mCompatInfo;
        layoutInfoParams.showButton = oplusCompactWindowInfo.showButton;
        layoutInfoParams.orientation = i;
        layoutInfoParams.compatPosition = oplusCompactWindowInfo.compactWindowPosition;
        layoutInfoParams.compatRatio = f;
        layoutInfoParams.isGame = z;
        layoutInfoParams.isExternalDisplay = z2;
        layoutInfoParams.updateLayout = true;
        layoutInfoParams.topMargin = taskStableBounds.top - taskBounds.top;
        layoutInfoParams.bottomMargin = taskBounds.bottom - taskStableBounds.bottom;
        layoutInfoParams.topInFullScreen = this.mTopInFullScreen;
        logV("updateLayoutInfoParams " + this.mLayoutParams);
    }

    private void updateVisibilityOfInfo(LayoutInfoParams layoutInfoParams) {
        if (layoutInfoParams.updateLayout) {
            this.mLayout.updateInfoLayout(layoutInfoParams.orientation, layoutInfoParams.bottomMargin);
        }
        boolean zShouldShowInfoBtn = shouldShowInfoBtn(layoutInfoParams);
        OplusCompatUILayout oplusCompatUILayout = this.mLayout;
        if (zShouldShowInfoBtn) {
            oplusCompatUILayout.setInfoButtonVisibility(true);
        } else {
            oplusCompatUILayout.setInfoButtonVisibility(false);
        }
    }

    private void updateVisibilityOfMoves(LayoutInfoParams layoutInfoParams) {
        if (layoutInfoParams.updateLayout) {
            this.mLayout.updateMovePosBtnLayout(layoutInfoParams);
        }
        if (!shouldShowMoveBtn(layoutInfoParams)) {
            this.mLayout.setMovePosBtnVisibility(false, false, false, false);
            return;
        }
        int i = layoutInfoParams.orientation;
        if (i == 2) {
            int i2 = layoutInfoParams.compatPosition;
            if (i2 == 0) {
                this.mLayout.setMovePosBtnVisibility(false, false, false, true);
                return;
            }
            if (i2 == 1) {
                this.mLayout.setMovePosBtnVisibility(false, true, false, true);
                return;
            }
            if (i2 == 2) {
                this.mLayout.setMovePosBtnVisibility(false, true, false, false);
                return;
            }
            logD("updateVisibilityOfMoves orientation_landscape: unexpected compatPosition= " + layoutInfoParams.compatPosition);
            this.mLayout.setMovePosBtnVisibility(false, false, false, false);
            return;
        }
        if (i != 1) {
            logD("updateVisibilityOfMoves unexpected orientation " + layoutInfoParams.orientation);
            this.mLayout.setMovePosBtnVisibility(false, false, false, false);
            return;
        }
        int i3 = layoutInfoParams.compatPosition;
        if (i3 == 0) {
            this.mLayout.setMovePosBtnVisibility(false, false, true, false);
            return;
        }
        if (i3 == 1) {
            this.mLayout.setMovePosBtnVisibility(true, false, true, false);
            return;
        }
        if (i3 == 2) {
            this.mLayout.setMovePosBtnVisibility(true, false, false, false);
            return;
        }
        logD("updateVisibilityOfMoves orientation_portrait: unexpected compatPosition= " + layoutInfoParams.compatPosition);
        this.mLayout.setMovePosBtnVisibility(false, false, false, false);
    }

    private void updateVisibilityOfToFull(LayoutInfoParams layoutInfoParams) {
        boolean zShouldShowToFullBtn = shouldShowToFullBtn(layoutInfoParams);
        OplusCompatUILayout oplusCompatUILayout = this.mLayout;
        if (!zShouldShowToFullBtn) {
            oplusCompatUILayout.setToFullButtonVisibility(false, false, false, false);
            return;
        }
        oplusCompatUILayout.updateToFullBtnLayout(this.mContext.getApplicationContext().getResources().getConfiguration().windowConfiguration.getRotation(), layoutInfoParams);
        int i = layoutInfoParams.orientation;
        if (i == 2) {
            int i2 = layoutInfoParams.compatPosition;
            if (i2 == 0) {
                this.mLayout.setToFullButtonVisibility(false, false, false, true);
                return;
            }
            if (i2 == 1 || i2 == 2) {
                this.mLayout.setToFullButtonVisibility(false, false, true, false);
                return;
            }
            logD("updateVisibilityOfToFull orientation_landscape: unexpected compatPosition= " + layoutInfoParams.compatPosition);
            this.mLayout.setToFullButtonVisibility(false, false, false, false);
            return;
        }
        if (i != 1) {
            logD("updateVisibilityOfToFull unexpected orientation " + layoutInfoParams.orientation);
            this.mLayout.setToFullButtonVisibility(false, false, false, false);
            return;
        }
        int i3 = layoutInfoParams.compatPosition;
        if (i3 == 0) {
            this.mLayout.setToFullButtonVisibility(false, true, false, false);
            return;
        }
        if (i3 == 1 || i3 == 2) {
            this.mLayout.setToFullButtonVisibility(true, false, false, false);
            return;
        }
        logD("updateVisibilityOfToFull orientation_portrait: unexpected compatPosition= " + layoutInfoParams.compatPosition);
        this.mLayout.setToFullButtonVisibility(false, false, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateVisibilityOfViews(int i) {
        OplusCompactWindowInfo oplusCompactWindowInfo;
        if (this.mLayout == null || i == -1 || (oplusCompactWindowInfo = this.mCompatInfo) == null) {
            return;
        }
        LayoutInfoParams layoutInfoParams = this.mLayoutParams;
        layoutInfoParams.compatPosition = i;
        oplusCompactWindowInfo.compactWindowPosition = i;
        layoutInfoParams.updateLayout = false;
        logD("updateVisPos sB=" + this.mLayoutParams + "," + this.mCompatInfo);
        updateVisibilityOfMoves(this.mLayoutParams);
        updateVisibilityOfToFull(this.mLayoutParams);
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public View createLayout() {
        OplusCompatUILayout oplusCompatUILayoutInflateLayout = inflateLayout();
        this.mLayout = oplusCompatUILayoutInflateLayout;
        oplusCompatUILayoutInflateLayout.inject(this);
        updateVisibilityOfViews();
        this.mLayout.setOnBtnClickListener(this.mOnBtnClickListener);
        return this.mLayout;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public boolean eligibleToShowLayout() {
        return this.mHasCompat;
    }

    public OplusCompactWindowInfo getCompatInfo() {
        return this.mCompatInfo;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public int getDisplayId() {
        TaskInfo taskInfo = this.mTaskInfo;
        return (taskInfo == null || !ReflectionHelper.isExternalDisplayConnect(taskInfo)) ? super.getDisplayId() : this.mTaskInfo.getDisplayId();
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public View getLayout() {
        return this.mLayout;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public WindowManager.LayoutParams getWindowLayoutParams() {
        logV("getWindowLayoutParams " + this.mDisplayLayout.width() + " height " + this.mDisplayLayout.height());
        return getWindowLayoutParams(this.mDisplayLayout.width(), this.mDisplayLayout.height());
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public int getZOrder() {
        return Integer.MAX_VALUE;
    }

    public OplusCompatUILayout inflateLayout() {
        return (OplusCompatUILayout) LayoutInflater.from(this.mContext).inflate(R.layout.oplus_compat_ui_layout, (ViewGroup) null);
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public void onParentBoundsChanged() {
        super.onParentBoundsChanged();
        updateLayoutInfoParams();
        relayout();
    }

    public void refreshCompactInfo() {
        this.mCompatInfo = getCompactWindowInfo(this.mTaskId);
        updateLayoutInfoParams();
        updateVisibilityOfViews();
    }

    public void relayout() {
        relayout(getWindowLayoutParams());
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public void removeLayout() {
        OplusCompactWindowInfo oplusCompactWindowInfo = this.mCompatInfo;
        if (oplusCompactWindowInfo != null) {
            this.mFSSController.onRemoveLayout(oplusCompactWindowInfo.compactPkg);
        }
        this.mLayout = null;
    }

    public void showLayout(boolean z) {
        setLayoutAlpha(z);
    }

    public void topActivityChanged() {
        this.mCompatInfo = getCompactWindowInfo(this.mTaskId);
        updateLayoutInfoParams();
        updateVisibilityOfViews();
    }

    public void topInFullScreen(boolean z) {
        this.mTopInFullScreen = z;
        this.mLayoutParams.topInFullScreen = z;
        updateVisibilityOfViews();
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public boolean updateCompatInfo(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener, boolean z) {
        this.mHasCompat = ReflectionHelper.RunningTaskInfo_inOplusCompatMode((ActivityManager.RunningTaskInfo) taskInfo);
        this.mTaskInfo = taskInfo;
        this.mCompatInfo = getCompactWindowInfo(this.mTaskId);
        if (!super.updateCompatInfo(taskInfo, taskListener, z)) {
            return false;
        }
        updateLayoutInfoParams();
        updateVisibilityOfViews();
        return true;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public void updateDisplayLayout(DisplayLayout displayLayout) {
        if (displayLayout != null && this.mLayoutParams.isExternalDisplay && Math.min(displayLayout.width(), displayLayout.height()) < OplusFlexibleWindowAnimationUtils.dpToPx(600.0f, this.mContext.getResources())) {
            Slog.d(TAG, "updateDisplayLayout return for external width:" + displayLayout.width() + " height:" + displayLayout.height());
            return;
        }
        super.updateDisplayLayout(displayLayout);
        DisplayLayout displayLayout2 = this.mDisplayLayout;
        boolean z = false;
        if (displayLayout2 != null && displayLayout != null && (displayLayout2.width() != displayLayout.width() || this.mDisplayLayout.height() != displayLayout.height())) {
            z = true;
        }
        this.mDisplayLayout = displayLayout;
        if (z) {
            relayout();
        }
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public void updateSurfacePosition() {
        if (this.mLayout == null) {
            return;
        }
        updateSurfacePosition(0, 0);
    }

    public void updateToFullBtnLayout(int i) {
        if (shouldShowToFullBtn(this.mLayoutParams)) {
            this.mLayout.updateToFullBtnLayout(i, this.mLayoutParams);
        }
    }

    private void updateVisibilityOfViews() {
        if (this.mLayout == null || this.mCompatInfo == null) {
            return;
        }
        this.mLayoutParams.updateLayout = true;
        Log.d(TAG, "updateVis sB=" + this.mLayoutParams);
        updateVisibilityOfMoves(this.mLayoutParams);
        updateVisibilityOfToFull(this.mLayoutParams);
    }
}
