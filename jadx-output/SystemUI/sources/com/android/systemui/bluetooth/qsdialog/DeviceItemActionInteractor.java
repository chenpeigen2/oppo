package com.android.systemui.bluetooth.qsdialog;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface DeviceItemActionInteractor {
    Object onActionIconClick(DeviceItem deviceItem, Function1 function1, Continuation continuation);

    default Object onClick(DeviceItem deviceItem, SystemUIDialog systemUIDialog, Continuation continuation) {
        return Unit.INSTANCE;
    }
}
