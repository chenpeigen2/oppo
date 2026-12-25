package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IncrementalImpl extends StateImpl {
    private final EventsImpl patches;

    public IncrementalImpl(NameData nameData, EventsImpl eventsImpl, EventsImpl eventsImpl2, StateStore stateStore) {
        super(nameData, eventsImpl, stateStore);
        this.patches = eventsImpl2;
    }

    public final EventsImpl getPatches() {
        return this.patches;
    }
}
