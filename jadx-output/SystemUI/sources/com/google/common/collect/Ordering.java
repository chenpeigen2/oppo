package com.google.common.collect;

import androidx.media3.common.text.CueGroup$$ExternalSyntheticLambda0;
import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class Ordering implements Comparator {
    public static Ordering natural() {
        return NaturalOrdering.INSTANCE;
    }

    public final Ordering onResultOf(CueGroup$$ExternalSyntheticLambda0 cueGroup$$ExternalSyntheticLambda0) {
        return new ByFunctionOrdering(cueGroup$$ExternalSyntheticLambda0, this);
    }
}
