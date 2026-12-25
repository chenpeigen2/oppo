package androidx.compose.ui.text.input;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class EditingBufferKt {
    /* renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m4301updateRangeAfterDeletepWDy79M(long j, long j2) {
        int iM4216getLengthimpl;
        int iM4218getMinimpl = TextRange.m4218getMinimpl(j);
        int iM4217getMaximpl = TextRange.m4217getMaximpl(j);
        if ((TextRange.m4218getMinimpl(j2) < TextRange.m4217getMaximpl(j)) && (TextRange.m4218getMinimpl(j) < TextRange.m4217getMaximpl(j2))) {
            if (TextRange.m4212contains5zctL8(j2, j)) {
                iM4218getMinimpl = TextRange.m4218getMinimpl(j2);
                iM4217getMaximpl = iM4218getMinimpl;
            } else {
                if (TextRange.m4212contains5zctL8(j, j2)) {
                    iM4216getLengthimpl = TextRange.m4216getLengthimpl(j2);
                } else {
                    int iM4218getMinimpl2 = TextRange.m4218getMinimpl(j2);
                    if (iM4218getMinimpl >= TextRange.m4217getMaximpl(j2) || iM4218getMinimpl2 > iM4218getMinimpl) {
                        iM4217getMaximpl = TextRange.m4218getMinimpl(j2);
                    } else {
                        iM4218getMinimpl = TextRange.m4218getMinimpl(j2);
                        iM4216getLengthimpl = TextRange.m4216getLengthimpl(j2);
                    }
                }
                iM4217getMaximpl -= iM4216getLengthimpl;
            }
        } else if (iM4217getMaximpl > TextRange.m4218getMinimpl(j2)) {
            iM4218getMinimpl -= TextRange.m4216getLengthimpl(j2);
            iM4216getLengthimpl = TextRange.m4216getLengthimpl(j2);
            iM4217getMaximpl -= iM4216getLengthimpl;
        }
        return TextRangeKt.TextRange(iM4218getMinimpl, iM4217getMaximpl);
    }
}
