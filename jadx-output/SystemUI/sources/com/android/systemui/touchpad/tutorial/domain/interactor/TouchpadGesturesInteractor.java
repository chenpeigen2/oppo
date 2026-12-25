package com.android.systemui.touchpad.tutorial.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.settings.DisplayTracker;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TouchpadGesturesInteractor {
    private final CoroutineScope backgroundScope;
    private final DisplayTracker displayTracker;
    private final InputDeviceTutorialLogger logger;
    private final SysUiState sysUiState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.touchpad.tutorial.domain.interactor.TouchpadGesturesInteractor$setGesturesState$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $disabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$disabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TouchpadGesturesInteractor.this.new AnonymousClass1(this.$disabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ((SysUiStateImpl) TouchpadGesturesInteractor.this.sysUiState.setFlag(8589934592L, this.$disabled)).commitUpdate(TouchpadGesturesInteractor.this.displayTracker.getDefaultDisplayId());
            return Unit.INSTANCE;
        }
    }

    public TouchpadGesturesInteractor(SysUiState sysUiState, DisplayTracker displayTracker, CoroutineScope coroutineScope, InputDeviceTutorialLogger inputDeviceTutorialLogger) {
        this.sysUiState = sysUiState;
        this.displayTracker = displayTracker;
        this.backgroundScope = coroutineScope;
        this.logger = inputDeviceTutorialLogger;
    }

    private final void setGesturesState(boolean z) {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass1(z, null), 7);
    }

    public final void disableGestures() {
        this.logger.d("Disabling touchpad gestures across the system");
        setGesturesState(true);
    }

    public final void enableGestures() {
        this.logger.d("Enabling touchpad gestures across the system");
        setGesturesState(false);
    }
}
