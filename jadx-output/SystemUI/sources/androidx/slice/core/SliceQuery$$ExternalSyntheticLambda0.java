package androidx.slice.core;

import androidx.slice.SliceItem;
import androidx.slice.core.SliceQuery;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliceQuery$$ExternalSyntheticLambda0 implements SliceQuery.Filter {
    public /* synthetic */ String[] f$1;

    @Override // androidx.slice.core.SliceQuery.Filter
    public final boolean filter(SliceItem sliceItem) {
        return SliceQuery.checkFormat(sliceItem, "slice") && SliceQuery.hasHints(sliceItem, this.f$1);
    }
}
