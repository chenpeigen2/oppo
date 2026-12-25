package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MapNode implements PullNode {
    private final NameData nameData;
    private final Function3 transform;
    private final PullNode upstream;

    public MapNode(NameData nameData, PullNode pullNode, Function3 function3) {
        this.nameData = nameData;
        this.upstream = pullNode;
        this.transform = function3;
        TaggingKt.forceInit(nameData);
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    @Override // com.android.systemui.kairos.internal.PullNode
    public Object getPushEvent(int i, EvalScope evalScope) {
        return getTransform().invoke(evalScope, getUpstream().getPushEvent(0, evalScope), 0);
    }

    public final Function3 getTransform() {
        return this.transform;
    }

    public final PullNode getUpstream() {
        return this.upstream;
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }
}
