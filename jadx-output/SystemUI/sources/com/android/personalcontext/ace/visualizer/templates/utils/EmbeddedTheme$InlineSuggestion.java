package com.android.personalcontext.ace.visualizer.templates.utils;

import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.graphics.Color;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmbeddedTheme$InlineSuggestion {
    public static final EmbeddedTheme$InlineSuggestion INSTANCE = new EmbeddedTheme$InlineSuggestion();
    private static final ProvidableCompositionLocal<EmbeddedColorScheme> LocalEmbeddedColorScheme;
    private static final ProvidableCompositionLocal<EmbeddedShapes> LocalEmbeddedShapes;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EmbeddedColorScheme {
        private final Color icon;
        private final Color stroke;
        private final Color suggestionBackground;
        private final Color text;

        public EmbeddedColorScheme(Color color, Color color2, Color color3, Color color4) {
            this.stroke = color;
            this.text = color2;
            this.icon = color3;
            this.suggestionBackground = color4;
        }

        /* renamed from: component1-QN2ZGVo, reason: not valid java name */
        public final Color m5329component1QN2ZGVo() {
            return this.stroke;
        }

        /* renamed from: component2-QN2ZGVo, reason: not valid java name */
        public final Color m5330component2QN2ZGVo() {
            return this.text;
        }

        /* renamed from: component3-QN2ZGVo, reason: not valid java name */
        public final Color m5331component3QN2ZGVo() {
            return this.icon;
        }

        /* renamed from: component4-QN2ZGVo, reason: not valid java name */
        public final Color m5332component4QN2ZGVo() {
            return this.suggestionBackground;
        }

        /* renamed from: copy-o1SxgQc, reason: not valid java name */
        public final EmbeddedColorScheme m5333copyo1SxgQc(Color color, Color color2, Color color3, Color color4) {
            return new EmbeddedColorScheme(color, color2, color3, color4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EmbeddedColorScheme)) {
                return false;
            }
            EmbeddedColorScheme embeddedColorScheme = (EmbeddedColorScheme) obj;
            return Intrinsics.areEqual(this.stroke, embeddedColorScheme.stroke) && Intrinsics.areEqual(this.text, embeddedColorScheme.text) && Intrinsics.areEqual(this.icon, embeddedColorScheme.icon) && Intrinsics.areEqual(this.suggestionBackground, embeddedColorScheme.suggestionBackground);
        }

        /* renamed from: getIcon-QN2ZGVo, reason: not valid java name */
        public final Color m5334getIconQN2ZGVo() {
            return this.icon;
        }

        /* renamed from: getStroke-QN2ZGVo, reason: not valid java name */
        public final Color m5335getStrokeQN2ZGVo() {
            return this.stroke;
        }

        /* renamed from: getSuggestionBackground-QN2ZGVo, reason: not valid java name */
        public final Color m5336getSuggestionBackgroundQN2ZGVo() {
            return this.suggestionBackground;
        }

        /* renamed from: getText-QN2ZGVo, reason: not valid java name */
        public final Color m5337getTextQN2ZGVo() {
            return this.text;
        }

        public final int hashCode() {
            Color color = this.stroke;
            int iHashCode = (color == null ? 0 : Long.hashCode(color.value)) * 31;
            Color color2 = this.text;
            int iHashCode2 = (iHashCode + (color2 == null ? 0 : Long.hashCode(color2.value))) * 31;
            Color color3 = this.icon;
            int iHashCode3 = (iHashCode2 + (color3 == null ? 0 : Long.hashCode(color3.value))) * 31;
            Color color4 = this.suggestionBackground;
            return iHashCode3 + (color4 != null ? Long.hashCode(color4.value) : 0);
        }

        public String toString() {
            return "EmbeddedColorScheme(stroke=" + this.stroke + ", text=" + this.text + ", icon=" + this.icon + ", suggestionBackground=" + this.suggestionBackground + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EmbeddedShapes {
        private final CornerBasedShape suggestion;

        public EmbeddedShapes(CornerBasedShape cornerBasedShape) {
            this.suggestion = cornerBasedShape;
        }

        public final CornerBasedShape component1() {
            return this.suggestion;
        }

        public final EmbeddedShapes copy(CornerBasedShape cornerBasedShape) {
            return new EmbeddedShapes(cornerBasedShape);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof EmbeddedShapes) && Intrinsics.areEqual(this.suggestion, ((EmbeddedShapes) obj).suggestion);
        }

        public final CornerBasedShape getSuggestion() {
            return this.suggestion;
        }

        public final int hashCode() {
            CornerBasedShape cornerBasedShape = this.suggestion;
            if (cornerBasedShape == null) {
                return 0;
            }
            return cornerBasedShape.hashCode();
        }

        public String toString() {
            return "EmbeddedShapes(suggestion=" + this.suggestion + ")";
        }
    }

    static {
        final int i = 0;
        LocalEmbeddedColorScheme = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new Function0() { // from class: com.android.personalcontext.ace.visualizer.templates.utils.EmbeddedTheme$InlineSuggestion$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        throw new IllegalStateException("No EmbeddedColorScheme provided");
                    default:
                        throw new IllegalStateException("No EmbeddedShapes provided");
                }
            }
        });
        final int i2 = 1;
        LocalEmbeddedShapes = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new Function0() { // from class: com.android.personalcontext.ace.visualizer.templates.utils.EmbeddedTheme$InlineSuggestion$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        throw new IllegalStateException("No EmbeddedColorScheme provided");
                    default:
                        throw new IllegalStateException("No EmbeddedShapes provided");
                }
            }
        });
    }

    public final EmbeddedColorScheme getColorScheme(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1880141944, i, -1, "com.android.personalcontext.ace.visualizer.templates.utils.EmbeddedTheme.InlineSuggestion.<get-colorScheme> (EmbeddedTheme.kt:41)");
        }
        EmbeddedColorScheme embeddedColorScheme = (EmbeddedColorScheme) composer.consume(LocalEmbeddedColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return embeddedColorScheme;
    }

    public final ProvidableCompositionLocal<EmbeddedColorScheme> getLocalEmbeddedColorScheme() {
        return LocalEmbeddedColorScheme;
    }

    public final ProvidableCompositionLocal<EmbeddedShapes> getLocalEmbeddedShapes() {
        return LocalEmbeddedShapes;
    }

    public final EmbeddedShapes getShapes(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1185113580, i, -1, "com.android.personalcontext.ace.visualizer.templates.utils.EmbeddedTheme.InlineSuggestion.<get-shapes> (EmbeddedTheme.kt:45)");
        }
        EmbeddedShapes embeddedShapes = (EmbeddedShapes) composer.consume(LocalEmbeddedShapes);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return embeddedShapes;
    }
}
