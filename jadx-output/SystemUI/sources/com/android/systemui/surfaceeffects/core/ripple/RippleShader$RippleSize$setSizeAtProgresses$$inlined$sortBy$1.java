package com.android.systemui.surfaceeffects.core.ripple;

import com.android.systemui.surfaceeffects.core.ripple.RippleShader;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RippleShader$RippleSize$setSizeAtProgresses$$inlined$sortBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((RippleShader.SizeAtProgress) obj).getT()), Float.valueOf(((RippleShader.SizeAtProgress) obj2).getT()));
    }
}
