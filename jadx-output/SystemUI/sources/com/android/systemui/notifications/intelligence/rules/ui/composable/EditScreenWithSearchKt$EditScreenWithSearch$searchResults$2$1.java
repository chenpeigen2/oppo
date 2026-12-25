package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.runtime.ProduceStateScope;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class EditScreenWithSearchKt$EditScreenWithSearch$searchResults$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $fetchSearchResults;
    final /* synthetic */ TextFieldState $textFieldState;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditScreenWithSearchKt$EditScreenWithSearch$searchResults$2$1(Function2 function2, TextFieldState textFieldState, Continuation continuation) {
        super(2, continuation);
        this.$fetchSearchResults = function2;
        this.$textFieldState = textFieldState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EditScreenWithSearchKt$EditScreenWithSearch$searchResults$2$1 editScreenWithSearchKt$EditScreenWithSearch$searchResults$2$1 = new EditScreenWithSearchKt$EditScreenWithSearch$searchResults$2$1(this.$fetchSearchResults, this.$textFieldState, continuation);
        editScreenWithSearchKt$EditScreenWithSearch$searchResults$2$1.L$0 = obj;
        return editScreenWithSearchKt$EditScreenWithSearch$searchResults$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditScreenWithSearchKt$EditScreenWithSearch$searchResults$2$1) create((ProduceStateScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function2 function2 = this.$fetchSearchResults;
            String string = this.$textFieldState.getText().toString();
            this.L$0 = SpillingKt.nullOutSpilledVariable(produceStateScope);
            this.L$1 = produceStateScope;
            this.label = 1;
            obj = function2.invoke(string, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            produceStateScope = (ProduceStateScope) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        produceStateScope.setValue(obj);
        return Unit.INSTANCE;
    }
}
