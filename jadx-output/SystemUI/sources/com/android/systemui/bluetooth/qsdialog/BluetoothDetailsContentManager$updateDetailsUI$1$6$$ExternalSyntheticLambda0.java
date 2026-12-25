package com.android.systemui.bluetooth.qsdialog;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BluetoothDetailsContentManager$updateDetailsUI$1$6$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SystemUIDialog f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SystemUIDialog systemUIDialog = this.f$0;
        if (systemUIDialog != null) {
            systemUIDialog.cancel();
        }
        return Unit.INSTANCE;
    }
}
