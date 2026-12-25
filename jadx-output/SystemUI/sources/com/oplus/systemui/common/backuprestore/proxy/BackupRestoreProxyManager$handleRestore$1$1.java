package com.oplus.systemui.common.backuprestore.proxy;

import android.util.ArraySet;
import java.util.HashMap;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BackupRestoreProxyManager$handleRestore$1$1 implements BiConsumer {
    public /* synthetic */ ArraySet $keys;
    public /* synthetic */ HashMap $map;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        if (this.$keys.contains(str)) {
            this.$map.put(str, str2);
        }
    }
}
