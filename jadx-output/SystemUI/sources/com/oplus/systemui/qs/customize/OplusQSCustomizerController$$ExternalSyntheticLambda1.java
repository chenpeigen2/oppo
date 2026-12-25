package com.oplus.systemui.qs.customize;

import android.view.View;
import android.widget.AdapterView;
import com.android.systemui.DependencyEx;
import com.android.systemui.plugins.qs.QSTileQueryHelper;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSCustomizerController$$ExternalSyntheticLambda1 implements AdapterView.OnItemClickListener {
    public /* synthetic */ OplusQSCustomizerController f$0;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        OplusQSCustomizerController oplusQSCustomizerController = this.f$0;
        oplusQSCustomizerController.mCustomizerToolbar.dismissPopupWindow();
        ((OplusQSCustomizer) oplusQSCustomizerController.mView).initAdapter();
        LogUtil.i(LogUtil.TAG_QS, "OplusQSCustomizerController", "reset OplusQSCustomizer");
        OplusTileAdapter oplusTileAdapter = oplusQSCustomizerController.mTileAdapterTop;
        OplusTileAdapter oplusTileAdapter2 = oplusQSCustomizerController.mTileAdapterHighLight;
        OplusQuickSettingsEx oplusQuickSettingsEx = (OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class);
        List<String> arrayList = new ArrayList<>();
        if (oplusQuickSettingsEx != null) {
            arrayList = oplusQuickSettingsEx.getQsTileHostHelperEx().getDefaultTileSpecs(oplusQSCustomizerController.getContext());
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(oplusTileAdapter2.getCurrentSpecs());
        arrayList2.addAll(oplusTileAdapter.getCurrentSpecs());
        oplusQSCustomizerController.mQsTileHost.changeTilesByUser(arrayList2, arrayList);
        List<String> listSubList = arrayList.subList(0, 2);
        List<String> listSubList2 = arrayList.subList(2, arrayList.size());
        oplusTileAdapter2.resetTileSpecs(listSubList);
        oplusTileAdapter.resetTileSpecs(listSubList2);
        List<QSTileQueryHelper.OplusTileInfo> allTiles = oplusQSCustomizerController.mTileQueryHelper.getAllTiles();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (String str : arrayList) {
            Iterator<QSTileQueryHelper.OplusTileInfo> it = allTiles.iterator();
            while (true) {
                if (it.hasNext()) {
                    QSTileQueryHelper.OplusTileInfo next = it.next();
                    if (str.equals(next.getSpec())) {
                        arrayList3.add(next);
                        break;
                    }
                }
            }
        }
        for (QSTileQueryHelper.OplusTileInfo oplusTileInfo : allTiles) {
            if (!arrayList.contains(oplusTileInfo.getSpec())) {
                arrayList4.add(oplusTileInfo);
            }
        }
        ((OplusQSCustomizer) oplusQSCustomizerController.mView).onCurrentTilesChanged(arrayList3);
        ((OplusQSCustomizer) oplusQSCustomizerController.mView).onStockTilesChanged(arrayList4);
        QsStatisticUtil.collectEditTitleTypeEvent(oplusQSCustomizerController.getContext(), "edit_tile_reset");
    }
}
