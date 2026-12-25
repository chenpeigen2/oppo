package com.android.systemui.controls.settings;

import android.content.pm.UserInfo;
import com.android.systemui.qs.UserSettingObserver;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ControlsSettingsRepositoryImpl$makeFlowForSetting$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $setting;
    final /* synthetic */ UserInfo $userInfo;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ControlsSettingsRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.settings.ControlsSettingsRepositoryImpl$makeFlowForSetting$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ ControlsSettingsRepositoryImpl$makeFlowForSetting$1$1$observer$1 $observer;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            setListening(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlsSettingsRepositoryImpl$makeFlowForSetting$1$1(ControlsSettingsRepositoryImpl controlsSettingsRepositoryImpl, UserInfo userInfo, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = controlsSettingsRepositoryImpl;
        this.$userInfo = userInfo;
        this.$setting = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ControlsSettingsRepositoryImpl$makeFlowForSetting$1$1 controlsSettingsRepositoryImpl$makeFlowForSetting$1$1 = new ControlsSettingsRepositoryImpl$makeFlowForSetting$1$1(this.this$0, this.$userInfo, this.$setting, continuation);
        controlsSettingsRepositoryImpl$makeFlowForSetting$1$1.L$0 = obj;
        return controlsSettingsRepositoryImpl$makeFlowForSetting$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ControlsSettingsRepositoryImpl$makeFlowForSetting$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.android.systemui.controls.settings.ControlsSettingsRepositoryImpl$makeFlowForSetting$1$1$observer$1, com.android.systemui.qs.UserSettingObserver, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final SecureSettings secureSettings = this.this$0.secureSettings;
            final int i2 = this.$userInfo.id;
            final String str = this.$setting;
            ?? r4 = new UserSettingObserver(str, secureSettings, i2) { // from class: com.android.systemui.controls.settings.ControlsSettingsRepositoryImpl$makeFlowForSetting$1$1$observer$1
                @Override // com.android.systemui.qs.UserSettingObserver
                public final void handleValueChanged(int i3, boolean z) {
                    producerScope.mo11133trySendJP2dKIU(Boolean.valueOf(i3 == 1));
                }
            };
            r4.setListening(true);
            producerScope.mo11133trySendJP2dKIU(Boxing.boxBoolean(r4.getValue() == 1));
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$observer = r4;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(r4);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, anonymousClass1, this) == coroutine_suspended) {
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
