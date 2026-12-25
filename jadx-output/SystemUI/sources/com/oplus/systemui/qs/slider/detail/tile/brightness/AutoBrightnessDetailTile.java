package com.oplus.systemui.qs.slider.detail.tile.brightness;

import android.content.Context;
import android.content.Intent;
import android.widget.Button;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.oplus.systemui.aod.controller.BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.AutoBrightnessController;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AutoBrightnessDetailTile extends QsDetailTileImpl implements AutoBrightnessController.AutomaticCallback {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "autobrightness";
    public final int clickTipsType;
    private final AutoBrightnessController controller;
    public final int detailType;
    private final String tileSpec;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AutoBrightnessDetailTile(Context context, OplusQSActivityStarter oplusQSActivityStarter, AutoBrightnessController autoBrightnessController) {
        super(context, oplusQSActivityStarter);
        this.controller = autoBrightnessController;
        this.detailType = 1;
        this.clickTipsType = 1;
        this.tileSpec = "autobrightness";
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
        return new Intent("android.settings.DISPLAY_SETTINGS");
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getTileLabel() {
        return getContext().getString(R.string.state_button_brightness);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getTileSpec() {
        return this.tileSpec;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleClick(Expandable expandable) {
        this.controller.setAutoBrightnessOn(!((QSTile.BooleanState) getState()).value);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public final void handleSetListening(boolean z) {
        this.controller.setListening(z);
        AutoBrightnessController autoBrightnessController = this.controller;
        if (z) {
            autoBrightnessController.addCallback(this);
        } else {
            autoBrightnessController.removeCallback(this);
        }
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        boolean z = this.controller.mAutomatic;
        booleanState.label = getTileLabel();
        booleanState.value = z;
        booleanState.state = z ? 2 : 1;
        booleanState.icon = QSTileImpl.ResourceIcon.get(z ? R.drawable.status_bar_qs_auto_brigtness_active : R.drawable.status_bar_qs_auto_brigtness_inactive);
        booleanState.contentDescription = booleanState.label;
        booleanState.expandedAccessibilityClassName = Button.class.getName();
        String tag = getTag();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0.m(booleanState.state, "handleUpdateState: state = ", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR));
        }
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public QSTile.BooleanState newTileState() {
        return new QSTile.BooleanState();
    }

    @Override // com.oplus.systemui.qs.AutoBrightnessController.AutomaticCallback
    public final void onAutoBrightnessChanged() {
        refreshState(null);
    }
}
