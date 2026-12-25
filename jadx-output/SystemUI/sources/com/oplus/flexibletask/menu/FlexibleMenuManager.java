package com.oplus.flexibletask.menu;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.OplusActivityTaskManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.customize.OplusCustomizeRestrictionManager;
import android.provider.Settings;
import android.util.StatsEvent;
import android.util.StatsLog;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.WindowManager;
import com.android.wm.shell.R;
import com.android.wm.shell.common.SchedUtil;
import com.android.wm.shell.startingsurface.OplusShellStartingWindowUtils;
import com.coui.appcompat.poplist.COUIIsolatedPopupListWindow;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.flexibletask.FlexibleController;
import com.oplus.flexibletask.animation.FlexibleAnimationManager;
import com.oplus.flexibletask.settings.FlexibleSettingsObserver;
import com.oplus.flexibletask.tips.FlexibleTaskLingGuangTipsManager;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexibletask.utils.LogUtils;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.onehanded.OneHandedHelper;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlexibleMenuManager {
    public static final String BUNDLE_KEY_NOTIFY_EVENT_ASYNC = "notify_event_async";
    private static final boolean IS_NOT_SUPPORT_THREESPLIT = SystemProperties.getBoolean("ro.oplus.is_not_support_threesplit", false);
    private static final String IS_NULTI_INSTANCE = "flexible.floatwindow.is_multi_instance";
    public static final String KEY_MULTI_INSTANCE_SOURCE = "multi_instance_source";
    private static final int MENU_MINI_PADDING = 16;
    private static final int MENU_MINI_TOP_PADDING = 8;
    public static final int MULTI_INSTANCE_FLEXIBLE = 3;
    private static final long RESET_FRAME_DELAY = 800;
    private static final long RESET_UX_DELAY = 1500;
    private static final String SPLIT_LAYOUT_MODE = "split_layoutmode";
    private static final String SUPER_POWERSAVE_LAUNCHER_ENTER = "super_powersave_launcher_enter";
    public static final String TAG = "FlexibleMenuManager";
    private final FlexibleAnimationManager mAnimationManager;
    private volatile boolean mClicked;
    private final Context mContext;
    private final FlexibleController mController;
    private Rect mCurrentBounds;
    private float mCurrentScale;
    private Point mFloatPoint;
    private volatile boolean mHasShowMenu;
    private boolean mIsExternalDisplay;
    private volatile boolean mKeyExchangeEnable;
    private int mLayoutMode;
    private final Handler mMainHandler;
    private SurfaceControl mMenuFrameRateSurface;
    private int mMenuHeight;
    private int mMenuWidth;
    private ArrayList<PopupListItem> mPopupListItems;
    private COUIIsolatedPopupListWindow mPopupWindow;
    private final Runnable mResetFrameRateRunnable;
    private final Runnable mResetUxRunnable;
    private SurfaceControl mSurface;
    private final int mTaskId;
    private ActivityManager.RunningTaskInfo mTaskInfo;

    public FlexibleMenuManager(Context context, Handler handler, ActivityManager.RunningTaskInfo runningTaskInfo, FlexibleAnimationManager flexibleAnimationManager, FlexibleController flexibleController) throws Resources.NotFoundException {
        FlexibleMenuManager$$ExternalSyntheticLambda0 flexibleMenuManager$$ExternalSyntheticLambda0 = new FlexibleMenuManager$$ExternalSyntheticLambda0(1);
        flexibleMenuManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mResetUxRunnable = flexibleMenuManager$$ExternalSyntheticLambda0;
        FlexibleMenuManager$$ExternalSyntheticLambda0 flexibleMenuManager$$ExternalSyntheticLambda02 = new FlexibleMenuManager$$ExternalSyntheticLambda0(2);
        flexibleMenuManager$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mResetFrameRateRunnable = flexibleMenuManager$$ExternalSyntheticLambda02;
        this.mCurrentBounds = new Rect();
        this.mCurrentScale = 1.0f;
        this.mFloatPoint = new Point();
        this.mHasShowMenu = false;
        this.mClicked = false;
        this.mKeyExchangeEnable = false;
        this.mMenuWidth = 0;
        this.mMenuHeight = 0;
        this.mPopupListItems = new ArrayList<>();
        this.mLayoutMode = 0;
        this.mContext = context;
        this.mMainHandler = handler;
        this.mAnimationManager = flexibleAnimationManager;
        this.mController = flexibleController;
        int i = runningTaskInfo.taskId;
        this.mTaskId = i;
        updateInfo(runningTaskInfo);
        initMenuSize();
        LogUtils.d(TAG, i, "FlexibleMenuManager init");
    }

    private Point adjustMenuPosition(int i) {
        int iWidth = this.mCurrentBounds.width();
        Rect rect = this.mCurrentBounds;
        int i2 = (iWidth / 2) + rect.left;
        int iDip2px = FlexibleUtils.dip2px(this.mContext, 8.0f) + rect.top;
        int iDip2pxAndScale = FlexibleUtils.dip2pxAndScale(this.mContext, 16.0f, this.mCurrentScale);
        int screenHeight = ZoomDisplayController.getInstance().getScreenHeight(i);
        int screenWidth = ZoomDisplayController.getInstance().getScreenWidth(i);
        int i3 = this.mMenuWidth;
        return new Point(Math.min(Math.max(i2, (i3 / 2) + iDip2pxAndScale), (screenWidth - iDip2pxAndScale) - (i3 / 2)), Math.min(iDip2px, screenHeight - iDip2pxAndScale));
    }

    private void appendAlphaMenuItemIfEnabled(PopupListItem.Builder builder, ColorStateList colorStateList, boolean z) {
        if (!FlexibleSettingsObserver.getInstance().getAlphaAdjustEnable() || this.mIsExternalDisplay) {
            return;
        }
        ArrayList<PopupListItem> arrayList = this.mPopupListItems;
        builder.reset();
        arrayList.add(builder.setIconId(R.drawable.alpha_adjust_icon).setTitle(this.mContext.getResources().getString(R.string.alpha_adjust)).setIsEnable(true).setForceTint(0).setTitleColorList(colorStateList).setGroupId(1 ^ (z ? 1 : 0)).build());
    }

    private void appendExchangeMenuItemIfEnabled(PopupListItem.Builder builder, ColorStateList colorStateList, boolean z) {
        if (FlexibleSettingsObserver.getInstance().getExchangeEnable() && this.mKeyExchangeEnable && !this.mIsExternalDisplay) {
            ArrayList<PopupListItem> arrayList = this.mPopupListItems;
            builder.reset();
            arrayList.add(builder.setIconId(R.drawable.flexible_switch_icon).setTitle(this.mContext.getResources().getString(R.string.zoom_exchange)).setIsEnable(true).setForceTint(0).setTitleColorList(colorStateList).setGroupId(1 ^ (z ? 1 : 0)).build());
        }
    }

    private void appendMultiInstanceNewWindowItemIfApplicable(PopupListItem.Builder builder, ColorStateList colorStateList, boolean z) {
        if (this.mIsExternalDisplay) {
            return;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        ComponentName componentName = runningTaskInfo != null ? runningTaskInfo.baseActivity : null;
        try {
            if (OplusActivityTaskManager.getInstance().isSupportMultiInstance(componentName != null ? componentName.getPackageName() : null)) {
                ArrayList<PopupListItem> arrayList = this.mPopupListItems;
                builder.reset();
                arrayList.add(builder.setIconId(R.drawable.flexible_new_window_icon).setTitle(this.mContext.getResources().getString(R.string.create_new_window)).setIsEnable(true).setForceTint(0).setTitleColorList(colorStateList).setGroupId(1 ^ (z ? 1 : 0)).build());
            }
        } catch (RemoteException e) {
            LogUtils.e(TAG, "appendMultiInstanceNewWindowItemIfApplicable RemoteException e = " + e.getMessage());
        }
    }

    private void appendSplitMenuItemIfApplicable(PopupListItem.Builder builder, ColorStateList colorStateList, boolean z) {
        if (z || this.mIsExternalDisplay || isSuperPowerSaveDisableSplitScreen() || !FlexibleUtils.isSplitScreenEnabled(this.mContext)) {
            return;
        }
        this.mLayoutMode = FlexibleUtils.getCurrentZoomToSplitState(this.mTaskId);
        LogUtils.d(TAG, "getCurrentZoomToSplitState mode: " + this.mLayoutMode);
        String strInitSplitScreenTitleByMode = initSplitScreenTitleByMode(this.mLayoutMode);
        int iInitSplitScreenIconByMode = initSplitScreenIconByMode(this.mLayoutMode);
        ArrayList<PopupListItem> arrayList = this.mPopupListItems;
        builder.reset();
        arrayList.add(builder.setIconId(iInitSplitScreenIconByMode).setTitle(strInitSplitScreenTitleByMode).setIsEnable((this.mLayoutMode == 0 || isCustomSplitScreenDisabled()) ? false : true).setGroupId(0).build());
    }

    private void clearMenuWindowFocusable() {
        COUIIsolatedPopupListWindow cOUIIsolatedPopupListWindow = this.mPopupWindow;
        if (cOUIIsolatedPopupListWindow == null || cOUIIsolatedPopupListWindow.getContentView() == null) {
            return;
        }
        View contentView = this.mPopupWindow.getContentView();
        if (contentView.isAttachedToWindow()) {
            ViewGroup.LayoutParams layoutParams = contentView.getLayoutParams();
            if (layoutParams instanceof WindowManager.LayoutParams) {
                WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                int i = layoutParams2.flags;
                if ((i & 8) != 0) {
                    return;
                }
                layoutParams2.flags = i | 8;
                try {
                    WindowManager windowManager = (WindowManager) contentView.getContext().getSystemService("window");
                    if (windowManager != null) {
                        windowManager.updateViewLayout(contentView, layoutParams2);
                        LogUtils.d(TAG, this.mTaskId, "clearMenuWindowFocusable");
                    }
                } catch (Exception e) {
                    LogUtils.e(TAG, "clearMenuWindowFocusable failed: " + e.getMessage());
                }
            }
        }
    }

    private Context getDisplayContext(int i) {
        try {
            DisplayManager displayManager = (DisplayManager) this.mContext.getSystemService(DisplayManager.class);
            if (displayManager == null) {
                LogUtils.e(TAG, "getDisplayContext: DisplayManager is null");
                return null;
            }
            Display display = displayManager.getDisplay(i);
            if (display == null) {
                LogUtils.e(TAG, "getDisplayContext: Display is null for displayId=" + i);
                return null;
            }
            Context contextCreateDisplayContext = this.mContext.createDisplayContext(display);
            LogUtils.d(TAG, this.mTaskId, "getDisplayContext: created context for displayId=" + i);
            return contextCreateDisplayContext;
        } catch (Exception e) {
            LogUtils.e(TAG, "getDisplayContext: exception = " + e.getMessage());
            return null;
        }
    }

    private WindowManager.LayoutParams getWindowParams(int i) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(2024);
        layoutParams.format = 1;
        layoutParams.setTitle("FlexibleTaskMenu");
        layoutParams.flags |= android.R.id.KEYCODE_MEDIA_STEP_FORWARD;
        layoutParams.privateFlags = 16;
        layoutParams.gravity = 8388659;
        layoutParams.windowAnimations = com.android.systemui.R.style.Animation_COUI_PopupListWindow;
        layoutParams.width = ZoomDisplayController.getInstance().getScreenWidth(i);
        layoutParams.height = ZoomDisplayController.getInstance().getScreenHeight(i);
        return layoutParams;
    }

    private void initListener() {
        COUIIsolatedPopupListWindow cOUIIsolatedPopupListWindow = this.mPopupWindow;
        if (cOUIIsolatedPopupListWindow == null || cOUIIsolatedPopupListWindow.getContentView() == null) {
            LogUtils.d(TAG, this.mTaskId, "initListener view error.");
            return;
        }
        COUIIsolatedPopupListWindow cOUIIsolatedPopupListWindow2 = this.mPopupWindow;
        FlexibleMenuManager$$ExternalSyntheticLambda1 flexibleMenuManager$$ExternalSyntheticLambda1 = new FlexibleMenuManager$$ExternalSyntheticLambda1();
        flexibleMenuManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        cOUIIsolatedPopupListWindow2.setIsolatedOnDismissListener(flexibleMenuManager$$ExternalSyntheticLambda1);
        FlexibleMenuManager$$ExternalSyntheticLambda2 flexibleMenuManager$$ExternalSyntheticLambda2 = new FlexibleMenuManager$$ExternalSyntheticLambda2();
        flexibleMenuManager$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPopupWindow.setOnItemClickListener(flexibleMenuManager$$ExternalSyntheticLambda2);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private COUIIsolatedPopupListWindow initPopupList(boolean z) throws Resources.NotFoundException {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.mContext, com.android.systemui.R.style.Theme_COUI);
        COUIIsolatedPopupListWindow cOUIIsolatedPopupListWindow = new COUIIsolatedPopupListWindow(contextThemeWrapper);
        cOUIIsolatedPopupListWindow.setUseBackgroundBlur(true);
        ArrayList<PopupListItem> arrayList = this.mPopupListItems;
        if (arrayList == null) {
            this.mPopupListItems = new ArrayList<>();
        } else {
            arrayList.clear();
        }
        PopupListItem.Builder builder = new PopupListItem.Builder();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.mContext.getColor(com.android.systemui.R.color.coui_color_label_primary));
        boolean z2 = (FlexibleUtils.isLargeScreen(contextThemeWrapper) && IS_NOT_SUPPORT_THREESPLIT && FlexibleWindowManager.getInstance().isInPocketStudio(0) && !FlexibleWindowManager.getInstance().isMinimizedPocketStudio(0)) || OplusShellStartingWindowUtils.LIGHT_OS_ANIM_LEVEL_MID;
        if (z) {
            appendSplitMenuItemIfApplicable(builder, colorStateListValueOf, z2);
            appendExchangeMenuItemIfEnabled(builder, colorStateListValueOf, z);
            appendMultiInstanceNewWindowItemIfApplicable(builder, colorStateListValueOf, z);
            appendAlphaMenuItemIfEnabled(builder, colorStateListValueOf, z);
        } else {
            ArrayList<PopupListItem> arrayList2 = this.mPopupListItems;
            builder.reset();
            arrayList2.add(builder.setIconId(R.drawable.flexible_full_icon).setTitle(this.mContext.getResources().getString(R.string.oplus_split_full_screen)).setIsEnable(true).setForceTint(0).setTitleColorList(colorStateListValueOf).setGroupId(0).build());
            appendSplitMenuItemIfApplicable(builder, colorStateListValueOf, z2);
            ArrayList<PopupListItem> arrayList3 = this.mPopupListItems;
            builder.reset();
            arrayList3.add(builder.setIconId(R.drawable.flexible_mini_icon).setTitle(this.mContext.getResources().getString(R.string.flexible_task_menu_mini)).setIsEnable(true).setForceTint(0).setTitleColorList(colorStateListValueOf).setGroupId(0).build());
            ArrayList<PopupListItem> arrayList4 = this.mPopupListItems;
            builder.reset();
            arrayList4.add(builder.setIconId(R.drawable.flexible_close_icon).setTitle(this.mContext.getResources().getString(R.string.zoom_close)).setIsEnable(true).setForceTint(0).setTitleColorList(colorStateListValueOf).setGroupId(0).build());
            appendExchangeMenuItemIfEnabled(builder, colorStateListValueOf, z);
            appendMultiInstanceNewWindowItemIfApplicable(builder, colorStateListValueOf, z);
            appendAlphaMenuItemIfEnabled(builder, colorStateListValueOf, z);
        }
        cOUIIsolatedPopupListWindow.setItemList(this.mPopupListItems);
        return cOUIIsolatedPopupListWindow;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int initSplitScreenIconByMode(int r2) {
        /*
            r1 = this;
            r0 = 1
            if (r2 != r0) goto Le
            android.content.Context r1 = r1.mContext
            boolean r1 = com.oplus.flexibletask.utils.FlexibleUtils.isPhoneDisplay(r1)
            if (r1 == 0) goto Le
            int r1 = com.android.wm.shell.R.drawable.oplus_flexible_two_layout_vertical_icon
            return r1
        Le:
            r1 = 101(0x65, float:1.42E-43)
            if (r2 == r1) goto L49
            r1 = 401(0x191, float:5.62E-43)
            if (r2 == r1) goto L49
            r1 = 501(0x1f5, float:7.02E-43)
            if (r2 == r1) goto L49
            r1 = 601(0x259, float:8.42E-43)
            if (r2 == r1) goto L49
            r1 = 210(0xd2, float:2.94E-43)
            if (r2 == r1) goto L46
            r1 = 211(0xd3, float:2.96E-43)
            if (r2 == r1) goto L43
            r1 = 610(0x262, float:8.55E-43)
            if (r2 == r1) goto L46
            r1 = 611(0x263, float:8.56E-43)
            if (r2 == r1) goto L43
            switch(r2) {
                case 204: goto L40;
                case 205: goto L3d;
                case 206: goto L3a;
                case 207: goto L37;
                default: goto L31;
            }
        L31:
            switch(r2) {
                case 604: goto L40;
                case 605: goto L3d;
                case 606: goto L3a;
                case 607: goto L37;
                default: goto L34;
            }
        L34:
            int r1 = com.android.wm.shell.R.drawable.oplus_flexible_two_layout_horizontal_icon
            return r1
        L37:
            int r1 = com.android.wm.shell.R.drawable.oplus_flexible_three_layout_big_right_icon
            return r1
        L3a:
            int r1 = com.android.wm.shell.R.drawable.oplus_flexible_three_layout_big_left_icon
            return r1
        L3d:
            int r1 = com.android.wm.shell.R.drawable.oplus_flexible_three_layout_big_down_icon
            return r1
        L40:
            int r1 = com.android.wm.shell.R.drawable.oplus_flexible_three_layout_big_up_icon
            return r1
        L43:
            int r1 = com.android.wm.shell.R.drawable.oplus_flexible_three_layout_three_line_h_icon
            return r1
        L46:
            int r1 = com.android.wm.shell.R.drawable.oplus_flexible_three_layout_three_line_v_icon
            return r1
        L49:
            int r1 = com.android.wm.shell.R.drawable.oplus_flexible_two_layout_vertical_icon
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flexibletask.menu.FlexibleMenuManager.initSplitScreenIconByMode(int):int");
    }

    private String initSplitScreenTitleByMode(int i) {
        return this.mContext.getResources().getString(R.string.caption_menu_text_split);
    }

    private boolean isCustomSplitScreenDisabled() {
        Context context = this.mContext;
        if (context != null) {
            return OplusCustomizeRestrictionManager.getInstance(context).getSplitScreenDisable((ComponentName) null);
        }
        return false;
    }

    private boolean isExternalDisplay(Context context) {
        if (context == null) {
            return false;
        }
        boolean zIsConnectedDisplaySupported = FlexibleWindowManager.getInstance().isConnectedDisplaySupported();
        try {
            boolean z = context.getDisplay().getType() == 2;
            LogUtils.d(TAG, "isExternalDisplay isConnectedDisplaySupported=" + zIsConnectedDisplaySupported + ", isExternal=" + z);
            return z && zIsConnectedDisplaySupported;
        } catch (UnsupportedOperationException e) {
            LogUtils.e(TAG, "Exception thrown when checking display type " + e);
            return false;
        }
    }

    private boolean isSuperPowerSaveDisableSplitScreen() {
        Context context = this.mContext;
        if (context == null) {
            return false;
        }
        try {
            return Settings.System.getInt(context.getContentResolver(), "super_powersave_launcher_enter", 0) == 1;
        } catch (Exception unused) {
            LogUtils.e(TAG, "isSuperPowerSaveDisableSplitScreen error");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$1() {
        stopMenuFrameRateBoost();
        this.mHasShowMenu = false;
        notifySystemMenuState(FlexibleUtils.FLEXIBLE_TASK_MENU_DISMISS_EVENT, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void lambda$initListener$2(android.widget.AdapterView r3, android.view.View r4, int r5, long r6) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flexibletask.menu.FlexibleMenuManager.lambda$initListener$2(android.widget.AdapterView, android.view.View, int, long):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        setSystemUIThreadUx(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showPopupWindowMenu$3(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) throws Resources.NotFoundException {
        WindowManager windowManager;
        int i = runningTaskInfo != null ? runningTaskInfo.displayId : 0;
        Context displayContext = getDisplayContext(i);
        if (displayContext == null) {
            LogUtils.e(TAG, "showPopupWindowMenu: failed to get display context for displayId=" + i);
            displayContext = this.mContext;
        } else {
            LogUtils.d(TAG, this.mTaskId, "showPopupWindowMenu: using display context for displayId=" + i);
        }
        COUIIsolatedPopupListWindow cOUIIsolatedPopupListWindow = this.mPopupWindow;
        if (cOUIIsolatedPopupListWindow != null && cOUIIsolatedPopupListWindow.getContentView() != null && this.mPopupWindow.getContentView().isAttachedToWindow() && (windowManager = (WindowManager) displayContext.getSystemService("window")) != null) {
            windowManager.removeViewImmediate(this.mPopupWindow.getContentView());
        }
        this.mPopupWindow = initPopupList(z);
        initListener();
        Point pointAdjustMenuPosition = adjustMenuPosition(i);
        WindowManager.LayoutParams windowParams = getWindowParams(i);
        COUIIsolatedPopupListWindow cOUIIsolatedPopupListWindow2 = this.mPopupWindow;
        int i2 = pointAdjustMenuPosition.x;
        int i3 = pointAdjustMenuPosition.y;
        cOUIIsolatedPopupListWindow2.getClass();
        cOUIIsolatedPopupListWindow2.prepareShowMainMenu(0, 0, COUIIsolatedPopupListWindow.buildDummyAnchor(i2, i3, displayContext), false);
        WindowManager windowManager2 = (WindowManager) displayContext.getSystemService("window");
        windowParams.windowAnimations = com.android.systemui.R.style.Animation_COUI_IsolatedPopupListWindow;
        windowManager2.addView(cOUIIsolatedPopupListWindow2.getContentView(), windowParams);
        startMenuFrameRateBoost();
        notifySystemMenuState(FlexibleUtils.FLEXIBLE_TASK_MENU_SHOW_EVENT, null);
        LogUtils.d(TAG, this.mTaskId, "showPopupWindowMenu: buttonMode = " + z + " ,position = " + pointAdjustMenuPosition + " ,mCurrentBounds = " + this.mCurrentBounds + " ,displayId = " + i);
        this.mMainHandler.removeCallbacks(this.mResetUxRunnable);
        this.mMainHandler.postDelayed(this.mResetUxRunnable, RESET_UX_DELAY);
    }

    private void notifySystemMenuEvent(int i, Bundle bundle) {
        FlexibleUtils.notifyFlexibleTaskEvent(this.mTaskId, i, bundle);
        if (i == 2003 || i == 2001) {
            FlexibleTaskLingGuangTipsManager.notifyFlexibleTaskExitByMenu(this.mContext, i);
        }
    }

    private void notifySystemMenuState(int i, Bundle bundle) {
        FlexibleUtils.notifyFlexibleTaskEvent(this.mTaskId, i, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void realExeDismiss() {
        COUIIsolatedPopupListWindow cOUIIsolatedPopupListWindow;
        stopMenuFrameRateBoost();
        this.mHasShowMenu = false;
        this.mClicked = false;
        LogUtils.d(TAG, this.mTaskId, "realExeDismiss mPopupWindow = " + this.mPopupWindow);
        WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        if (windowManager == null || (cOUIIsolatedPopupListWindow = this.mPopupWindow) == null || cOUIIsolatedPopupListWindow.getContentView() == null || !this.mPopupWindow.getContentView().isAttachedToWindow()) {
            SurfaceControl surfaceControl = this.mSurface;
            if (surfaceControl == null || !surfaceControl.isValid()) {
                return;
            }
            transaction.remove(this.mSurface).apply();
            this.mSurface = null;
            LogUtils.d(TAG, this.mTaskId, "remove mSurface");
            return;
        }
        SurfaceControl surfaceControl2 = this.mSurface;
        if (surfaceControl2 != null && surfaceControl2.isValid()) {
            transaction.hide(this.mSurface).apply();
        }
        windowManager.removeViewImmediate(this.mPopupWindow.getContentView());
        this.mSurface = null;
        notifySystemMenuState(FlexibleUtils.FLEXIBLE_TASK_MENU_DISMISS_EVENT, null);
        LogUtils.d(TAG, this.mTaskId, "dismissPopupWindowView");
    }

    private void setSystemUIThreadUx(boolean z) {
        SchedUtil.optimizeRenderThreadAndHwuiTask(z);
    }

    private void showPopupWindowMenu(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        if (this.mHasShowMenu) {
            LogUtils.d(TAG, this.mTaskId, "showPopupWindowMenu already show menu.");
            return;
        }
        this.mHasShowMenu = true;
        updateInfo(runningTaskInfo);
        try {
            if (OneHandedHelper.getInstance().isInOneHanded()) {
                OneHandedHelper.getInstance().controlOneHandedMode(2, null);
                LogUtils.d(TAG, this.mTaskId, "controlOneHandedMode stop one-hand mode");
            }
        } catch (RemoteException e) {
            LogUtils.e(TAG, "controlOneHandedMode RemoteException e = " + e.getMessage());
        }
        setSystemUIThreadUx(true);
        Handler handler = this.mMainHandler;
        FlexibleMenuManager$$ExternalSyntheticLambda5 flexibleMenuManager$$ExternalSyntheticLambda5 = new FlexibleMenuManager$$ExternalSyntheticLambda5();
        flexibleMenuManager$$ExternalSyntheticLambda5.f$0 = this;
        flexibleMenuManager$$ExternalSyntheticLambda5.f$1 = runningTaskInfo;
        flexibleMenuManager$$ExternalSyntheticLambda5.f$2 = z;
        VarHandle.storeStoreFence();
        handler.postAtFrontOfQueue(flexibleMenuManager$$ExternalSyntheticLambda5);
    }

    private void startMenuFrameRateBoost() {
        COUIIsolatedPopupListWindow cOUIIsolatedPopupListWindow = this.mPopupWindow;
        View contentView = cOUIIsolatedPopupListWindow != null ? cOUIIsolatedPopupListWindow.getContentView() : null;
        ViewRootImpl viewRootImpl = contentView != null ? contentView.getViewRootImpl() : null;
        SurfaceControl surfaceControl = viewRootImpl != null ? viewRootImpl.getSurfaceControl() : null;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        this.mMenuFrameRateSurface = surfaceControl;
        FlexibleUtils.setFrameRateIfNeed(surfaceControl, true, FlexibleUtils.ANIMATION_TYPE_ENTER_OR_EXIT);
        this.mMainHandler.postDelayed(this.mResetFrameRateRunnable, RESET_FRAME_DELAY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopMenuFrameRateBoost() {
        this.mMainHandler.removeCallbacks(this.mResetFrameRateRunnable);
        SurfaceControl surfaceControl = this.mMenuFrameRateSurface;
        if (surfaceControl != null) {
            FlexibleUtils.setFrameRateIfNeed(surfaceControl, false, FlexibleUtils.ANIMATION_TYPE_ENTER_OR_EXIT);
            this.mMenuFrameRateSurface = null;
        }
    }

    private void updateInfo(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo == null) {
            return;
        }
        this.mTaskInfo = runningTaskInfo;
        this.mCurrentBounds = FlexibleUtils.getFlexibleTaskScaleBounds(runningTaskInfo);
        this.mCurrentScale = FlexibleUtils.getFlexibleTaskScale(runningTaskInfo);
        this.mFloatPoint = FlexibleUtils.getFlexibleFloatPoint(runningTaskInfo);
        this.mKeyExchangeEnable = FlexibleUtils.getFlexibleExchangeEnable(runningTaskInfo);
        LogUtils.d(TAG, this.mTaskId, "updateInfo mCurrentBounds  = " + this.mCurrentBounds + " mFloatPoint = " + this.mFloatPoint);
        this.mIsExternalDisplay = isExternalDisplay(getDisplayContext(runningTaskInfo.displayId));
    }

    public void dismissPopupWindowMenu() {
        if (this.mPopupWindow != null) {
            LogUtils.d(TAG, this.mTaskId, "dismissPopupWindowMenu caller= " + Debug.getCaller());
            if (Looper.myLooper() == this.mMainHandler.getLooper()) {
                realExeDismiss();
                return;
            }
            Handler handler = this.mMainHandler;
            FlexibleMenuManager$$ExternalSyntheticLambda0 flexibleMenuManager$$ExternalSyntheticLambda0 = new FlexibleMenuManager$$ExternalSyntheticLambda0(0);
            flexibleMenuManager$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(flexibleMenuManager$$ExternalSyntheticLambda0);
        }
    }

    public void initMenuSize() throws Resources.NotFoundException {
        if (this.mController.getMenuSize() != null) {
            Point menuSize = this.mController.getMenuSize();
            LogUtils.d(TAG, this.mTaskId, "initMenuSize already init size " + menuSize);
            this.mMenuWidth = menuSize.x;
            this.mMenuHeight = menuSize.y;
            return;
        }
        COUIIsolatedPopupListWindow cOUIIsolatedPopupListWindowInitPopupList = initPopupList(!FlexibleSettingsObserver.getInstance().getSimpleModeEnable());
        Context context = this.mContext;
        int screenHeight = ZoomDisplayController.getInstance().getScreenHeight() / 2;
        cOUIIsolatedPopupListWindowInitPopupList.getClass();
        cOUIIsolatedPopupListWindowInitPopupList.prepareShowMainMenu(0, 0, COUIIsolatedPopupListWindow.buildDummyAnchor(screenHeight, 0, context), false);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = 2038;
        layoutParams.width = cOUIIsolatedPopupListWindowInitPopupList.getLocateHelper().mApplicationWindow.width();
        layoutParams.height = cOUIIsolatedPopupListWindowInitPopupList.getLocateHelper().mApplicationWindow.height();
        layoutParams.format = 1;
        layoutParams.gravity = 51;
        layoutParams.windowAnimations = com.android.systemui.R.style.Animation_COUI_IsolatedPopupListWindow;
        windowManager.addView(cOUIIsolatedPopupListWindowInitPopupList.getContentView(), layoutParams);
        View contentView = cOUIIsolatedPopupListWindowInitPopupList.getContentView();
        contentView.setAlpha(0.0f);
        COUIPopupMenuRootView cOUIPopupMenuRootView = (COUIPopupMenuRootView) contentView;
        this.mMenuWidth = FlexibleUtils.getMenuWidth(cOUIPopupMenuRootView);
        this.mMenuHeight = FlexibleUtils.getMenuHeight(cOUIPopupMenuRootView);
        this.mController.setMenuSize(new Point(this.mMenuWidth, this.mMenuHeight));
        WindowManager windowManager2 = (WindowManager) this.mContext.getSystemService("window");
        if (windowManager2 != null) {
            windowManager2.removeViewImmediate(contentView);
        }
        StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
        builderNewBuilder.setAtomId(100208);
        builderNewBuilder.writeLong(System.currentTimeMillis());
        builderNewBuilder.writeString("initPopupWindow");
        builderNewBuilder.writeInt(2);
        builderNewBuilder.writeInt(Process.myPid());
        builderNewBuilder.writeInt(0);
        builderNewBuilder.usePooledBuffer();
        StatsLog.write(builderNewBuilder.build());
        LogUtils.d(TAG, this.mTaskId, "initMenuSize: mMenuWidth = " + this.mMenuWidth + " ,mMenuHeight = " + this.mMenuHeight);
    }

    public void showButtonModeMenu(ActivityManager.RunningTaskInfo runningTaskInfo) {
        showPopupWindowMenu(runningTaskInfo, true);
    }

    public void startNewWindow() {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        if (runningTaskInfo == null) {
            LogUtils.e(TAG, "startNewWindow: mTaskInfo is null");
            return;
        }
        try {
            int taskId = runningTaskInfo.getTaskId();
            if (taskId <= 0) {
                LogUtils.e(TAG, "startNewWindow: invalid task id");
                return;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mTaskInfo;
            ComponentName componentName = runningTaskInfo2.baseActivity;
            Intent intent = runningTaskInfo2.baseIntent;
            intent.setClassName(componentName.getPackageName(), componentName.getClassName());
            intent.setFlags(268435456);
            intent.setFlags(134217728);
            intent.putExtra(KEY_MULTI_INSTANCE_SOURCE, 3);
            Bundle bundle = new Bundle();
            bundle.putInt("extra_window_mode", 100);
            OplusZoomWindowManager.getInstance().startZoomWindow(intent, bundle, this.mTaskInfo.userId, this.mContext.getPackageName());
            LogUtils.d(TAG, "startNewWindow: launched new window for task: " + taskId);
        } catch (Exception e) {
            LogUtils.e(TAG, "startNewWindow failed: " + e.getMessage());
        }
    }

    public void showPopupWindowMenu(ActivityManager.RunningTaskInfo runningTaskInfo) {
        showPopupWindowMenu(runningTaskInfo, false);
    }
}
