package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.domain.model.CommunalContentModel;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalInteractor$ongoingContent$1$invokeSuspend$$inlined$sortByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((CommunalContentModel.Ongoing) obj2).getCreatedTimestampMillis()), Long.valueOf(((CommunalContentModel.Ongoing) obj).getCreatedTimestampMillis()));
    }
}
