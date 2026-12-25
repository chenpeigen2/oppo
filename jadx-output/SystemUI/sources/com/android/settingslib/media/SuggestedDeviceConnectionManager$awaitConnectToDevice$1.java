package com.android.settingslib.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SuggestedDeviceConnectionManager$awaitConnectToDevice$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SuggestedDeviceConnectionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestedDeviceConnectionManager$awaitConnectToDevice$1(SuggestedDeviceConnectionManager suggestedDeviceConnectionManager, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = suggestedDeviceConnectionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SuggestedDeviceConnectionManager.access$awaitConnectToDevice(this.this$0, null, null, this);
    }
}
