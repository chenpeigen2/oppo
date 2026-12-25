package com.oplus.systemui.qs.tiles;

import android.nfc.NfcAdapter;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Switch;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tile.QSTileEx;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.NfcTile;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.felicanetworks.felicaextra.FelicaAdapterExtra;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout$3$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplus.systemui.statusbar.phone.policy.SatellitePolicy;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusNfcTile extends NfcTile {
    private final SatellitePolicy mSatellitePolicy;
    private final SatellitePolicy.IConnectionCallback mSatellitePolicyCallback;

    public OplusNfcTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, BroadcastDispatcher broadcastDispatcher, SatellitePolicy satellitePolicy) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger, broadcastDispatcher);
        this.mSatellitePolicy = satellitePolicy;
        OplusNfcTile$mSatellitePolicyCallback$1 oplusNfcTile$mSatellitePolicyCallback$1 = new OplusNfcTile$mSatellitePolicyCallback$1();
        oplusNfcTile$mSatellitePolicyCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSatellitePolicyCallback = oplusNfcTile$mSatellitePolicyCallback$1;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_nfc_inactive);
    }

    @Override // com.android.systemui.qs.tiles.NfcTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            AodClockLayout$3$$ExternalSyntheticOutline0.m("handleClick: mState.value=", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR), ((QSTile.BooleanState) this.mState).value);
        }
        handleUserOperationInternal$2(!((QSTile.BooleanState) this.mState).value);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        this.mSatellitePolicy.removeCallback(this.mSatellitePolicyCallback);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        this.mSatellitePolicy.addCallback(this.mSatellitePolicyCallback);
    }

    @Override // com.android.systemui.qs.tiles.NfcTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        if (CustomizeFeatureOption.sIsSupportJapanFelica) {
            OplusNfcTileFelicaEx.Companion.getInstance(this.mContext).handleUpdateState(booleanState);
        } else {
            NfcAdapter adapter = getAdapter();
            boolean z = QSTileEx.UiState.OFF != obj && (QSTileEx.UiState.ON == obj || (adapter != null && adapter.isEnabled()));
            String str = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                sbM16m.append("handleUpdateState: arg=" + obj + ", isEnabled=" + z);
                Log.d("SystemUi--QuickSettings", sbM16m.toString());
            }
            booleanState.value = z;
            booleanState.state = adapter != null ? z ? 2 : 1 : 0;
        }
        booleanState.icon = QSTileImpl.ResourceIcon.get(booleanState.value ? R.drawable.status_bar_qs_nfc_active : R.drawable.status_bar_qs_nfc_inactive);
        booleanState.label = this.mContext.getString(R.string.quick_settings_nfc_label);
        booleanState.labelDesc = (booleanState.state == 2 && QsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS()) ? this.mContext.getString(R.string.oplus_qs_status_subtitle_open) : "";
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
        booleanState.contentDescription = booleanState.label;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public boolean handleUserOperation(Object obj) {
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            sbM16m.append("handleUserOperation: operation=" + obj);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        return handleUserOperationInternal$2(QSTileEx.UiState.ON == obj);
    }

    public final boolean handleUserOperationInternal$2(boolean z) {
        int adapterState;
        if (CustomizeFeatureOption.sIsSupportJapanFelica) {
            String str = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->handleUserOperationInternal: JapanFelica", "SystemUi--QuickSettings");
            }
            FelicaAdapterExtra felicaAdapterExtraEnsureFelicaAdapterExtra = OplusNfcTileFelicaEx.Companion.getInstance(this.mContext).ensureFelicaAdapterExtra();
            if (felicaAdapterExtraEnsureFelicaAdapterExtra != null && (adapterState = felicaAdapterExtraEnsureFelicaAdapterExtra.getAdapterState()) != 1 && adapterState != 4) {
                int adapterRwP2pState = felicaAdapterExtraEnsureFelicaAdapterExtra.getAdapterRwP2pState();
                boolean rwP2pMode = adapterRwP2pState != 11 ? adapterRwP2pState != 13 ? false : felicaAdapterExtraEnsureFelicaAdapterExtra.setRwP2pMode(false) : felicaAdapterExtraEnsureFelicaAdapterExtra.setRwP2pMode(true);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    Log.d("SystemUi--Statusbar", MobileInputLogger$$ExternalSyntheticOutline0.m("handleClick state=", adapterRwP2pState, " result=", "OplusNfcTileFelicaEx-->", rwP2pMode));
                }
            }
            return false;
        }
        if (getAdapter() == null) {
            String str2 = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str2, "-->handleUserOperationInternal: NFC adapter is null", "SystemUi--QuickSettings");
            }
            return false;
        }
        if (z) {
            getAdapter().enable();
            String str3 = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str3, "-->handleUserOperationInternal: set NFC enabled", "SystemUi--QuickSettings");
            }
        } else {
            getAdapter().disable();
            String str4 = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str4, "-->handleUserOperationInternal: set NFC disabled", "SystemUi--QuickSettings");
            }
        }
        return true;
    }

    @Override // com.android.systemui.qs.tiles.NfcTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.lottiePrefix = "qs_nfc_lottie";
        booleanState.lottieSupport = 17;
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_BLUE_COLOR;
        booleanState.toggleable = true;
        return booleanState;
    }
}
