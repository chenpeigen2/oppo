package com.android.systemui.statusbar.policy;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PolicyObserver {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface IconBlockCallback {
        void onChanged(List<String> list);
    }

    public void addCallback(IconBlockCallback iconBlockCallback) {
    }

    public List<String> getBlockList() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public void removeCallback(IconBlockCallback iconBlockCallback) {
    }
}
