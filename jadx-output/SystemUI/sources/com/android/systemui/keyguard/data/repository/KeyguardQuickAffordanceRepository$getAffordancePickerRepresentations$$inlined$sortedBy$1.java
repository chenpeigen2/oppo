package com.android.systemui.keyguard.data.repository;

import com.android.systemui.keyguard.shared.model.KeyguardQuickAffordancePickerRepresentation;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardQuickAffordanceRepository$getAffordancePickerRepresentations$$inlined$sortedBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((KeyguardQuickAffordancePickerRepresentation) obj).getName(), ((KeyguardQuickAffordancePickerRepresentation) obj2).getName());
    }
}
