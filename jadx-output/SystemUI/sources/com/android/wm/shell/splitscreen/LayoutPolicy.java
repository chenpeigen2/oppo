package com.android.wm.shell.splitscreen;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LayoutPolicy {
    private final int getMinWidth(LayoutNode layoutNode) {
        return 0;
    }

    private final boolean isLargeScreenDevice() {
        return true;
    }

    private final boolean isThreeQuarterSplitEnabled() {
        return true;
    }

    public final List<Float> getAvailableSnapPoints(LayoutNode layoutNode, LayoutNode layoutNode2) {
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.5f));
        if (isLargeScreenDevice()) {
            listMutableListOf.add(Float.valueOf(0.3f));
            listMutableListOf.add(Float.valueOf(0.7f));
        }
        if (isThreeQuarterSplitEnabled()) {
            listMutableListOf.add(Float.valueOf(0.75f));
            listMutableListOf.add(Float.valueOf(0.25f));
        }
        int minWidth = getMinWidth(layoutNode) + getMinWidth(layoutNode2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMutableListOf) {
            float fFloatValue = ((Number) obj).floatValue();
            float f = minWidth;
            float f2 = (1.0f - fFloatValue) * f;
            if (f * fFloatValue >= getMinWidth(layoutNode) && f2 >= getMinWidth(layoutNode2)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
