package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CachedBluetoothDevice f$0;
    public /* synthetic */ BluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$attributesChangedCallback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.unregisterCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
