package com.oplus.systemui.common.appsettings;

import com.android.systemui.CoreStartable;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAppSettings implements CoreStartable {
    private final Set<OplusAbstractAppSettingsHandler> handlers;

    public OplusAppSettings(Set<OplusAbstractAppSettingsHandler> set) {
        this.handlers = set;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Iterator<T> it = this.handlers.iterator();
        while (it.hasNext()) {
            ((OplusAbstractAppSettingsHandler) it.next()).start();
        }
    }
}
