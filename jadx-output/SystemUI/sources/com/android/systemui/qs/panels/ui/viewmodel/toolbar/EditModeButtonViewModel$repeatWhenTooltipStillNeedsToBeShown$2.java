package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class EditModeButtonViewModel$repeatWhenTooltipStillNeedsToBeShown$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $cancellable;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditModeButtonViewModel$repeatWhenTooltipStillNeedsToBeShown$2(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$cancellable = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EditModeButtonViewModel$repeatWhenTooltipStillNeedsToBeShown$2 editModeButtonViewModel$repeatWhenTooltipStillNeedsToBeShown$2 = new EditModeButtonViewModel$repeatWhenTooltipStillNeedsToBeShown$2(this.$cancellable, continuation);
        editModeButtonViewModel$repeatWhenTooltipStillNeedsToBeShown$2.Z$0 = ((Boolean) obj).booleanValue();
        return editModeButtonViewModel$repeatWhenTooltipStillNeedsToBeShown$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((EditModeButtonViewModel$repeatWhenTooltipStillNeedsToBeShown$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!z) {
                Function1 function1 = this.$cancellable;
                this.Z$0 = z;
                this.label = 1;
                if (function1.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
