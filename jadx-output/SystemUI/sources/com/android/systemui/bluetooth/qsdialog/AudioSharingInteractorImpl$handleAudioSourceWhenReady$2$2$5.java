package com.android.systemui.bluetooth.qsdialog;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$2$5 implements FlowCollector {
    public /* synthetic */ AudioSharingInteractorImpl this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Object objAddSource = this.this$0.audioSharingRepository.addSource(continuation);
        return objAddSource == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAddSource : Unit.INSTANCE;
    }
}
