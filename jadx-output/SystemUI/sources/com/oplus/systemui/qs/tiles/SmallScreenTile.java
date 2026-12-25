package com.oplus.systemui.qs.tiles;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.view.OplusScreenDragUtil;
import android.view.OplusWindowManager;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.app.OplusSplitScreenObserver;
import com.oplus.splitscreen.OplusSplitScreenManager;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.Util;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SmallScreenTile extends QSTileImpl {
    public boolean mClickSuccessed;
    public boolean mIsDocked;
    public boolean mIsInFreeFromMode;
    public final KeyguardStateController mKeyguard;
    public final AnonymousClass3 mKeyguardCallback;
    public boolean mListening;
    public final OplusSplitScreenObserver mOplusSplitScreenObserver;
    public int mOrientation;
    public final SmallScreenTile$$ExternalSyntheticLambda0 mRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.SmallScreenTile$3, reason: invalid class name */
    public final class AnonymousClass3 implements KeyguardStateController.Callback {
        public /* synthetic */ SmallScreenTile this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            SmallScreenTile smallScreenTile = this.this$0;
            LogUtil.d(LogUtil.TAG_QS, smallScreenTile.TAG, "onKeyguardShowingChanged");
            smallScreenTile.refreshState(null);
        }
    }

    public SmallScreenTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, KeyguardStateController keyguardStateController) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mClickSuccessed = true;
        this.mIsDocked = false;
        this.mIsInFreeFromMode = false;
        this.mOrientation = 0;
        SmallScreenTile$$ExternalSyntheticLambda0 smallScreenTile$$ExternalSyntheticLambda0 = new SmallScreenTile$$ExternalSyntheticLambda0();
        smallScreenTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRunnable = smallScreenTile$$ExternalSyntheticLambda0;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardCallback = anonymousClass3;
        this.mOplusSplitScreenObserver = new OplusSplitScreenObserver() { // from class: com.oplus.systemui.qs.tiles.SmallScreenTile.4
            public void onStateChanged(String str, Bundle bundle) {
                if ("splitScreenModeChange".equals(str)) {
                    LogUtil.d(LogUtil.TAG_QS, SmallScreenTile.this.TAG, "split screen mode changed");
                    SmallScreenTile.this.refreshState(null);
                }
            }
        };
        this.mKeyguard = keyguardStateController;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_smallscreen_inactive);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return AFConstants.ACTION_DEVICE_ACCEPTED;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_smallscreen);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        boolean z = this.mIsDocked;
        KeyguardStateController keyguardStateController = this.mKeyguard;
        if (!z && !this.mIsInFreeFromMode && this.mClickSuccessed && !((KeyguardStateControllerImpl) keyguardStateController).mShowing && this.mOrientation == 1) {
            this.mClickSuccessed = false;
            this.mHandler.postDelayed(this.mRunnable, 3000L);
            return;
        }
        String str = this.TAG;
        StringBuilder sb = new StringBuilder("handleTouchUp failure !! isDocked = ");
        sb.append(this.mIsDocked);
        sb.append(" mClickSuccessed ");
        sb.append(this.mClickSuccessed);
        sb.append(" KeyGuardisShowing= ");
        sb.append(((KeyguardStateControllerImpl) keyguardStateController).mShowing);
        sb.append(" mOrientation ");
        sb.append(this.mOrientation);
        sb.append("  mIsInFreeFromMode ");
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, str, sb, this.mIsInFreeFromMode);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        this.mHandler.removeCallbacks(this.mRunnable);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleLongClick(Expandable expandable) {
        handleClick(expandable);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (this.mListening == z) {
            return;
        }
        this.mClickSuccessed = true;
        this.mListening = z;
        AnonymousClass3 anonymousClass3 = this.mKeyguardCallback;
        KeyguardStateController keyguardStateController = this.mKeyguard;
        if (!z) {
            OplusSplitScreenManager.getInstance().unregisterSplitScreenObserver(this.mOplusSplitScreenObserver);
            ((KeyguardStateControllerImpl) keyguardStateController).removeCallback(anonymousClass3);
        } else {
            OplusSplitScreenManager.getInstance().registerSplitScreenObserver(this.mOplusSplitScreenObserver);
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
            keyguardStateControllerImpl.getClass();
            keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) anonymousClass3);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        boolean zIsInSplitScreenMode;
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        this.mOrientation = this.mContext.getResources().getConfiguration().orientation;
        try {
            Uri uri = Util.ROM_UPDATE_CONTENT_URI;
            try {
                zIsInSplitScreenMode = OplusSplitScreenManager.getInstance().isInSplitScreenMode();
            } catch (Exception e) {
                LogUtil.e(LogUtil.TAG_COMMON, "Util", "isInMultiWindowMode e=", e);
                zIsInSplitScreenMode = false;
            }
            this.mIsDocked = zIsInSplitScreenMode;
            this.mIsInFreeFromMode = false;
            if (!zIsInSplitScreenMode) {
                this.mIsInFreeFromMode = new OplusWindowManager().isInFreeformMode();
            }
        } catch (RemoteException e2) {
            LogUtil.d(LogUtil.TAG_QS, this.TAG, "getDockedStackSide  isInFreeformMode  error " + e2.getMessage());
        }
        String str = this.TAG;
        StringBuilder sb = new StringBuilder("SmallScreenTile isDocked = ");
        sb.append(this.mIsDocked);
        sb.append(" KeyGuardIsShowing= ");
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguard;
        sb.append(keyguardStateControllerImpl.mShowing);
        sb.append(" mOrientation ");
        sb.append(this.mOrientation);
        sb.append("  mIsInFreeFromMode ");
        ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_QS, str, sb, this.mIsInFreeFromMode);
        if (keyguardStateControllerImpl.mShowing || this.mIsDocked || this.mIsInFreeFromMode || this.mOrientation == 2) {
            booleanState.state = 0;
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_smallscreen_unavailable);
        } else if (OplusScreenDragUtil.isDragState()) {
            booleanState.state = 2;
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_smallscreen_active);
        } else {
            booleanState.state = 1;
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_smallscreen_inactive);
        }
        if (booleanState.value != OplusScreenDragUtil.isDragState()) {
            OplusScreenDragUtil.isDragState();
        }
        booleanState.label = this.mHost.getContext().getString(R.string.state_button_smallscreen);
        booleanState.value = OplusScreenDragUtil.isDragState();
        booleanState.contentDescription = this.mContext.getString(R.string.state_button_smallscreen);
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return false;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = false;
        return booleanState;
    }
}
