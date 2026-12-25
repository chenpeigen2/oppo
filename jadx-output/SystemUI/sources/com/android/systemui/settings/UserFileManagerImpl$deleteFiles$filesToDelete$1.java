package com.android.systemui.settings;

import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UserFileManagerImpl$deleteFiles$filesToDelete$1 implements FilenameFilter {
    public /* synthetic */ List $aliveUserFilePrefix;

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        str.getClass();
        if (StringsKt__StringsJVMKt.startsWith(str, "__USER_", false)) {
            List list = this.$aliveUserFilePrefix;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (StringsKt__StringsJVMKt.startsWith(str, (String) obj, false)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return true;
            }
        }
        return false;
    }
}
