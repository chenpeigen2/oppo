package com.oplus.flexibletask;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.view.SurfaceControl;
import android.widget.Toast;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.oplus.flexibletask.animation.FlexibleAnimationManager;
import com.oplus.flexibletask.menu.FlexibleMenuManager;
import com.oplus.flexibletask.seekbar.FlexibleSeekBarManager;
import com.oplus.flexibletask.settings.FlexibleSettingsObserver;
import com.oplus.flexibletask.tips.TipsController;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexibletask.utils.LogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlexibleTaskManager implements IFlexibleManager {
    public static final String TAG = "FlexibleTaskManager";
    private FlexibleAnimationManager mAnimationManager;
    private final Context mContext;
    private FlexibleController mController;
    private DisplayController mDisplayController;
    private DisplayRecord mDisplayRecord;
    private Handler mMainHandler;
    private FlexibleMenuManager mMenuManager;
    private TipsController mTipsController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DisplayRecord {
        Configuration mConfiguration;
        int mDisPlayId;
        DisplayLayout mDisplayLayout;

        public DisplayRecord(int i, DisplayLayout displayLayout, Configuration configuration) {
            this.mDisPlayId = i;
            this.mDisplayLayout = displayLayout;
            this.mConfiguration = configuration;
        }
    }

    public FlexibleTaskManager(Context context, Handler handler, DisplayController displayController, TipsController tipsController, FlexibleAnimationManager flexibleAnimationManager, FlexibleController flexibleController) {
        this.mContext = context;
        this.mMainHandler = handler;
        this.mDisplayController = displayController;
        this.mTipsController = tipsController;
        this.mAnimationManager = flexibleAnimationManager;
        this.mController = flexibleController;
    }

    @Override // com.oplus.flexibletask.IFlexibleManager
    public void notifySystemEvent(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        if (this.mMenuManager == null || runningTaskInfo == null) {
            return;
        }
        boolean simpleModeEnable = FlexibleSettingsObserver.getInstance().getSimpleModeEnable();
        if (i == 1013) {
            FlexibleThermalDialogManager.getInstance().notifySystemEvent(runningTaskInfo, FlexibleUtils.FLEXIBLE_SYSTEM_EVENT_THERMAL_LEVEL_13);
        } else if (i != 1014) {
            switch (i) {
                case 1001:
                    FlexibleMenuManager flexibleMenuManager = this.mMenuManager;
                    if (!simpleModeEnable) {
                        flexibleMenuManager.showButtonModeMenu(runningTaskInfo);
                        break;
                    } else {
                        flexibleMenuManager.showPopupWindowMenu(runningTaskInfo);
                        break;
                    }
                case 1002:
                    this.mMenuManager.dismissPopupWindowMenu();
                    break;
                case 1003:
                    this.mTipsController.hideAllTipsView(1003);
                    break;
                case 1004:
                    this.mTipsController.updateFlingToFloat();
                    break;
                case 1005:
                case 1006:
                    this.mTipsController.hideAllTipsView(0);
                    break;
                case 1007:
                    Toast.makeText(this.mContext, R.string.insensible_task_unsupport_cast, 1).show();
                    break;
                case 1008:
                    Toast.makeText(this.mContext, R.string.cast_task_unsupport_insensible, 1).show();
                    break;
            }
        } else {
            FlexibleThermalDialogManager.getInstance().notifySystemEvent(runningTaskInfo, FlexibleUtils.FLEXIBLE_SYSTEM_EVENT_THERMAL_LEVEL_14);
        }
        int i2 = runningTaskInfo.taskId;
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "notifySystemEvent: event = ", " ,taskId = ");
        sbM.append(runningTaskInfo.taskId);
        sbM.append(" , isSimpleMode = ");
        sbM.append(simpleModeEnable);
        LogUtils.d(TAG, i2, sbM.toString());
    }

    @Override // com.oplus.flexibletask.IFlexibleManager
    public void onDisplayConfigurationChanged(int i, Configuration configuration) {
        DisplayRecord displayRecord;
        DisplayLayout displayLayout;
        DisplayLayout displayLayout2 = this.mDisplayController.getDisplayLayout(i);
        if (displayLayout2 == null || (displayRecord = this.mDisplayRecord) == null || (displayLayout = displayRecord.mDisplayLayout) == null) {
            return;
        }
        int iWidth = displayLayout.width();
        int iHeight = this.mDisplayRecord.mDisplayLayout.height();
        int displayRotation = this.mDisplayRecord.mConfiguration.windowConfiguration.getDisplayRotation();
        DisplayRecord displayRecord2 = this.mDisplayRecord;
        int i2 = displayRecord2.mConfiguration.uiMode;
        float fDensity = displayRecord2.mDisplayLayout.density();
        int iWidth2 = displayLayout2.width();
        int iHeight2 = displayLayout2.height();
        int displayRotation2 = configuration.windowConfiguration.getDisplayRotation();
        int i3 = configuration.uiMode;
        float fDensity2 = displayLayout2.density();
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onDisplayConfigurationChanged, w:", iWidth, iHeight, ", h:", ", new w:");
        RectList$$ExternalSyntheticOutline0.m(iWidth2, iHeight2, ", new h:", ", oldRotation :", sbM);
        RectList$$ExternalSyntheticOutline0.m(displayRotation, displayRotation2, ", newRotation :", ", oldUiMode :", sbM);
        RectList$$ExternalSyntheticOutline0.m(i2, i3, ", newUiMode :", ",oldDensity:", sbM);
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, fDensity, ", newDensity:", fDensity2, ",displayRotation: ");
        sbM.append(configuration.windowConfiguration.getDisplayRotation());
        LogUtils.d(TAG, sbM.toString());
        if (fDensity != fDensity2) {
            this.mController.setMenuSize(null);
            FlexibleMenuManager flexibleMenuManager = this.mMenuManager;
            if (flexibleMenuManager != null) {
                flexibleMenuManager.initMenuSize();
            }
        }
        if (displayRotation == displayRotation2 && i2 == i3 && fDensity == fDensity2 && iWidth == iWidth2) {
            this.mDisplayRecord.mConfiguration = configuration;
            return;
        }
        FlexibleSeekBarManager.getInstance().dismissSeekBar();
        this.mTipsController.hideAllTipsView(0);
        this.mTipsController.dismissModeChooseBottomDialogIfNeed();
        FlexibleMenuManager flexibleMenuManager2 = this.mMenuManager;
        if (flexibleMenuManager2 != null) {
            flexibleMenuManager2.dismissPopupWindowMenu();
        }
        this.mDisplayRecord = new DisplayRecord(i, displayLayout2, configuration);
    }

    @Override // com.oplus.flexibletask.IFlexibleManager
    public void onFlexibleTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        this.mMenuManager = new FlexibleMenuManager(this.mContext, this.mMainHandler, runningTaskInfo, this.mAnimationManager, this.mController);
        int i = runningTaskInfo.displayId;
        this.mDisplayRecord = new DisplayRecord(i, this.mDisplayController.getDisplayLayout(i), runningTaskInfo.configuration);
        int flexibleTaskState = FlexibleUtils.getFlexibleTaskState(runningTaskInfo);
        this.mTipsController.showTipsInFlexibleTaskIfNeed(FlexibleUtils.getFlexibleTaskPositionInfo(runningTaskInfo, surfaceControl), flexibleTaskState, runningTaskInfo);
    }

    @Override // com.oplus.flexibletask.IFlexibleManager
    public void onFlexibleTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        int flexibleTaskState = FlexibleUtils.getFlexibleTaskState(runningTaskInfo);
        this.mTipsController.showTipsInFlexibleTaskIfNeed(FlexibleUtils.getFlexibleTaskPositionInfo(runningTaskInfo, surfaceControl), flexibleTaskState, runningTaskInfo);
    }

    @Override // com.oplus.flexibletask.IFlexibleManager
    public void onFlexibleTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        FlexibleMenuManager flexibleMenuManager = this.mMenuManager;
        if (flexibleMenuManager == null || runningTaskInfo == null) {
            return;
        }
        flexibleMenuManager.dismissPopupWindowMenu();
        this.mMenuManager = null;
        this.mTipsController.hideAllTipsView(runningTaskInfo.isVisible() ? 1006 : 0);
        this.mTipsController.showNotificationWhenFirstExit(FlexibleUtils.getFlexibleTaskState(runningTaskInfo));
        this.mTipsController.sendTagToBreenoRecommendIfNeed();
        this.mTipsController.setLastFlexibleTaskState(0);
    }

    @Override // com.oplus.flexibletask.IFlexibleManager
    public void onUserSwitchComplete(int i) {
        FlexibleMenuManager flexibleMenuManager = this.mMenuManager;
        if (flexibleMenuManager != null) {
            flexibleMenuManager.dismissPopupWindowMenu();
        }
        FlexibleSeekBarManager.getInstance().dismissSeekBar();
        this.mTipsController.hideAllTipsView(0);
        this.mTipsController.dismissModeChooseBottomDialogIfNeed();
    }
}
