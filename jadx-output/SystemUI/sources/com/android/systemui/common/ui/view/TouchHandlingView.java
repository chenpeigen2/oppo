package com.android.systemui.common.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.android.systemui.log.TouchHandlingViewLogger;
import com.android.systemui.shade.TouchLogger;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class TouchHandlingView extends View {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Lazy interactionHandler$delegate;
    private Listener listener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Listener {
        default void onDoubleTapDetected(View view) {
        }

        void onLongPressDetected(View view, int i, int i2);

        default void onSingleTapDetected(View view, int i, int i2) {
        }
    }

    /* renamed from: $r8$lambda$OY8isGQMqPD8G-Rb0QFcSEIRABU, reason: not valid java name */
    public static Unit m5566$r8$lambda$OY8isGQMqPD8GRb0QFcSEIRABU(TouchHandlingView touchHandlingView, int i, int i2) {
        Listener listener = touchHandlingView.listener;
        if (listener != null) {
            listener.onSingleTapDetected(touchHandlingView, i, i2);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$lHjXdmpk4bnV_zGqUGG7EuRjsB0(TouchHandlingView touchHandlingView, int i, int i2) {
        Listener listener = touchHandlingView.listener;
        if (listener != null) {
            listener.onLongPressDetected(touchHandlingView, i, i2);
        }
        return Unit.INSTANCE;
    }

    public TouchHandlingView(Context context, AttributeSet attributeSet, Function0 function0, int i, TouchHandlingViewLogger touchHandlingViewLogger) {
        super(context, attributeSet);
        TouchHandlingView$$ExternalSyntheticLambda0 touchHandlingView$$ExternalSyntheticLambda0 = new TouchHandlingView$$ExternalSyntheticLambda0();
        touchHandlingView$$ExternalSyntheticLambda0.f$0 = context;
        touchHandlingView$$ExternalSyntheticLambda0.f$1 = this;
        touchHandlingView$$ExternalSyntheticLambda0.f$2 = function0;
        touchHandlingView$$ExternalSyntheticLambda0.f$3 = i;
        touchHandlingView$$ExternalSyntheticLambda0.f$4 = touchHandlingViewLogger;
        VarHandle.storeStoreFence();
        this.interactionHandler$delegate = LazyKt__LazyJVMKt.lazy(touchHandlingView$$ExternalSyntheticLambda0);
    }

    private final TouchHandlingViewInteractionHandler getInteractionHandler() {
        return (TouchHandlingViewInteractionHandler) this.interactionHandler$delegate.getValue();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return TouchLogger.Companion.logDispatchTouch("long_press", motionEvent, super.dispatchTouchEvent(motionEvent));
    }

    public final Listener getListener() {
        return this.listener;
    }

    public final Function0 getLongPressDuration() {
        return getInteractionHandler().getLongPressDuration();
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return getInteractionHandler().onTouchEvent(motionEvent);
    }

    public final void setDoublePressHandlingEnabled(boolean z) {
        getInteractionHandler().setDoubleTapHandlingEnabled(z);
    }

    public final void setListener(Listener listener) {
        this.listener = listener;
    }

    public final void setLongPressDuration(Function0 function0) {
        getInteractionHandler().setLongPressDuration(function0);
    }

    public final void setLongPressHandlingEnabled(boolean z) {
        getInteractionHandler().setLongPressHandlingEnabled(z);
    }

    public TouchHandlingView(Context context, AttributeSet attributeSet) {
        TouchHandlingView$$ExternalSyntheticLambda1 touchHandlingView$$ExternalSyntheticLambda1 = new TouchHandlingView$$ExternalSyntheticLambda1();
        touchHandlingView$$ExternalSyntheticLambda1.f$0 = context;
        VarHandle.storeStoreFence();
        this(context, attributeSet, touchHandlingView$$ExternalSyntheticLambda1, ViewConfiguration.getTouchSlop(), null);
    }
}
