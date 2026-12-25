package com.android.systemui.privacy;

import com.android.systemui.privacy.PrivacyDialogDelegate;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyDialogController$filterAndSelect$lambda$6$$inlined$sortedByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((PrivacyDialogDelegate.PrivacyElement) obj2).getLastActiveTimestamp()), Long.valueOf(((PrivacyDialogDelegate.PrivacyElement) obj).getLastActiveTimestamp()));
    }
}
