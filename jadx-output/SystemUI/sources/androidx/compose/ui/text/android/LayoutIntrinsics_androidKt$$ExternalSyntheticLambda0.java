package androidx.compose.ui.text.android;

import java.util.Comparator;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LayoutIntrinsics_androidKt$$ExternalSyntheticLambda0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        IntRange intRange = (IntRange) obj;
        IntRange intRange2 = (IntRange) obj2;
        return (intRange.getLast() - intRange.getFirst()) - (intRange2.getLast() - intRange2.getFirst());
    }
}
