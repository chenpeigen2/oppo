package com.oplus.systemui.common.backuprestore.plugin;

import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SystemUiXmlParser {
    public HashMap mList;

    public int getItemCount() {
        HashMap map = this.mList;
        if (map != null) {
            return map.size();
        }
        return -1;
    }
}
