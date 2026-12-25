package com.android.systemui.notifications.intelligence.rules.ui.composable;

import android.content.ContentResolver;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel;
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
final class PeopleChoiceScreenKt$PeopleChoiceScreen$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ContentResolver $contentResolver;
    final /* synthetic */ NotificationRuleEditViewModel $viewModel;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeopleChoiceScreenKt$PeopleChoiceScreen$2$1(NotificationRuleEditViewModel notificationRuleEditViewModel, ContentResolver contentResolver, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = notificationRuleEditViewModel;
        this.$contentResolver = contentResolver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PeopleChoiceScreenKt$PeopleChoiceScreen$2$1 peopleChoiceScreenKt$PeopleChoiceScreen$2$1 = new PeopleChoiceScreenKt$PeopleChoiceScreen$2$1(this.$viewModel, this.$contentResolver, continuation);
        peopleChoiceScreenKt$PeopleChoiceScreen$2$1.L$0 = obj;
        return peopleChoiceScreenKt$PeopleChoiceScreen$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PeopleChoiceScreenKt$PeopleChoiceScreen$2$1) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.L$0;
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
        NotificationRuleEditViewModel notificationRuleEditViewModel = this.$viewModel;
        ContentResolver contentResolver = this.$contentResolver;
        contentResolver.getClass();
        this.L$0 = SpillingKt.nullOutSpilledVariable(str);
        this.label = 1;
        Object objFetchPeople = notificationRuleEditViewModel.fetchPeople(str, contentResolver, this);
        return objFetchPeople == coroutine_suspended ? coroutine_suspended : objFetchPeople;
    }
}
