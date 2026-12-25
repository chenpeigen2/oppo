package com.oplus.systemui.plugins.qs.customize.viewmodel;

import android.util.Log;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.QsPanelPlugin;
import com.oplus.systemui.plugins.qs.customize.data.SepTileType;
import com.oplus.systemui.plugins.qs.customize.data.model.TileTypeConfig;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.BrightnessVolumeViewModel;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.MediaViewModel;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.TileViewModel;
import com.oplus.systemui.plugins.qs.customize.viewmodel.model.GridDataCache;
import com.oplus.systemui.plugins.qs.customize.viewmodel.model.QSTileAndConfig;
import com.oplus.systemui.plugins.qs.customize.viewmodel.model.TileUiType;
import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.LocCache;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.viewholder.GridData;
import com.oplusos.systemui.common.viewholder.GridViewHolderKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TileDataViewModelMapper {
    private static final String BRIGHTNESS_VOLUME_SPEC = "innerFake_brightness_volume";
    public static final Companion Companion = new Companion();
    private static final String MEDIA_SPEC = "innerFake_media";
    private static final String RINGERMODE_SPEC = "ringermode";
    private static final String TAG = "TileDataViewModelMapper";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public final Object convertTileConfigToViewModel(QSTileAndConfig qSTileAndConfig, List<TileTypeConfig> list) {
            String tileSpec = qSTileAndConfig.getUiConfig().getTileSpec();
            int iHashCode = tileSpec.hashCode();
            if (iHashCode != -1999972780) {
                if (iHashCode != -1480077968) {
                    if (iHashCode == 1105097290 && tileSpec.equals("innerFake_device")) {
                        return null;
                    }
                } else if (tileSpec.equals("innerFake_media")) {
                    return MediaViewModel.INSTANCE;
                }
            } else if (tileSpec.equals("innerFake_brightness_volume")) {
                return BrightnessVolumeViewModel.INSTANCE;
            }
            QSTile qsTile = qSTileAndConfig.getQsTile();
            if (qsTile == null) {
                return null;
            }
            return GridDataCache.INSTANCE.tileViewModel(qsTile, true, SepTileType.OTHERS, qsTile.getTileSpec(), tileSpec.equals("ringermode") ? TileUiType.THREE_STAGE : TileUiType.DEFAULT);
        }

        public final String getSpecFromGridData(GridData gridData) {
            Object data = gridData.getData();
            if (data instanceof TileViewModel) {
                return ((TileViewModel) data).getSpec();
            }
            if (data instanceof MediaViewModel) {
                return "innerFake_media";
            }
            if (data instanceof BrightnessVolumeViewModel) {
                return "innerFake_brightness_volume";
            }
            if (data instanceof QsPanelPlugin) {
                return ((QsPanelPlugin) data).getSpec();
            }
            LogUtil.e$default(LogUtil.TAG_QS, TileDataViewModelMapper.TAG, "getSpecFromGridData cannot get valid spec string", null, 8);
            return "";
        }

        public final int getStateFromGridData(GridData gridData) {
            Object data = gridData.getData();
            if (!(data instanceof TileViewModel)) {
                return 0;
            }
            TileViewModel tileViewModel = (TileViewModel) data;
            return tileViewModel.getUiType() == TileUiType.THREE_STAGE ? tileViewModel.getQsTile().getState().threeStageMode : tileViewModel.getQsTile().getState().state;
        }
    }

    public Pair<List<GridData>, List<Loc>> map(Pair<? extends List<QSTileAndConfig>, ? extends List<TileTypeConfig>> pair) {
        List<QSTileAndConfig> first = pair.getFirst();
        ArrayList arrayList = new ArrayList();
        for (Object obj : first) {
            if (((QSTileAndConfig) obj).getQsTile() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            QSTileAndConfig qSTileAndConfig = (QSTileAndConfig) obj2;
            arrayList2.add(GridDataCache.INSTANCE.gridData(GridViewHolderKt.toUniqueLong(qSTileAndConfig.getUiConfig().getTileSpec()), qSTileAndConfig.getUiConfig().getSize(), Companion.convertTileConfigToViewModel(qSTileAndConfig, pair.getSecond()), qSTileAndConfig.getUiConfig().getSupportSizes(), true));
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList.get(i3);
            i3++;
            arrayList3.add(((QSTileAndConfig) obj3).getUiConfig().getLocation());
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        while (i < size3) {
            Object obj4 = arrayList3.get(i);
            i++;
            if (!Intrinsics.areEqual((Loc) obj4, LocCache.INSTANCE.getINVALID_LOC())) {
                arrayList4.add(obj4);
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TileDataViewModelMapper-->".concat("[map] allValidLoc=" + arrayList4));
        }
        return new Pair<>(arrayList2, arrayList4);
    }
}
