package androidx.compose.foundation.style;

import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CombinedStyle implements Style {
    private final Style[] styles;

    public CombinedStyle(Style... styleArr) {
        this.styles = styleArr;
    }

    @Override // androidx.compose.foundation.style.Style
    public void applyStyle(StyleScope styleScope) {
        for (Style style : this.styles) {
            style.applyStyle(styleScope);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CombinedStyle)) {
            return false;
        }
        return Arrays.equals(this.styles, ((CombinedStyle) obj).styles);
    }

    public final Style[] getStyles() {
        return this.styles;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.styles);
    }
}
