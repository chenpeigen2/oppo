package com.android.personalcontext.ace.visualizer.embeddedtheme;

import com.android.personalcontext.ace.visualizer.templates.utils.EmbeddedTheme$InlineSuggestion;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ResolvedInlineSuggestion {
    private final EmbeddedTheme$InlineSuggestion.EmbeddedColorScheme colorScheme;
    private final EmbeddedTheme$InlineSuggestion.EmbeddedShapes shapes;

    public ResolvedInlineSuggestion(EmbeddedTheme$InlineSuggestion.EmbeddedColorScheme embeddedColorScheme, EmbeddedTheme$InlineSuggestion.EmbeddedShapes embeddedShapes) {
        this.colorScheme = embeddedColorScheme;
        this.shapes = embeddedShapes;
    }

    public final EmbeddedTheme$InlineSuggestion.EmbeddedColorScheme component1() {
        return this.colorScheme;
    }

    public final EmbeddedTheme$InlineSuggestion.EmbeddedShapes component2() {
        return this.shapes;
    }

    public final ResolvedInlineSuggestion copy(EmbeddedTheme$InlineSuggestion.EmbeddedColorScheme embeddedColorScheme, EmbeddedTheme$InlineSuggestion.EmbeddedShapes embeddedShapes) {
        return new ResolvedInlineSuggestion(embeddedColorScheme, embeddedShapes);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResolvedInlineSuggestion)) {
            return false;
        }
        ResolvedInlineSuggestion resolvedInlineSuggestion = (ResolvedInlineSuggestion) obj;
        return Intrinsics.areEqual(this.colorScheme, resolvedInlineSuggestion.colorScheme) && Intrinsics.areEqual(this.shapes, resolvedInlineSuggestion.shapes);
    }

    public final EmbeddedTheme$InlineSuggestion.EmbeddedColorScheme getColorScheme() {
        return this.colorScheme;
    }

    public final EmbeddedTheme$InlineSuggestion.EmbeddedShapes getShapes() {
        return this.shapes;
    }

    public final int hashCode() {
        return this.shapes.hashCode() + (this.colorScheme.hashCode() * 31);
    }

    public String toString() {
        return "ResolvedInlineSuggestion(colorScheme=" + this.colorScheme + ", shapes=" + this.shapes + ")";
    }
}
