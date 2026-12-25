package com.android.systemui.flags;

import java.util.Collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ServerFlagReader {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface ChangeListener {
    }

    boolean hasOverride(String str, String str2);

    void listenForChanges(Collection<? extends Flag> collection, ChangeListener changeListener);

    boolean readServerOverride(String str, String str2, boolean z);
}
