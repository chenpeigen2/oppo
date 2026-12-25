package com.oplus.systemui.notification.icdf;

import android.content.Intent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class SynergyCallBackHelper$mINotificationIntentCallback$1$getNotificationIntent$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $key;
    final /* synthetic */ Ref$ObjectRef<Intent> $resultIntent;
    Object L$0;
    int label;
    final /* synthetic */ SynergyCallBackHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SynergyCallBackHelper$mINotificationIntentCallback$1$getNotificationIntent$2(Ref$ObjectRef ref$ObjectRef, SynergyCallBackHelper synergyCallBackHelper, String str, Continuation continuation) {
        super(2, continuation);
        this.$resultIntent = ref$ObjectRef;
        this.this$0 = synergyCallBackHelper;
        this.$key = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SynergyCallBackHelper$mINotificationIntentCallback$1$getNotificationIntent$2(this.$resultIntent, this.this$0, this.$key, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SynergyCallBackHelper$mINotificationIntentCallback$1$getNotificationIntent$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        T t;
        Ref$ObjectRef<Intent> ref$ObjectRef;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref$ObjectRef<Intent> ref$ObjectRef2 = this.$resultIntent;
            SynergyCallBackHelper synergyCallBackHelper = this.this$0;
            String str = this.$key;
            this.L$0 = ref$ObjectRef2;
            this.label = 1;
            Object objFetchData = synergyCallBackHelper.fetchData(str, this);
            if (objFetchData == coroutine_suspended) {
                return coroutine_suspended;
            }
            t = objFetchData;
            ref$ObjectRef = ref$ObjectRef2;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = (Ref$ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
            t = obj;
        }
        ref$ObjectRef.element = t;
        return Unit.INSTANCE;
    }
}
