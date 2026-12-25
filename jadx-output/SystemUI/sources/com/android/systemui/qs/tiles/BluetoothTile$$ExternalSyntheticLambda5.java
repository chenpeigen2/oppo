package com.android.systemui.qs.tiles;

import android.content.Intent;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BluetoothTile$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ Runnable f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Runnable runnable = this.f$0;
        Intent intent = BluetoothTile.BLUETOOTH_SETTINGS;
        if (!((Boolean) obj).booleanValue()) {
            return null;
        }
        runnable.run();
        return null;
    }
}
