package com.android.systemui.statusbar.phone;

import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class SystemUIDialogManagerExtKt {
    public static final Flow getHideAffordancesRequest(SystemUIDialogManager systemUIDialogManager) {
        return FlowConflatedKt.conflatedCallbackFlow(new SystemUIDialogManagerExtKt$hideAffordancesRequest$1(systemUIDialogManager, null));
    }
}
