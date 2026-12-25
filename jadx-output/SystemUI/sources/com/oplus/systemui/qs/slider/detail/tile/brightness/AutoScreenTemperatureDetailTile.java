package com.oplus.systemui.qs.slider.detail.tile.brightness;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Switch;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.UserSettingObserver;
import com.android.systemui.qs.external.CustomTile;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.util.settings.SystemSettings;
import com.oplus.systemui.aod.controller.BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.external.InnerCustomTileConnection;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl;
import com.oplus.systemui.qs.utils.QsUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AutoScreenTemperatureDetailTile extends QsDetailTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "autoscreentemperature";
    public final int clickTipsType;
    public final ComponentName componentName;
    private final InnerCustomTileConnection customTileConnection;
    private final InnerCustomTileConnection.Factory customTileConnectionFactory;
    public final int detailType;
    private final CurrentTilesInteractor interactor;
    private final AutoScreenTemperatureDetailTile$observer$1 observer;
    private final SystemSettings systemSettings;
    private final String tileSpec;
    private final Context userContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.oplus.systemui.qs.slider.detail.tile.brightness.AutoScreenTemperatureDetailTile$observer$1] */
    public AutoScreenTemperatureDetailTile(Context context, OplusQSActivityStarter oplusQSActivityStarter, final SystemSettings systemSettings, CurrentTilesInteractor currentTilesInteractor, InnerCustomTileConnection.Factory factory) {
        super(context, oplusQSActivityStarter);
        this.systemSettings = systemSettings;
        this.interactor = currentTilesInteractor;
        this.customTileConnectionFactory = factory;
        ComponentName componentFromSpec = CustomTile.getComponentFromSpec("custom(com.android.settings/com.oplus.settings.feature.display.nightmode.AutoScreenTemperatureTileService)");
        this.componentName = componentFromSpec;
        Context context2 = (Context) currentTilesInteractor.getUserContext().getValue();
        this.userContext = context2;
        final QsDetailTileImpl.H handler = getHandler();
        final int userId = context2.getUserId();
        this.observer = new UserSettingObserver(systemSettings, handler, userId) { // from class: com.oplus.systemui.qs.slider.detail.tile.brightness.AutoScreenTemperatureDetailTile$observer$1
            @Override // com.android.systemui.qs.UserSettingObserver
            public final void handleValueChanged(int i, boolean z) {
                LogUtil.i$default(LogUtil.TAG_QS, this.this$0.getTag(), KeyguardLogger$$ExternalSyntheticOutline0.m("handleValueChanged value = ", i, ", changed = ", z), null, 8);
                this.this$0.refreshState(null);
            }
        };
        this.customTileConnection = factory.create("autoscreentemperature", componentFromSpec, context2.getUser());
        this.detailType = 1;
        this.clickTipsType = 1;
        this.tileSpec = "autoscreentemperature";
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
        Intent intentResolveIntent = QsUtil.resolveIntent(getContext(), new Intent("android.service.quicksettings.action.QS_TILE_PREFERENCES").setPackage(this.componentName.getPackageName()));
        if (intentResolveIntent == null) {
            return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", this.componentName.getPackageName(), null));
        }
        intentResolveIntent.putExtra("android.intent.extra.COMPONENT_NAME", this.componentName);
        return intentResolveIntent;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getTileLabel() {
        return getContext().getString(R.string.oplus_osie_ambient_color_adaptation);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getTileSpec() {
        return this.tileSpec;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleClick(Expandable expandable) {
        if (((QSTile.BooleanState) getState()).state == 0) {
            return;
        }
        this.customTileConnection.onClick();
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public final void handleSetListening(boolean z) {
        setListening(z);
        this.customTileConnection.setListening(z);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        int value = getValue();
        String tag = getTag();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0.m(value, "handleUpdateState settingsProviderValue = ", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR));
        }
        boolean z = value == 1;
        booleanState.value = z;
        booleanState.icon = QSTileImpl.ResourceIcon.get(z ? R.drawable.status_bar_screen_temperature_active : R.drawable.status_bar_screen_temperature);
        booleanState.label = getTileLabel();
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
        booleanState.contentDescription = booleanState.label;
        QsColorUtil.INSTANCE.getClass();
        booleanState.state = QsColorUtil.isSuperPowerSaveState ? 0 : booleanState.value ? 2 : 1;
        if (value == -1) {
            this.customTileConnection.onClick();
        }
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public final boolean isAvailable() {
        return this.customTileConnection.checkComponentState();
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.lottiePrefix = "qs_screen_temperature_lottie";
        booleanState.lottieSupport = 16;
        return booleanState;
    }
}
