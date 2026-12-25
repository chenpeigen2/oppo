package com.android.systemui.statusbar.pipeline.audio.data.repository;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WiredAudioDeviceRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1(WiredAudioDeviceRepositoryImpl wiredAudioDeviceRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = wiredAudioDeviceRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1 wiredAudioDeviceRepositoryImpl$wiredAudioDevice$1 = new WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1(this.this$0, continuation);
        wiredAudioDeviceRepositoryImpl$wiredAudioDevice$1.L$0 = obj;
        return wiredAudioDeviceRepositoryImpl$wiredAudioDevice$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.media.AudioDeviceCallback, com.android.systemui.statusbar.pipeline.audio.data.repository.WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$callback$1, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final WiredAudioDeviceRepositoryImpl wiredAudioDeviceRepositoryImpl = this.this$0;
            ?? r7 = new AudioDeviceCallback() { // from class: com.android.systemui.statusbar.pipeline.audio.data.repository.WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$callback$1
                @Override // android.media.AudioDeviceCallback
                public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                    Logger logger = wiredAudioDeviceRepositoryImpl.logger;
                    WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$callback$1$$ExternalSyntheticLambda0 wiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$callback$1$$ExternalSyntheticLambda0 = new WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$callback$1$$ExternalSyntheticLambda0(0);
                    LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, wiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$callback$1$$ExternalSyntheticLambda0, null);
                    logMessageObtain.setStr1(String.valueOf(audioDeviceInfoArr));
                    logger.getBuffer().commit(logMessageObtain);
                    producerScope.mo11133trySendJP2dKIU(Unit.INSTANCE);
                }

                @Override // android.media.AudioDeviceCallback
                public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                    Logger logger = wiredAudioDeviceRepositoryImpl.logger;
                    WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$callback$1$$ExternalSyntheticLambda0 wiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$callback$1$$ExternalSyntheticLambda0 = new WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$callback$1$$ExternalSyntheticLambda0(1);
                    LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, wiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$callback$1$$ExternalSyntheticLambda0, null);
                    logMessageObtain.setStr1(String.valueOf(audioDeviceInfoArr));
                    logger.getBuffer().commit(logMessageObtain);
                    producerScope.mo11133trySendJP2dKIU(Unit.INSTANCE);
                }
            };
            this.this$0.audioManager.registerAudioDeviceCallback(r7, this.this$0.handler);
            WiredAudioDeviceRepositoryImpl wiredAudioDeviceRepositoryImpl2 = this.this$0;
            WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$$ExternalSyntheticLambda0 wiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$$ExternalSyntheticLambda0 = new WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$$ExternalSyntheticLambda0();
            wiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$$ExternalSyntheticLambda0.f$0 = wiredAudioDeviceRepositoryImpl2;
            wiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$$ExternalSyntheticLambda0.f$1 = r7;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(r7);
            this.label = 1;
            if (BuildScopeKt.awaitClose(wiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
