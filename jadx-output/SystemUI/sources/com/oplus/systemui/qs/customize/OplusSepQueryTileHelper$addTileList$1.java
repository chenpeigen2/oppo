package com.oplus.systemui.qs.customize;

import android.util.Log;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.external.CustomTile;
import com.oplus.systemui.qs.customize.OplusSepQueryTileHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSepQueryTileHelper$addTileList$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $tilesToAdd;
    public /* synthetic */ OplusSepQueryTileHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                for (QSTile qSTile : (List) this.$tilesToAdd) {
                    OplusSepQueryTileHelper oplusSepQueryTileHelper = this.this$0;
                    OplusSepQueryTileHelper.Companion companion = OplusSepQueryTileHelper.Companion;
                    QSTile.State stateCopy = qSTile.getState().copy();
                    stateCopy.label = qSTile.getTileLabel();
                    stateCopy.state = 1;
                    if (qSTile instanceof CustomTile) {
                        stateCopy.iconSupplier = ((CustomTile) qSTile).getTileIconSupplier();
                    } else {
                        stateCopy.icon = qSTile.getDefaultIcon();
                    }
                    oplusSepQueryTileHelper.addTile(qSTile.getTileSpec(), null, stateCopy, true, false);
                    qSTile.destroy();
                }
                break;
            default:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "OplusSepQueryTileHelper-->addCurrentTiles bg start ");
                }
                ArrayList arrayList = (ArrayList) this.$tilesToAdd;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    QSTile qSTile2 = (QSTile) obj;
                    QSTile.State stateCopy2 = qSTile2.getState().copy();
                    stateCopy2.state = 1;
                    if (qSTile2 instanceof CustomTile) {
                        CustomTile customTile = (CustomTile) qSTile2;
                        stateCopy2.label = customTile.getQsTile().getLabel();
                        stateCopy2.iconSupplier = customTile.getTileIconSupplier();
                    } else {
                        stateCopy2.label = qSTile2.getTileLabel();
                        stateCopy2.icon = qSTile2.getDefaultIcon();
                    }
                    OplusSepQueryTileHelper oplusSepQueryTileHelper2 = this.this$0;
                    String tileSpec = qSTile2.getTileSpec();
                    OplusSepQueryTileHelper.Companion companion2 = OplusSepQueryTileHelper.Companion;
                    oplusSepQueryTileHelper2.addTile(tileSpec, null, stateCopy2, true, true);
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "OplusSepQueryTileHelper-->addCurrentTiles bg end ");
                    break;
                }
                break;
        }
    }
}
