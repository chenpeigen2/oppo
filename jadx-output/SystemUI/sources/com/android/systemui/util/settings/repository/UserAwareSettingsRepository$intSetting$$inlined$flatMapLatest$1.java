package com.android.systemui.util.settings.repository;

import android.content.pm.UserInfo;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UserAwareSettingsRepository$intSetting$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ int $defaultValue$inlined;
    final /* synthetic */ String $name$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ UserAwareSettingsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserAwareSettingsRepository$intSetting$$inlined$flatMapLatest$1(int i, UserAwareSettingsRepository userAwareSettingsRepository, String str, Continuation continuation) {
        super(3, continuation);
        this.this$0 = userAwareSettingsRepository;
        this.$name$inlined = str;
        this.$defaultValue$inlined = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        UserAwareSettingsRepository userAwareSettingsRepository = this.this$0;
        String str = this.$name$inlined;
        UserAwareSettingsRepository$intSetting$$inlined$flatMapLatest$1 userAwareSettingsRepository$intSetting$$inlined$flatMapLatest$1 = new UserAwareSettingsRepository$intSetting$$inlined$flatMapLatest$1(this.$defaultValue$inlined, userAwareSettingsRepository, str, (Continuation) obj3);
        userAwareSettingsRepository$intSetting$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        userAwareSettingsRepository$intSetting$$inlined$flatMapLatest$1.L$1 = obj2;
        return userAwareSettingsRepository$intSetting$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UserInfo userInfo = (UserInfo) obj2;
            UserAwareSettingsRepository userAwareSettingsRepository = this.this$0;
            String str = this.$name$inlined;
            int i2 = userInfo.id;
            int i3 = this.$defaultValue$inlined;
            UserAwareSettingsRepository$intSetting$1$1 userAwareSettingsRepository$intSetting$1$1 = new UserAwareSettingsRepository$intSetting$1$1();
            userAwareSettingsRepository$intSetting$1$1.this$0 = userAwareSettingsRepository;
            userAwareSettingsRepository$intSetting$1$1.$name = str;
            userAwareSettingsRepository$intSetting$1$1.$defaultValue = i3;
            userAwareSettingsRepository$intSetting$1$1.$userInfo = userInfo;
            VarHandle.storeStoreFence();
            UserAwareSettingsRepository$settingObserver$$inlined$map$1 userAwareSettingsRepository$settingObserver$$inlined$map$1Access$settingObserver = UserAwareSettingsRepository.access$settingObserver(userAwareSettingsRepository, str, i2, userAwareSettingsRepository$intSetting$1$1);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, userAwareSettingsRepository$settingObserver$$inlined$map$1Access$settingObserver, this) == coroutine_suspended) {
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
