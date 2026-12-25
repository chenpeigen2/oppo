package com.android.personalcontext.ace.visualizer.embeddedtheme;

import com.android.personalcontext.ace.visualizer.templates.utils.EmbeddedTheme$InlineSuggestion;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ResolvedTheme {
    private final ResolvedInlineSuggestion inlineSuggestion;

    public /* synthetic */ ResolvedTheme() {
        this(new ResolvedInlineSuggestion(new EmbeddedTheme$InlineSuggestion.EmbeddedColorScheme(null, null, null, null), new EmbeddedTheme$InlineSuggestion.EmbeddedShapes(null)));
    }

    public final ResolvedInlineSuggestion component1() {
        return this.inlineSuggestion;
    }

    public final ResolvedTheme copy(ResolvedInlineSuggestion resolvedInlineSuggestion) {
        return new ResolvedTheme(resolvedInlineSuggestion);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ResolvedTheme) && Intrinsics.areEqual(this.inlineSuggestion, ((ResolvedTheme) obj).inlineSuggestion);
    }

    public final ResolvedInlineSuggestion getInlineSuggestion() {
        return this.inlineSuggestion;
    }

    public final int hashCode() {
        return this.inlineSuggestion.hashCode();
    }

    public String toString() {
        return "ResolvedTheme(inlineSuggestion=" + this.inlineSuggestion + ")";
    }

    public ResolvedTheme(ResolvedInlineSuggestion resolvedInlineSuggestion) {
        this.inlineSuggestion = resolvedInlineSuggestion;
    }
}
