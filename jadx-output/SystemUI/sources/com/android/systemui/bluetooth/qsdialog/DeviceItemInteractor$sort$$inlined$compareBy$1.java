package com.android.systemui.bluetooth.qsdialog;

import java.util.Comparator;
import java.util.List;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceItemInteractor$sort$$inlined$compareBy$1 implements Comparator {
    public /* synthetic */ List $displayPriority$inlined;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(this.$displayPriority$inlined.indexOf(((DeviceItem) obj).getType())), Integer.valueOf(this.$displayPriority$inlined.indexOf(((DeviceItem) obj2).getType())));
    }
}
