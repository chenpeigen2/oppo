package com.android.systemui.bouncer.ui.composable;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerContentKt$BesideUserSwitcherLayout$2$1 implements PointerInputEventHandler {
    public /* synthetic */ boolean $isLeftToRight;
    public /* synthetic */ boolean $isSwapped;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BouncerOverlayContentViewModel $viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.composable.BouncerContentKt$BesideUserSwitcherLayout$2$1$1, reason: invalid class name */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ boolean $isLeftToRight;
        final /* synthetic */ boolean $isSwapped;
        final /* synthetic */ BouncerOverlayContentViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, boolean z, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = bouncerOverlayContentViewModel;
            this.$isLeftToRight = z;
            this.$isSwapped = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$isLeftToRight, this.$isSwapped, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = awaitPointerEventScope;
                this.label = 1;
                obj = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, null, this, 3);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.$viewModel;
            boolean z2 = this.$isLeftToRight;
            boolean z3 = this.$isSwapped;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (((PointerInputChange) obj).m3776getPositionF1C5BW0() >> 32));
            int iMo3732getSizeYbymL2g = (int) (awaitPointerEventScope.mo3732getSizeYbymL2g() >> 32);
            float f = BouncerContentKt.UserSwitcherDropdownExtraWidth;
            if (fIntBitsToFloat <= iMo3732getSizeYbymL2g / 2 ? !z2 || z3 : !z2 || !z3) {
                z = false;
            }
            bouncerOverlayContentViewModel.onDown(z);
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ BouncerContentKt$BesideUserSwitcherLayout$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new AnonymousClass1(this.$viewModel, this.$isLeftToRight, this.$isSwapped, null), continuation);
                if (objAwaitEachGesture != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.$viewModel;
                boolean z = this.$isLeftToRight;
                boolean z2 = this.$isSwapped;
                BouncerContentKt$BesideUserSwitcherLayout$1$1$$ExternalSyntheticLambda0 bouncerContentKt$BesideUserSwitcherLayout$1$1$$ExternalSyntheticLambda0 = new BouncerContentKt$BesideUserSwitcherLayout$1$1$$ExternalSyntheticLambda0();
                bouncerContentKt$BesideUserSwitcherLayout$1$1$$ExternalSyntheticLambda0.f$0 = bouncerOverlayContentViewModel;
                bouncerContentKt$BesideUserSwitcherLayout$1$1$$ExternalSyntheticLambda0.f$1 = pointerInputScope;
                bouncerContentKt$BesideUserSwitcherLayout$1$1$$ExternalSyntheticLambda0.f$2 = z;
                bouncerContentKt$BesideUserSwitcherLayout$1$1$$ExternalSyntheticLambda0.f$3 = z2;
                VarHandle.storeStoreFence();
                BouncerContentKt$$ExternalSyntheticLambda2 bouncerContentKt$$ExternalSyntheticLambda2 = new BouncerContentKt$$ExternalSyntheticLambda2(1);
                bouncerContentKt$$ExternalSyntheticLambda2.f$0 = bouncerOverlayContentViewModel;
                VarHandle.storeStoreFence();
                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, bouncerContentKt$BesideUserSwitcherLayout$1$1$$ExternalSyntheticLambda0, null, null, bouncerContentKt$$ExternalSyntheticLambda2, continuation, 6);
                if (objDetectTapGestures$default != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
