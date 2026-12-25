package com.android.systemui.statusbar.pipeline.audio.data.repository;

import android.media.AudioDeviceInfo;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class WiredAudioDeviceRepositoryImpl$getAudioDevices$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ WiredAudioDeviceRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WiredAudioDeviceRepositoryImpl$getAudioDevices$2(WiredAudioDeviceRepositoryImpl wiredAudioDeviceRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = wiredAudioDeviceRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WiredAudioDeviceRepositoryImpl$getAudioDevices$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WiredAudioDeviceRepositoryImpl$getAudioDevices$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        AudioDeviceInfo[] devices = this.this$0.audioManager.getDevices(3);
        ArrayList arrayList = new ArrayList();
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            int type = audioDeviceInfo.getType();
            if (type == 3 || type == 4 || type == 5 || type == 11 || type == 22) {
                arrayList.add(audioDeviceInfo);
            }
        }
        return arrayList;
    }
}
