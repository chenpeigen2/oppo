package com.oplusos.systemui.common.olivelink;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface Condition {
    boolean get();

    void registerChangeListener(Object obj, Function0 function0);

    void set(boolean z);
}
