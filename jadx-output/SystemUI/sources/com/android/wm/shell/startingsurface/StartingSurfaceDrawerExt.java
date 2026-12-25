package com.android.wm.shell.startingsurface;

import android.content.Context;
import android.os.IBinder;
import android.view.WindowManager;
import android.window.SplashScreenView;
import android.window.StartingWindowInfo;
import android.window.StartingWindowRemovalInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class StartingSurfaceDrawerExt {
    public static boolean getIsPredictiveFromInfo(StartingWindowRemovalInfo startingWindowRemovalInfo) {
        return StartingWindowControllerExt.getManager().getIsPredictiveFromInfo(startingWindowRemovalInfo);
    }

    public int adjustSuggestedWindowType(Context context, StartingWindowInfo startingWindowInfo, int i) {
        return StartingWindowControllerExt.getManager().adjustSuggestedWindowType(context, startingWindowInfo, i);
    }

    public int getReviseStartingWindowType(int i, StartingWindowInfo startingWindowInfo) {
        return StartingWindowControllerExt.getManager().getReviseStartingWindowType(i, startingWindowInfo);
    }

    public int getThemeBackgroundColor(Context context, int i, StartingWindowInfo startingWindowInfo) {
        return StartingWindowControllerExt.getManager().getThemeBackgroundColor(context, i, startingWindowInfo);
    }

    public void handleSplashScreenView(Context context, SplashScreenView splashScreenView, StartingWindowInfo startingWindowInfo, int i) {
        StartingWindowControllerExt.getManager().handleSplashScreenView(context, splashScreenView, startingWindowInfo, i);
    }

    public boolean handleWindowBarIfNeeded(Context context, StartingWindowInfo startingWindowInfo) {
        return StartingWindowControllerExt.getManager().handleWindowBarIfNeeded(context, startingWindowInfo);
    }

    public void hookCreateLayoutParameters(Context context, StartingWindowInfo startingWindowInfo, WindowManager.LayoutParams layoutParams) {
        StartingWindowControllerExt.getManager().hookCreateLayoutParameters(context, startingWindowInfo, layoutParams);
    }

    public boolean isExceptionListApp(Context context, StartingWindowInfo startingWindowInfo) {
        return StartingWindowControllerExt.getManager().isExceptionListApp(context, startingWindowInfo);
    }

    public boolean isSystemApp(Context context, StartingWindowInfo startingWindowInfo) {
        return StartingWindowControllerExt.getManager().isSystemApp(context, startingWindowInfo);
    }

    public void onWindowRemoved(IBinder iBinder) {
        StartingWindowControllerExt.getManager().onWindowRemoved(iBinder);
    }

    public boolean shouldUseWindowlessSplashScreen(StartingWindowInfo startingWindowInfo) {
        return StartingWindowControllerExt.getManager().shouldUseWindowlessSplashScreen(startingWindowInfo);
    }
}
