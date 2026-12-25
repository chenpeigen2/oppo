package com.android.systemui.bluetooth.ui.viewModel;

import android.content.Intent;
import com.android.systemui.bluetooth.qsdialog.DeviceItemClick;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BluetoothDetailsContentViewModel$updateDetailsUIState$2$8$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ BluetoothDetailsContentViewModel f$0;
    public /* synthetic */ DeviceItemClick f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel = this.f$0;
        DeviceItemClick deviceItemClick = this.f$1;
        bluetoothDetailsContentViewModel.getContentManager().startSettingsActivity((Intent) obj, deviceItemClick.getClickedView());
        return Unit.INSTANCE;
    }
}
