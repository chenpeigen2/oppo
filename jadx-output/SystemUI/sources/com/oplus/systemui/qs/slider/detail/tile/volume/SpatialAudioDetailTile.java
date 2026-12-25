package com.oplus.systemui.qs.slider.detail.tile.volume;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Button;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.oplus.systemui.aod.controller.BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SpatialAudioDetailTile extends QsDetailTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "spatialaudio";
    private final SpatialAudioDetailTile$callback$1 callback;
    public final int clickTipsType;
    public final int detailType;
    private final EarphoneController earphoneController;
    private final String tileSpec;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SpatialAudioDetailTile(Context context, OplusQSActivityStarter oplusQSActivityStarter, EarphoneController earphoneController) {
        super(context, oplusQSActivityStarter);
        this.earphoneController = earphoneController;
        SpatialAudioDetailTile$callback$1 spatialAudioDetailTile$callback$1 = new SpatialAudioDetailTile$callback$1();
        spatialAudioDetailTile$callback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.callback = spatialAudioDetailTile$callback$1;
        this.tileSpec = TILE_SPEC;
        this.detailType = 2;
        this.clickTipsType = 2;
    }

    private final int getNextSpatialAudioType() {
        Map<String, List<Integer>> supportType;
        List<Integer> list;
        EarphoneController.ActiveDevice activeDevice = this.earphoneController.getActiveDevice();
        int iIntValue = 0;
        if (activeDevice != null && (supportType = activeDevice.getSupportType()) != null && (list = supportType.get("spatial")) != null) {
            int[] iArr = {0, 1, 2};
            ArrayList arrayList = new ArrayList();
            while (iIntValue < 3) {
                int i = iArr[iIntValue];
                if (list.contains(Integer.valueOf(i))) {
                    arrayList.add(Integer.valueOf(i));
                }
                iIntValue++;
            }
            int i2 = ((QSTile.BooleanState) getState()).threeStageMode;
            iIntValue = ((Number) arrayList.get((arrayList.indexOf(Integer.valueOf(i2)) + 1) % arrayList.size())).intValue();
            String tag = getTag();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR);
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("getNextSpatialAudioType: currentType = ", i2, iIntValue, ", nextType = ", ", types = ");
                sbM.append(arrayList);
                sbM16m.append(sbM.toString());
                Log.d("SystemUi--QuickSettings", sbM16m.toString());
            }
        }
        return iIntValue;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public int getClickTipsType() {
        return this.clickTipsType;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public int getDetailType() {
        return this.detailType;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public Intent getLongClickIntent() {
        EarphoneController.ActiveDevice activeDevice = this.earphoneController.getActiveDevice();
        if (activeDevice == null) {
            return null;
        }
        Intent intent = new Intent(EarphoneController.ACTION);
        intent.putExtra(EarphoneController.ACTIVITY_ID, "spatial");
        intent.putExtra(EarphoneController.DEVICE_ID, activeDevice.getAddress());
        intent.putExtra(EarphoneController.DEVICE_NAME, activeDevice.getName());
        return intent;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getSecondaryLabel(QSTile.State state) {
        int i = state.threeStageMode;
        return i != 1 ? i != 2 ? super.getSecondaryLabel(state) : getContext().getString(R.string.qs_spatial_audio_header) : getContext().getString(R.string.qs_spatial_audio_fixed);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getTileLabel() {
        return getContext().getString(R.string.qs_spatial_audio);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getTileSpec() {
        return this.tileSpec;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleClick(Expandable expandable) {
        int nextSpatialAudioType = getNextSpatialAudioType();
        String tag = getTag();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0.m(nextSpatialAudioType, "handleClick: nextType = ", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR));
        }
        EarphoneController earphoneController = this.earphoneController;
        earphoneController.setSpatialAudioType(earphoneController.getActiveDevice(), nextSpatialAudioType);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public final void handleSetListening(boolean z) {
        EarphoneController earphoneController = this.earphoneController;
        SpatialAudioDetailTile$callback$1 spatialAudioDetailTile$callback$1 = this.callback;
        if (z) {
            earphoneController.registerCallback(spatialAudioDetailTile$callback$1);
        } else {
            earphoneController.unregisterCallback(spatialAudioDetailTile$callback$1);
        }
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        EarphoneController.ActiveDevice activeDevice = this.earphoneController.getActiveDevice();
        int spatialAudioType = this.earphoneController.getSpatialAudioType(activeDevice != null ? activeDevice.getAddress() : null);
        String tag = getTag();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0.m(spatialAudioType, "handleUpdateState: type = ", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR));
        }
        int i = 0;
        boolean z = spatialAudioType != 0;
        booleanState.threeStageMode = spatialAudioType;
        booleanState.label = getTileLabel();
        booleanState.value = z;
        if (activeDevice != null) {
            QsColorUtil.INSTANCE.getClass();
            if (!QsColorUtil.isSuperPowerSaveState) {
                i = booleanState.value ? 2 : 1;
            }
        }
        booleanState.state = i;
        booleanState.icon = QSTileImpl.ResourceIcon.get(spatialAudioType == 0 ? R.drawable.qs_detail_tile_earphne : R.drawable.qs_detail_tile_spatial_audio_header);
        booleanState.contentDescription = booleanState.label;
        booleanState.expandedAccessibilityClassName = Button.class.getName();
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public final boolean isAvailable() {
        Map<String, List<Integer>> supportType;
        List<Integer> list;
        EarphoneController.ActiveDevice activeDevice = this.earphoneController.getActiveDevice();
        return ((activeDevice == null || (supportType = activeDevice.getSupportType()) == null || (list = supportType.get("spatial")) == null) ? 0 : list.size()) > 1;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public QSTile.BooleanState newTileState() {
        return new QSTile.BooleanState();
    }
}
