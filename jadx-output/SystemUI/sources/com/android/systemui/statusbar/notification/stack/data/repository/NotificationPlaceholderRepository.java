package com.android.systemui.statusbar.notification.stack.data.repository;

import com.android.systemui.statusbar.notification.stack.shared.model.AccessibilityScrollEvent;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrollState;
import com.android.systemui.util.state.SynchronouslyObservableState;
import java.util.function.Consumer;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationPlaceholderRepository {
    private Consumer<AccessibilityScrollEvent> accessibilityScrollEventConsumer;
    private final MutableStateFlow alphaForBrightnessMirror = StateFlowKt.MutableStateFlow(Float.valueOf(1.0f));
    private final MutableStateFlow alphaForLockscreenFadeIn = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
    private final MutableStateFlow notificationShadeScrimBounds = StateFlowKt.MutableStateFlow(null);
    private final MutableStateFlow constrainedAvailableSpace = StateFlowKt.MutableStateFlow(0);
    private final MutableStateFlow shadeScrollState = StateFlowKt.MutableStateFlow(new ShadeScrollState());
    private SynchronouslyObservableState qsPanelShapeInWindow = new SynchronouslyObservableState(null);

    public final Consumer<AccessibilityScrollEvent> getAccessibilityScrollEventConsumer() {
        return this.accessibilityScrollEventConsumer;
    }

    public final MutableStateFlow getAlphaForBrightnessMirror() {
        return this.alphaForBrightnessMirror;
    }

    public final MutableStateFlow getAlphaForLockscreenFadeIn() {
        return this.alphaForLockscreenFadeIn;
    }

    public final MutableStateFlow getConstrainedAvailableSpace() {
        return this.constrainedAvailableSpace;
    }

    public final MutableStateFlow getNotificationShadeScrimBounds() {
        return this.notificationShadeScrimBounds;
    }

    public final SynchronouslyObservableState getQsPanelShapeInWindow() {
        return this.qsPanelShapeInWindow;
    }

    public final MutableStateFlow getShadeScrollState() {
        return this.shadeScrollState;
    }

    public final void setAccessibilityScrollEventConsumer(Consumer<AccessibilityScrollEvent> consumer) {
        this.accessibilityScrollEventConsumer = consumer;
    }

    public final void setQsPanelShapeInWindow(SynchronouslyObservableState synchronouslyObservableState) {
        this.qsPanelShapeInWindow = synchronouslyObservableState;
    }
}
