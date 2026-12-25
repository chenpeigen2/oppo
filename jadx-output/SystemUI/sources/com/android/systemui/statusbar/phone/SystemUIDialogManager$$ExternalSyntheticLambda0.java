package com.android.systemui.statusbar.phone;

import android.app.Dialog;
import com.android.systemui.model.StateChange;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemUIDialogManager$$ExternalSyntheticLambda0 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        StateChange stateChange = SystemUIDialogManager.SYSUI_STATE_DIALOG_SHOWING_FLAG;
        return Integer.valueOf(((Dialog) obj).getContext().getDisplayId());
    }
}
