package com.android.systemui.keyguard.ui.composable;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenTouchHandlingKt$LockscreenTouchHandling$2$1 implements PointerInputEventHandler {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardTouchHandlingViewModel $viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.composable.LockscreenTouchHandlingKt$LockscreenTouchHandling$2$1$1, reason: invalid class name */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ KeyguardTouchHandlingViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardTouchHandlingViewModel keyguardTouchHandlingViewModel, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = keyguardTouchHandlingViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
        
            if (r6 == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = r5.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r5.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L21
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r6)
                goto L42
            L16:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L31
            L21:
                kotlin.ResultKt.throwOnFailure(r6)
                androidx.compose.ui.input.pointer.PointerEventPass r6 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                r5.L$0 = r0
                r5.label = r4
                java.lang.Object r6 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r0, r6, r5, r4)
                if (r6 != r1) goto L31
                goto L41
            L31:
                androidx.compose.ui.input.pointer.PointerEventPass r6 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r5.L$0 = r2
                r5.label = r3
                java.lang.Object r6 = androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation(r0, r6, r5)
                if (r6 != r1) goto L42
            L41:
                return r1
            L42:
                androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
                if (r6 == 0) goto L64
                com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel r5 = r5.$viewModel
                long r0 = r6.m3776getPositionF1C5BW0()
                r2 = 32
                long r0 = r0 >> r2
                int r0 = (int) r0
                java.lang.Float.intBitsToFloat(r0)
                long r0 = r6.m3776getPositionF1C5BW0()
                r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r0 = r0 & r2
                int r6 = (int) r0
                java.lang.Float.intBitsToFloat(r6)
                r5.onSceneClick()
            L64:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.LockscreenTouchHandlingKt$LockscreenTouchHandling$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ LockscreenTouchHandlingKt$LockscreenTouchHandling$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new AnonymousClass1(this.$viewModel, null), continuation);
                if (objAwaitEachGesture != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                KeyguardTouchHandlingViewModel keyguardTouchHandlingViewModel = this.$viewModel;
                LockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda0 lockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda0 = new LockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda0(0);
                lockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda0.f$0 = keyguardTouchHandlingViewModel;
                VarHandle.storeStoreFence();
                LockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda0 lockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda02 = new LockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda0(1);
                lockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda02.f$0 = keyguardTouchHandlingViewModel;
                VarHandle.storeStoreFence();
                LockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda0 lockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda03 = new LockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda0(2);
                lockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda03.f$0 = keyguardTouchHandlingViewModel;
                VarHandle.storeStoreFence();
                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, lockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda0, lockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda02, null, lockscreenTouchHandlingKt$LockscreenTouchHandling$3$1$$ExternalSyntheticLambda03, continuation, 4);
                if (objDetectTapGestures$default != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
