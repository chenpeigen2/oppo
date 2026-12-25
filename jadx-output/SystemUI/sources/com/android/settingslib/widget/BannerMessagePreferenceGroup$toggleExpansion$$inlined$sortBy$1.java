package com.android.settingslib.widget;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BannerMessagePreferenceGroup$toggleExpansion$$inlined$sortBy$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BannerMessagePreferenceGroup$toggleExpansion$$inlined$sortBy$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
        }
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((BannerMessagePreference) obj).getOrder()), Integer.valueOf(((BannerMessagePreference) obj2).getOrder()));
    }
}
