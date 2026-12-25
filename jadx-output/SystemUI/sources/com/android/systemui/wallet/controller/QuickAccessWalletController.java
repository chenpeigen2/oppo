package com.android.systemui.wallet.controller;

import android.app.PendingIntent;
import android.app.role.RoleManager;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.os.UserHandle;
import android.service.quickaccesswallet.GetWalletCardsRequest;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.wallet.ui.WalletActivity;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class QuickAccessWalletController {
    public final Executor mBgExecutor;
    public final SystemClock mClock;
    public final Context mContext;
    public AnonymousClass1 mDefaultPaymentAppObserver;
    public QuickAccessWalletController$$ExternalSyntheticLambda0 mDefaultWalletAppObserver;
    public final Executor mExecutor;
    public long mQawClientCreatedTimeMillis;
    public QuickAccessWalletClient mQuickAccessWalletClient;
    public final RoleManager mRoleManager;
    public final SecureSettings mSecureSettings;
    public AnonymousClass2 mWalletPreferenceObserver;
    public int mWalletPreferenceChangeEvents = 0;
    public int mDefaultPaymentAppChangeEvents = 0;
    public int mDefaultWalletAppChangeEvents = 0;
    public boolean mWalletEnabled = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wallet.controller.QuickAccessWalletController$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 extends ContentObserver {
        public final /* synthetic */ QuickAccessWalletClient.OnWalletCardsRetrievedCallback val$cardsRetriever;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(QuickAccessWalletClient.OnWalletCardsRetrievedCallback onWalletCardsRetrievedCallback) {
            super(null);
            this.val$cardsRetriever = onWalletCardsRetrievedCallback;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            Executor executor = QuickAccessWalletController.this.mExecutor;
            QuickAccessWalletClient.OnWalletCardsRetrievedCallback onWalletCardsRetrievedCallback = this.val$cardsRetriever;
            QuickAccessWalletController$$ExternalSyntheticLambda2 quickAccessWalletController$$ExternalSyntheticLambda2 = new QuickAccessWalletController$$ExternalSyntheticLambda2(1);
            quickAccessWalletController$$ExternalSyntheticLambda2.f$0 = this;
            quickAccessWalletController$$ExternalSyntheticLambda2.f$1 = onWalletCardsRetrievedCallback;
            VarHandle.storeStoreFence();
            executor.execute(quickAccessWalletController$$ExternalSyntheticLambda2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wallet.controller.QuickAccessWalletController$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass2 extends ContentObserver {
        public AnonymousClass2() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            Executor executor = QuickAccessWalletController.this.mExecutor;
            QuickAccessWalletController$2$$ExternalSyntheticLambda0 quickAccessWalletController$2$$ExternalSyntheticLambda0 = new QuickAccessWalletController$2$$ExternalSyntheticLambda0();
            quickAccessWalletController$2$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(quickAccessWalletController$2$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WalletChangeEvent {
        public static final /* synthetic */ WalletChangeEvent[] $VALUES;
        public static final WalletChangeEvent DEFAULT_PAYMENT_APP_CHANGE;
        public static final WalletChangeEvent DEFAULT_WALLET_APP_CHANGE;
        public static final WalletChangeEvent WALLET_PREFERENCE_CHANGE;

        static {
            WalletChangeEvent walletChangeEvent = new WalletChangeEvent("DEFAULT_PAYMENT_APP_CHANGE", 0);
            DEFAULT_PAYMENT_APP_CHANGE = walletChangeEvent;
            WalletChangeEvent walletChangeEvent2 = new WalletChangeEvent("DEFAULT_WALLET_APP_CHANGE", 1);
            DEFAULT_WALLET_APP_CHANGE = walletChangeEvent2;
            WalletChangeEvent walletChangeEvent3 = new WalletChangeEvent("WALLET_PREFERENCE_CHANGE", 2);
            WALLET_PREFERENCE_CHANGE = walletChangeEvent3;
            $VALUES = new WalletChangeEvent[]{walletChangeEvent, walletChangeEvent2, walletChangeEvent3};
        }

        public static WalletChangeEvent valueOf(String str) {
            return (WalletChangeEvent) Enum.valueOf(WalletChangeEvent.class, str);
        }

        public static WalletChangeEvent[] values() {
            return (WalletChangeEvent[]) $VALUES.clone();
        }
    }

    public static void $r8$lambda$As3uYwwMMHndm6DsUV4UgXrtZHI(QuickAccessWalletController quickAccessWalletController, ActivityStarter activityStarter, ActivityTransitionAnimator.Controller controller, boolean z, PendingIntent pendingIntent) {
        if (pendingIntent != null) {
            activityStarter.postStartActivityDismissingKeyguard(pendingIntent, controller);
            return;
        }
        Intent intentCreateWalletIntent = !z ? quickAccessWalletController.mQuickAccessWalletClient.createWalletIntent() : null;
        if (intentCreateWalletIntent == null) {
            intentCreateWalletIntent = quickAccessWalletController.getSysUiWalletIntent();
        }
        Intent intent = intentCreateWalletIntent;
        UserHandle user = quickAccessWalletController.mQuickAccessWalletClient.getUser();
        if (z) {
            activityStarter.startActivity(intent, true, controller, true);
        } else {
            activityStarter.postStartActivityDismissingKeyguard(intent, 0, controller, null, user);
        }
    }

    public QuickAccessWalletController(Context context, Executor executor, Executor executor2, SecureSettings secureSettings, QuickAccessWalletClient quickAccessWalletClient, SystemClock systemClock, RoleManager roleManager) {
        this.mContext = context;
        this.mExecutor = executor;
        this.mBgExecutor = executor2;
        this.mSecureSettings = secureSettings;
        this.mRoleManager = roleManager;
        this.mQuickAccessWalletClient = quickAccessWalletClient;
        this.mClock = systemClock;
        ((SystemClockImpl) systemClock).getClass();
        this.mQawClientCreatedTimeMillis = android.os.SystemClock.elapsedRealtime();
    }

    private Intent getSysUiWalletIntent() {
        return new Intent(this.mContext, (Class<?>) WalletActivity.class).setAction("android.intent.action.VIEW");
    }

    private void setupDefaultPaymentAppObserver(QuickAccessWalletClient.OnWalletCardsRetrievedCallback onWalletCardsRetrievedCallback) {
        if (this.mDefaultPaymentAppObserver == null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(onWalletCardsRetrievedCallback);
            this.mDefaultPaymentAppObserver = anonymousClass1;
            this.mSecureSettings.registerContentObserverForUserSync("nfc_payment_default_component", false, (ContentObserver) anonymousClass1, -1);
        }
        this.mDefaultPaymentAppChangeEvents++;
    }

    private void setupDefaultWalletAppObserver(QuickAccessWalletClient.OnWalletCardsRetrievedCallback onWalletCardsRetrievedCallback) {
        if (this.mDefaultWalletAppObserver == null) {
            QuickAccessWalletController$$ExternalSyntheticLambda0 quickAccessWalletController$$ExternalSyntheticLambda0 = new QuickAccessWalletController$$ExternalSyntheticLambda0();
            quickAccessWalletController$$ExternalSyntheticLambda0.f$0 = this;
            quickAccessWalletController$$ExternalSyntheticLambda0.f$1 = onWalletCardsRetrievedCallback;
            VarHandle.storeStoreFence();
            this.mDefaultWalletAppObserver = quickAccessWalletController$$ExternalSyntheticLambda0;
            this.mRoleManager.addOnRoleHoldersChangedListenerAsUser(this.mExecutor, quickAccessWalletController$$ExternalSyntheticLambda0, UserHandle.ALL);
        }
        this.mDefaultWalletAppChangeEvents++;
    }

    public QuickAccessWalletClient getWalletClient() {
        return this.mQuickAccessWalletClient;
    }

    public final void queryWalletCards(QuickAccessWalletClient.OnWalletCardsRetrievedCallback onWalletCardsRetrievedCallback, int i) {
        ((SystemClockImpl) this.mClock).getClass();
        if (android.os.SystemClock.elapsedRealtime() - this.mQawClientCreatedTimeMillis > 600000) {
            Log.i("QAWController", "Re-creating the QAW client to avoid stale.");
            reCreateWalletClient();
        }
        if (!this.mQuickAccessWalletClient.isWalletFeatureAvailable()) {
            Log.d("QAWController", "QuickAccessWallet feature is not available.");
        } else {
            this.mQuickAccessWalletClient.getWalletCards(this.mBgExecutor, new GetWalletCardsRequest(this.mContext.getResources().getDimensionPixelSize(R.dimen.wallet_tile_card_view_width), this.mContext.getResources().getDimensionPixelSize(R.dimen.wallet_tile_card_view_height), this.mContext.getResources().getDimensionPixelSize(R.dimen.wallet_icon_size), i), onWalletCardsRetrievedCallback);
        }
    }

    public final void reCreateWalletClient() {
        this.mQuickAccessWalletClient = QuickAccessWalletClient.create(this.mContext, this.mBgExecutor);
        ((SystemClockImpl) this.mClock).getClass();
        this.mQawClientCreatedTimeMillis = android.os.SystemClock.elapsedRealtime();
    }

    public final void setupWalletChangeObservers(QuickAccessWalletClient.OnWalletCardsRetrievedCallback onWalletCardsRetrievedCallback, WalletChangeEvent... walletChangeEventArr) {
        for (WalletChangeEvent walletChangeEvent : walletChangeEventArr) {
            if (walletChangeEvent == WalletChangeEvent.WALLET_PREFERENCE_CHANGE) {
                if (this.mWalletPreferenceObserver == null) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                    this.mWalletPreferenceObserver = anonymousClass2;
                    this.mSecureSettings.registerContentObserverForUserSync("lockscreen_show_wallet", false, (ContentObserver) anonymousClass2, -1);
                }
                this.mWalletPreferenceChangeEvents++;
            } else if (walletChangeEvent == WalletChangeEvent.DEFAULT_PAYMENT_APP_CHANGE) {
                setupDefaultPaymentAppObserver(onWalletCardsRetrievedCallback);
            } else if (walletChangeEvent == WalletChangeEvent.DEFAULT_WALLET_APP_CHANGE) {
                setupDefaultWalletAppObserver(onWalletCardsRetrievedCallback);
            }
        }
    }

    public final void startQuickAccessUiIntent(ActivityStarter activityStarter, ActivityTransitionAnimator.Controller controller, boolean z) {
        QuickAccessWalletClient quickAccessWalletClient = this.mQuickAccessWalletClient;
        Executor executor = this.mExecutor;
        QuickAccessWalletController$$ExternalSyntheticLambda1 quickAccessWalletController$$ExternalSyntheticLambda1 = new QuickAccessWalletController$$ExternalSyntheticLambda1();
        quickAccessWalletController$$ExternalSyntheticLambda1.f$0 = this;
        quickAccessWalletController$$ExternalSyntheticLambda1.f$1 = activityStarter;
        quickAccessWalletController$$ExternalSyntheticLambda1.f$2 = controller;
        quickAccessWalletController$$ExternalSyntheticLambda1.f$3 = z;
        VarHandle.storeStoreFence();
        quickAccessWalletClient.getWalletPendingIntent(executor, quickAccessWalletController$$ExternalSyntheticLambda1);
    }

    public final void unregisterWalletChangeObservers(WalletChangeEvent... walletChangeEventArr) {
        QuickAccessWalletController$$ExternalSyntheticLambda0 quickAccessWalletController$$ExternalSyntheticLambda0;
        AnonymousClass1 anonymousClass1;
        AnonymousClass2 anonymousClass2;
        for (WalletChangeEvent walletChangeEvent : walletChangeEventArr) {
            WalletChangeEvent walletChangeEvent2 = WalletChangeEvent.WALLET_PREFERENCE_CHANGE;
            SecureSettings secureSettings = this.mSecureSettings;
            if (walletChangeEvent == walletChangeEvent2 && (anonymousClass2 = this.mWalletPreferenceObserver) != null) {
                int i = this.mWalletPreferenceChangeEvents - 1;
                this.mWalletPreferenceChangeEvents = i;
                if (i == 0) {
                    secureSettings.unregisterContentObserverSync(anonymousClass2);
                }
            } else if (walletChangeEvent == WalletChangeEvent.DEFAULT_PAYMENT_APP_CHANGE && (anonymousClass1 = this.mDefaultPaymentAppObserver) != null) {
                int i2 = this.mDefaultPaymentAppChangeEvents - 1;
                this.mDefaultPaymentAppChangeEvents = i2;
                if (i2 == 0) {
                    secureSettings.unregisterContentObserverSync(anonymousClass1);
                }
            } else if (walletChangeEvent == WalletChangeEvent.DEFAULT_WALLET_APP_CHANGE && (quickAccessWalletController$$ExternalSyntheticLambda0 = this.mDefaultWalletAppObserver) != null) {
                int i3 = this.mDefaultWalletAppChangeEvents - 1;
                this.mDefaultWalletAppChangeEvents = i3;
                if (i3 == 0) {
                    this.mRoleManager.removeOnRoleHoldersChangedListenerAsUser(quickAccessWalletController$$ExternalSyntheticLambda0, UserHandle.ALL);
                }
            }
        }
    }

    public final void updateWalletPreference() {
        this.mWalletEnabled = this.mQuickAccessWalletClient.isWalletServiceAvailable() && this.mQuickAccessWalletClient.isWalletFeatureAvailable() && this.mQuickAccessWalletClient.isWalletFeatureAvailableWhenDeviceLocked();
    }
}
