package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.service.quickaccesswallet.GetWalletCardsError;
import android.service.quickaccesswallet.GetWalletCardsResponse;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import android.service.quickaccesswallet.WalletCard;
import android.util.Log;
import android.widget.Button;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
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
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.wallet.controller.QuickAccessWalletController;
import com.android.systemui.wallet.util.WalletCardUtilsKt;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class QuickAccessWalletTile extends QSTileImpl {
    public final WalletCardRetriever mCardRetriever;

    @VisibleForTesting
    Drawable mCardViewDrawable;
    public final QuickAccessWalletController mController;
    public boolean mIsWalletUpdating;
    public final KeyguardStateController mKeyguardStateController;
    public CharSequence mLabel;
    public final PackageManager mPackageManager;
    public WalletCard mSelectedCard;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class WalletCardRetriever implements QuickAccessWalletClient.OnWalletCardsRetrievedCallback {
        public /* synthetic */ QuickAccessWalletTile this$0;

        public final void onWalletCardRetrievalError(GetWalletCardsError getWalletCardsError) {
            QuickAccessWalletTile quickAccessWalletTile = this.this$0;
            quickAccessWalletTile.mIsWalletUpdating = false;
            quickAccessWalletTile.mCardViewDrawable = null;
            quickAccessWalletTile.mSelectedCard = null;
            quickAccessWalletTile.refreshState(null);
        }

        public final void onWalletCardsRetrieved(GetWalletCardsResponse getWalletCardsResponse) {
            Log.i("QuickAccessWalletTile", "Successfully retrieved wallet cards.");
            this.this$0.mIsWalletUpdating = false;
            List<WalletCard> paymentCards = WalletCardUtilsKt.getPaymentCards(getWalletCardsResponse.getWalletCards());
            if (paymentCards.isEmpty()) {
                Log.d("QuickAccessWalletTile", "No wallet cards exist.");
                QuickAccessWalletTile quickAccessWalletTile = this.this$0;
                quickAccessWalletTile.mCardViewDrawable = null;
                quickAccessWalletTile.mSelectedCard = null;
                quickAccessWalletTile.refreshState(null);
                return;
            }
            int selectedIndex = getWalletCardsResponse.getSelectedIndex();
            if (selectedIndex >= paymentCards.size()) {
                Log.w("QuickAccessWalletTile", "Error retrieving cards: Invalid selected card index.");
                QuickAccessWalletTile quickAccessWalletTile2 = this.this$0;
                quickAccessWalletTile2.mSelectedCard = null;
                quickAccessWalletTile2.mCardViewDrawable = null;
                return;
            }
            this.this$0.mSelectedCard = paymentCards.get(selectedIndex);
            switch (this.this$0.mSelectedCard.getCardImage().getType()) {
                case 1:
                case 5:
                    QuickAccessWalletTile quickAccessWalletTile3 = this.this$0;
                    quickAccessWalletTile3.mCardViewDrawable = quickAccessWalletTile3.mSelectedCard.getCardImage().loadDrawable(this.this$0.mContext);
                    break;
                case 2:
                case 3:
                case 4:
                case 6:
                    this.this$0.mCardViewDrawable = null;
                    break;
                default:
                    Log.e("QuickAccessWalletTile", "Unknown icon type: " + this.this$0.mSelectedCard.getCardImage().getType());
                    this.this$0.mCardViewDrawable = null;
                    break;
            }
            this.this$0.refreshState(null);
        }
    }

    public QuickAccessWalletTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, KeyguardStateController keyguardStateController, PackageManager packageManager, SecureSettings secureSettings, QuickAccessWalletController quickAccessWalletController) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mLabel = this.mContext.getString(R.string.wallet_title);
        WalletCardRetriever walletCardRetriever = new WalletCardRetriever();
        walletCardRetriever.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCardRetriever = walletCardRetriever;
        this.mIsWalletUpdating = true;
        this.mController = quickAccessWalletController;
        this.mKeyguardStateController = keyguardStateController;
        this.mPackageManager = packageManager;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_wallet_inactive);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        QuickAccessWalletController quickAccessWalletController = this.mController;
        CharSequence serviceLabel = quickAccessWalletController != null ? quickAccessWalletController.getWalletClient().getServiceLabel() : null;
        return serviceLabel == null ? this.mLabel : serviceLabel;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        ActivityTransitionAnimator.Controller controllerActivityTransitionController = (expandable == null || ScrimUtil.isLowGaussianLevel(this.mContext, false)) ? null : expandable.activityTransitionController(32);
        QuickAccessWalletTile$$ExternalSyntheticLambda0 quickAccessWalletTile$$ExternalSyntheticLambda0 = new QuickAccessWalletTile$$ExternalSyntheticLambda0();
        quickAccessWalletTile$$ExternalSyntheticLambda0.f$0 = this;
        quickAccessWalletTile$$ExternalSyntheticLambda0.f$1 = controllerActivityTransitionController;
        VarHandle.storeStoreFence();
        this.mUiHandler.post(quickAccessWalletTile$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        this.mController.unregisterWalletChangeObservers(QuickAccessWalletController.WalletChangeEvent.DEFAULT_PAYMENT_APP_CHANGE, QuickAccessWalletController.WalletChangeEvent.DEFAULT_WALLET_APP_CHANGE);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (z) {
            QuickAccessWalletController.WalletChangeEvent[] walletChangeEventArr = {QuickAccessWalletController.WalletChangeEvent.DEFAULT_PAYMENT_APP_CHANGE, QuickAccessWalletController.WalletChangeEvent.DEFAULT_WALLET_APP_CHANGE};
            QuickAccessWalletController quickAccessWalletController = this.mController;
            WalletCardRetriever walletCardRetriever = this.mCardRetriever;
            quickAccessWalletController.setupWalletChangeObservers(walletCardRetriever, walletChangeEventArr);
            if (!quickAccessWalletController.getWalletClient().isWalletServiceAvailable() || !quickAccessWalletController.getWalletClient().isWalletFeatureAvailable()) {
                Log.i("QuickAccessWalletTile", "QAW service is unavailable, recreating the wallet client.");
                quickAccessWalletController.reCreateWalletClient();
            }
            quickAccessWalletController.queryWalletCards(walletCardRetriever, 1);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        this.mLabel = this.mContext.getString(R.string.wallet_title);
        QuickAccessWalletController quickAccessWalletController = this.mController;
        CharSequence serviceLabel = quickAccessWalletController.getWalletClient().getServiceLabel();
        if (serviceLabel == null) {
            serviceLabel = this.mLabel;
        }
        state.label = serviceLabel;
        state.functionName.setMainText(serviceLabel);
        state.contentDescription = state.label;
        boolean zIsUnlocked = this.mKeyguardStateController.isUnlocked();
        if (quickAccessWalletController.getWalletClient().isWalletServiceAvailable() && quickAccessWalletController.getWalletClient().isWalletFeatureAvailable()) {
            WalletCard walletCard = this.mSelectedCard;
            if (walletCard != null) {
                state.state = !zIsUnlocked ? 1 : 2;
                state.secondaryLabel = walletCard.getContentDescription();
                state.sideViewCustomDrawable = this.mCardViewDrawable;
            } else {
                state.state = 1;
                state.secondaryLabel = this.mContext.getString(this.mIsWalletUpdating ? R.string.wallet_secondary_label_updating : R.string.wallet_secondary_label_no_card);
                state.sideViewCustomDrawable = null;
            }
            state.stateDescription = state.secondaryLabel;
        } else {
            state.state = 0;
            state.secondaryLabel = null;
            state.sideViewCustomDrawable = null;
        }
        state.expandedAccessibilityClassName = Button.class.getName();
        int i = state.state;
        if (i == 1) {
            state.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_wallet_inactive);
        } else if (i != 2) {
            state.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_wallet_unavailable);
        } else {
            state.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_wallet_active);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion()) {
            return (this.mHost.getUserId() == 0 && this.mController.mRoleManager.isRoleAvailable("android.app.role.WALLET")) ? !this.mPackageManager.hasSystemFeature("org.chromium.arc") : this.mPackageManager.hasSystemFeature("android.hardware.nfc.hce") && !this.mPackageManager.hasSystemFeature("org.chromium.arc");
        }
        return false;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.State state = new QSTile.State();
        state.handlesLongClick = false;
        state.toggleable = false;
        return state;
    }
}
