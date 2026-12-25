package com.android.settingslib.bluetooth;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LocalBluetoothProfileManager f$0;
    public /* synthetic */ LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LocalBluetoothProfileManager localBluetoothProfileManager = this.f$0;
        ((CopyOnWriteArrayList) localBluetoothProfileManager.mServiceListeners).remove(this.f$1);
        return Unit.INSTANCE;
    }
}
