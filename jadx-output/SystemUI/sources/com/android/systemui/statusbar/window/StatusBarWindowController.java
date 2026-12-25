package com.android.systemui.statusbar.window;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface StatusBarWindowController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        StatusBarWindowController create(Context context, WindowManager windowManager, StatusBarConfigurationController statusBarConfigurationController, StatusBarContentInsetsProvider statusBarContentInsetsProvider, int i);
    }

    void addViewToWindow(View view, ViewGroup.LayoutParams layoutParams);

    View getBackgroundView();

    int getStatusBarHeight();

    View getStatusBarWindowView();

    void setForceStatusBarVisible(boolean z, String str);

    default void setFrameRatePowerSavingsBalanced(boolean z) {
    }

    void setOngoingProcessRequiresStatusBarVisible(boolean z, String str);

    Optional<ActivityTransitionAnimator.Controller> wrapAnimationControllerIfInStatusBar(View view, ActivityTransitionAnimator.Controller controller);
}
