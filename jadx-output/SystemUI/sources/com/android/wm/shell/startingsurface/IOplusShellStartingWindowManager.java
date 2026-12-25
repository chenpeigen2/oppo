package com.android.wm.shell.startingsurface;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.view.WindowManager;
import android.window.OplusStartingWindowExtendedInfo;
import android.window.SplashScreenView;
import android.window.StartingWindowInfo;
import android.window.StartingWindowRemovalInfo;
import com.android.wm.shell.startingsurface.SplashscreenContentDrawer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IOplusShellStartingWindowManager {
    public static final IOplusShellStartingWindowManager DEFAULT = new IOplusShellStartingWindowManager() { // from class: com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager.1
    };

    default int adjustSuggestedWindowType(Context context, StartingWindowInfo startingWindowInfo, int i) {
        return i;
    }

    default Drawable getIconExt(Context context, ActivityInfo activityInfo, int i) {
        return null;
    }

    default boolean getIsPredictiveFromInfo(StartingWindowRemovalInfo startingWindowRemovalInfo) {
        return false;
    }

    default int getReviseStartingWindowType(int i, StartingWindowInfo startingWindowInfo) {
        return -1;
    }

    default int getThemeBackgroundColor(Context context, int i, StartingWindowInfo startingWindowInfo) {
        return i;
    }

    default int getWindowAttrsForQuickStart(StartingWindowInfo startingWindowInfo, Context context, SplashscreenContentDrawer.SplashScreenWindowAttrs splashScreenWindowAttrs, int i) {
        return 0;
    }

    default boolean getWindowAttrsIfPresent(StartingWindowInfo startingWindowInfo, SplashscreenContentDrawer.SplashScreenWindowAttrs splashScreenWindowAttrs) {
        return false;
    }

    default boolean getWindowAttrsIfQuickStart(StartingWindowInfo startingWindowInfo, Context context) {
        return false;
    }

    default void handleSplashScreenView(Context context, SplashScreenView splashScreenView, StartingWindowInfo startingWindowInfo, int i) {
    }

    default boolean handleWindowBarIfNeeded(Context context, StartingWindowInfo startingWindowInfo) {
        return false;
    }

    default void hookCreateLayoutParameters(Context context, StartingWindowInfo startingWindowInfo, WindowManager.LayoutParams layoutParams) {
    }

    default boolean isExceptionListApp(Context context, StartingWindowInfo startingWindowInfo) {
        return false;
    }

    default boolean isSupportSplashScreenPreview(Context context, StartingWindowInfo startingWindowInfo) {
        return false;
    }

    default boolean isSystemApp(Context context, StartingWindowInfo startingWindowInfo) {
        return false;
    }

    default void onWindowRemoved(IBinder iBinder) {
    }

    default boolean shouldForceUseSolidColorSplashScreen(int i, OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo) {
        return false;
    }

    default boolean shouldUseWindowlessSplashScreen(StartingWindowInfo startingWindowInfo) {
        return false;
    }

    default void updateStartingWindowExtendedInfo(OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo, IBinder iBinder) {
    }

    default void updateStartingWindowInfoExtended(IBinder iBinder, OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo) {
    }

    default Drawable getIconExt(Context context, ActivityInfo activityInfo, int i, boolean z, boolean z2, boolean z3) {
        return null;
    }
}
