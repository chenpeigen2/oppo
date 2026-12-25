package com.android.systemui.statusbar.pipeline.audio.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ WiredAudioDeviceRepositoryImpl f$0;
    public /* synthetic */ WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        WiredAudioDeviceRepositoryImpl wiredAudioDeviceRepositoryImpl = this.f$0;
        wiredAudioDeviceRepositoryImpl.audioManager.unregisterAudioDeviceCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
