package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.AuthKeyguardMessageArea;
import com.android.systemui.CoreStartable;
import com.android.systemui.Dumpable;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shared.statusbar.phone.BarTransitions;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface CentralSurfaces extends Dumpable, LifecycleOwner, CoreStartable {
    public static final long[] CAMERA_LAUNCH_GESTURE_VIBRATION_TIMINGS = {20, 20, 20, 20, 100, 20};
    public static final int[] CAMERA_LAUNCH_GESTURE_VIBRATION_AMPLITUDES = {39, 82, 139, 213, 0, 127};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class KeyboardShortcutsMessage {
    }

    static void dumpBarTransitions(PrintWriter printWriter, String str, BarTransitions barTransitions) {
        printWriter.print("  ");
        printWriter.print(str);
        printWriter.print(".BarTransitions.mMode=");
        if (barTransitions != null) {
            printWriter.println(BarTransitions.modeToString$1(barTransitions.getMode()));
        } else {
            printWriter.println("Unknown");
        }
    }

    static PackageManager getPackageManagerForUser(Context context, int i) {
        if (i >= 0) {
            try {
                context = context.createPackageContextAsUser(context.getPackageName(), 4, new UserHandle(i));
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return context.getPackageManager();
    }

    static String viewInfo(View view) {
        return "[(" + view.getLeft() + "," + view.getTop() + ")(" + view.getRight() + "," + view.getBottom() + ") " + view.getWidth() + SurfaceAnimValueHolder.PROPERTY_X + view.getHeight() + "]";
    }

    boolean getCommandQueuePanelsEnabled();

    @Deprecated
    float getDisplayDensity();

    @Deprecated
    float getDisplayHeight();

    @Deprecated
    float getDisplayWidth();

    default OplusCentralSurfacesEx getExt() {
        return null;
    }

    AuthKeyguardMessageArea getKeyguardMessageArea();

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    Lifecycle getLifecycle();

    NavigationBarView getNavigationBarView();

    NotificationShadeWindowView getNotificationShadeWindowView();

    int getRotation();

    OplusSeparateNotificationAndQSEx getSeparateNotificationAndQS();

    ShadeViewController getShadeViewController();

    StatusBarHideIconsForBouncerManager getStatusBarHideIconsForBouncerManager();

    int getStatusBarWindowState();

    @VisibleForTesting
    void setBarStateForTest(int i);

    void setBouncerShowing(boolean z);

    void setLastCameraLaunchSource(int i);

    void setLaunchCameraOnFinishedGoingToSleep(boolean z);

    void setLaunchCameraOnFinishedWaking(boolean z);

    void setLaunchEmergencyActionOnFinishedGoingToSleep(boolean z);

    void setLaunchEmergencyActionOnFinishedWaking(boolean z);

    void setLaunchWalletOnFinishedGoingToSleep(boolean z);

    void setLaunchWalletOnFinishedWaking(boolean z);

    void setPrimaryBouncerHiddenFraction(float f);

    void setTransitionToFullShadeProgress(float f);

    @VisibleForTesting
    void updateScrimController();
}
