package com.oplus.systemui.statusbar.phone.policy;

import com.android.systemui.Dumpable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IconBlockPolicy extends Dumpable {
    default List<String> getBlockList() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
