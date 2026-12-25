package com.oplus.systemui.qs.base.widget.recyclerview;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Map;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EmptyPlaceHolderHandler$progressProperty$1$setValue$4 implements Predicate {
    public static final EmptyPlaceHolderHandler$progressProperty$1$setValue$4 INSTANCE = new EmptyPlaceHolderHandler$progressProperty$1$setValue$4();

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        boolean temporary = ((EmptyCell) entry.getValue()).getTemporary();
        if (temporary && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "EmptyPlaceHolderHandler-->".concat("[progressProperty.setValue] remove emptyCell " + ((EmptyCell) entry.getValue()).getLoc()));
        }
        return temporary;
    }
}
