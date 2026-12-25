package com.android.systemui.statusbar.notification.stack.domain.interactor;

import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.notification.stack.data.repository.NotificationPlaceholderRepository;
import com.android.systemui.statusbar.notification.stack.data.repository.NotificationViewHeightRepository;
import com.android.systemui.statusbar.notification.stack.shared.model.AccessibilityScrollEvent;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimBounds;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimShape;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrollState;
import com.android.systemui.util.state.ObservableState;
import java.util.function.Consumer;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationStackAppearanceInteractor {
    private final StateFlow alphaForBrightnessMirror;
    private final StateFlow alphaForLockscreenFadeIn;
    private final StateFlow constrainedAvailableSpace;
    private final Flow isCurrentGestureExpandingNotif;
    private final Flow isExpandingFromHeadsUp;
    private final StateFlow notificationShadeScrimBounds;
    private final NotificationPlaceholderRepository placeholderRepository;
    private final Flow shadeScrimRounding;
    private final StateFlow shadeScrollState;
    private final Flow shouldCloseGuts;
    private final Flow syntheticScroll;
    private final NotificationViewHeightRepository viewHeightRepository;

    public NotificationStackAppearanceInteractor(NotificationViewHeightRepository notificationViewHeightRepository, NotificationPlaceholderRepository notificationPlaceholderRepository, SceneInteractor sceneInteractor, ShadeModeInteractor shadeModeInteractor) {
        this.viewHeightRepository = notificationViewHeightRepository;
        this.placeholderRepository = notificationPlaceholderRepository;
        this.notificationShadeScrimBounds = FlowKt.asStateFlow(notificationPlaceholderRepository.getNotificationShadeScrimBounds());
        Flow flowFlowOf = FlowKt.flowOf(Boolean.FALSE);
        this.isExpandingFromHeadsUp = flowFlowOf;
        this.shadeScrimRounding = FlowKt.distinctUntilChanged(FlowKt.combine(shadeModeInteractor.getShadeMode(), shadeModeInteractor.isFullWidthShade(), flowFlowOf, new NotificationStackAppearanceInteractor$shadeScrimRounding$1(4, null)));
        this.alphaForBrightnessMirror = FlowKt.asStateFlow(notificationPlaceholderRepository.getAlphaForBrightnessMirror());
        this.alphaForLockscreenFadeIn = FlowKt.asStateFlow(notificationPlaceholderRepository.getAlphaForLockscreenFadeIn());
        this.constrainedAvailableSpace = FlowKt.asStateFlow(notificationPlaceholderRepository.getConstrainedAvailableSpace());
        this.shadeScrollState = FlowKt.asStateFlow(notificationPlaceholderRepository.getShadeScrollState());
        this.syntheticScroll = FlowKt.asStateFlow(notificationViewHeightRepository.getSyntheticScroll());
        this.isCurrentGestureExpandingNotif = FlowKt.asStateFlow(notificationViewHeightRepository.isCurrentGestureExpandingNotification());
        this.shouldCloseGuts = FlowKt.combine(sceneInteractor.isSceneContainerUserInputOngoing(), notificationViewHeightRepository.isCurrentGestureInGuts(), new NotificationStackAppearanceInteractor$shouldCloseGuts$1(3, null));
    }

    public static void checkValidBounds(ShadeScrimBounds shadeScrimBounds) {
        if (shadeScrimBounds == null || shadeScrimBounds.getTop() <= shadeScrimBounds.getBottom()) {
            return;
        }
        Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) shadeScrimBounds, "Invalid bounds: ");
    }

    public final StateFlow getAlphaForBrightnessMirror() {
        return this.alphaForBrightnessMirror;
    }

    public final StateFlow getAlphaForLockscreenFadeIn() {
        return this.alphaForLockscreenFadeIn;
    }

    public final StateFlow getConstrainedAvailableSpace() {
        return this.constrainedAvailableSpace;
    }

    public final StateFlow getNotificationShadeScrimBounds() {
        return this.notificationShadeScrimBounds;
    }

    public final ObservableState getQsPanelShapeInWindow() {
        return this.placeholderRepository.getQsPanelShapeInWindow();
    }

    public final Flow getShadeScrimRounding() {
        return this.shadeScrimRounding;
    }

    public final StateFlow getShadeScrollState() {
        return this.shadeScrollState;
    }

    public final Flow getShouldCloseGuts() {
        return this.shouldCloseGuts;
    }

    public final Flow getSyntheticScroll() {
        return this.syntheticScroll;
    }

    public final Flow isCurrentGestureExpandingNotif() {
        return this.isCurrentGestureExpandingNotif;
    }

    public final void sendAccessibilityScrollEvent(AccessibilityScrollEvent accessibilityScrollEvent) {
        Consumer<AccessibilityScrollEvent> accessibilityScrollEventConsumer = this.placeholderRepository.getAccessibilityScrollEventConsumer();
        if (accessibilityScrollEventConsumer != null) {
            accessibilityScrollEventConsumer.accept(accessibilityScrollEvent);
        }
    }

    public final void setAccessibilityScrollEventConsumer(Consumer<AccessibilityScrollEvent> consumer) {
        this.placeholderRepository.setAccessibilityScrollEventConsumer(consumer);
    }

    public final void setAlphaForBrightnessMirror(float f) {
        this.placeholderRepository.getAlphaForBrightnessMirror().setValue(Float.valueOf(f));
    }

    public final void setAlphaForLockscreenFadeIn(float f) {
        this.placeholderRepository.getAlphaForLockscreenFadeIn().setValue(Float.valueOf(f));
    }

    public final void setConstrainedAvailableSpace(int i) {
        this.placeholderRepository.getConstrainedAvailableSpace().setValue(Integer.valueOf(i));
    }

    public final void setCurrentGestureExpandingNotif(boolean z) {
        this.viewHeightRepository.isCurrentGestureExpandingNotification().setValue(Boolean.valueOf(z));
    }

    public final void setCurrentGestureInGuts(boolean z) {
        this.viewHeightRepository.isCurrentGestureInGuts().setValue(Boolean.valueOf(z));
    }

    public final void setNotificationShadeScrimBounds(ShadeScrimBounds shadeScrimBounds) {
        checkValidBounds(shadeScrimBounds);
        this.placeholderRepository.getNotificationShadeScrimBounds().setValue(shadeScrimBounds);
    }

    public final void setQsPanelShapeInWindow(ShadeScrimShape shadeScrimShape) {
        checkValidBounds(shadeScrimShape != null ? shadeScrimShape.getBounds() : null);
        this.placeholderRepository.getQsPanelShapeInWindow().setValue(shadeScrimShape);
    }

    public final void setScrollState(ShadeScrollState shadeScrollState) {
        this.placeholderRepository.getShadeScrollState().setValue(shadeScrollState);
    }

    public final void setSyntheticScroll(float f) {
        this.viewHeightRepository.getSyntheticScroll().setValue(Float.valueOf(f));
    }
}
