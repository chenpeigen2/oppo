package androidx.compose.ui.text.platform;

import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.Typeface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface AndroidTypeface extends Typeface {
    @Override // androidx.compose.ui.text.font.Typeface
    /* synthetic */ FontFamily getFontFamily();

    /* renamed from: getNativeTypeface-PYhJU0U */
    android.graphics.Typeface mo4364getNativeTypefacePYhJU0U(FontWeight fontWeight, int i, int i2);
}
