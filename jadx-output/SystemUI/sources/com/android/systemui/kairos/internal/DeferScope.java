package com.android.systemui.kairos.internal;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DeferScope {
    void deferAction(Function0 function0);

    <R> Lazy deferAsync(Function0 function0);
}
