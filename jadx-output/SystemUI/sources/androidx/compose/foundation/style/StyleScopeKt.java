package androidx.compose.foundation.style;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class StyleScopeKt {
    public static final void apply(StyleScope styleScope, Style style) {
        style.applyStyle(styleScope);
    }

    public static final void fillHeight(StyleScope styleScope) {
        ResolvedStyle resolvedStyle = (ResolvedStyle) styleScope;
        resolvedStyle.flags |= 8;
        resolvedStyle.heightFraction = 1.0f;
        resolvedStyle.height = Float.NaN;
    }

    public static final void fillSize(StyleScope styleScope) {
        ResolvedStyle resolvedStyle = (ResolvedStyle) styleScope;
        int i = resolvedStyle.flags;
        resolvedStyle.widthFraction = 1.0f;
        resolvedStyle.width = Float.NaN;
        resolvedStyle.flags = i | 8;
        resolvedStyle.heightFraction = 1.0f;
        resolvedStyle.height = Float.NaN;
    }

    public static final void fillWidth(StyleScope styleScope) {
        ResolvedStyle resolvedStyle = (ResolvedStyle) styleScope;
        resolvedStyle.flags |= 8;
        resolvedStyle.widthFraction = 1.0f;
        resolvedStyle.width = Float.NaN;
    }
}
