package com.android.systemui.statusbar.notification.stack;

import android.util.IndentingPrintWriter;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.statusbar.notification.stack.shared.model.AccessibilityScrollEvent;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimShape;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrollState;
import com.android.systemui.util.DumpUtilsKt;
import java.util.function.Consumer;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ScrollViewFields {
    private Consumer<AccessibilityScrollEvent> accessibilityScrollEventConsumer;
    public ShadeScrimShape clippingShape;
    private Consumer<Boolean> currentGestureExpandingNotificationConsumer;
    private Consumer<Boolean> currentGestureInGutsConsumer;
    public boolean interactive;
    public ShadeScrimShape negativeClippingShape;
    private Consumer<Float> remoteInputRowBottomBoundConsumer;
    public ShadeScrollState scrollState;
    private Consumer<Float> syntheticScrollConsumer;

    public final void dump(IndentingPrintWriter indentingPrintWriter) {
        indentingPrintWriter.append("ScrollViewFields").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        indentingPrintWriter.increaseIndent();
        try {
            DumpUtilsKt.println(indentingPrintWriter, "scrimClippingShape", this.clippingShape);
            DumpUtilsKt.println(indentingPrintWriter, "negativeClippingShape", this.negativeClippingShape);
            DumpUtilsKt.println(indentingPrintWriter, "scrollState", this.scrollState);
            DumpUtilsKt.println(indentingPrintWriter, "intrinsicStackHeight", 0);
            DumpUtilsKt.println(indentingPrintWriter, "interactive", Boolean.valueOf(this.interactive));
            DumpUtilsKt.println(indentingPrintWriter, "baseSidePadding", 0);
            DumpUtilsKt.println(indentingPrintWriter, "alignToInnerQqsTiles", Boolean.FALSE);
        } finally {
            indentingPrintWriter.decreaseIndent();
        }
    }

    public final Consumer<AccessibilityScrollEvent> getAccessibilityScrollEventConsumer() {
        return this.accessibilityScrollEventConsumer;
    }

    public final Consumer<Boolean> getCurrentGestureExpandingNotificationConsumer() {
        return this.currentGestureExpandingNotificationConsumer;
    }

    public final Consumer<Boolean> getCurrentGestureInGutsConsumer() {
        return this.currentGestureInGutsConsumer;
    }

    public final Consumer<Float> getRemoteInputRowBottomBoundConsumer() {
        return this.remoteInputRowBottomBoundConsumer;
    }

    public final Consumer<Float> getSyntheticScrollConsumer() {
        return this.syntheticScrollConsumer;
    }

    public final void sendAccessibilityScrollEvent(AccessibilityScrollEvent accessibilityScrollEvent) {
        Consumer<AccessibilityScrollEvent> consumer = this.accessibilityScrollEventConsumer;
        if (consumer != null) {
            consumer.accept(accessibilityScrollEvent);
        }
    }

    public final Unit sendCurrentGestureExpandingNotification(boolean z) {
        Consumer<Boolean> consumer = this.currentGestureExpandingNotificationConsumer;
        if (consumer == null) {
            return null;
        }
        consumer.accept(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public final Unit sendCurrentGestureInGuts(boolean z) {
        Consumer<Boolean> consumer = this.currentGestureInGutsConsumer;
        if (consumer == null) {
            return null;
        }
        consumer.accept(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public final Unit sendRemoteInputRowBottomBound(Float f) {
        Consumer<Float> consumer = this.remoteInputRowBottomBoundConsumer;
        if (consumer == null) {
            return null;
        }
        consumer.accept(f);
        return Unit.INSTANCE;
    }

    public final Unit sendSyntheticScroll(float f) {
        Consumer<Float> consumer = this.syntheticScrollConsumer;
        if (consumer == null) {
            return null;
        }
        consumer.accept(Float.valueOf(f));
        return Unit.INSTANCE;
    }

    public final void setAccessibilityScrollEventConsumer(Consumer<AccessibilityScrollEvent> consumer) {
        this.accessibilityScrollEventConsumer = consumer;
    }

    public final void setCurrentGestureExpandingNotificationConsumer(Consumer<Boolean> consumer) {
        this.currentGestureExpandingNotificationConsumer = consumer;
    }

    public final void setCurrentGestureInGutsConsumer(Consumer<Boolean> consumer) {
        this.currentGestureInGutsConsumer = consumer;
    }

    public final void setRemoteInputRowBottomBoundConsumer(Consumer<Float> consumer) {
        this.remoteInputRowBottomBoundConsumer = consumer;
    }

    public final void setSyntheticScrollConsumer(Consumer<Float> consumer) {
        this.syntheticScrollConsumer = consumer;
    }
}
