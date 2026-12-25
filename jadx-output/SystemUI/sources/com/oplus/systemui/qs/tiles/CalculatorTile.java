package com.oplus.systemui.qs.tiles;

import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.widget.Button;
import com.android.internal.logging.MetricsLogger;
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
import com.android.systemui.qs.tile.QSTileEx;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.AppInfoUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CalculatorTile extends QSTileImpl {
    private static final String CALCULATOR_ACTION = "oplus.intent.action.CALCULATOR";
    private static final String CALCULATOR_ACTIVITY = "com.android.calculator2.CalculatorTile";
    public static final Companion Companion = new Companion();
    private static final String KEY_ZOOM_LAUNCH_FLAG = "android:activity.mZoomLaunchFlags";
    public static final String TILE_SPEC = "calculator";
    private final KeyguardStateController keyguard;
    private final PanelInteractor panelInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final boolean isIntentAvailable(Context context, Intent intent) {
            return context.getPackageManager().queryIntentActivities(intent, 1).size() > 0;
        }
    }

    public CalculatorTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, KeyguardStateController keyguardStateController, PanelInteractor panelInteractor) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.keyguard = keyguardStateController;
        this.panelInteractor = panelInteractor;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_calculator_inactive);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 268;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_calculator);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        Intent intent = new Intent();
        intent.setAction(CALCULATOR_ACTION);
        if (!Companion.isIntentAvailable(this.mContext, intent)) {
            intent.setAction(null);
            intent.setComponent(new ComponentName(this.mContext, this.mContext.getString(R.string.calculator_os_package)));
        }
        intent.putExtra(OplusKeyBoardUtils.SOURCE, "from_control_center");
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguard;
        if (!keyguardStateControllerImpl.mShowing) {
            intent.putExtra("start_mode", "start_mode_float_window");
            intent.setFlags(268435456);
        } else {
            if (keyguardStateControllerImpl.mSecure) {
                intent.putExtra("comeFrom", "mFromScreen");
                intent.setFlags(880836608);
                LogUtil.i$default(LogUtil.TAG_STATUSBAR, this.TAG, "openCalculator  comeFrom  mFromScreen", null, 8);
                Bundle bundle = ActivityOptions.makeCustomAnimation(this.mContext, 0, 0).toBundle();
                if (bundle != null) {
                    bundle.putInt("android:activity.mZoomLaunchFlags", 8);
                }
                this.mContext.startActivityAsUser(intent, bundle, UserHandle.CURRENT);
                ((PanelInteractorImpl) this.panelInteractor).collapsePanels();
                return;
            }
            intent.addFlags(872415232);
            intent.putExtra("comeFrom", "mFromDesktop").getClass();
        }
        QSTileEx tileEx = getTileEx();
        QSTileEx.Companion companion = QSTileEx.Companion;
        tileEx.postStartActivityDismissingKeyguard(expandable, intent, false);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleLongClick(Expandable expandable) {
        handleClick(expandable);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        booleanState.label = this.mHost.getContext().getString(R.string.state_button_calculator);
        booleanState.value = true;
        booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_calculator_inactive);
        booleanState.contentDescription = this.mContext.getString(R.string.state_button_calculator);
        booleanState.expandedAccessibilityClassName = Button.class.getName();
        booleanState.state = 1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        Context context = this.mContext;
        return AppInfoUtil.isPackageExist(context, context.getString(R.string.calculator_os_package));
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = false;
        return booleanState;
    }
}
