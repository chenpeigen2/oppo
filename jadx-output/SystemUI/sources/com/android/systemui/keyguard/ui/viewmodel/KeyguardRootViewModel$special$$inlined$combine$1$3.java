package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.util.ui.AnimatedValue;
import com.android.systemui.util.ui.AnimatedValueKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardRootViewModel$special$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ KeyguardRootViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardRootViewModel$special$$inlined$combine$1$3(KeyguardRootViewModel keyguardRootViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = keyguardRootViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardRootViewModel$special$$inlined$combine$1$3 keyguardRootViewModel$special$$inlined$combine$1$3 = new KeyguardRootViewModel$special$$inlined$combine$1$3(this.this$0, (Continuation) obj3);
        keyguardRootViewModel$special$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        keyguardRootViewModel$special$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return keyguardRootViewModel$special$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object notAnimating;
        Object value;
        Object value2;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int i2 = 0;
            boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
            ((Boolean) objArr[1]).getClass();
            boolean zBooleanValue2 = ((Boolean) objArr[2]).booleanValue();
            ((Boolean) objArr[3]).getClass();
            AnimatedValue animatedValue = (AnimatedValue) objArr[4];
            AnimatedValue animatedValue2 = (AnimatedValue) objArr[5];
            boolean zBooleanValue3 = ((Boolean) objArr[6]).booleanValue();
            if (zBooleanValue || (zBooleanValue2 && !this.this$0.screenOffAnimationController.shouldShowAodIconsWhenShade())) {
                notAnimating = new AnimatedValue.NotAnimating(Boxing.boxBoolean(false));
            } else {
                boolean z = animatedValue instanceof AnimatedValue.Animating;
                if (z) {
                    value = ((AnimatedValue.Animating) animatedValue).getValue();
                } else {
                    if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    value = ((AnimatedValue.NotAnimating) animatedValue).getValue();
                }
                boolean z2 = animatedValue2 instanceof AnimatedValue.Animating;
                if (z2) {
                    value2 = ((AnimatedValue.Animating) animatedValue2).getValue();
                } else {
                    if (!(animatedValue2 instanceof AnimatedValue.NotAnimating)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    value2 = ((AnimatedValue.NotAnimating) animatedValue2).getValue();
                }
                Boolean boolBoxBoolean = Boxing.boxBoolean(zBooleanValue3 && !((Boolean) value2).booleanValue() && ((Boolean) value).booleanValue());
                if (z) {
                    if (z2) {
                        notAnimating = new AnimatedValue.Animating(boolBoxBoolean, new AnimatedValueKt.C17611(animatedValue, animatedValue2, i2));
                    } else {
                        if (!(animatedValue2 instanceof AnimatedValue.NotAnimating)) {
                            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                            return null;
                        }
                        notAnimating = new AnimatedValue.Animating(boolBoxBoolean, ((AnimatedValue.Animating) animatedValue).getOnStopAnimating());
                    }
                } else {
                    if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    if (z2) {
                        notAnimating = new AnimatedValue.Animating(boolBoxBoolean, ((AnimatedValue.Animating) animatedValue2).getOnStopAnimating());
                    } else {
                        if (!(animatedValue2 instanceof AnimatedValue.NotAnimating)) {
                            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                            return null;
                        }
                        notAnimating = new AnimatedValue.NotAnimating(boolBoxBoolean);
                    }
                }
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
            this.label = 1;
            if (flowCollector.emit(notAnimating, this) == coroutine_suspended) {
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
