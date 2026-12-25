package com.android.systemui.screenrecord.service;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ ScreenRecordingService f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((IScreenRecordingServiceCallback) obj).onRecordingInterrupted(this.f$0.getUserId(), 10);
        return Unit.INSTANCE;
    }
}
