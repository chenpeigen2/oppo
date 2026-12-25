package com.oplus.systemui.qs.tiles;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Switch;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.UserSettingObserver;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.LocationTile;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout$3$$ExternalSyntheticOutline0;
import com.oplus.systemui.opthreekey.observer.ThreeKeyStealthModeObserver;
import com.oplus.systemui.qs.OplusLocationTileEx;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplus.systemui.statusbar.phone.policy.SatellitePolicy;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusLocationTile extends LocationTile {
    private final OplusLocationTile$locationModeSettingsObserver$1 locationModeSettingsObserver;
    private OplusLocationTileEx mOplusLocationTileEx;
    private final SatellitePolicy.IConnectionCallback mSatellitePolicyCallback;
    private final Consumer<Boolean> mStealModeCallback;
    private SatellitePolicy oplusSatellitePolicy;

    /* JADX WARN: Type inference failed for: r3v1, types: [com.oplus.systemui.qs.tiles.OplusLocationTile$locationModeSettingsObserver$1] */
    public OplusLocationTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, LocationController locationController, KeyguardStateController keyguardStateController, PanelInteractor panelInteractor, final SecureSettings secureSettings, SatellitePolicy satellitePolicy) {
        Context userContext;
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger, locationController, keyguardStateController, panelInteractor);
        this.oplusSatellitePolicy = satellitePolicy;
        OplusLocationTile$mStealModeCallback$1 oplusLocationTile$mStealModeCallback$1 = new OplusLocationTile$mStealModeCallback$1();
        oplusLocationTile$mStealModeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStealModeCallback = oplusLocationTile$mStealModeCallback$1;
        OplusLocationTile$mSatellitePolicyCallback$1 oplusLocationTile$mSatellitePolicyCallback$1 = new OplusLocationTile$mSatellitePolicyCallback$1();
        oplusLocationTile$mSatellitePolicyCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSatellitePolicyCallback = oplusLocationTile$mSatellitePolicyCallback$1;
        final QSTileImpl.H h = this.mHandler;
        final int userId = (qSHost == null || (userContext = qSHost.getUserContext()) == null) ? 0 : userContext.getUserId();
        this.locationModeSettingsObserver = new UserSettingObserver(secureSettings, h, userId) { // from class: com.oplus.systemui.qs.tiles.OplusLocationTile$locationModeSettingsObserver$1
            @Override // com.android.systemui.qs.UserSettingObserver
            public final void handleValueChanged(int i, boolean z) {
                String str = this.TAG;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                    sbM16m.append("[location settings] handleValueChanged: value = " + i + ", changed = " + z);
                    Log.d("SystemUi--QuickSettings", sbM16m.toString());
                }
                if (z) {
                    this.refreshState(null);
                }
            }
        };
    }

    public final OplusLocationTileEx ensureLocationTileEx() {
        OplusLocationTileEx oplusLocationTileEx = this.mOplusLocationTileEx;
        if (oplusLocationTileEx != null) {
            return oplusLocationTileEx;
        }
        OplusLocationTileEx oplusLocationTileEx2 = new OplusLocationTileEx(this.mContext, this.mController, this.mKeyguard);
        this.mOplusLocationTileEx = oplusLocationTileEx2;
        return oplusLocationTileEx2;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_location_inactive);
    }

    @Override // com.android.systemui.qs.tiles.LocationTile, com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_gps);
    }

    @Override // com.android.systemui.qs.tiles.LocationTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        if (ensureLocationTileEx().shouldGPSTileShowVoWifiDialog()) {
            OplusLocationTile$isForbiddenClick$1 oplusLocationTile$isForbiddenClick$1 = new OplusLocationTile$isForbiddenClick$1();
            oplusLocationTile$isForbiddenClick$1.this$0 = this;
            VarHandle.storeStoreFence();
            if (this.mUiHandler.post(oplusLocationTile$isForbiddenClick$1)) {
                return;
            }
        }
        super.handleClick(expandable);
    }

    @Override // com.android.systemui.qs.tiles.LocationTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        setListening(false);
        ThreeKeyStealthModeObserver.Companion.getInstance().removeObserver(this.mContext, this.mStealModeCallback);
        this.oplusSatellitePolicy.removeCallback(this.mSatellitePolicyCallback);
    }

    @Override // com.android.systemui.qs.tiles.LocationTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        super.handleInitialize();
        this.oplusSatellitePolicy.addCallback(this.mSatellitePolicyCallback);
        setListening(true);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (!z) {
            ThreeKeyStealthModeObserver.Companion.getInstance().removeObserver(this.mContext, this.mStealModeCallback);
            return;
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion()) {
            return;
        }
        ThreeKeyStealthModeObserver.Companion.getInstance().addObserver(this.mContext, this.mStealModeCallback);
    }

    @Override // com.android.systemui.qs.tiles.LocationTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isExpRegion() && ThreeKeyStealthModeObserver.Companion.isStealthModeOn(this.mContext)) {
            booleanState.value = false;
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_location_unavailable);
            booleanState.label = this.mContext.getString(R.string.state_button_gps);
            booleanState.secondaryLabel = this.mContext.getString(R.string.quick_settings_blocked);
            booleanState.state = 0;
            booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_location_off);
            booleanState.expandedAccessibilityClassName = Switch.class.getName();
            return;
        }
        booleanState.secondaryLabel = null;
        boolean zIsLocationEnabled = ((LocationControllerImpl) this.mController).isLocationEnabled();
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            AodClockLayout$3$$ExternalSyntheticOutline0.m("locationEnabled: ", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR), zIsLocationEnabled);
        }
        booleanState.value = zIsLocationEnabled;
        checkIfRestrictionEnforcedByAdminOnly("no_share_location", booleanState);
        if (!booleanState.disabledByPolicy) {
            checkIfRestrictionEnforcedByAdminOnly("no_config_location", booleanState);
        }
        booleanState.icon = QSTileImpl.ResourceIcon.get(zIsLocationEnabled ? R.drawable.status_bar_qs_location_active : R.drawable.status_bar_qs_location_inactive);
        Context context = this.mContext;
        if (zIsLocationEnabled) {
            booleanState.label = context.getString(R.string.state_button_gps);
            booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_location_on);
        } else {
            booleanState.label = context.getString(R.string.state_button_gps);
            booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_location_off);
        }
        booleanState.state = booleanState.value ? 2 : 1;
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }

    @Override // com.android.systemui.qs.tiles.LocationTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.lottiePrefix = "qs_location_lottie";
        booleanState.lottieSupport = 16;
        booleanState.toggleable = true;
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_BLUE_COLOR;
        return booleanState;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final void userSwitch(int i) {
        super.userSwitch(i);
        setUserId(i);
    }
}
