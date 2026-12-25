package com.android.systemui.volume.dialog.sliders.ui;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSliderViewBinderKt$VolumeDialogSlider$2$1 implements PointerInputEventHandler {
    public /* synthetic */ VolumeDialogSliderViewModel $viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSliderViewBinderKt$VolumeDialogSlider$2$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ PointerInputScope $this_pointerInput;
        final /* synthetic */ VolumeDialogSliderViewModel $viewModel;
        Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSliderViewBinderKt$VolumeDialogSlider$2$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C06201 extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ CoroutineContext $currentContext;
            final /* synthetic */ VolumeDialogSliderViewModel $viewModel;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06201(CoroutineContext coroutineContext, VolumeDialogSliderViewModel volumeDialogSliderViewModel, Continuation continuation) {
                super(2, continuation);
                this.$currentContext = coroutineContext;
                this.$viewModel = volumeDialogSliderViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C06201 c06201 = new C06201(this.$currentContext, this.$viewModel, continuation);
                c06201.L$0 = obj;
                return c06201;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C06201) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0037 -> B:14:0x003a). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = r4.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r0
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r4.label
                    r3 = 1
                    if (r2 == 0) goto L1e
                    if (r2 != r3) goto L17
                    java.lang.Object r2 = r4.L$1
                    com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel r2 = (com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel) r2
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L3a
                L17:
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                    r4 = 0
                    return r4
                L1e:
                    kotlin.ResultKt.throwOnFailure(r5)
                L21:
                    kotlin.coroutines.CoroutineContext r5 = r4.$currentContext
                    boolean r5 = kotlinx.coroutines.JobKt.isActive(r5)
                    if (r5 == 0) goto L40
                    com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel r2 = r4.$viewModel
                    r4.L$0 = r0
                    r4.L$1 = r2
                    r4.label = r3
                    androidx.compose.ui.input.pointer.PointerEventPass r5 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                    java.lang.Object r5 = r0.awaitPointerEvent(r5, r4)
                    if (r5 != r1) goto L3a
                    return r1
                L3a:
                    androidx.compose.ui.input.pointer.PointerEvent r5 = (androidx.compose.ui.input.pointer.PointerEvent) r5
                    r2.onTouchEvent(r5)
                    goto L21
                L40:
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSliderViewBinderKt$VolumeDialogSlider$2$1.AnonymousClass1.C06201.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PointerInputScope pointerInputScope, VolumeDialogSliderViewModel volumeDialogSliderViewModel, Continuation continuation) {
            super(2, continuation);
            this.$this_pointerInput = pointerInputScope;
            this.$viewModel = volumeDialogSliderViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$this_pointerInput, this.$viewModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext context = getContext();
                PointerInputScope pointerInputScope = this.$this_pointerInput;
                C06201 c06201 = new C06201(context, this.$viewModel, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(context);
                this.label = 1;
                if (pointerInputScope.awaitPointerEventScope(c06201, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass1(pointerInputScope, this.$viewModel, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
