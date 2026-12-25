package com.oplus.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import androidx.core.util.Consumer;
import androidx.lifecycle.Lifecycle;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.android.systemui.qs.pipeline.data.utils.QSFlowExKt;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.systemui.statusbar.policy.dagger.OplusKeyguardStateControllerExImpl;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.observer.HighTempSafetyObserver;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SuperPowerSaveModeTile extends QSTileImpl {
    private static final String BATTERY_PACKAGE_NAME = "com.oplus.battery";
    public static final Companion Companion = new Companion();
    private static final String POWER_SAVE_CLASS_NAME = "com.oplus.powermanager.fuelgaue.PowerConsumptionActivity";
    public static final String TILE_SPEC = "superpowersave";
    private final CoroutineContext bgCoroutineContext;
    private final KeyguardRepository keyguardRepository;
    private final SuperPowerSaveModeTile$mObserverListener$1 mObserverListener;
    private final Handler mainHandler;
    private final Lazy oplusKeyguardStateControllerExImpl;
    private final SelectedUserInteractor selectedUserInteractor;
    private final SuperPowerSaveRepository superPowerSaveRepository;
    private final Runnable toggleStateRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.SuperPowerSaveModeTile$handleClick$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ SuperPowerSaveModeTile$toggleStateRunnable$1 $runnable;
        public /* synthetic */ SuperPowerSaveModeTile this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mActivityStarter.executeRunnableDismissingKeyguard(this.$runnable, null, true, true, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.SuperPowerSaveModeTile$handleInitialize$1, reason: invalid class name and case insensitive filesystem */
    public final class C22351 implements Consumer {
        public /* synthetic */ SuperPowerSaveModeTile this$0;

        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            ((Boolean) obj).getClass();
            this.this$0.refreshState(null);
        }
    }

    public SuperPowerSaveModeTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, KeyguardRepository keyguardRepository, SelectedUserInteractor selectedUserInteractor, SuperPowerSaveRepository superPowerSaveRepository, CoroutineContext coroutineContext, Lazy lazy) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mainHandler = handler;
        this.keyguardRepository = keyguardRepository;
        this.selectedUserInteractor = selectedUserInteractor;
        this.superPowerSaveRepository = superPowerSaveRepository;
        this.bgCoroutineContext = coroutineContext;
        this.oplusKeyguardStateControllerExImpl = lazy;
        SuperPowerSaveModeTile$toggleStateRunnable$1 superPowerSaveModeTile$toggleStateRunnable$1 = new SuperPowerSaveModeTile$toggleStateRunnable$1(0);
        superPowerSaveModeTile$toggleStateRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.toggleStateRunnable = superPowerSaveModeTile$toggleStateRunnable$1;
        SuperPowerSaveModeTile$mObserverListener$1 superPowerSaveModeTile$mObserverListener$1 = new SuperPowerSaveModeTile$mObserverListener$1();
        superPowerSaveModeTile$mObserverListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mObserverListener = superPowerSaveModeTile$mObserverListener$1;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_super_power_save_inactive);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        if (HighTempSafetyObserver.getInstance().mHighTempSafetyState || ((QSTile.BooleanState) this.mState).state == 0) {
            return null;
        }
        Intent intent = new Intent();
        intent.setClassName(BATTERY_PACKAGE_NAME, POWER_SAVE_CLASS_NAME);
        intent.putExtra(":settings:fragment_args_key", "super_power_save_mode_pref");
        return intent;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 261;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_super_power_save_mode);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        if (((QSTile.BooleanState) getState()).state == 0) {
            LogUtil.i$default(LogUtil.TAG_QS, this.TAG, "handleClick Tile.STATE_UNAVAILABLE", null, 8);
            return;
        }
        if (QSFeatureOption.INSTANCE.isSuperPowerModeDisabled(this.mContext) || HighTempSafetyObserver.getInstance().mHighTempSafetyState) {
            LogUtil.i$default(LogUtil.TAG_QS, this.TAG, "handleClick isSuperPowerModeDisabled or HighTempSafetyState", null, 8);
            return;
        }
        if (((KeyguardRepositoryImpl) this.keyguardRepository).m5959isKeyguardShowing()) {
            ((OplusKeyguardStateControllerExImpl) this.oplusKeyguardStateControllerExImpl.get()).clickSuperPowerEnableFromModeTileWhileKgdShowing();
        }
        SuperPowerSaveModeTile$toggleStateRunnable$1 superPowerSaveModeTile$toggleStateRunnable$1 = new SuperPowerSaveModeTile$toggleStateRunnable$1(1);
        superPowerSaveModeTile$toggleStateRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        Handler handler = this.mainHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$runnable = superPowerSaveModeTile$toggleStateRunnable$1;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        HighTempSafetyObserver.getInstance().removeListener(this.mObserverListener);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        Lifecycle lifecycle = getLifecycle();
        Flow flowMerge = FlowKt.merge(this.superPowerSaveRepository.getSuperPowerSaveMode(), this.superPowerSaveRepository.isRelatedTileAvailable());
        CoroutineContext coroutineContext = this.bgCoroutineContext;
        C22351 c22351 = new C22351();
        c22351.this$0 = this;
        VarHandle.storeStoreFence();
        QSFlowExKt.alwaysCollectFlow(lifecycle, flowMerge, coroutineContext, c22351);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (z) {
            HighTempSafetyObserver.getInstance().addListener(this.mObserverListener);
        } else {
            HighTempSafetyObserver.getInstance().removeListener(this.mObserverListener);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        booleanState.label = this.mContext.getString(R.string.state_button_super_power_save_mode);
        boolean inSuperPowerSaveMode = this.superPowerSaveRepository.getInSuperPowerSaveMode();
        booleanState.value = inSuperPowerSaveMode;
        if (inSuperPowerSaveMode) {
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_super_power_save_active);
        } else {
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_super_power_save_inactive);
        }
        booleanState.contentDescription = this.mContext.getString(R.string.state_button_super_power_save_mode);
        booleanState.expandedAccessibilityClassName = Button.class.getName();
        booleanState.state = booleanState.value ? 2 : 1;
        if (!((Boolean) this.superPowerSaveRepository.isRelatedTileAvailable().getValue()).booleanValue() || HighTempSafetyObserver.getInstance().mHighTempSafetyState) {
            booleanState.state = 0;
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_super_power_save_unavailable);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        QSFeatureOption qSFeatureOption = QSFeatureOption.INSTANCE;
        qSFeatureOption.getClass();
        return QSFeatureOption.isSuperPowerModeSupport && this.selectedUserInteractor.getSelectedUserId() == 0 && !FeatureOption.INSTANCE.isDisablePowerSave(this.mContext) && !qSFeatureOption.isSuperPowerModeDisabled(this.mContext);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = true;
        return booleanState;
    }
}
