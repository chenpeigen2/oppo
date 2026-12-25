package com.oplus.systemui.keyguard.data.quickaffordance;

import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import com.android.systemui.common.coroutine.ChannelExt;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusSoundRecorderQuickAffordanceConfig$recordState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OplusSoundRecorderQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusSoundRecorderQuickAffordanceConfig$recordState$1(OplusSoundRecorderQuickAffordanceConfig oplusSoundRecorderQuickAffordanceConfig, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusSoundRecorderQuickAffordanceConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusSoundRecorderQuickAffordanceConfig$recordState$1 oplusSoundRecorderQuickAffordanceConfig$recordState$1 = new OplusSoundRecorderQuickAffordanceConfig$recordState$1(this.this$0, continuation);
        oplusSoundRecorderQuickAffordanceConfig$recordState$1.L$0 = obj;
        return oplusSoundRecorderQuickAffordanceConfig$recordState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusSoundRecorderQuickAffordanceConfig$recordState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.media.AudioManager$AudioRecordingCallback, com.oplus.systemui.keyguard.data.quickaffordance.OplusSoundRecorderQuickAffordanceConfig$recordState$1$mAudioRecordingCallback$1, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final OplusSoundRecorderQuickAffordanceConfig oplusSoundRecorderQuickAffordanceConfig = this.this$0;
            ?? r6 = new AudioManager.AudioRecordingCallback() { // from class: com.oplus.systemui.keyguard.data.quickaffordance.OplusSoundRecorderQuickAffordanceConfig$recordState$1$mAudioRecordingCallback$1
                @Override // android.media.AudioManager.AudioRecordingCallback
                public final void onRecordingConfigChanged(List list) {
                    int size = list.size();
                    boolean z = false;
                    for (int i2 = 0; i2 < size; i2++) {
                        if (Intrinsics.areEqual(((AudioRecordingConfiguration) list.get(i2)).getClientPackageName(), oplusSoundRecorderQuickAffordanceConfig.getPackageName())) {
                            z = true;
                        }
                        KgdLogUtil.i("OplusSoundRecorderQuickAffordanceConfig", "onRecordingConfigChanged:isOn " + z);
                    }
                    ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Boolean.valueOf(z), "OplusSoundRecorderQuickAffordanceConfig", "updated state");
                }
            };
            r6.onRecordingConfigChanged(this.this$0.audioManager.getActiveRecordingConfigurations());
            this.this$0.audioManager.registerAudioRecordingCallback(r6, null);
            OplusSoundRecorderQuickAffordanceConfig oplusSoundRecorderQuickAffordanceConfig2 = this.this$0;
            OplusSoundRecorderQuickAffordanceConfig$recordState$1$$ExternalSyntheticLambda0 oplusSoundRecorderQuickAffordanceConfig$recordState$1$$ExternalSyntheticLambda0 = new OplusSoundRecorderQuickAffordanceConfig$recordState$1$$ExternalSyntheticLambda0();
            oplusSoundRecorderQuickAffordanceConfig$recordState$1$$ExternalSyntheticLambda0.f$0 = oplusSoundRecorderQuickAffordanceConfig2;
            oplusSoundRecorderQuickAffordanceConfig$recordState$1$$ExternalSyntheticLambda0.f$1 = r6;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(r6);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, oplusSoundRecorderQuickAffordanceConfig$recordState$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
