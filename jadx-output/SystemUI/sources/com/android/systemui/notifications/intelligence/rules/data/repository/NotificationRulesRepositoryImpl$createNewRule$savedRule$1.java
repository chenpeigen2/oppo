package com.android.systemui.notifications.intelligence.rules.data.repository;

import android.app.NotificationRule;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class NotificationRulesRepositoryImpl$createNewRule$savedRule$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NotificationRule $externalRule;
    final /* synthetic */ int $position;
    Object L$0;
    int label;
    final /* synthetic */ NotificationRulesRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationRulesRepositoryImpl$createNewRule$savedRule$1(NotificationRulesRepositoryImpl notificationRulesRepositoryImpl, NotificationRule notificationRule, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationRulesRepositoryImpl;
        this.$externalRule = notificationRule;
        this.$position = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationRulesRepositoryImpl$createNewRule$savedRule$1(this.this$0, this.$externalRule, this.$position, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationRulesRepositoryImpl$createNewRule$savedRule$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NotificationRule notificationRuleAddNotificationRule = this.this$0.notificationManager.addNotificationRule(this.$externalRule, this.$position);
            if (notificationRuleAddNotificationRule == null) {
                return null;
            }
            NotificationRulesRepositoryImpl notificationRulesRepositoryImpl = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(notificationRuleAddNotificationRule);
            this.label = 1;
            obj = NotificationRulesRepositoryImpl.access$toInternalModel(notificationRulesRepositoryImpl, notificationRuleAddNotificationRule, this);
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
        return (RuleModel) obj;
    }
}
