package com.oplus.systemui.qs.tiles;

import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.os.customize.OplusCustomizeRestrictionManager;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.systemui.common.settings.hardwarenode.Charger;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FlavorOneOtgTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    private static final String OPLUS_FEATURE_TYPEC_SUPPORT = "oplus.typecotg.connection.menu.support";
    private static final String OTHER_SETTIND_ACTION = "oplus.intent.action.settings.SPECIAL_FEATURE";
    private static final String SYS_OTG_ENABLE = "persist.sys.oplus.otg_support";
    private static final String SYS_OTG_SUPPORT = "persist.vendor.otg.switch";
    public static final String TILE_SPEC = "otg";
    private final BatteryController.BatteryStateChangeCallback mCallback;
    private final Charger mCharger;
    public boolean mIsCharging;
    public boolean mListening;
    private final ContentObserver mObserver;
    public int mOtgState;
    private final PanelInteractor mPanelInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public FlavorOneOtgTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, final Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, PanelInteractor panelInteractor) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mPanelInteractor = panelInteractor;
        this.mObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.qs.tiles.FlavorOneOtgTile$mObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                this.refreshState(null);
            }
        };
        this.mCharger = new Charger();
        FlavorOneOtgTile$mCallback$1 flavorOneOtgTile$mCallback$1 = new FlavorOneOtgTile$mCallback$1();
        flavorOneOtgTile$mCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = flavorOneOtgTile$mCallback$1;
        ((BatteryControllerImpl) ((BatteryController) DependencyEx.sDependency.getDependency(BatteryController.class))).addCallback(flavorOneOtgTile$mCallback$1);
    }

    private final boolean getOtgEnable() {
        int i = Settings.Global.getInt(this.mContext.getContentResolver(), SYS_OTG_ENABLE, -1);
        int psyOtgSwitch = this.mCharger.getPsyOtgSwitch();
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            sbM16m.append("getOtgStatus otgState : " + i + ",hidlState : " + psyOtgSwitch);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        return psyOtgSwitch == 1;
    }

    private final void setOtgEnable(boolean z) {
        this.mCharger.setPsyOtgSwitch(String.valueOf(z ? 1 : 0));
        Settings.Global.putInt(this.mContext.getContentResolver(), SYS_OTG_ENABLE, z ? 1 : 0);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_otg_inactive);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return new Intent(OTHER_SETTIND_ACTION);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_otg_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        if (OplusFeatureConfigManager.getInstance().hasFeature(OPLUS_FEATURE_TYPEC_SUPPORT)) {
            int psyOtgOnline = this.mCharger.getPsyOtgOnline();
            this.mOtgState = psyOtgOnline;
            if (psyOtgOnline != 0) {
                LogUtil.i$default(LogUtil.TAG_QS, this.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(psyOtgOnline, "otg tile is unavailable to click for otg state:"), null, 8);
                PanelInteractor panelInteractor = this.mPanelInteractor;
                if (panelInteractor != null) {
                    ((PanelInteractorImpl) panelInteractor).collapsePanels();
                }
                boolean z = this.mIsCharging;
                Context context = this.mContext;
                String string = z ? context.getString(R.string.quick_settings_otg_usb_occupy_toast) : context.getString(R.string.quick_settings_otg_occupy_toast);
                string.getClass();
                Toast.makeText(this.mContext, string, 0).show();
                return;
            }
        }
        setOtgEnable(!((QSTile.BooleanState) this.mState).value);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        ((BatteryControllerImpl) ((BatteryController) DependencyEx.sDependency.getDependency(BatteryController.class))).removeCallback(this.mCallback);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        if (!z) {
            ObserverDispatcher.getInstance().unregisterObserver(this.mObserver);
        } else {
            ObserverDispatcher.getInstance().registerObserver(Settings.Global.getUriFor(SYS_OTG_ENABLE), this.mObserver);
            refreshState(null);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        boolean otgEnable = getOtgEnable();
        booleanState.label = this.mContext.getString(R.string.quick_settings_otg_label);
        booleanState.value = otgEnable;
        booleanState.state = otgEnable ? 2 : 1;
        booleanState.icon = QSTileImpl.ResourceIcon.get(otgEnable ? R.drawable.status_bar_qs_otg_active : R.drawable.status_bar_qs_otg_inactive);
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            sbM16m.append("otgState:" + this.mOtgState + " isOtgEnable:" + otgEnable);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        Object objM10817constructorimpl;
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isFlavorOneDevice()) {
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(!OplusCustomizeRestrictionManager.getInstance(this.mContext).isUSBOtgDisabled()));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                LogUtil.w$default(LogUtil.TAG_QS, this.TAG, FileProvider$$ExternalSyntheticOutline0.m("isUSBOtgDisabled: e = ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
            }
            Boolean bool = Boolean.FALSE;
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = bool;
            }
            if (((Boolean) objM10817constructorimpl).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = true;
        return booleanState;
    }
}
