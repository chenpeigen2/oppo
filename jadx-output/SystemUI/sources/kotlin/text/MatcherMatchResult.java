package kotlin.text;

import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.MatchResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MatcherMatchResult implements MatchResult {
    private List<String> groupValues_;
    private final MatchGroupCollection groups;
    private final CharSequence input;
    private final Matcher matcher;

    public MatcherMatchResult(Matcher matcher, CharSequence charSequence) {
        this.matcher = matcher;
        this.input = charSequence;
        MatcherMatchResult$groups$1 matcherMatchResult$groups$1 = new MatcherMatchResult$groups$1();
        matcherMatchResult$groups$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.groups = matcherMatchResult$groups$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.util.regex.MatchResult getMatchResult() {
        return this.matcher;
    }

    @Override // kotlin.text.MatchResult
    public MatchResult.Destructured getDestructured() {
        return MatchResult.DefaultImpls.getDestructured(this);
    }

    @Override // kotlin.text.MatchResult
    public List<String> getGroupValues() {
        if (this.groupValues_ == null) {
            MatcherMatchResult$groupValues$1 matcherMatchResult$groupValues$1 = new MatcherMatchResult$groupValues$1();
            matcherMatchResult$groupValues$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.groupValues_ = matcherMatchResult$groupValues$1;
        }
        List<String> list = this.groupValues_;
        list.getClass();
        return list;
    }

    @Override // kotlin.text.MatchResult
    public MatchGroupCollection getGroups() {
        return this.groups;
    }

    @Override // kotlin.text.MatchResult
    public IntRange getRange() {
        java.util.regex.MatchResult matchResult = getMatchResult();
        return RangesKt___RangesKt.until(matchResult.start(), matchResult.end());
    }

    @Override // kotlin.text.MatchResult
    public String getValue() {
        return getMatchResult().group();
    }

    @Override // kotlin.text.MatchResult
    public MatchResult next() {
        int iEnd = getMatchResult().end() + (getMatchResult().end() == getMatchResult().start() ? 1 : 0);
        if (iEnd > this.input.length()) {
            return null;
        }
        Matcher matcher = this.matcher.pattern().matcher(this.input);
        CharSequence charSequence = this.input;
        if (matcher.find(iEnd)) {
            return new MatcherMatchResult(matcher, charSequence);
        }
        return null;
    }
}
