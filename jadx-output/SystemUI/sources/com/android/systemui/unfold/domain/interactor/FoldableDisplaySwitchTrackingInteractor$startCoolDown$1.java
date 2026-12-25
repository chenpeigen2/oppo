package com.android.systemui.unfold.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class FoldableDisplaySwitchTrackingInteractor$startCoolDown$1 extends SuspendLambda implements Function2 {
    long J$0;
    int label;
    final /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$startCoolDown$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldableDisplaySwitchTrackingInteractor$startCoolDown$1(FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = foldableDisplaySwitchTrackingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FoldableDisplaySwitchTrackingInteractor$startCoolDown$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoldableDisplaySwitchTrackingInteractor$startCoolDown$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L12
            long r0 = r7.J$0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L49
            goto L91
        L12:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L19:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r8 = r7.this$0
            com.android.systemui.util.time.SystemClock r8 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$getSystemClock$p(r8)
            com.android.systemui.util.time.SystemClockImpl r8 = (com.android.systemui.util.time.SystemClockImpl) r8
            r8.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r8 = r7.this$0     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L48
            kotlinx.coroutines.flow.Flow r8 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$getStartOrEndEvent$p(r8)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L48
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$Companion r1 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.Companion     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L48
            long r5 = r1.m6891getCOOL_DOWN_DURATIONUwyO8pc()     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L48
            kotlinx.coroutines.flow.Flow r8 = kotlinx.coroutines.flow.FlowKt.m11151timeoutHG0u8IE(r8, r5)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L48
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$startCoolDown$1$1 r1 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$startCoolDown$1.AnonymousClass1.INSTANCE     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L48
            r7.J$0 = r3     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L48
            r7.label = r2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L48
            java.lang.Object r7 = r8.collect(r1, r7)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L48
            if (r7 != r0) goto L91
            return r0
        L48:
            r0 = r3
        L49:
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r8 = r7.this$0
            com.android.systemui.util.time.SystemClock r8 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$getSystemClock$p(r8)
            com.android.systemui.util.time.SystemClockImpl r8 = (com.android.systemui.util.time.SystemClockImpl) r8
            r8.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r2 = r2 - r0
            boolean r8 = android.os.Trace.isEnabled()
            if (r8 == 0) goto L6e
            java.lang.String r8 = "cool down finished, lasted "
            java.lang.String r0 = " ms"
            java.lang.String r8 = androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(r2, r8, r0)
            r0 = 4096(0x1000, double:2.0237E-320)
            java.lang.String r2 = "FoldableDisplaySwitch"
            android.os.Trace.instantForTrack(r0, r2, r8)
        L6e:
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r8 = r7.this$0
            kotlinx.coroutines.flow.MutableStateFlow r8 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$get_displaySwitchState$p(r8)
            com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Idle r0 = new com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Idle
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r1 = r7.this$0
            com.android.systemui.display.data.repository.DeviceStateRepository r1 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$getDeviceStateRepository$p(r1)
            kotlinx.coroutines.flow.StateFlow r1 = r1.getState()
            java.lang.Object r1 = r1.getValue()
            com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r1 = (com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState) r1
            r2 = 0
            r0.<init>(r1, r2)
            r8.setValue(r0)
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r7 = r7.this$0
            r7.isCoolingDown = r2
        L91:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$startCoolDown$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
