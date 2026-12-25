package com.android.systemui.screenrecord.data.repository;

import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.screenrecord.service.ScreenRecordingService;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.repository.UserRepository;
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
final class ScreenRecordingServiceRepository$Companion$bindServiceAsAFlow$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ Function2 $mapServiceBinder;
    final /* synthetic */ UserRepository $userRepository;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordingServiceRepository$Companion$bindServiceAsAFlow$2(UserRepository userRepository, Context context, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$userRepository = userRepository;
        this.$context = context;
        this.$mapServiceBinder = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenRecordingServiceRepository$Companion$bindServiceAsAFlow$2 screenRecordingServiceRepository$Companion$bindServiceAsAFlow$2 = new ScreenRecordingServiceRepository$Companion$bindServiceAsAFlow$2(this.$userRepository, this.$context, this.$mapServiceBinder, continuation);
        screenRecordingServiceRepository$Companion$bindServiceAsAFlow$2.L$0 = obj;
        return screenRecordingServiceRepository$Companion$bindServiceAsAFlow$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenRecordingServiceRepository$Companion$bindServiceAsAFlow$2) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UserHandle userHandle = ((SelectedUserModel) this.$userRepository.getSelectedUser().getValue()).getUserInfo().getUserHandle();
            Context contextCreateContextAsUser = this.$context.createContextAsUser(userHandle, 0);
            Intent intent = new Intent(contextCreateContextAsUser, (Class<?>) ScreenRecordingService.class);
            Function2 function2 = this.$mapServiceBinder;
            int i2 = ScreenRecordingServiceRepositoryKt.$r8$clinit;
            contextCreateContextAsUser.bindService(intent, new ProducingConnection(producerScope, function2), 1);
            ScreenRecordingServiceRepository$Companion$bindServiceAsAFlow$2$$ExternalSyntheticLambda0 screenRecordingServiceRepository$Companion$bindServiceAsAFlow$2$$ExternalSyntheticLambda0 = new ScreenRecordingServiceRepository$Companion$bindServiceAsAFlow$2$$ExternalSyntheticLambda0();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(userHandle);
            this.L$2 = SpillingKt.nullOutSpilledVariable(contextCreateContextAsUser);
            this.L$3 = SpillingKt.nullOutSpilledVariable(intent);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, screenRecordingServiceRepository$Companion$bindServiceAsAFlow$2$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
