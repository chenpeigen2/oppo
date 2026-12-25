package androidx.compose.foundation.text;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldSize {
    private Density density;
    private final MutableState dirty$delegate = SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy());
    private FontFamily.Resolver fontFamilyResolver;
    private LayoutDirection layoutDirection;
    public long minSize;
    private TextStyle resolvedStyle;
    private Object typeface;

    public TextFieldSize(LayoutDirection layoutDirection, Density density, FontFamily.Resolver resolver, TextStyle textStyle, Object obj) {
        this.layoutDirection = layoutDirection;
        this.density = density;
        this.fontFamilyResolver = resolver;
        this.resolvedStyle = textStyle;
        this.typeface = obj;
        this.minSize = m779computeMinSizeYEO4UFw(this.fontFamilyResolver);
    }

    private final boolean getDirty() {
        return ((Boolean) this.dirty$delegate.getValue()).booleanValue();
    }

    private final void setDirty(boolean z) {
        this.dirty$delegate.setValue(Boolean.valueOf(z));
    }

    public static /* synthetic */ void update$default(TextFieldSize textFieldSize, LayoutDirection layoutDirection, Density density, TextStyle textStyle, int i) {
        if ((i & 1) != 0) {
            layoutDirection = textFieldSize.layoutDirection;
        }
        LayoutDirection layoutDirection2 = layoutDirection;
        if ((i & 2) != 0) {
            density = textFieldSize.density;
        }
        Density density2 = density;
        FontFamily.Resolver resolver = textFieldSize.fontFamilyResolver;
        if ((i & 8) != 0) {
            textStyle = textFieldSize.resolvedStyle;
        }
        textFieldSize.update(layoutDirection2, density2, resolver, textStyle, textFieldSize.typeface);
    }

    /* renamed from: cachedMinSizeOrComputeMinSize-YEO4UFw, reason: not valid java name */
    public final long m778cachedMinSizeOrComputeMinSizeYEO4UFw(Object obj) {
        updateTypeface(obj);
        if (getDirty()) {
            this.minSize = m779computeMinSizeYEO4UFw(this.fontFamilyResolver);
            setDirty(false);
        }
        return this.minSize;
    }

    /* renamed from: computeMinSize-YEO4UFw, reason: not valid java name */
    public final long m779computeMinSizeYEO4UFw(FontFamily.Resolver resolver) {
        return TextFieldDelegateKt.computeSizeForDefaultText(this.resolvedStyle, this.density, resolver, TextFieldDelegateKt.EmptyTextReplacement, 1);
    }

    public final Density getDensity() {
        return this.density;
    }

    public final FontFamily.Resolver getFontFamilyResolver() {
        return this.fontFamilyResolver;
    }

    public final LayoutDirection getLayoutDirection() {
        return this.layoutDirection;
    }

    public final TextStyle getResolvedStyle() {
        return this.resolvedStyle;
    }

    public final Object getTypeface() {
        return this.typeface;
    }

    public final void setDensity(Density density) {
        this.density = density;
    }

    public final void setFontFamilyResolver(FontFamily.Resolver resolver) {
        this.fontFamilyResolver = resolver;
    }

    public final void setLayoutDirection(LayoutDirection layoutDirection) {
        this.layoutDirection = layoutDirection;
    }

    public final void setResolvedStyle(TextStyle textStyle) {
        this.resolvedStyle = textStyle;
    }

    public final void setTypeface(Object obj) {
        this.typeface = obj;
    }

    public final void update(LayoutDirection layoutDirection, Density density, FontFamily.Resolver resolver, TextStyle textStyle, Object obj) {
        if (layoutDirection == this.layoutDirection && Intrinsics.areEqual(density, this.density) && Intrinsics.areEqual(resolver, this.fontFamilyResolver) && Intrinsics.areEqual(textStyle, this.resolvedStyle)) {
            updateTypeface(obj);
            return;
        }
        this.layoutDirection = layoutDirection;
        this.density = density;
        this.fontFamilyResolver = resolver;
        this.resolvedStyle = textStyle;
        setDirty(true);
    }

    public final void updateTypeface(Object obj) {
        if (Intrinsics.areEqual(obj, this.typeface)) {
            return;
        }
        this.typeface = obj;
        setDirty(true);
    }
}
