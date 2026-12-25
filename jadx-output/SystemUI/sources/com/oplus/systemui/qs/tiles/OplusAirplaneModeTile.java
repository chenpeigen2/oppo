package com.oplus.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.sysprop.TelephonyProperties;
import android.widget.Switch;
import androidx.core.util.Consumer;
import androidx.lifecycle.Lifecycle;
import com.android.internal.logging.MetricsLogger;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.data.utils.QSFlowExKt;
import com.android.systemui.qs.tile.QSTileEx;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.AirplaneModeTile;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.AirplaneModeRepository;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;
import com.oplus.systemui.qs.pipeline.data.repository.AirplaneModeConfirmRepository;
import com.oplus.systemui.statusbar.phone.policy.SatellitePolicy;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusAirplaneModeTile extends AirplaneModeTile {
    private final AirplaneModeConfirmRepository airplaneModeConfirmRepository;
    private final AirplaneModeRepository airplaneModeRepository;
    private final CoroutineContext bgCoroutineContext;
    private KeyguardStateController mKeyguard;
    private final SatellitePolicy.IConnectionCallback mSatellitePolicyCallback;
    private SatellitePolicy oplusSatellitePolicy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.OplusAirplaneModeTile$handleClick$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $airplaneModeEnabled;
        public /* synthetic */ OplusAirplaneModeTile this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.setEnabled(!this.$airplaneModeEnabled);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.OplusAirplaneModeTile$handleInitialize$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class C22331 implements Consumer {
        public /* synthetic */ OplusAirplaneModeTile this$0;

        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            ((Boolean) obj).getClass();
            this.this$0.refreshState(null);
        }
    }

    public OplusAirplaneModeTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, BroadcastDispatcher broadcastDispatcher, Lazy lazy, GlobalSettings globalSettings, UserTracker userTracker, KeyguardStateController keyguardStateController, SatellitePolicy satellitePolicy, CoroutineContext coroutineContext, AirplaneModeRepository airplaneModeRepository, AirplaneModeConfirmRepository airplaneModeConfirmRepository) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger, broadcastDispatcher, lazy, globalSettings, userTracker);
        this.mKeyguard = keyguardStateController;
        this.oplusSatellitePolicy = satellitePolicy;
        this.bgCoroutineContext = coroutineContext;
        this.airplaneModeRepository = airplaneModeRepository;
        this.airplaneModeConfirmRepository = airplaneModeConfirmRepository;
        OplusAirplaneModeTile$mSatellitePolicyCallback$1 oplusAirplaneModeTile$mSatellitePolicyCallback$1 = new OplusAirplaneModeTile$mSatellitePolicyCallback$1();
        oplusAirplaneModeTile$mSatellitePolicyCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSatellitePolicyCallback = oplusAirplaneModeTile$mSatellitePolicyCallback$1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        super.dump(printWriter, strArr);
        printWriter.println("OplusAirplaneModeTile Data:");
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("airplaneMode：", this.airplaneModeRepository.isAirplaneMode().getValue(), printWriter);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_airplane_inactive);
    }

    @Override // com.android.systemui.qs.tiles.AirplaneModeTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return QSFeatureOption.INSTANCE.isSupportSettingsAirplane(this.mContext) ? new Intent("android.settings.SETTINGS") : new Intent("wireless.settings.WIRELESS_SETTINGS");
    }

    @Override // com.android.systemui.qs.tiles.AirplaneModeTile, com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_airplane_mode_label);
    }

    @Override // com.android.systemui.qs.tiles.AirplaneModeTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        KeyguardStateController keyguardStateController;
        if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_AIRPLANMODE) || this.airplaneModeConfirmRepository.sendConfirmEventWhenNecessary()) {
            return;
        }
        boolean z = ((QSTile.BooleanState) this.mState).value;
        boolean z2 = !z;
        MetricsLogger.action(this.mContext, getMetricsCategory(), z2);
        if (!z && ((Boolean) TelephonyProperties.in_ecm_mode().orElse(Boolean.FALSE)).booleanValue()) {
            QSTileEx tileEx = getTileEx();
            Intent intent = new Intent("android.telephony.action.SHOW_NOTICE_ECM_BLOCK_OTHERS");
            QSTileEx.Companion companion = QSTileEx.Companion;
            tileEx.postStartActivityDismissingKeyguard(expandable, intent, false);
            return;
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion() && (keyguardStateController = this.mKeyguard) != null) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
            if (keyguardStateControllerImpl.mSecure && keyguardStateControllerImpl.mShowing) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = this;
                anonymousClass1.$airplaneModeEnabled = z;
                VarHandle.storeStoreFence();
                this.mActivityStarter.postQSRunnableDismissingKeyguard(anonymousClass1);
                return;
            }
        }
        setEnabled(z2);
    }

    @Override // com.android.systemui.qs.tiles.AirplaneModeTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        this.oplusSatellitePolicy.removeCallback(this.mSatellitePolicyCallback);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        this.oplusSatellitePolicy.addCallback(this.mSatellitePolicyCallback);
        Lifecycle lifecycle = getLifecycle();
        StateFlow stateFlowIsAirplaneMode = this.airplaneModeRepository.isAirplaneMode();
        CoroutineContext coroutineContext = this.bgCoroutineContext;
        C22331 c22331 = new C22331();
        c22331.this$0 = this;
        VarHandle.storeStoreFence();
        QSFlowExKt.alwaysCollectFlow(lifecycle, stateFlowIsAirplaneMode, coroutineContext, c22331);
    }

    @Override // com.android.systemui.qs.tiles.AirplaneModeTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        checkIfRestrictionEnforcedByAdminOnly("no_airplane_mode", booleanState);
        boolean zBooleanValue = ((Boolean) this.airplaneModeRepository.isAirplaneMode().getValue()).booleanValue();
        booleanState.value = zBooleanValue;
        LogUtil.i$default(LogUtil.TAG_QS, this.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("handleUpdateState state.state: ", booleanState.state, " airplaneMode: ", zBooleanValue), null, 8);
        booleanState.label = this.mContext.getString(R.string.quick_settings_airplane_mode_label);
        booleanState.icon = QSTileImpl.ResourceIcon.get(zBooleanValue ? R.drawable.status_bar_qs_airplane_active : R.drawable.status_bar_qs_airplane_inactive);
        booleanState.state = zBooleanValue ? 2 : 1;
        booleanState.contentDescription = booleanState.label;
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }

    @Override // com.android.systemui.qs.tiles.AirplaneModeTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.lottiePrefix = "qs_airplane_lottie";
        booleanState.lottieSupport = 16;
        booleanState.toggleable = true;
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_ORANGE_COLOR;
        return booleanState;
    }
}
