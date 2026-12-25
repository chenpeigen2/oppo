package com.android.systemui.wallet.ui;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.service.quickaccesswallet.GetWalletCardsError;
import android.service.quickaccesswallet.GetWalletCardsRequest;
import android.service.quickaccesswallet.GetWalletCardsResponse;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import android.service.quickaccesswallet.SelectWalletCardRequest;
import android.service.quickaccesswallet.WalletCard;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.wallet.ui.WalletCardCarousel;
import com.android.systemui.wallet.util.WalletCardUtilsKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WalletScreenController implements WalletCardCarousel.OnSelectionListener, QuickAccessWalletClient.OnWalletCardsRetrievedCallback, KeyguardStateController.Callback {
    public final ActivityStarter mActivityStarter;
    public final WalletCardCarousel mCardCarousel;
    public WalletActivity mContext;
    public final Executor mExecutor;
    public final FalsingManager mFalsingManager;
    public final Handler mHandler;

    @VisibleForTesting
    boolean mIsDismissed;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final SharedPreferences mPrefs;

    @VisibleForTesting
    String mSelectedCardId;
    public final WalletScreenController$$ExternalSyntheticLambda0 mSelectionRunnable;
    public final UiEventLogger mUiEventLogger;
    public final QuickAccessWalletClient mWalletClient;
    public final WalletView mWalletView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wallet.ui.WalletScreenController$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnLayoutChangeListener {
        public /* synthetic */ WalletScreenController this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.this$0.mWalletView.removeOnLayoutChangeListener(this);
            this.this$0.mPrefs.edit().putInt("wallet_view_height", i4 - i2).apply();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    class QAWalletCardViewInfo implements WalletCardViewInfo {
        public Drawable mCardDrawable;
        public Drawable mIconDrawable;
        public WalletCard mWalletCard;

        @Override // com.android.systemui.wallet.ui.WalletCardViewInfo
        public Drawable getCardDrawable() {
            return this.mCardDrawable;
        }

        @Override // com.android.systemui.wallet.ui.WalletCardViewInfo
        public String getCardId() {
            return this.mWalletCard.getCardId();
        }

        @Override // com.android.systemui.wallet.ui.WalletCardViewInfo
        public CharSequence getContentDescription() {
            return this.mWalletCard.getContentDescription();
        }

        @Override // com.android.systemui.wallet.ui.WalletCardViewInfo
        public Drawable getIcon() {
            return this.mIconDrawable;
        }

        @Override // com.android.systemui.wallet.ui.WalletCardViewInfo
        public CharSequence getLabel() {
            CharSequence cardLabel = this.mWalletCard.getCardLabel();
            return cardLabel == null ? "" : cardLabel;
        }

        @Override // com.android.systemui.wallet.ui.WalletCardViewInfo
        public PendingIntent getPendingIntent() {
            return this.mWalletCard.getPendingIntent();
        }
    }

    public WalletScreenController(WalletActivity walletActivity, WalletView walletView, QuickAccessWalletClient quickAccessWalletClient, ActivityStarter activityStarter, Executor executor, Handler handler, UserTracker userTracker, FalsingManager falsingManager, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, UiEventLogger uiEventLogger) {
        WalletScreenController$$ExternalSyntheticLambda0 walletScreenController$$ExternalSyntheticLambda0 = new WalletScreenController$$ExternalSyntheticLambda0();
        walletScreenController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSelectionRunnable = walletScreenController$$ExternalSyntheticLambda0;
        this.mContext = walletActivity;
        this.mWalletClient = quickAccessWalletClient;
        this.mActivityStarter = activityStarter;
        this.mExecutor = executor;
        this.mHandler = handler;
        this.mFalsingManager = falsingManager;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mKeyguardStateController = keyguardStateController;
        this.mUiEventLogger = uiEventLogger;
        this.mPrefs = userTracker.getUserContext().getSharedPreferences("WalletScreenCtrl", 0);
        this.mWalletView = walletView;
        walletView.setMinimumHeight(getExpectedMinHeight());
        walletView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        WalletCardCarousel cardCarousel = walletView.getCardCarousel();
        this.mCardCarousel = cardCarousel;
        if (cardCarousel != null) {
            cardCarousel.setSelectionListener(this);
        }
    }

    private int getExpectedMinHeight() {
        int i = this.mPrefs.getInt("wallet_view_height", -1);
        return i == -1 ? this.mContext.getResources().getDimensionPixelSize(R.dimen.min_wallet_empty_height) : i;
    }

    public final void onCardSelected(WalletCardViewInfo walletCardViewInfo) {
        if (this.mIsDismissed) {
            return;
        }
        String str = this.mSelectedCardId;
        if (str != null && !str.equals(walletCardViewInfo.getCardId())) {
            this.mUiEventLogger.log(WalletUiEvent.QAW_CHANGE_CARD);
        }
        this.mSelectedCardId = walletCardViewInfo.getCardId();
        selectCard();
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardFadingAwayChanged() {
        queryWalletCards();
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onUnlockedChanged() {
        queryWalletCards();
    }

    public final void onWalletCardRetrievalError(GetWalletCardsError getWalletCardsError) {
        Handler handler = this.mHandler;
        WalletScreenController$$ExternalSyntheticLambda3 walletScreenController$$ExternalSyntheticLambda3 = new WalletScreenController$$ExternalSyntheticLambda3();
        walletScreenController$$ExternalSyntheticLambda3.f$0 = this;
        walletScreenController$$ExternalSyntheticLambda3.f$1 = getWalletCardsError;
        VarHandle.storeStoreFence();
        handler.post(walletScreenController$$ExternalSyntheticLambda3);
    }

    public final void onWalletCardsRetrieved(GetWalletCardsResponse getWalletCardsResponse) {
        if (this.mIsDismissed) {
            return;
        }
        Log.i("WalletScreenCtrl", "Successfully retrieved wallet cards.");
        Stream<WalletCard> stream = WalletCardUtilsKt.getPaymentCards(getWalletCardsResponse.getWalletCards()).stream();
        WalletScreenController$$ExternalSyntheticLambda1 walletScreenController$$ExternalSyntheticLambda1 = new WalletScreenController$$ExternalSyntheticLambda1();
        walletScreenController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        List list = (List) stream.map(walletScreenController$$ExternalSyntheticLambda1).collect(Collectors.toList());
        Handler handler = this.mHandler;
        WalletScreenController$$ExternalSyntheticLambda2 walletScreenController$$ExternalSyntheticLambda2 = new WalletScreenController$$ExternalSyntheticLambda2();
        walletScreenController$$ExternalSyntheticLambda2.f$0 = this;
        walletScreenController$$ExternalSyntheticLambda2.f$1 = list;
        walletScreenController$$ExternalSyntheticLambda2.f$2 = getWalletCardsResponse;
        VarHandle.storeStoreFence();
        handler.post(walletScreenController$$ExternalSyntheticLambda2);
    }

    public final void queryWalletCards() {
        if (this.mIsDismissed) {
            return;
        }
        int cardWidthPx = this.mCardCarousel.getCardWidthPx();
        int cardHeightPx = this.mCardCarousel.getCardHeightPx();
        if (cardWidthPx == 0 || cardHeightPx == 0) {
            return;
        }
        this.mWalletView.setVisibility(0);
        this.mWalletView.mErrorView.setVisibility(8);
        this.mWalletClient.getWalletCards(this.mExecutor, new GetWalletCardsRequest(cardWidthPx, cardHeightPx, this.mContext.getResources().getDimensionPixelSize(R.dimen.wallet_screen_header_icon_size), 10), this);
    }

    public final void selectCard() {
        this.mHandler.removeCallbacks(this.mSelectionRunnable);
        String str = this.mSelectedCardId;
        if (this.mIsDismissed || str == null) {
            return;
        }
        this.mWalletClient.selectWalletCard(new SelectWalletCardRequest(str));
        this.mHandler.postDelayed(this.mSelectionRunnable, 30000L);
    }

    public final void showEmptyStateView() {
        Drawable logo = this.mWalletClient.getLogo();
        CharSequence serviceLabel = this.mWalletClient.getServiceLabel();
        CharSequence shortcutLongLabel = this.mWalletClient.getShortcutLongLabel();
        Intent intentCreateWalletIntent = this.mWalletClient.createWalletIntent();
        if (logo == null || TextUtils.isEmpty(serviceLabel) || TextUtils.isEmpty(shortcutLongLabel) || intentCreateWalletIntent == null) {
            Log.w("WalletScreenCtrl", "QuickAccessWalletService manifest entry mis-configured");
            this.mWalletView.setVisibility(8);
            this.mPrefs.edit().putInt("wallet_view_height", 0).apply();
        } else {
            WalletView walletView = this.mWalletView;
            WalletScreenController$$ExternalSyntheticLambda4 walletScreenController$$ExternalSyntheticLambda4 = new WalletScreenController$$ExternalSyntheticLambda4();
            walletScreenController$$ExternalSyntheticLambda4.f$0 = this;
            walletScreenController$$ExternalSyntheticLambda4.f$1 = intentCreateWalletIntent;
            VarHandle.storeStoreFence();
            walletView.showEmptyStateView(logo, serviceLabel, shortcutLongLabel, walletScreenController$$ExternalSyntheticLambda4);
        }
    }
}
