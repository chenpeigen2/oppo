package com.oplus.systemui.qs.tiles;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.UserSettingObserver;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.util.settings.SystemSettings;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.aod.controller.BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class VibrationModeTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "vibration";
    private final AudioManager audioManager;
    private final BroadcastDispatcher broadcastDispatcher;
    private final VibrationModeTile$receiver$1 receiver;
    private final VibrationModeTile$vibrateWhenRingingObserver$1 vibrateWhenRingingObserver;
    private final VibrationModeTile$vibrateWhenSilentObserver$1 vibrateWhenSilentObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.oplus.systemui.qs.tiles.VibrationModeTile$receiver$1] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.oplus.systemui.qs.tiles.VibrationModeTile$vibrateWhenRingingObserver$1] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.systemui.qs.tiles.VibrationModeTile$vibrateWhenSilentObserver$1] */
    public VibrationModeTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, final SystemSettings systemSettings, BroadcastDispatcher broadcastDispatcher) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.broadcastDispatcher = broadcastDispatcher;
        this.audioManager = (AudioManager) this.mContext.getSystemService(AudioManager.class);
        final QSTileImpl.H h = this.mHandler;
        final int userId = qSHost.getUserContext().getUserId();
        this.vibrateWhenSilentObserver = new UserSettingObserver(systemSettings, h, userId) { // from class: com.oplus.systemui.qs.tiles.VibrationModeTile$vibrateWhenSilentObserver$1
            @Override // com.android.systemui.qs.UserSettingObserver
            public final void handleValueChanged(int i, boolean z) {
                String str = this.TAG;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0.m(i, "VibrateWhenSilent change to ", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR));
                }
                this.refreshState(null);
            }
        };
        final QSTileImpl.H h2 = this.mHandler;
        final int userId2 = qSHost.getUserContext().getUserId();
        this.vibrateWhenRingingObserver = new UserSettingObserver(systemSettings, h2, userId2) { // from class: com.oplus.systemui.qs.tiles.VibrationModeTile$vibrateWhenRingingObserver$1
            @Override // com.android.systemui.qs.UserSettingObserver
            public final void handleValueChanged(int i, boolean z) {
                String str = this.TAG;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0.m(i, "VibrateWhenRinging change tp to ", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR));
                }
                if (this.isListening()) {
                    AudioManager audioManager = this.audioManager;
                    Integer numValueOf = audioManager != null ? Integer.valueOf(audioManager.getRingerModeInternal()) : null;
                    if (numValueOf != null && numValueOf.intValue() == 2) {
                        this.refreshState(null);
                    }
                }
            }
        };
        this.receiver = new BroadcastReceiver() { // from class: com.oplus.systemui.qs.tiles.VibrationModeTile$receiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                if ("android.media.INTERNAL_RINGER_MODE_CHANGED_ACTION".equals(intent.getAction())) {
                    this.this$0.refreshState(null);
                }
            }
        };
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_vibrate_inactive);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        Intent intent = new Intent("android.settings.SOUND_SETTINGS");
        intent.addFlags(268468224);
        return intent;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return AFConstants.ACTION_DEVICE_ERROR;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_vibration);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        LogUtil.i$default(LogUtil.TAG_QS, this.TAG, "handleClick", null, 8);
        AudioManager audioManager = this.audioManager;
        Integer numValueOf = audioManager != null ? Integer.valueOf(audioManager.getRingerModeInternal()) : null;
        if ((numValueOf == null || numValueOf.intValue() != 0) && (numValueOf == null || numValueOf.intValue() != 1)) {
            setValue(!((QSTile.BooleanState) this.mState).value ? 1 : 0);
            return;
        }
        setValue(!((QSTile.BooleanState) this.mState).value ? 1 : 0);
        AudioManager audioManager2 = this.audioManager;
        if (audioManager2 != null) {
            audioManager2.setRingerModeInternal(!((QSTile.BooleanState) this.mState).value ? 1 : 0);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        setListening(false);
        setListening(false);
        this.broadcastDispatcher.unregisterReceiver(this.receiver);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        setListening(true);
        setListening(true);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (!z) {
            this.broadcastDispatcher.unregisterReceiver(this.receiver);
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.INTERNAL_RINGER_MODE_CHANGED_ACTION");
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, this.receiver, intentFilter, null, null, 0, 60);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        booleanState.label = this.mContext.getString(R.string.state_button_vibration);
        AudioManager audioManager = this.audioManager;
        Integer numValueOf = audioManager != null ? Integer.valueOf(audioManager.getRingerModeInternal()) : null;
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            sbM16m.append("handleUpdateState mode = " + numValueOf);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        if ((numValueOf != null && numValueOf.intValue() == 0) || (numValueOf != null && numValueOf.intValue() == 1)) {
            booleanState.value = getValue() == 1;
        } else {
            booleanState.value = getValue() != 0;
        }
        if (booleanState.value) {
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_vibrate_active);
        } else {
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_vibrate_inactive);
        }
        booleanState.contentDescription = this.mContext.getString(R.string.state_button_vibration);
        booleanState.state = booleanState.value ? 2 : 1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUserSwitch(int i) {
        super.handleUserSwitch(i);
        setUserId(i);
        setUserId(i);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        VolumeFeatureOption.INSTANCE.getClass();
        return VolumeFeatureOption.isSupportsStealthMode();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = true;
        return booleanState;
    }
}
