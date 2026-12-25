package com.android.systemui.qs.composefragment;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSFragmentComposeKt$instanceProvider$1 {
    public int currentId;

    public final int getNextId() {
        int i = this.currentId;
        this.currentId = i + 1;
        return i;
    }
}
