package com.android.settingslib.volume.shared;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AudioManagerEventsReceiverImpl$events$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AudioManagerEventsReceiverImpl f$0;
    public /* synthetic */ AudioManagerEventsReceiverImpl$events$1$receiver$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AudioManagerEventsReceiverImpl audioManagerEventsReceiverImpl = this.f$0;
        audioManagerEventsReceiverImpl.context.unregisterReceiver(this.f$1);
        return Unit.INSTANCE;
    }
}
