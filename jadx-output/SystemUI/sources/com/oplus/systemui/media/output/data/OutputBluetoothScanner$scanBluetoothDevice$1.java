package com.oplus.systemui.media.output.data;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OutputBluetoothScanner$scanBluetoothDevice$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OutputBluetoothScanner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutputBluetoothScanner$scanBluetoothDevice$1(OutputBluetoothScanner outputBluetoothScanner, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = outputBluetoothScanner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return OutputBluetoothScanner.access$scanBluetoothDevice(this.this$0, null, this);
    }
}
