package com.android.systemui.volume.panel.ui.layout;

import com.android.systemui.volume.panel.ui.viewmodel.ComponentState;
import java.util.Comparator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DefaultComponentsLayoutManager$layout$$inlined$sortedBy$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultComponentsLayoutManager this$0;

    public /* synthetic */ DefaultComponentsLayoutManager$layout$$inlined$sortedBy$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(CollectionsKt___CollectionsKt.indexOf(this.this$0.headerComponents, ((ComponentState) obj).getKey())), Integer.valueOf(CollectionsKt___CollectionsKt.indexOf(this.this$0.headerComponents, ((ComponentState) obj2).getKey())));
            default:
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(CollectionsKt___CollectionsKt.indexOf(this.this$0.footerComponents, ((ComponentState) obj).getKey())), Integer.valueOf(CollectionsKt___CollectionsKt.indexOf(this.this$0.footerComponents, ((ComponentState) obj2).getKey())));
        }
    }
}
