package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.input.internal.IndexTransformationType;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.WedgeAffinity;
import androidx.compose.ui.text.TextRange;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextPreparedSelectionKt {
    public static final long calculateNextCursorPositionAndWedgeAffinity(int i, int i2, TransformedTextFieldState transformedTextFieldState) {
        if (i == -1) {
            return (i2 << 32) | 4294967295L;
        }
        boolean z = i > i2;
        long jM884mapFromTransformedjx7JFs = transformedTextFieldState.m884mapFromTransformedjx7JFs(i);
        long jM886mapToTransformedGEjPoXI = transformedTextFieldState.m886mapToTransformedGEjPoXI(jM884mapFromTransformedjx7JFs);
        int iOrdinal = ((TextRange.m4215getCollapsedimpl(jM884mapFromTransformedjx7JFs) && TextRange.m4215getCollapsedimpl(jM886mapToTransformedGEjPoXI)) ? IndexTransformationType.Untransformed : (TextRange.m4215getCollapsedimpl(jM884mapFromTransformedjx7JFs) || TextRange.m4215getCollapsedimpl(jM886mapToTransformedGEjPoXI)) ? (!TextRange.m4215getCollapsedimpl(jM884mapFromTransformedjx7JFs) || TextRange.m4215getCollapsedimpl(jM886mapToTransformedGEjPoXI)) ? IndexTransformationType.Deletion : IndexTransformationType.Insertion : IndexTransformationType.Replacement).ordinal();
        if (iOrdinal == 0) {
            return CursorAndWedgeAffinity.m893constructorimpl(i, z ? WedgeAffinity.Start : WedgeAffinity.End);
        }
        if (iOrdinal == 1) {
            return z ? i == ((int) (jM886mapToTransformedGEjPoXI >> 32)) ? CursorAndWedgeAffinity.m893constructorimpl(i, WedgeAffinity.Start) : CursorAndWedgeAffinity.m893constructorimpl((int) (jM886mapToTransformedGEjPoXI & 4294967295L), WedgeAffinity.End) : i == ((int) (jM886mapToTransformedGEjPoXI & 4294967295L)) ? CursorAndWedgeAffinity.m893constructorimpl(i, WedgeAffinity.End) : CursorAndWedgeAffinity.m893constructorimpl((int) (jM886mapToTransformedGEjPoXI >> 32), WedgeAffinity.Start);
        }
        if (iOrdinal == 2) {
            return z ? CursorAndWedgeAffinity.m893constructorimpl((int) (jM886mapToTransformedGEjPoXI & 4294967295L), WedgeAffinity.Start) : CursorAndWedgeAffinity.m893constructorimpl((int) (jM886mapToTransformedGEjPoXI >> 32), WedgeAffinity.End);
        }
        if (iOrdinal == 3) {
            return (i << 32) | 4294967295L;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0L;
    }
}
