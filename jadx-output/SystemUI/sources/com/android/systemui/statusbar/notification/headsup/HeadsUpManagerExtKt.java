package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HeadsUpManagerExtKt {
    public static final Flow getHeadsUpEvents(HeadsUpManager headsUpManager) {
        return FlowConflatedKt.conflatedCallbackFlow(new HeadsUpManagerExtKt$headsUpEvents$1(headsUpManager, null));
    }
}
