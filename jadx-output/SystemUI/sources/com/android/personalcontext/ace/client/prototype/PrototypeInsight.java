package com.android.personalcontext.ace.client.prototype;

import android.os.Bundle;
import android.service.personalcontext.Token;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.ContextInsight;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PrototypeInsight {
    private final Creator creator;
    private final PrototypeInsightId id;
    private final Set<PublishedContextHint> originHints = SetsKt__SetsKt.emptySet();
    private final List<Token> tokens = CollectionsKt__CollectionsKt.emptyList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Creator {
        PrototypeInsight create(Bundle bundle, List<? extends ContextInsight> list, Set<PublishedContextHint> set);
    }

    public PrototypeInsight(PrototypeInsightId prototypeInsightId, Creator creator) {
        this.id = prototypeInsightId;
        this.creator = creator;
    }

    public abstract void exportDataToBundle(Bundle bundle);

    public List<ContextInsight> exportInsightsToList() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final Creator getCreator() {
        return this.creator;
    }

    public final PrototypeInsightId getId() {
        return this.id;
    }

    public Set<PublishedContextHint> getOriginHints() {
        return this.originHints;
    }

    public List<Token> getTokens() {
        return this.tokens;
    }

    public final String toString() {
        return getClass().getSimpleName() + "(id=" + this.id + ", originHints=[" + getOriginHints().size() + " items redacted], tokens=" + getTokens() + ", redacted...)";
    }
}
