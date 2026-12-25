package com.oplus.posteffect.agsl;

import com.oplus.posteffect.agsl.effects.IShaderEffect;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BlurDrawableShaderBaseStringKt$buildShaderString$$inlined$sortedBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((IShaderEffect) obj).getOrder()), Integer.valueOf(((IShaderEffect) obj2).getOrder()));
    }
}
