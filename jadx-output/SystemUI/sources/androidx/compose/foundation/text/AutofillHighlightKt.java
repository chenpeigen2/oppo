package androidx.compose.foundation.text;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import kotlin.Deprecated;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AutofillHighlightKt {
    private static final ProvidableCompositionLocal<Brush> LocalAutofillHighlightBrush = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new AutofillHighlightKt$$ExternalSyntheticLambda0());
    private static final ProvidableCompositionLocal<Color> LocalAutofillHighlightColor = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), AutofillHighlightKt$LocalAutofillHighlightColor$1.INSTANCE);

    public static final ProvidableCompositionLocal<Brush> getLocalAutofillHighlightBrush() {
        return LocalAutofillHighlightBrush;
    }

    public static final ProvidableCompositionLocal<Color> getLocalAutofillHighlightColor() {
        return LocalAutofillHighlightColor;
    }

    @Deprecated
    public static /* synthetic */ void getLocalAutofillHighlightColor$annotations() {
    }

    /* renamed from: resolveAutofillHighlight-WkMS-hQ, reason: not valid java name */
    public static final Brush m675resolveAutofillHighlightWkMShQ(Brush brush, long j, long j2) {
        Color.Companion companion = Color.Companion;
        return !ULong.m10838equalsimpl0(j, j2) ? new SolidColor(j) : brush;
    }
}
