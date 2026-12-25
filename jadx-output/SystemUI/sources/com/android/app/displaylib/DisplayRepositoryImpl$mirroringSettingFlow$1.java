package com.android.app.displaylib;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import java.lang.invoke.VarHandle;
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
final class DisplayRepositoryImpl$mirroringSettingFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DisplayRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayRepositoryImpl$mirroringSettingFlow$1(DisplayRepositoryImpl displayRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = displayRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DisplayRepositoryImpl$mirroringSettingFlow$1 displayRepositoryImpl$mirroringSettingFlow$1 = new DisplayRepositoryImpl$mirroringSettingFlow$1(this.this$0, continuation);
        displayRepositoryImpl$mirroringSettingFlow$1.L$0 = obj;
        return displayRepositoryImpl$mirroringSettingFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DisplayRepositoryImpl$mirroringSettingFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Uri uriFor = Settings.Secure.getUriFor("mirror_built_in_display");
            final Handler handler = this.this$0.backgroundHandler;
            ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.android.app.displaylib.DisplayRepositoryImpl$mirroringSettingFlow$1$observer$1
                @Override // android.database.ContentObserver
                public final void onChange(boolean z) {
                    producerScope.mo11133trySendJP2dKIU(Unit.INSTANCE);
                }
            };
            this.this$0.contentResolver.registerContentObserver(uriFor, false, contentObserver);
            producerScope.mo11133trySendJP2dKIU(Unit.INSTANCE);
            DisplayRepositoryImpl displayRepositoryImpl = this.this$0;
            DisplayRepositoryImpl$allDisplayEvents$1$$ExternalSyntheticLambda0 displayRepositoryImpl$allDisplayEvents$1$$ExternalSyntheticLambda0 = new DisplayRepositoryImpl$allDisplayEvents$1$$ExternalSyntheticLambda0(2);
            displayRepositoryImpl$allDisplayEvents$1$$ExternalSyntheticLambda0.f$0 = displayRepositoryImpl;
            displayRepositoryImpl$allDisplayEvents$1$$ExternalSyntheticLambda0.f$1 = contentObserver;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(uriFor);
            this.L$2 = SpillingKt.nullOutSpilledVariable(contentObserver);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, displayRepositoryImpl$allDisplayEvents$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
