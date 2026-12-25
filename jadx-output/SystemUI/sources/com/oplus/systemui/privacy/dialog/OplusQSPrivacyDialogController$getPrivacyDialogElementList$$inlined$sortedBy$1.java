package com.oplus.systemui.privacy.dialog;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSPrivacyDialogController$getPrivacyDialogElementList$$inlined$sortedBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((QSPrivacyDialogElement) obj).getPackageName(), ((QSPrivacyDialogElement) obj2).getPackageName());
    }
}
