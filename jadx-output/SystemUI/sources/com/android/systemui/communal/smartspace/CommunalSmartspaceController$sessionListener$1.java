package com.android.systemui.communal.smartspace;

import android.app.smartspace.SmartspaceSession;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.util.concurrency.ExecutionImpl;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalSmartspaceController$sessionListener$1 implements SmartspaceSession.OnTargetsAvailableListener {
    public /* synthetic */ CommunalSmartspaceController this$0;

    public final void onTargetsAvailable(List list) {
        ((ExecutionImpl) this.this$0.execution).assertIsMainThread();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
        }
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin = this.this$0.plugin;
        if (bcSmartspaceDataPlugin != null) {
            bcSmartspaceDataPlugin.onTargetsAvailable(arrayList);
        }
    }
}
