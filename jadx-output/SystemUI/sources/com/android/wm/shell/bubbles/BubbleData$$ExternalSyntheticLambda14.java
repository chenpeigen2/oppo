package com.android.wm.shell.bubbles;

import java.util.function.ToLongFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleData$$ExternalSyntheticLambda14 implements ToLongFunction {
    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        return ((Bubble) obj).getLastActivity();
    }
}
