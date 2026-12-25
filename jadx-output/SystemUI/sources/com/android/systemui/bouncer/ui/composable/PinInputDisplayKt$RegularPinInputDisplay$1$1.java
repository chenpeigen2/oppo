package com.android.systemui.bouncer.ui.composable;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;
import com.android.systemui.bouncer.ui.viewmodel.PinInputViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PinInputDisplayKt$RegularPinInputDisplay$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ PinInputRow $pinInputRow;
    final /* synthetic */ PinBouncerViewModel $viewModel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.composable.PinInputDisplayKt$RegularPinInputDisplay$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ CoroutineScope $$this$LaunchedEffect;
        public /* synthetic */ Ref$ObjectRef $currentClearAll;
        public /* synthetic */ PinInputRow $pinInputRow;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(com.android.systemui.bouncer.ui.viewmodel.PinInputViewModel r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                com.android.systemui.bouncer.ui.composable.PinInputRow r0 = r6.$pinInputRow
                kotlin.jvm.internal.Ref$ObjectRef r1 = r6.$currentClearAll
                boolean r2 = r8 instanceof com.android.systemui.bouncer.ui.composable.PinInputDisplayKt$RegularPinInputDisplay$1$1$1$emit$1
                if (r2 == 0) goto L17
                r2 = r8
                com.android.systemui.bouncer.ui.composable.PinInputDisplayKt$RegularPinInputDisplay$1$1$1$emit$1 r2 = (com.android.systemui.bouncer.ui.composable.PinInputDisplayKt$RegularPinInputDisplay$1$1$1$emit$1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.label = r3
                goto L1c
            L17:
                com.android.systemui.bouncer.ui.composable.PinInputDisplayKt$RegularPinInputDisplay$1$1$1$emit$1 r2 = new com.android.systemui.bouncer.ui.composable.PinInputDisplayKt$RegularPinInputDisplay$1$1$1$emit$1
                r2.<init>(r6, r8)
            L1c:
                java.lang.Object r8 = r2.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r2.label
                r5 = 1
                if (r4 == 0) goto L3c
                if (r4 != r5) goto L35
                java.lang.Object r6 = r2.L$1
                com.android.systemui.bouncer.ui.viewmodel.EntryToken$ClearAll r6 = (com.android.systemui.bouncer.ui.viewmodel.EntryToken.ClearAll) r6
                java.lang.Object r7 = r2.L$0
                com.android.systemui.bouncer.ui.viewmodel.PinInputViewModel r7 = (com.android.systemui.bouncer.ui.viewmodel.PinInputViewModel) r7
                kotlin.ResultKt.throwOnFailure(r8)
                goto L69
            L35:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L3c:
                kotlin.ResultKt.throwOnFailure(r8)
                T r8 = r1.element
                com.android.systemui.bouncer.ui.viewmodel.EntryToken$ClearAll r8 = (com.android.systemui.bouncer.ui.viewmodel.EntryToken.ClearAll) r8
                java.util.List r8 = r7.getDigits(r8)
                kotlinx.coroutines.CoroutineScope r6 = r6.$$this$LaunchedEffect
                r0.updateDigits(r8, r6)
                com.android.systemui.bouncer.ui.viewmodel.EntryToken$ClearAll r6 = r7.mostRecentClearAll()
                T r8 = r1.element
                boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r6)
                if (r8 != 0) goto L6b
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r2.L$0 = r7
                r2.L$1 = r6
                r2.label = r5
                java.lang.Object r7 = r0.playClearAllAnimation(r2)
                if (r7 != r3) goto L69
                return r3
            L69:
                r1.element = r6
            L6b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PinInputDisplayKt$RegularPinInputDisplay$1$1.AnonymousClass1.emit(com.android.systemui.bouncer.ui.viewmodel.PinInputViewModel, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinInputDisplayKt$RegularPinInputDisplay$1$1(PinBouncerViewModel pinBouncerViewModel, PinInputRow pinInputRow, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = pinBouncerViewModel;
        this.$pinInputRow = pinInputRow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PinInputDisplayKt$RegularPinInputDisplay$1$1 pinInputDisplayKt$RegularPinInputDisplay$1$1 = new PinInputDisplayKt$RegularPinInputDisplay$1$1(this.$viewModel, this.$pinInputRow, continuation);
        pinInputDisplayKt$RegularPinInputDisplay$1$1.L$0 = obj;
        return pinInputDisplayKt$RegularPinInputDisplay$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PinInputDisplayKt$RegularPinInputDisplay$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, com.android.systemui.bouncer.ui.viewmodel.EntryToken$ClearAll] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
            Object value = this.$viewModel.getPinInput().getValue();
            PinInputRow pinInputRow = this.$pinInputRow;
            PinInputViewModel pinInputViewModel = (PinInputViewModel) value;
            ?? MostRecentClearAll = pinInputViewModel.mostRecentClearAll();
            pinInputRow.setDigits(pinInputViewModel.getDigits(MostRecentClearAll));
            ref$ObjectRefM.element = MostRecentClearAll;
            StateFlow pinInput = this.$viewModel.getPinInput();
            PinInputRow pinInputRow2 = this.$pinInputRow;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$pinInputRow = pinInputRow2;
            anonymousClass1.$currentClearAll = ref$ObjectRefM;
            anonymousClass1.$$this$LaunchedEffect = coroutineScope;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
            this.label = 1;
            if (pinInput.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
