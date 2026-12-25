package com.oplus.systemui.separate;

import com.android.systemui.privacy.PrivacyDialogDelegate;
import com.android.systemui.privacy.PrivacyItem;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusSeparateQSPrivacyManager$filterAndSelect$lambda$9$$inlined$sortedByDescending$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((PrivacyDialogDelegate.PrivacyElement) obj2).getLastActiveTimestamp()), Long.valueOf(((PrivacyDialogDelegate.PrivacyElement) obj).getLastActiveTimestamp()));
            default:
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((PrivacyItem) obj).getPrivacyType().ordinal()), Integer.valueOf(((PrivacyItem) obj2).getPrivacyType().ordinal()));
        }
    }
}
