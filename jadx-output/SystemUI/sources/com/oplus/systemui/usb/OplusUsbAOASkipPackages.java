package com.oplus.systemui.usb;

import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusUsbAOASkipPackages {
    public static final OplusUsbAOASkipPackages INSTANCE = new OplusUsbAOASkipPackages();
    private static final Set<String> SKIP_PACKAGES = SetsKt__SetsKt.setOf((Object[]) new String[]{"com.oplus.ocar", "com.coloros.backuprestore", "com.oneplus.backuprestore"});

    public final boolean shouldSkipAOADialog(String str) {
        return str != null && SKIP_PACKAGES.contains(str);
    }
}
