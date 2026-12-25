package com.android.systemui.screencapture.ui.viewmodel;

import android.view.MotionEvent;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.TransitionState;
import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureOverlayStateInteractor;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureUiDialogViewModel extends HydratedActivatable {
    private final MutableTransitionState _visibleTransitionState;
    private final State cancelOnTouchOutside$delegate;
    public boolean isDismissed;
    private final State isLargeScreen$delegate;
    private final TransitionState visibleTransitionState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ScreenCaptureUiDialogViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureUiDialogViewModel$setupDismiss$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    public ScreenCaptureUiDialogViewModel(ScreenCaptureUiInteractor screenCaptureUiInteractor, ScreenCaptureOverlayStateInteractor screenCaptureOverlayStateInteractor) {
        super(3, null, false);
        this.isLargeScreen$delegate = hydratedStateOf(screenCaptureUiInteractor.isLargeScreen(), "ScreenCaptureUiDialogViewModel#isLargeScreen");
        Flow flowTransformLatest = FlowKt.transformLatest(screenCaptureUiInteractor.isLargeScreen(), new ScreenCaptureUiDialogViewModel$special$$inlined$flatMapLatest$1(null, screenCaptureOverlayStateInteractor));
        Boolean bool = Boolean.FALSE;
        this.cancelOnTouchOutside$delegate = hydratedStateOf(flowTransformLatest, "ScreenCaptureUiDialogViewModel#cancelOnTouchOutside", bool);
        MutableTransitionState mutableTransitionState = new MutableTransitionState(bool);
        this._visibleTransitionState = mutableTransitionState;
        this.visibleTransitionState = mutableTransitionState;
    }

    private final boolean getCancelOnTouchOutside() {
        return ((Boolean) this.cancelOnTouchOutside$delegate.getValue()).booleanValue();
    }

    public final void dismiss() {
        this._visibleTransitionState.setTargetState$animation_core(Boolean.FALSE);
        this.isDismissed = true;
    }

    public final TransitionState getVisibleTransitionState() {
        return this.visibleTransitionState;
    }

    public final boolean isLargeScreen$2() {
        return ((Boolean) this.isLargeScreen$delegate.getValue()).booleanValue();
    }

    public final boolean onTouchEvent(SystemUIDialog systemUIDialog, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 4 || !getCancelOnTouchOutside()) {
            return false;
        }
        systemUIDialog.dismiss();
        return true;
    }

    public final void setupDismiss(SystemUIDialog systemUIDialog) {
        systemUIDialog.setDismissOverride(AnonymousClass1.INSTANCE);
    }

    public final void show() {
        this.isDismissed = false;
        this._visibleTransitionState.setTargetState$animation_core(Boolean.TRUE);
    }
}
