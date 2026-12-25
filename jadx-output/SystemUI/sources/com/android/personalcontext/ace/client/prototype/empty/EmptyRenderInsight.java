package com.android.personalcontext.ace.client.prototype.empty;

import android.os.Bundle;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.ContextInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsightId;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmptyRenderInsight extends PrototypeInsight {
    public static final Companion Companion = new Companion();
    private final Set<PublishedContextHint> originHints;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion implements PrototypeInsight.Creator {
        @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight.Creator
        public PrototypeInsight create(Bundle bundle, List<? extends ContextInsight> list, Set<PublishedContextHint> set) {
            return new EmptyRenderInsight(set);
        }
    }

    public EmptyRenderInsight(Set<PublishedContextHint> set) {
        super(PrototypeInsightId.EmptyRenderInsightId, Companion);
        this.originHints = set;
    }

    public final Set<PublishedContextHint> component1() {
        return this.originHints;
    }

    public final EmptyRenderInsight copy(Set<PublishedContextHint> set) {
        return new EmptyRenderInsight(set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EmptyRenderInsight) && Intrinsics.areEqual(this.originHints, ((EmptyRenderInsight) obj).originHints);
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public void exportDataToBundle(Bundle bundle) {
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public Set<PublishedContextHint> getOriginHints() {
        return this.originHints;
    }

    public final int hashCode() {
        return this.originHints.hashCode();
    }
}
