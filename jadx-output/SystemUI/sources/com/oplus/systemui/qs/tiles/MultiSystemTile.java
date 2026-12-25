package com.oplus.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Button;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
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
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MultiSystemTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "multisystem";
    private final KeyguardRepository keyguardRepository;
    private final PanelInteractor panelInteractor;
    private final Runnable userSwitchRunnable;
    private final UserSwitcherInteractor userSwitcherInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MultiSystemTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, KeyguardRepository keyguardRepository, UserSwitcherInteractor userSwitcherInteractor, PanelInteractor panelInteractor) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.keyguardRepository = keyguardRepository;
        this.userSwitcherInteractor = userSwitcherInteractor;
        this.panelInteractor = panelInteractor;
        MultiSystemTile$userSwitchRunnable$1 multiSystemTile$userSwitchRunnable$1 = new MultiSystemTile$userSwitchRunnable$1();
        multiSystemTile$userSwitchRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userSwitchRunnable = multiSystemTile$userSwitchRunnable$1;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_multi_system_inactive);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 156;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_multi_system);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        if (((QSTile.BooleanState) getState()).state == 0) {
            return;
        }
        ((PanelInteractorImpl) this.panelInteractor).forceCollapsePanels();
        this.mClickHandler.postDelayed(this.userSwitchRunnable, 500L);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleLongClick(Expandable expandable) {
        handleClick(expandable);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        boolean zM5959isKeyguardShowing = ((KeyguardRepositoryImpl) this.keyguardRepository).m5959isKeyguardShowing();
        booleanState.icon = zM5959isKeyguardShowing ? QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_multi_system_unavailable) : QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_multi_system_inactive);
        booleanState.state = !zM5959isKeyguardShowing ? 1 : 0;
        booleanState.label = this.mHost.getContext().getString(R.string.state_button_multi_system);
        booleanState.contentDescription = this.mContext.getString(R.string.state_button_multi_system);
        booleanState.expandedAccessibilityClassName = Button.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        int userId = getHost().getUserId();
        boolean zIsMultiSystemUserId = OplusMultiUserManager.getInstance().isMultiSystemUserId(userId);
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            sbM16m.append("isAvailable: isInMultiSystem=" + zIsMultiSystemUserId + ", currentUser=" + userId);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        return zIsMultiSystemUserId;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = false;
        return booleanState;
    }
}
