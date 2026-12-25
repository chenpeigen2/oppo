package com.android.systemui.biometrics;

import com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus;
import java.util.Iterator;
import kotlin.collections.Grouping;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FaceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$$inlined$groupingBy$1 implements Grouping {
    public /* synthetic */ Iterable $this_groupingBy;

    @Override // kotlin.collections.Grouping
    public final Object keyOf(Object obj) {
        return Integer.valueOf(((HelpFaceAuthenticationStatus) obj).getMsgId());
    }

    @Override // kotlin.collections.Grouping
    public final Iterator sourceIterator() {
        return this.$this_groupingBy.iterator();
    }
}
