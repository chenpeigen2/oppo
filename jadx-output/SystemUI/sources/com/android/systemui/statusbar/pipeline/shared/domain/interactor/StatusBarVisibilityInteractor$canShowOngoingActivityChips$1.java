package com.android.systemui.statusbar.pipeline.shared.domain.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class StatusBarVisibilityInteractor$canShowOngoingActivityChips$1 extends SuspendLambda implements Function6 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    /* synthetic */ boolean Z$4;
    int label;
    final /* synthetic */ StatusBarVisibilityInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusBarVisibilityInteractor$canShowOngoingActivityChips$1(StatusBarVisibilityInteractor statusBarVisibilityInteractor, Continuation continuation) {
        super(6, continuation);
        this.this$0 = statusBarVisibilityInteractor;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue5 = ((Boolean) obj5).booleanValue();
        StatusBarVisibilityInteractor$canShowOngoingActivityChips$1 statusBarVisibilityInteractor$canShowOngoingActivityChips$1 = new StatusBarVisibilityInteractor$canShowOngoingActivityChips$1(this.this$0, (Continuation) obj6);
        statusBarVisibilityInteractor$canShowOngoingActivityChips$1.Z$0 = zBooleanValue;
        statusBarVisibilityInteractor$canShowOngoingActivityChips$1.Z$1 = zBooleanValue2;
        statusBarVisibilityInteractor$canShowOngoingActivityChips$1.Z$2 = zBooleanValue3;
        statusBarVisibilityInteractor$canShowOngoingActivityChips$1.Z$3 = zBooleanValue4;
        statusBarVisibilityInteractor$canShowOngoingActivityChips$1.Z$4 = zBooleanValue5;
        return statusBarVisibilityInteractor$canShowOngoingActivityChips$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        boolean z4 = this.Z$3;
        boolean z5 = this.Z$4;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(this.this$0.shouldShowForDisplay.getShowStatusBarChip() && (!(!z || z2 || z5) || z3) && !z4);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
