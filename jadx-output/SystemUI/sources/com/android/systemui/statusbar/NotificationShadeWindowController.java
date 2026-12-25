package com.android.systemui.statusbar;

import android.graphics.Region;
import android.view.ViewGroup;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.statusbar.RemoteInputController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface NotificationShadeWindowController extends RemoteInputController.Callback {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ForcePluginOpenListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OtherwisedCollapsedListener {
        void setWouldOtherwiseCollapse(boolean z);
    }

    default NotificationShadeWindowState getCurrentShadeWindowState() {
        return null;
    }

    default boolean getForcePluginOpen() {
        return false;
    }

    default boolean getPanelExpanded() {
        return false;
    }

    default ViewGroup getWindowRootView() {
        return null;
    }

    default void setBackdropShowing(boolean z) {
    }

    default void setBackgroundBlurRadius(int i) {
    }

    default void setBouncerShowing(boolean z) {
    }

    default void setDozeScreenBrightness(float f) {
    }

    default void setDozing(boolean z) {
    }

    default void setDreaming(boolean z) {
    }

    default void setForceDozeBrightness(boolean z) {
    }

    default void setForceHideAfterActivityLaunch(boolean z) {
    }

    default void setForcePluginOpenListener(ForcePluginOpenListener forcePluginOpenListener) {
    }

    default void setForceUserActivity(boolean z) {
    }

    default void setForceWindowCollapsed(boolean z) {
    }

    default void setGlanceableHubOrientationAware(boolean z) {
    }

    default void setGlanceableHubShowing(boolean z) {
    }

    default void setHeadsUpShowing(boolean z) {
    }

    default void setKeyguardFadingAway(boolean z) {
    }

    default void setKeyguardGoingAway(boolean z) {
    }

    default void setKeyguardNeedsInput(boolean z) {
    }

    default void setKeyguardOccluded(boolean z) {
    }

    default void setKeyguardShowing(boolean z) {
    }

    default void setLaunchingActivity(boolean z) {
    }

    default void setLightRevealScrimOpaque(boolean z) {
    }

    default void setNotTouchable(boolean z) {
    }

    default void setNotificationShadeFocusable(boolean z) {
    }

    default void setPanelVisible(boolean z) {
    }

    default void setPendingDisplayChange(boolean z) {
    }

    default void setPowerBlock(boolean z) {
    }

    default void setQSPanelVisible(boolean z) {
    }

    default void setScreenBrightnessOverride(float f) {
    }

    default void setScrimsVisibility(int i) {
    }

    default void setScrimsVisibilityListener(Consumer<Integer> consumer) {
    }

    default void setShadeFadingIn(boolean z) {
    }

    default void setShadeFadingInValue(boolean z) {
    }

    default void setStateListener(OtherwisedCollapsedListener otherwisedCollapsedListener) {
    }

    default void setTouchExclusionRegion(Region region) {
    }
}
