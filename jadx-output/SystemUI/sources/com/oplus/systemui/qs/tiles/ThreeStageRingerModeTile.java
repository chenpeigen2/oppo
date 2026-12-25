package com.oplus.systemui.qs.tiles;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Switch;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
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
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplus.systemui.volume.utils.OplusRMChangeVibrateHelper;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ThreeStageRingerModeTile extends RingerModeTile {
    private final OplusRMChangeVibrateHelper mRMVibrateHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.ThreeStageRingerModeTile$handleUserOperation$5, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass5 implements Runnable {
        public /* synthetic */ Integer $ringMode;
        public /* synthetic */ ThreeStageRingerModeTile this$0;

        @Override // java.lang.Runnable
        public final void run() {
            String str = this.this$0.TAG;
            Integer num = this.$ringMode;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                sbM16m.append("setRingMode: async to " + num);
                Log.d("SystemUi--QuickSettings", sbM16m.toString());
            }
            this.this$0.getAudioManager().setRingerModeInternal(this.$ringMode.intValue());
        }
    }

    public ThreeStageRingerModeTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, GlobalSettings globalSettings, BroadcastDispatcher broadcastDispatcher, Executor executor, OplusRMChangeVibrateHelper oplusRMChangeVibrateHelper) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger, globalSettings, broadcastDispatcher, executor, oplusRMChangeVibrateHelper);
        this.mRMVibrateHelper = oplusRMChangeVibrateHelper;
    }

    private final void setRingMode(int i) {
        LogUtil.i$default(LogUtil.TAG_QS, this.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setRingMode_ringMode:"), null, 8);
        if (i == 0) {
            getAudioManager().setRingerModeInternal(2);
            this.mRMVibrateHelper.vibrateOnRMChanged(2, this.TAG);
        } else if (i != 1) {
            getAudioManager().setRingerModeInternal(1);
            this.mRMVibrateHelper.vibrateOnRMChanged(1, this.TAG);
        } else {
            getAudioManager().setRingerModeInternal(0);
            this.mRMVibrateHelper.vibrateOnRMChanged(0, this.TAG);
        }
    }

    @Override // com.oplus.systemui.qs.tiles.RingerModeTile, com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        int ringerModeInternal = getAudioManager().getRingerModeInternal();
        return QSTileImpl.ResourceIcon.get(ringerModeInternal != 0 ? ringerModeInternal != 1 ? ringerModeInternal != 2 ? -1 : R.drawable.status_bar_qs_mute_inactive : R.drawable.status_bar_qs_vibrate_on : R.drawable.status_bar_qs_mute_active);
    }

    @Override // com.oplus.systemui.qs.tiles.RingerModeTile, com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return AFConstants.ACTION_DEVICE_ACCEPTED;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public Object getNextUiState(Expandable expandable) {
        View view;
        Object tag = (expandable == null || (view = expandable.getView()) == null) ? null : view.getTag(R.id.qs_three_stage_tag);
        if (tag instanceof Integer) {
            return (Integer) tag;
        }
        return null;
    }

    @Override // com.oplus.systemui.qs.tiles.RingerModeTile, com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        CharSequence charSequence = ((QSTile.BooleanState) this.mState).label;
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            sbM16m.append("getTileLabel:label=" + ((Object) (charSequence == null ? "null" : charSequence)));
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        CharSequence charSequence2 = ((QSTile.BooleanState) this.mState).label;
        if (charSequence2 == null || charSequence2.length() == 0) {
            return this.mContext.getString(R.string.state_button_silence);
        }
        charSequence.getClass();
        return charSequence;
    }

    @Override // com.oplus.systemui.qs.tiles.RingerModeTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        if (isDisableVolumeMute$1()) {
            return;
        }
        if (((QSTile.BooleanState) this.mState).value) {
            refreshState(RingerModeTile.Companion.getRESET_DO_ANIM());
        }
        setRingMode(getAudioManager().getRingerModeInternal());
    }

    @Override // com.oplus.systemui.qs.tiles.RingerModeTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        String str;
        int iIntValue = isDisableVolumeMute$1() ? 0 : obj instanceof Integer ? ((Number) obj).intValue() : getAudioManager().getRingerModeInternal();
        String str2 = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR);
            QSTile.BooleanState booleanState2 = (QSTile.BooleanState) this.mState;
            sbM16m.append("handleUpdateState :mode= " + iIntValue + ", arg = " + obj + ", uiState=" + booleanState2.uiState + ", fwState=" + booleanState2.fwState);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        booleanState.value = false;
        if (iIntValue != 0) {
            str = iIntValue != 1 ? iIntValue != 2 ? "" : "qs_three_stage_silent_to_normal_lottie" : "qs_three_stage_normal_to_vibrate_lottie";
        } else {
            FeatureOption.INSTANCE.getClass();
            str = FeatureOption.isTablet() ? "qs_three_stage_normal_to_silent_lottie" : "qs_three_stage_vibrate_to_silent_lottie";
        }
        booleanState.lottiePrefix = str;
        int i = R.string.state_button_silence;
        booleanState.contentDescription = this.mContext.getString(iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? -1 : R.string.state_button_ringmode_normal : R.string.state_button_ringmode_vibrate : R.string.state_button_silence);
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
        booleanState.state = 2;
        booleanState.icon = QSTileImpl.ResourceIcon.get(iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? -1 : R.drawable.status_bar_qs_mute_inactive : R.drawable.status_bar_qs_vibrate_on : R.drawable.status_bar_qs_mute_active);
        if (iIntValue != 0) {
            i = iIntValue != 1 ? iIntValue != 2 ? -1 : R.string.state_button_ringmode_normal : R.string.state_button_ringmode_vibrate;
        }
        String string = this.mContext.getString(i);
        booleanState.label = string;
        booleanState.functionName.setMainText(string);
        booleanState.threeStageMode = iIntValue;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public boolean handleUserOperation(Object obj) {
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num == null) {
            String str = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                sbM16m.append("handleUserOperation: ignore non-Int " + obj);
                Log.d("SystemUi--QuickSettings", sbM16m.toString());
            }
            return false;
        }
        if (isDisableVolumeMute$1()) {
            String str2 = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str2, "-->handleUserOperation: skip, volume mute disabled", "SystemUi--QuickSettings");
            }
            return false;
        }
        int ringerModeInternal = getAudioManager().getRingerModeInternal();
        int iIntValue = num.intValue();
        String str3 = this.TAG;
        if (iIntValue == ringerModeInternal) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sbM16m2 = Bundler$$ExternalSyntheticOutline0.m16m(str3, LogUtil.SEPARATOR);
                sbM16m2.append("handleUserOperation: skip same ringMode=" + num);
                Log.d("SystemUi--QuickSettings", sbM16m2.toString());
            }
            return false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m3 = Bundler$$ExternalSyntheticOutline0.m16m(str3, LogUtil.SEPARATOR);
            sbM16m3.append("handleUserOperation: ringMode=" + num);
            Log.d("SystemUi--QuickSettings", sbM16m3.toString());
        }
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        anonymousClass5.$ringMode = num;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(anonymousClass5);
        this.mRMVibrateHelper.vibrateOnRMChanged(num.intValue(), this.TAG);
        return true;
    }

    @Override // com.oplus.systemui.qs.tiles.RingerModeTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.lottiePrefix = "";
        booleanState.lottieSupport = 16;
        booleanState.toggleable = true;
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_RED_COLOR;
        return booleanState;
    }
}
