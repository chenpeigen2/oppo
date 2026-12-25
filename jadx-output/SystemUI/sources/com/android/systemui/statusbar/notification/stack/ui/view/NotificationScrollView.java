package com.android.systemui.statusbar.notification.stack.ui.view;

import android.view.View;
import com.android.systemui.notifications.ui.YSpace;
import com.android.systemui.notifications.ui.composable.SwipeToExpandCallback;
import com.android.systemui.statusbar.notification.stack.shared.model.AccessibilityScrollEvent;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimShape;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrollState;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel;
import com.android.systemui.util.state.ObservableState;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationScrollView {
    void addHeadsUpHeightChangedListener(Runnable runnable);

    void addStackHeightChangedListener(Runnable runnable);

    View asView();

    SwipeToExpandCallback getExpandHelperCallback();

    int getIntrinsicStackHeight();

    ObservableState getObservableLeft();

    int getStackBottomInset();

    int getTopHeadsUpHeight();

    void removeHeadsUpHeightChangedListener(Runnable runnable);

    void removeStackHeightChangedListener(Runnable runnable);

    void setAccessibilityScrollEventConsumer(Consumer<AccessibilityScrollEvent> consumer);

    void setAlphaForLockscreenFadeIn(float f);

    void setAnimationsEnabled(boolean z);

    void setBlurRadius(float f);

    void setClippingShape(ShadeScrimShape shadeScrimShape);

    void setCurrentGestureExpandingNotificationConsumer(Consumer<Boolean> consumer);

    void setCurrentGestureInGutsConsumer(Consumer<Boolean> consumer);

    void setCurrentSceneLockscreen(boolean z);

    void setDozing(boolean z);

    void setEnabled(boolean z);

    void setExpandFraction(float f);

    void setHeadsUpBottom(float f);

    void setHeadsUpTop(float f);

    void setInteractive(boolean z);

    void setLStoShadeProgress(float f);

    void setMaxAlpha(float f);

    void setMaxDisplayedNotifications(int i);

    void setNegativeClippingShape(ShadeScrimShape shadeScrimShape);

    void setOccluded(boolean z);

    void setOnLockscreen(boolean z);

    void setPlaceholderAlpha(float f);

    void setQsExpandFraction(float f);

    void setRemoteInputRowBottomBoundConsumer(Consumer<Float> consumer);

    void setScrollState(ShadeScrollState shadeScrollState);

    void setScrollingEnabled(boolean z);

    void setShowingStackOnLockscreen(boolean z);

    void setSplitShade(boolean z);

    void setStackScrollTop(float f);

    void setSyntheticScrollConsumer(Consumer<Float> consumer);

    void suppressHeightUpdates(NotificationScrollViewModel.HeightSuppressionState heightSuppressionState);

    void updateStackBounds(YSpace ySpace);
}
