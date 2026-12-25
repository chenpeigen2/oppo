package com.android.settingslib.bluetooth;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LocalBluetoothManagerExtKt$headsetAudioModeChanges$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LocalBluetoothManager f$0;
    public /* synthetic */ LocalBluetoothManagerExtKt$headsetAudioModeChanges$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LocalBluetoothManager localBluetoothManager = this.f$0;
        localBluetoothManager.getEventManager().unregisterCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
