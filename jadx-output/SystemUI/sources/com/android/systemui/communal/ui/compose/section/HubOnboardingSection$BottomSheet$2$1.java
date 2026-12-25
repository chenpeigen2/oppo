package com.android.systemui.communal.ui.compose.section;

import androidx.compose.runtime.MutableState;
import com.android.systemui.communal.ui.compose.section.HubOnboardingSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class HubOnboardingSection$BottomSheet$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableState $show$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HubOnboardingSection$BottomSheet$2$1(MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$show$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HubOnboardingSection$BottomSheet$2$1(this.$show$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HubOnboardingSection$BottomSheet$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long jM5670getSHOW_BOTTOMSHEET_DELAY_MSUwyO8pc = HubOnboardingSection.Companion.m5670getSHOW_BOTTOMSHEET_DELAY_MSUwyO8pc();
            this.label = 1;
            if (DelayKt.m11125delayVtjQ1oo(jM5670getSHOW_BOTTOMSHEET_DELAY_MSUwyO8pc, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        MutableState mutableState = this.$show$delegate;
        HubOnboardingSection.Companion companion = HubOnboardingSection.Companion;
        mutableState.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }
}
