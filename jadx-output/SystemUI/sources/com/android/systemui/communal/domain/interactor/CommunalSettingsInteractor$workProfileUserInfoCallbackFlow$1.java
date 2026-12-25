package com.android.systemui.communal.domain.interactor;

import android.content.pm.UserInfo;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CommunalSettingsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1(CommunalSettingsInteractor communalSettingsInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalSettingsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1 communalSettingsInteractor$workProfileUserInfoCallbackFlow$1 = new CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1(this.this$0, continuation);
        communalSettingsInteractor$workProfileUserInfoCallbackFlow$1.L$0 = obj;
        return communalSettingsInteractor$workProfileUserInfoCallbackFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object obj2 = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1 communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1 = new CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1();
            communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.this$0.userTracker.addCallback(communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1, this.this$0.bgExecutor);
            Iterator<T> it = this.this$0.userTracker.getUserProfiles().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((UserInfo) next).isManagedProfile()) {
                    obj2 = next;
                    break;
                }
            }
            producerScope.mo11133trySendJP2dKIU(obj2);
            CommunalSettingsInteractor communalSettingsInteractor = this.this$0;
            CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1$$ExternalSyntheticLambda0 communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$$ExternalSyntheticLambda0 = new CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1$$ExternalSyntheticLambda0();
            communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$$ExternalSyntheticLambda0.f$0 = communalSettingsInteractor;
            communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$$ExternalSyntheticLambda0.f$1 = communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
