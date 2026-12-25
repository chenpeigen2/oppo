package com.android.systemui.bouncer.shared.model;

import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BouncerMessageStringsKt {
    public static final int getPrimaryMessage(Pair<Integer, Integer> pair) {
        return pair.getFirst().intValue();
    }

    public static final int getSecondaryMessage(Pair<Integer, Integer> pair) {
        return pair.getSecond().intValue();
    }
}
