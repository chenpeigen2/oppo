package com.coui.appcompat.panel;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowInsets;
import com.android.systemui.R;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIPanelMultiWindowUtils {
    private static final int DEFAULT_MARGIN_TOP = 40;
    private static final float LARGEST_SCREEN_HEIGHT_DP_THRESHOLD = 809.0f;
    private static final int NAV_STATE_SWIPE_SIDE_GESTURE = 3;
    private static final int SETTING_CLOSE_FLAG = 0;
    private static final int SETTING_OPEN_FLAG = 1;
    private static final float SMALLEST_SCREEN_WIDTH_DP_THRESHOLD = 600.0f;
    private static final float TWO_THIRDS = 0.66f;

    public static Activity contextToActivity(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static int dp2px(Context context, int i) {
        return Double.valueOf((context.getResources().getDisplayMetrics().density * i) + 0.5d).intValue();
    }

    public static int getCurrentPanelWindowVisibleHeight(Activity activity, Configuration configuration, WindowInsets windowInsets) throws Resources.NotFoundException {
        int i;
        if (isInMultiWindowMode(activity)) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int dimensionPixelOffset = activity.getResources().getDimensionPixelOffset(R.dimen.coui_panel_min_padding_top);
            if (getStatusBarHeight(windowInsets, activity) == 0) {
                dimensionPixelOffset = activity.getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_margin_vertical_without_status_bar);
            }
            i = (displayMetrics.heightPixels - windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom) - dimensionPixelOffset;
        } else {
            i = 0;
        }
        return i == 0 ? getPanelNormalVisibleHeight(activity, configuration, windowInsets) : i;
    }

    public static int getCurrentWindowVisibleHeight(Activity activity, Configuration configuration) {
        Rect currentWindowVisibleRect;
        int i = (!isInMultiWindowMode(activity) || (currentWindowVisibleRect = getCurrentWindowVisibleRect(activity)) == null) ? 0 : currentWindowVisibleRect.bottom - currentWindowVisibleRect.top;
        return i == 0 ? getNormalVisibleHeight(activity, configuration) : i;
    }

    public static Rect getCurrentWindowVisibleRect(Activity activity) {
        if (activity == null) {
            return null;
        }
        View decorView = activity.getWindow().getDecorView();
        Rect rect = new Rect();
        decorView.getGlobalVisibleRect(rect);
        return rect;
    }

    public static int getNormalVisibleHeight(Context context, Configuration configuration) throws Resources.NotFoundException {
        int navigationBarHeight = 0;
        if (context == null) {
            return 0;
        }
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i = UIUtil.getScreenSize(context).y;
        int statusBarHeight = getStatusBarHeight(context);
        if (COUINavigationBarUtil.isNavigationBarShow(context) && (configuration.screenWidthDp >= SMALLEST_SCREEN_WIDTH_DP_THRESHOLD || isPortrait(configuration))) {
            navigationBarHeight = COUINavigationBarUtil.getNavigationBarHeight(context);
        }
        return (i - statusBarHeight) - navigationBarHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getPanelMarginBottom(android.content.Context r3, android.content.res.Configuration r4, android.view.WindowInsets r5, boolean r6, boolean r7) throws android.content.res.Resources.NotFoundException {
        /*
            r0 = 0
            if (r3 == 0) goto L87
            if (r4 != 0) goto L7
            goto L87
        L7:
            if (r6 == 0) goto Lb
            goto L87
        Lb:
            int r6 = r4.screenWidthDp
            float r6 = (float) r6
            r1 = 1142292480(0x44160000, float:600.0)
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 < 0) goto L87
            int r6 = android.view.WindowInsets.Type.navigationBars()
            android.graphics.Insets r6 = r5.getInsets(r6)
            int r6 = r6.bottom
            android.content.res.Resources r1 = r3.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.screenLayout
            r1 = r1 & 48
            r2 = 32
            if (r1 != r2) goto L48
            android.content.Context r3 = r3.createConfigurationContext(r4)
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131166396(0x7f0704bc, float:1.7947036E38)
            int r3 = r3.getDimensionPixelOffset(r4)
            int r4 = r5.getSystemWindowInsetTop()
            if (r4 <= 0) goto L47
            int r3 = r5.getSystemWindowInsetTop()
        L47:
            return r3
        L48:
            android.content.Context r4 = r3.createConfigurationContext(r4)
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2131166395(0x7f0704bb, float:1.7947034E38)
            int r4 = r4.getDimensionPixelOffset(r5)
            if (r7 != 0) goto L86
            boolean r5 = com.coui.appcompat.uiutil.FollowHandManager.ifWidthDpIsFullScreen(r3)
            if (r5 == 0) goto L7f
            android.app.Activity r5 = contextToActivity(r3)
            if (r5 == 0) goto L6a
            boolean r5 = r5.isInMultiWindowMode()
            goto L6b
        L6a:
            r5 = r0
        L6b:
            if (r5 == 0) goto L7f
            boolean r5 = isVirtualNavigation(r3)
            if (r5 != 0) goto L7f
            boolean r3 = isTaskBarShowInApp(r3)
            if (r3 != 0) goto L7a
            goto L7f
        L7a:
            int r3 = java.lang.Math.max(r4, r6)
            goto L81
        L7f:
            int r3 = r4 - r6
        L81:
            int r3 = java.lang.Math.max(r0, r3)
            return r3
        L86:
            return r4
        L87:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.panel.COUIPanelMultiWindowUtils.getPanelMarginBottom(android.content.Context, android.content.res.Configuration, android.view.WindowInsets, boolean, boolean):int");
    }

    public static int getPanelMaxHeight(Context context, Configuration configuration) throws Resources.NotFoundException {
        int panelNormalVisibleHeight;
        int panelMarginBottom;
        if (context == null) {
            return 0;
        }
        Activity activityContextToActivity = contextToActivity(context);
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        if (activityContextToActivity != null) {
            panelNormalVisibleHeight = getCurrentPanelWindowVisibleHeight(activityContextToActivity, configuration);
            panelMarginBottom = getPanelMarginBottom(context, configuration);
        } else {
            panelNormalVisibleHeight = getPanelNormalVisibleHeight(context, configuration);
            panelMarginBottom = getPanelMarginBottom(context, configuration);
        }
        return Math.min(panelNormalVisibleHeight - panelMarginBottom, getPanelPercentFrameLayoutMaxHeight(context, context.getResources().getDimensionPixelOffset(R.dimen.coui_panel_max_height)));
    }

    public static int getPanelNormalVisibleHeight(Context context, Configuration configuration) throws Resources.NotFoundException {
        int navigationBarHeight = 0;
        if (context == null) {
            return 0;
        }
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i = UIUtil.getScreenSize(context).y;
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.coui_panel_min_padding_top);
        if (getStatusBarHeight(context) == 0) {
            dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_margin_vertical_without_status_bar);
        }
        boolean zIsNavigationBarShow = COUINavigationBarUtil.isNavigationBarShow(context);
        boolean z = ((configuration.screenLayout & 15) == 2) && (configuration.orientation == 2);
        if (zIsNavigationBarShow && ((configuration.screenWidthDp >= SMALLEST_SCREEN_WIDTH_DP_THRESHOLD || isPortrait(configuration)) && isVirtualNavigation(context) && !z)) {
            navigationBarHeight = COUINavigationBarUtil.getNavigationBarHeight(context);
        }
        return (i - dimensionPixelOffset) - navigationBarHeight;
    }

    public static int getPanelPercentFrameLayoutMaxHeight(Context context, int i) {
        return i;
    }

    public static int getStatusBarHeight(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static int getStatusBarHeightAfterR(WindowInsets windowInsets) {
        return Math.abs(windowInsets.getInsets(WindowInsets.Type.statusBars()).bottom - windowInsets.getInsets(WindowInsets.Type.statusBars()).top);
    }

    public static boolean isDisplayInHorizontal(Activity activity) {
        if (activity == null || activity.getResources().getConfiguration().orientation != 2 || !isInMultiWindowMode(activity)) {
            return false;
        }
        View decorView = activity.getWindow().getDecorView();
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        return ((float) (rect.right - rect.left)) < ((float) UIUtil.getScreenSize(activity).x) * TWO_THIRDS;
    }

    public static boolean isDisplayInPrimaryScreen(Activity activity) {
        if (activity == null) {
            return true;
        }
        int statusBarHeight = getStatusBarHeight(activity);
        int[] iArr = new int[2];
        activity.getWindow().getDecorView().getLocationOnScreen(iArr);
        return iArr[0] <= statusBarHeight && iArr[1] <= statusBarHeight;
    }

    public static boolean isDisplayInUpperWindow(Activity activity) {
        if (activity == null) {
            return true;
        }
        int[] iArr = new int[2];
        activity.getWindow().getDecorView().getLocationOnScreen(iArr);
        return iArr[1] <= getStatusBarHeight(activity);
    }

    public static boolean isInMultiWindowMode(Activity activity) {
        return activity != null && activity.isInMultiWindowMode();
    }

    public static boolean isLand(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public static boolean isLargeHeightScreen(Context context, Configuration configuration) {
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        return ((float) configuration.screenHeightDp) > LARGEST_SCREEN_HEIGHT_DP_THRESHOLD;
    }

    public static boolean isNormalLandScreen(Context context, Configuration configuration) {
        if (context != null && configuration != null) {
            boolean z = (configuration.screenLayout & 15) == 2;
            boolean z2 = configuration.orientation == 2;
            if (z && z2) {
                return true;
            }
        }
        return false;
    }

    public static boolean isNormalScreen(Context context, Configuration configuration) {
        return (context == null || configuration == null || (configuration.screenLayout & 15) != 2) ? false : true;
    }

    public static boolean isPortrait(Context context) {
        return isPortrait(context.getResources().getConfiguration());
    }

    public static boolean isSmallScreen(Context context, Configuration configuration) {
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        return ((float) configuration.screenWidthDp) < SMALLEST_SCREEN_WIDTH_DP_THRESHOLD;
    }

    public static boolean isTaskBarShowInApp(Context context) {
        return Settings.System.getInt(context.getContentResolver(), NavBarSettingsValueProxy.KEY_TASKBAR_ENABLE, 0) == 1;
    }

    public static boolean isVirtualNavigation(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), NavBarSettingsValueProxy.KEY_NAV_STATE, 0) != 3;
    }

    public static boolean isPortrait(Configuration configuration) {
        return configuration.orientation == 1;
    }

    public static int getStatusBarHeight(WindowInsets windowInsets, Context context) {
        return getStatusBarHeightAfterR(windowInsets);
    }

    @Deprecated
    public static int getPanelMaxHeight(Context context, Configuration configuration, WindowInsets windowInsets, boolean z) {
        return getPanelMaxHeight(context, configuration, windowInsets, z, false);
    }

    public static int getPanelMaxHeight(Context context, Configuration configuration, WindowInsets windowInsets, boolean z, boolean z2) throws Resources.NotFoundException {
        int panelNormalVisibleHeight;
        int panelMarginBottom;
        if (context == null) {
            return 0;
        }
        Activity activityContextToActivity = contextToActivity(context);
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        if (activityContextToActivity != null) {
            panelNormalVisibleHeight = getCurrentPanelWindowVisibleHeight(activityContextToActivity, configuration, windowInsets);
            panelMarginBottom = getPanelMarginBottom(context, configuration, windowInsets, z, z2);
        } else {
            panelNormalVisibleHeight = getPanelNormalVisibleHeight(context, configuration, windowInsets);
            panelMarginBottom = getPanelMarginBottom(context, configuration, windowInsets, z, z2);
        }
        return Math.min(panelNormalVisibleHeight - panelMarginBottom, getPanelPercentFrameLayoutMaxHeight(context, context.getResources().getDimensionPixelOffset(R.dimen.coui_panel_max_height)));
    }

    public static int getCurrentPanelWindowVisibleHeight(Activity activity, Configuration configuration) {
        Rect currentWindowVisibleRect;
        int i = (!isInMultiWindowMode(activity) || (currentWindowVisibleRect = getCurrentWindowVisibleRect(activity)) == null) ? 0 : currentWindowVisibleRect.bottom - currentWindowVisibleRect.top;
        return i == 0 ? getPanelNormalVisibleHeight(activity, configuration) : i;
    }

    public static int getPanelNormalVisibleHeight(Context context, Configuration configuration, WindowInsets windowInsets) throws Resources.NotFoundException {
        int navigationBarHeight = 0;
        if (context == null) {
            return 0;
        }
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i = UIUtil.getScreenSize(context).y;
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.coui_panel_min_padding_top);
        if (getStatusBarHeight(windowInsets, context) == 0) {
            dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_margin_vertical_without_status_bar);
        }
        boolean zIsNavigationBarShow = COUINavigationBarUtil.isNavigationBarShow(context);
        boolean z = ((configuration.screenLayout & 15) == 2) && (configuration.orientation == 2);
        if (zIsNavigationBarShow && ((configuration.screenWidthDp >= SMALLEST_SCREEN_WIDTH_DP_THRESHOLD || isPortrait(configuration)) && isVirtualNavigation(context) && !z)) {
            navigationBarHeight = COUINavigationBarUtil.getNavigationBarHeight(context);
        }
        return (i - dimensionPixelOffset) - navigationBarHeight;
    }

    @Deprecated
    public static int getPanelMarginBottom(Context context, Configuration configuration, WindowInsets windowInsets, boolean z) {
        return getPanelMarginBottom(context, configuration, windowInsets, z, false);
    }

    public static int getPanelMarginBottom(Context context, Configuration configuration) {
        if (context == null || configuration == null) {
            return 0;
        }
        int i = configuration.screenWidthDp;
        boolean z = (configuration.screenLayout & 15) == 1;
        boolean z2 = configuration.orientation == 2;
        if (i < SMALLEST_SCREEN_WIDTH_DP_THRESHOLD && (z || !z2)) {
            return 0;
        }
        if (getStatusBarHeight(context) == 0) {
            return context.createConfigurationContext(configuration).getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_margin_vertical_without_status_bar);
        }
        return context.createConfigurationContext(configuration).getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_margin_bottom_default);
    }
}
