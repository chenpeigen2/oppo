package com.android.systemui.notifications.intelligence.rules.ui.composable;

import android.content.Context;
import androidx.compose.runtime.ProduceStateScope;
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
final class AppChoiceScreenKt$AppChoiceScreen$allApps$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ NotificationRuleEditViewModel $viewModel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppChoiceScreenKt$AppChoiceScreen$allApps$2$1(NotificationRuleEditViewModel notificationRuleEditViewModel, Context context, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = notificationRuleEditViewModel;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AppChoiceScreenKt$AppChoiceScreen$allApps$2$1 appChoiceScreenKt$AppChoiceScreen$allApps$2$1 = new AppChoiceScreenKt$AppChoiceScreen$allApps$2$1(this.$viewModel, this.$context, continuation);
        appChoiceScreenKt$AppChoiceScreen$allApps$2$1.L$0 = obj;
        return appChoiceScreenKt$AppChoiceScreen$allApps$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppChoiceScreenKt$AppChoiceScreen$allApps$2$1) create((ProduceStateScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NotificationRuleEditViewModel notificationRuleEditViewModel = this.$viewModel;
            Context context = this.$context;
            this.L$0 = SpillingKt.nullOutSpilledVariable(produceStateScope);
            this.L$1 = produceStateScope;
            this.label = 1;
            obj = notificationRuleEditViewModel.fetchInstalledApps(context, this);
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
