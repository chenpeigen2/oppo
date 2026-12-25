package com.android.systemui.statusbar.pipeline.mobile.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.SubscriptionManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SubscriptionManagerProxyImpl implements SubscriptionManagerProxy {
    private final Context applicationContext;
    private final CoroutineDispatcher backgroundDispatcher;
    private final SubscriptionManager subscriptionManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.util.SubscriptionManagerProxyImpl$getActiveSubscriptionInfo$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $subId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$subId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SubscriptionManagerProxyImpl.this.new AnonymousClass2(this.$subId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return SubscriptionManagerProxyImpl.this.subscriptionManager.getActiveSubscriptionInfo(this.$subId);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public SubscriptionManagerProxyImpl(Context context, CoroutineDispatcher coroutineDispatcher, SubscriptionManager subscriptionManager) {
        this.applicationContext = context;
        this.backgroundDispatcher = coroutineDispatcher;
        this.subscriptionManager = subscriptionManager;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.util.SubscriptionManagerProxy
    @SuppressLint({"MissingPermission"})
    public Object getActiveSubscriptionInfo(int i, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(i, null), continuation);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.util.SubscriptionManagerProxy
    public int getDefaultDataSubscriptionId() {
        return SubscriptionManager.getDefaultDataSubscriptionId();
    }
}
