package com.android.systemui.statusbar.quickactions.ime.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class ImeIndicatorChipInteractor$chipModel$2$1$hasMultipleEnabledImesOrSubtypes$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ UserHandle $user;
    int label;
    final /* synthetic */ ImeIndicatorChipInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImeIndicatorChipInteractor$chipModel$2$1$hasMultipleEnabledImesOrSubtypes$2(ImeIndicatorChipInteractor imeIndicatorChipInteractor, UserHandle userHandle, Continuation continuation) {
        super(2, continuation);
        this.this$0 = imeIndicatorChipInteractor;
        this.$user = userHandle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ImeIndicatorChipInteractor$chipModel$2$1$hasMultipleEnabledImesOrSubtypes$2(this.this$0, this.$user, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImeIndicatorChipInteractor$chipModel$2$1$hasMultipleEnabledImesOrSubtypes$2) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        InputMethodInteractor inputMethodInteractor = this.this$0.inputMethodInteractor;
        int identifier = this.$user.getIdentifier();
        this.label = 1;
        Object objHasMultipleEnabledImesOrSubtypes = inputMethodInteractor.hasMultipleEnabledImesOrSubtypes(identifier, this);
        return objHasMultipleEnabledImesOrSubtypes == coroutine_suspended ? coroutine_suspended : objHasMultipleEnabledImesOrSubtypes;
    }
}
