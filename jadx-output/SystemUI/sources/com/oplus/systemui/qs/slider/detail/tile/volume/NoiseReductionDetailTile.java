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
public final class NoiseReductionDetailTile extends QsDetailTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "noisereduction";
    private final NoiseReductionDetailTile$callback$1 callback;
    public final int clickTipsType;
    public final int detailType;
    private final EarphoneController earphoneController;
    private final String tileSpec;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public NoiseReductionDetailTile(Context context, OplusQSActivityStarter oplusQSActivityStarter, EarphoneController earphoneController) {
        super(context, oplusQSActivityStarter);
        this.earphoneController = earphoneController;
        NoiseReductionDetailTile$callback$1 noiseReductionDetailTile$callback$1 = new NoiseReductionDetailTile$callback$1();
        noiseReductionDetailTile$callback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.callback = noiseReductionDetailTile$callback$1;
        this.tileSpec = TILE_SPEC;
        this.detailType = 2;
        this.clickTipsType = 2;
    }

    private final int getNextNoiseReductionMode() {
        Map<String, List<Integer>> supportType;
        List<Integer> list;
        EarphoneController.ActiveDevice activeDevice = this.earphoneController.getActiveDevice();
        int iIntValue = 1;
        if (activeDevice != null && (supportType = activeDevice.getSupportType()) != null && (list = supportType.get(EarphoneController.NOISE)) != null) {
            int[] iArr = {1, 5, 10, 2};
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < 4; i++) {
                int i2 = iArr[i];
                if (list.contains(Integer.valueOf(i2))) {
                    arrayList.add(Integer.valueOf(i2));
                }
            }
            int i3 = ((QSTile.BooleanState) getState()).threeStageMode;
            iIntValue = ((Number) arrayList.get((arrayList.indexOf(Integer.valueOf(i3)) + 1) % arrayList.size())).intValue();
            String tag = getTag();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR);
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("getNextNoiseReductionMode: currentType = ", i3, iIntValue, ", nextType = ", ", types = ");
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
        intent.putExtra(EarphoneController.ACTIVITY_ID, EarphoneController.ACTIVITY_ID_NOISE);
        intent.putExtra(EarphoneController.DEVICE_ID, activeDevice.getAddress());
        intent.putExtra(EarphoneController.DEVICE_NAME, activeDevice.getName());
        return intent;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getSecondaryLabel(QSTile.State state) {
        int i = state.threeStageMode;
        return i != 2 ? i != 5 ? i != 10 ? super.getSecondaryLabel(state) : getContext().getString(R.string.qs_noise_reduction_adaptive) : getContext().getString(R.string.qs_noise_reduction_open) : getContext().getString(R.string.qs_noise_reduction_transparent);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getTileLabel() {
        return getContext().getString(R.string.qs_noise_reduction);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getTileSpec() {
        return this.tileSpec;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleClick(Expandable expandable) {
        int nextNoiseReductionMode = getNextNoiseReductionMode();
        EarphoneController earphoneController = this.earphoneController;
        earphoneController.setNoiseReductionMode(earphoneController.getActiveDevice(), nextNoiseReductionMode);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public final void handleSetListening(boolean z) {
        EarphoneController earphoneController = this.earphoneController;
        NoiseReductionDetailTile$callback$1 noiseReductionDetailTile$callback$1 = this.callback;
        if (z) {
            earphoneController.registerCallback(noiseReductionDetailTile$callback$1);
        } else {
            earphoneController.unregisterCallback(noiseReductionDetailTile$callback$1);
        }
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        EarphoneController.ActiveDevice activeDevice = this.earphoneController.getActiveDevice();
        int noiseReductionMode = this.earphoneController.getNoiseReductionMode(activeDevice != null ? activeDevice.getAddress() : null);
        String tag = getTag();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0.m(noiseReductionMode, "handleUpdateState: type = ", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR));
        }
        int i = 0;
        boolean z = noiseReductionMode != 1;
        booleanState.threeStageMode = noiseReductionMode;
        booleanState.label = getTileLabel();
        booleanState.value = z;
        if (activeDevice != null) {
            QsColorUtil.INSTANCE.getClass();
            if (!QsColorUtil.isSuperPowerSaveState) {
                i = booleanState.value ? 2 : 1;
            }
        }
        booleanState.state = i;
        booleanState.icon = QSTileImpl.ResourceIcon.get(noiseReductionMode != 1 ? noiseReductionMode != 5 ? noiseReductionMode != 10 ? R.drawable.qs_detail_tile_noise_reduction_transparent : R.drawable.qs_detail_tile_noise_reduction_adaptive : R.drawable.qs_detail_tile_noise_reduction_open : R.drawable.qs_detail_tile_earphne);
        booleanState.contentDescription = booleanState.label;
        booleanState.expandedAccessibilityClassName = Button.class.getName();
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public final boolean isAvailable() {
        Map<String, List<Integer>> supportType;
        List<Integer> list;
        EarphoneController.ActiveDevice activeDevice = this.earphoneController.getActiveDevice();
        return ((activeDevice == null || (supportType = activeDevice.getSupportType()) == null || (list = supportType.get(EarphoneController.NOISE)) == null) ? 0 : list.size()) > 1 && ((Number) this.earphoneController.getEarState().getValue()).intValue() != 0;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public QSTile.BooleanState newTileState() {
        return new QSTile.BooleanState();
    }
}
