package com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMobileIconsViewModelExImpl$buildOrderedStackedIds$$inlined$sortedByDescending$1 implements Comparator {
    public /* synthetic */ Integer $primarySubId$inlined;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        Integer num = this.$primarySubId$inlined;
        boolean z = false;
        Boolean boolValueOf = Boolean.valueOf(num != null && iIntValue == num.intValue());
        int iIntValue2 = ((Number) obj).intValue();
        Integer num2 = this.$primarySubId$inlined;
        if (num2 != null && iIntValue2 == num2.intValue()) {
            z = true;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(z));
    }
}
