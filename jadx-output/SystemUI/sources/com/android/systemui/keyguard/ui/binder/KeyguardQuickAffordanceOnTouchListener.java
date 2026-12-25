package com.android.systemui.keyguard.ui.binder;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import com.android.systemui.common.ui.view.MotionEventExtKt;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.VibratorHelper;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardQuickAffordanceOnTouchListener implements View.OnTouchListener {
    public static final Companion Companion = new Companion();
    private final Lazy downDisplayCoords$delegate = LazyKt__LazyJVMKt.lazy(new KeyguardQuickAffordanceOnTouchListener$$ExternalSyntheticLambda0());
    private final FalsingManager falsingManager;
    private ViewPropertyAnimator longPressAnimator;
    public final long longPressDurationMs;
    private final Function1 messageDisplayer;
    private final VibratorHelper vibratorHelper;
    private final View view;
    private final KeyguardQuickAffordanceViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static boolean isUsingAccurateTool$default(Companion companion, MotionEvent motionEvent) {
            companion.getClass();
            int toolType = motionEvent.getToolType(0);
            return toolType == 2 || toolType == 3;
        }
    }

    public KeyguardQuickAffordanceOnTouchListener(View view, KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel, Function1 function1, VibratorHelper vibratorHelper, FalsingManager falsingManager) {
        this.view = view;
        this.viewModel = keyguardQuickAffordanceViewModel;
        this.messageDisplayer = function1;
        this.vibratorHelper = vibratorHelper;
        this.falsingManager = falsingManager;
        this.longPressDurationMs = ViewConfiguration.get(view.getContext()).getLongPressTimeoutMillis();
    }

    private final PointF getDownDisplayCoords() {
        return (PointF) this.downDisplayCoords$delegate.getValue();
    }

    public final void cancel() {
        ViewPropertyAnimator viewPropertyAnimator = this.longPressAnimator;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.longPressAnimator = null;
        this.view.animate().scaleX(1.0f).scaleY(1.0f);
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                FalsingManager falsingManager = this.falsingManager;
                if (falsingManager == null || !falsingManager.isFalseTap(0)) {
                    if (!Companion.isUsingAccurateTool$default(Companion, motionEvent)) {
                        cancel();
                        return false;
                    }
                    if (this.viewModel.getConfigKey() != null && MotionEventExtKt.rawDistanceFrom(motionEvent, getDownDisplayCoords().x, getDownDisplayCoords().y) <= ViewConfiguration.getTouchSlop()) {
                        String configKey = this.viewModel.getConfigKey();
                        View view2 = this.view;
                        KeyguardQuickAffordanceOnTouchListener$dispatchClick$1 keyguardQuickAffordanceOnTouchListener$dispatchClick$1 = new KeyguardQuickAffordanceOnTouchListener$dispatchClick$1();
                        keyguardQuickAffordanceOnTouchListener$dispatchClick$1.this$0 = this;
                        keyguardQuickAffordanceOnTouchListener$dispatchClick$1.$configKey = configKey;
                        VarHandle.storeStoreFence();
                        view2.setOnClickListener(keyguardQuickAffordanceOnTouchListener$dispatchClick$1);
                        this.view.performClick();
                        this.view.setOnClickListener(null);
                        return false;
                    }
                }
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    cancel();
                    return true;
                }
            } else if (!Companion.isUsingAccurateTool$default(Companion, motionEvent) && MotionEventExtKt.rawDistanceFrom(motionEvent, getDownDisplayCoords().x, getDownDisplayCoords().y) > ViewConfiguration.getTouchSlop()) {
                cancel();
                return false;
            }
        } else if (this.viewModel.getConfigKey() != null) {
            getDownDisplayCoords().set(motionEvent.getRawX(), motionEvent.getRawY());
            if (!Companion.isUsingAccurateTool$default(Companion, motionEvent)) {
                this.longPressAnimator = this.view.animate().scaleX(1.5f).scaleY(1.5f).setDuration(this.longPressDurationMs);
            }
        }
        return false;
    }
}
