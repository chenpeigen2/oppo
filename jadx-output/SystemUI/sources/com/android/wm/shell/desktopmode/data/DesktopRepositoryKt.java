package com.android.wm.shell.desktopmode.data;

import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopRepositoryKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> String toDumpString(Iterable<? extends T> iterable) {
        return CollectionsKt___CollectionsKt.joinToString$default(iterable, ", ", "[", "]", null, 56);
    }
}
