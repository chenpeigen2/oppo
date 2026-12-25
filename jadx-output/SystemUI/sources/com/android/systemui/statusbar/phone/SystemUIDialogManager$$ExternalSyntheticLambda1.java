package com.android.systemui.statusbar.phone;

import android.app.Dialog;
import com.android.systemui.model.StateChange;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemUIDialogManager$$ExternalSyntheticLambda1 implements Predicate {
    public /* synthetic */ int f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f$0;
        StateChange stateChange = SystemUIDialogManager.SYSUI_STATE_DIALOG_SHOWING_FLAG;
        return ((Dialog) obj).getContext().getDisplayId() == i;
    }
}
