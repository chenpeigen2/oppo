package com.oplus.systemui.qs.utils;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.Context;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.core.view.DisplayShapeCompat$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.QSHost;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplus.systemui.qs.tiles.AliPayTile;
import com.oplus.systemui.qs.tiles.AliScanTile;
import com.oplus.systemui.qs.tiles.CalculatorTile;
import com.oplus.systemui.qs.tiles.ScreenshotTile;
import com.oplus.systemui.qs.tiles.SuperPowerSaveModeTile;
import com.oplus.systemui.qs.tiles.WeChatScanTile;
import com.oplusos.systemui.common.statistic.AbsDailyStatisticProxy;
import com.oplusos.systemui.qs.tiles.WeChatPayTile;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import com.oplusos.systemui.qs.util.TileInfoData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QsSeparateDailyStatisticProxy extends AbsDailyStatisticProxy {
    public static final Companion Companion = new Companion();
    private final QSHost qsHost;
    private final List<String> entryTile = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{AliPayTile.TILE_SPEC, AliScanTile.TILE_SPEC, CalculatorTile.TILE_SPEC, "clear", "lockscreen", ScreenshotTile.TILE_SPEC, SuperPowerSaveModeTile.TILE_SPEC, WeChatScanTile.TILE_SPEC, WeChatPayTile.TILE_SPEC, "QRCodeScanner"});
    private final TileInfoData tileInfo = QsStatisticUtil.getTileInfoData();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public QsSeparateDailyStatisticProxy(QSHost qSHost) {
        this.qsHost = qSHost;
    }

    public final String getTilesSpec(List list, List list2, boolean z) {
        QSTile.State state;
        QsSeparateDailyStatisticProxy qsSeparateDailyStatisticProxy = this;
        int qsTilesRows = qsSeparateDailyStatisticProxy.tileInfo.getQsTilesRows();
        int qsTilesColumns = qsSeparateDailyStatisticProxy.tileInfo.getQsTilesColumns();
        if (list.size() != list2.size() || qsTilesRows == 0 || qsTilesColumns == 0) {
            return "";
        }
        int i = qsTilesRows * qsTilesColumns;
        String str = z ? "2,1" : "1,1";
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            String strM = (String) obj;
            QSTile qSTile = (QSTile) CollectionsKt___CollectionsKt.getOrNull(list2, i2);
            int i4 = (qSTile == null || (state = qSTile.getState()) == null) ? 0 : state.state;
            if (qsSeparateDailyStatisticProxy.entryTile.contains(strM)) {
                if (i4 == 0) {
                    i4 = 3;
                } else if (i4 == 1) {
                    i4 = 4;
                }
            }
            if (StringsKt__StringsKt.contains((CharSequence) strM, (CharSequence) "custom(", false)) {
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default(strM, '.');
                int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default(strM, ')');
                String strSubstring = (iLastIndexOf$default == -1 || iLastIndexOf$default2 == -1) ? "" : strM.substring(iLastIndexOf$default + 1, iLastIndexOf$default2);
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strM, '(', 0, false, 6);
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strM, '/', 0, false, 6);
                strM = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(SeparateQSStatisicUtil.getPackageNameHash((iIndexOf$default2 == -1 || iIndexOf$default == -1) ? "" : strM.substring(iIndexOf$default + 1, iIndexOf$default2)), UserA11yQsShortcutsRepository.SETTING_SEPARATOR, strSubstring);
            }
            int i5 = i2 / i;
            int i6 = i2 % i;
            StringBuilder sb = new StringBuilder();
            sb.append(strM);
            sb.append("-(");
            sb.append(str);
            sb.append(")-(");
            sb.append(i5);
            DisplayShapeCompat$$ExternalSyntheticOutline0.m(i6 % qsTilesColumns, i6 / qsTilesColumns, ",", ",", sb);
            sb.append(")-");
            sb.append(i4);
            arrayList.add(sb.toString());
            qsSeparateDailyStatisticProxy = this;
            i2 = i3;
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, ";", null, null, null, 62);
    }

    @Override // com.oplusos.systemui.common.statistic.AbsDailyStatisticProxy
    public void onStatistic(Context context) {
        int qsTilesColumns = this.tileInfo.getQsTilesColumns() * this.tileInfo.getQsTilesRows();
        if (QsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS() || qsTilesColumns <= 0) {
            return;
        }
        List<String> specs = this.qsHost.getSpecs();
        if (specs == null) {
            specs = CollectionsKt__CollectionsKt.emptyList();
        }
        List tiles = this.qsHost.getTiles();
        if (tiles == null) {
            tiles = CollectionsKt__CollectionsKt.emptyList();
        }
        int iCoerceIn = RangesKt___RangesKt.coerceIn(2, 0, Math.min(specs.size(), tiles.size()));
        int size = specs.size();
        TileInfoData tileInfoData = this.tileInfo;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("tilesSize:", size + 1, iCoerceIn + 1, "  A:", "  B:");
        sbM.append(size - iCoerceIn);
        tileInfoData.setQsTilesCount(sbM.toString());
        tileInfoData.setQsTilesDotsCount(SeparateQSStatisicUtil.getSeparateTileInfoData().getQsTilesDotsCount());
        List<String> list = specs;
        List listTake = CollectionsKt___CollectionsKt.take(list, iCoerceIn);
        List listDrop = CollectionsKt___CollectionsKt.drop(list, iCoerceIn);
        Collection<QSTile> collection = tiles;
        List listTake2 = CollectionsKt___CollectionsKt.take(collection, iCoerceIn);
        List listDrop2 = CollectionsKt___CollectionsKt.drop(collection, iCoerceIn);
        String tilesSpec = getTilesSpec(listTake, listTake2, true);
        String strM = ListPopupWindow$$ExternalSyntheticOutline0.m(SeparateQSStatisicUtil.getAutoBrightnessStatisticState(context), "innerFake_brightness_volume-(2,2)-(0,0,1)-");
        String tilesSpec2 = getTilesSpec(listDrop, listDrop2, false);
        if (tilesSpec.length() <= 0) {
            tilesSpec = null;
        }
        if (tilesSpec2.length() <= 0) {
            tilesSpec2 = null;
        }
        this.tileInfo.setQsTilesSpec(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new String[]{tilesSpec, strM, tilesSpec2}), ";", null, null, null, 62));
        QsStatisticUtil.uploadQsPersonalizedEditStatisticsEvent(context);
    }
}
