package com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel;

import com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DynamicIconSetViewModel$selectActiveModel$$inlined$compareBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((DynamicIconModel) obj).getPriority()), Integer.valueOf(((DynamicIconModel) obj2).getPriority()));
    }
}
