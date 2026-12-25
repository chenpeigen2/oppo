package com.oplus.flashback.base;

import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Preconditions {
    public static final Preconditions INSTANCE = new Preconditions();

    public final void checkArgument(boolean z, Object obj) {
        if (z) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(obj);
    }

    public final void checkState(boolean z, Object obj) {
        if (z) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m(obj);
    }
}
