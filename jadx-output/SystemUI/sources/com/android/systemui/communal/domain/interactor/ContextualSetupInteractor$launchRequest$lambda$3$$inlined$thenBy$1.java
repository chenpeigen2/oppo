package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.domain.definition.ContextualSetupDefinition;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ContextualSetupInteractor$launchRequest$lambda$3$$inlined$thenBy$1 implements Comparator {
    public /* synthetic */ ContextualSetupInteractor$launchRequest$lambda$3$$inlined$compareByDescending$1 $this_thenBy;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.$this_thenBy.compare(obj, obj2);
        return iCompare != 0 ? iCompare : ComparisonsKt__ComparisonsKt.compareValues(((ContextualSetupDefinition) obj).getId(), ((ContextualSetupDefinition) obj2).getId());
    }
}
