package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.Pair;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class StateImpl {
    private final EventsImpl changes;
    private final NameData nameData;
    private final StateStore store;

    public StateImpl(NameData nameData, EventsImpl eventsImpl, StateStore stateStore) {
        this.nameData = nameData;
        this.changes = eventsImpl;
        this.store = stateStore;
        TaggingKt.forceInit(nameData);
    }

    public final EventsImpl getChanges() {
        return this.changes;
    }

    public final Pair<Object, Long> getCurrentWithEpoch(EvalScope evalScope) {
        return getStore().getCurrentWithEpoch(evalScope);
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    public final StateStore getStore() {
        return this.store;
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(getClass()).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
