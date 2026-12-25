package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.internal.BuildScopeImpl$coalescingEvents$1$1;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModelKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class MobileConnectionRepositoryKairosImpl$networkName$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NetworkNameModel $defaultNetworkName;
    final /* synthetic */ MobileInputLogger $logger;
    final /* synthetic */ String $networkNameSeparator;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MobileConnectionRepositoryKairosImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileConnectionRepositoryKairosImpl$networkName$1$1(MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl, MobileInputLogger mobileInputLogger, String str, NetworkNameModel networkNameModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mobileConnectionRepositoryKairosImpl;
        this.$logger = mobileInputLogger;
        this.$networkNameSeparator = str;
        this.$defaultNetworkName = networkNameModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MobileConnectionRepositoryKairosImpl$networkName$1$1 mobileConnectionRepositoryKairosImpl$networkName$1$1 = new MobileConnectionRepositoryKairosImpl$networkName$1$1(this.this$0, this.$logger, this.$networkNameSeparator, this.$defaultNetworkName, continuation);
        mobileConnectionRepositoryKairosImpl$networkName$1$1.L$0 = obj;
        return mobileConnectionRepositoryKairosImpl$networkName$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MobileConnectionRepositoryKairosImpl$networkName$1$1) create((BuildScopeImpl$coalescingEvents$1$1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final BuildScopeImpl$coalescingEvents$1$1 buildScopeImpl$coalescingEvents$1$1 = (BuildScopeImpl$coalescingEvents$1$1) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl = this.this$0;
            final MobileInputLogger mobileInputLogger = this.$logger;
            final String str = this.$networkNameSeparator;
            final NetworkNameModel networkNameModel = this.$defaultNetworkName;
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryKairosImpl$networkName$1$1$receiver$1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    if (intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1) == mobileConnectionRepositoryKairosImpl.getSubId()) {
                        mobileInputLogger.logServiceProvidersUpdatedBroadcast(intent);
                        BuildScopeImpl$coalescingEvents$1$1 buildScopeImpl$coalescingEvents$1$12 = buildScopeImpl$coalescingEvents$1$1;
                        NetworkNameModel networkNameModel2 = NetworkNameModelKt.toNetworkNameModel(intent, str);
                        if (networkNameModel2 == null) {
                            networkNameModel2 = networkNameModel;
                        }
                        buildScopeImpl$coalescingEvents$1$12.emit(networkNameModel2);
                    }
                }
            };
            this.this$0.context.registerReceiver(broadcastReceiver, new IntentFilter("android.telephony.action.SERVICE_PROVIDERS_UPDATED"));
            MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl2 = this.this$0;
            MobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0(0);
            mobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0.f$0 = mobileConnectionRepositoryKairosImpl2;
            mobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0.f$1 = broadcastReceiver;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(buildScopeImpl$coalescingEvents$1$1);
            this.L$1 = SpillingKt.nullOutSpilledVariable(broadcastReceiver);
            this.label = 1;
            if (BuildScopeKt.awaitClose(mobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
