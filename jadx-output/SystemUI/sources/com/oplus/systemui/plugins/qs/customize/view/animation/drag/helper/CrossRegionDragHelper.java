package com.oplus.systemui.plugins.qs.customize.view.animation.drag.helper;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.plugins.qs.customize.view.EditTileAdapter;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.data.OutputDragData;
import com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget;
import com.oplus.systemui.qs.base.widget.recyclerview.StaggeredPagerLayoutManager;
import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.viewholder.GridData;
import java.util.List;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CrossRegionDragHelper {
    public static final CrossRegionDragHelper INSTANCE = new CrossRegionDragHelper();
    private static final SpanSize ONE_X_ONE = SpanCache.INSTANCE.spanSize(1, 1);
    private static final String TAG = "CrossRegionDragHelper";

    public static final Pair<Loc, GridData> getDataFromDragLocation(RecyclerView recyclerView, StaggeredPagerLayoutManager staggeredPagerLayoutManager, OutputDragData outputDragData, float f, float f2) {
        INSTANCE.getClass();
        View viewFindChildViewUnder = recyclerView.findChildViewUnder((f + (outputDragData.getDragViewWidth() / 2)) - recyclerView.getLeft(), (f2 + (outputDragData.getDragViewHeight() / 2)) - recyclerView.getTop());
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "CrossRegionDragHelper-->".concat("getIndexFromDragLocation recyclerView= " + recyclerView + ",childView: " + viewFindChildViewUnder + ", dragData: " + outputDragData));
        }
        int childAdapterPosition = viewFindChildViewUnder != null ? recyclerView.getChildAdapterPosition(viewFindChildViewUnder) : -1;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        EditTileAdapter editTileAdapter = adapter instanceof EditTileAdapter ? (EditTileAdapter) adapter : null;
        List<Object> dataList = editTileAdapter != null ? editTileAdapter.getDataList() : null;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "CrossRegionDragHelper-->".concat("index: " + childAdapterPosition + ", dataList: " + dataList));
        }
        if (dataList == null || childAdapterPosition < 0 || childAdapterPosition >= dataList.size()) {
            return null;
        }
        return new Pair<>(staggeredPagerLayoutManager.getLayoutConfig().getSpecifyLoc().get(childAdapterPosition), dataList.get(childAdapterPosition));
    }

    public static final boolean isLegalSizeForTarget(GridData gridData, IntentTarget intentTarget) {
        if (intentTarget == IntentTarget.PERSONAL_LIST) {
            return true;
        }
        if (intentTarget == IntentTarget.OTHER_LIST) {
            return gridData.getAllValidSize().contains(ONE_X_ONE);
        }
        return false;
    }
}
