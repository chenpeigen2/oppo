package com.android.systemui.notifications.intelligence.rules.ui.composable;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditScreenKt$EditScreen$lambda$2$lambda$1$$inlined$sortedBy$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 $sortKey$inlined;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
        }
        return ComparisonsKt__ComparisonsKt.compareValues((String) this.$sortKey$inlined.invoke(obj), (String) this.$sortKey$inlined.invoke(obj2));
    }
}
