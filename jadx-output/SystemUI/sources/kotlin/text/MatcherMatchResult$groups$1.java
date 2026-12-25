package kotlin.text;

import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.collections.AbstractCollection;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MatcherMatchResult$groups$1 extends AbstractCollection implements MatchNamedGroupCollection {
    public /* synthetic */ MatcherMatchResult this$0;

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof MatchGroup) {
            return super.contains((MatchGroup) obj);
        }
        return false;
    }

    @Override // kotlin.text.MatchNamedGroupCollection, kotlin.text.MatchGroupCollection
    public final MatchGroup get(int i) {
        java.util.regex.MatchResult matchResult = this.this$0.getMatchResult();
        IntRange intRangeUntil = RangesKt___RangesKt.until(matchResult.start(i), matchResult.end(i));
        if (intRangeUntil.getStart().intValue() >= 0) {
            return new MatchGroup(this.this$0.getMatchResult().group(i), intRangeUntil);
        }
        return null;
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
        return this.this$0.getMatchResult().groupCount() + 1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return false;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(CollectionsKt__CollectionsKt.getIndices(this));
        MatcherMatchResult$groups$1$$ExternalSyntheticLambda0 matcherMatchResult$groups$1$$ExternalSyntheticLambda0 = new MatcherMatchResult$groups$1$$ExternalSyntheticLambda0();
        matcherMatchResult$groups$1$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return SequencesKt___SequencesKt.map(sequenceAsSequence, matcherMatchResult$groups$1$$ExternalSyntheticLambda0).iterator();
    }

    @Override // kotlin.text.MatchNamedGroupCollection
    public final MatchGroup get(String str) {
        return PlatformImplementationsKt.IMPLEMENTATIONS.getMatchResultNamedGroup(this.this$0.getMatchResult(), str);
    }
}
