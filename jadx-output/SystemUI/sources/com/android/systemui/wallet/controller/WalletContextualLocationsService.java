package com.android.systemui.wallet.controller;

import android.app.role.RoleManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Parcel;
import android.service.quickaccesswallet.WalletCard;
import android.util.Log;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LifecycleService;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.wallet.controller.IWalletContextualLocationsService;
import com.android.systemui.wallet.controller.WalletContextualLocationsService;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WalletContextualLocationsService extends LifecycleService {
    public static final Companion Companion = new Companion();
    private static final String ROLE_SYSTEM_UI_INTELLIGENCE = "android.app.role.SYSTEM_UI_INTELLIGENCE";
    private static final String TAG = "WalletContextualLocationsService";
    private final CoroutineDispatcher backgroundDispatcher;
    private final IWalletContextualLocationsService.Stub binder;
    private final WalletContextualSuggestionsController controller;
    private final FeatureFlags featureFlags;
    private IWalletCardsUpdatedListener listener;
    private CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wallet.controller.WalletContextualLocationsService$onBind$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.wallet.controller.WalletContextualLocationsService$onBind$1$1, reason: invalid class name and collision with other inner class name */
        public final class C06231 implements FlowCollector {
            public /* synthetic */ WalletContextualLocationsService this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                List<WalletCard> list = (List) obj;
                Log.i(WalletContextualLocationsService.TAG, "Number of cards registered " + list.size());
                try {
                    IWalletCardsUpdatedListener iWalletCardsUpdatedListener = this.this$0.listener;
                    if (iWalletCardsUpdatedListener != null) {
                        iWalletCardsUpdatedListener.registerNewWalletCards(list);
                    }
                } catch (DeadObjectException unused) {
                    Log.e(WalletContextualLocationsService.TAG, "Failed to register wallet cards because IWalletCardsUpdatedListener is dead");
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WalletContextualLocationsService.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow allWalletCards = WalletContextualLocationsService.this.controller.getAllWalletCards();
                WalletContextualLocationsService walletContextualLocationsService = WalletContextualLocationsService.this;
                C06231 c06231 = new C06231();
                c06231.this$0 = walletContextualLocationsService;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (allWalletCards.collect(c06231, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    public WalletContextualLocationsService(CoroutineDispatcher coroutineDispatcher, WalletContextualSuggestionsController walletContextualSuggestionsController, FeatureFlags featureFlags) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.controller = walletContextualSuggestionsController;
        this.featureFlags = featureFlags;
        this.scope = LifecycleOwnerKt.getLifecycleScope(this);
        this.binder = new IWalletContextualLocationsService.Stub() { // from class: com.android.systemui.wallet.controller.WalletContextualLocationsService$binder$1
            @Override // com.android.systemui.wallet.controller.IWalletContextualLocationsService
            public void addWalletCardsUpdatedListener(IWalletCardsUpdatedListener iWalletCardsUpdatedListener) {
                this.this$0.addWalletCardsUpdatedListenerInternal(iWalletCardsUpdatedListener);
            }

            @Override // com.android.systemui.wallet.controller.IWalletContextualLocationsService.Stub, android.os.Binder
            public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
                List listEmptyList;
                boolean zIsPrivilegedApp;
                WalletContextualLocationsService walletContextualLocationsService = this.this$0;
                WalletContextualLocationsService.Companion companion = WalletContextualLocationsService.Companion;
                walletContextualLocationsService.getClass();
                int callingUid = Binder.getCallingUid();
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    String[] packagesForUid = walletContextualLocationsService.getPackageManager().getPackagesForUid(callingUid);
                    boolean z = false;
                    if (packagesForUid != null && packagesForUid.length != 0) {
                        RoleManager roleManager = (RoleManager) walletContextualLocationsService.getSystemService(RoleManager.class);
                        if (roleManager == null || (listEmptyList = roleManager.getRoleHolders("android.app.role.SYSTEM_UI_INTELLIGENCE")) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        int length = packagesForUid.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                break;
                            }
                            String str = packagesForUid[i3];
                            if (listEmptyList.contains(str)) {
                                try {
                                    zIsPrivilegedApp = walletContextualLocationsService.getPackageManager().getApplicationInfo(str, 0).isPrivilegedApp();
                                } catch (PackageManager.NameNotFoundException unused) {
                                    zIsPrivilegedApp = false;
                                }
                                if (zIsPrivilegedApp) {
                                    z = true;
                                    break;
                                }
                            }
                            i3++;
                        }
                    }
                    if (z) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    throw new SecurityException("Caller is not allowed.");
                } finally {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                }
            }

            @Override // com.android.systemui.wallet.controller.IWalletContextualLocationsService
            public void onWalletContextualLocationsStateUpdated(List<String> list) {
                this.this$0.onWalletContextualLocationsStateUpdatedInternal(list);
            }
        };
    }

    public final void addWalletCardsUpdatedListenerInternal(IWalletCardsUpdatedListener iWalletCardsUpdatedListener) {
        if (this.featureFlags.isEnabled(Flags.ENABLE_WALLET_CONTEXTUAL_LOYALTY_CARDS)) {
            this.listener = iWalletCardsUpdatedListener;
            List<WalletCard> list = (List) this.controller.getAllWalletCards().getValue();
            if (list.isEmpty()) {
                return;
            }
            Log.i(TAG, "Number of cards registered " + list.size());
            iWalletCardsUpdatedListener.registerNewWalletCards(list);
        }
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public IBinder onBind(Intent intent) {
        super.onBind(intent);
        CoroutineTracingKt.launchTraced$default(this.scope, null, this.backgroundDispatcher, null, new AnonymousClass1(null), 5);
        return this.binder;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.listener = null;
    }

    public final void onWalletContextualLocationsStateUpdatedInternal(List<String> list) {
        if (this.featureFlags.isEnabled(Flags.ENABLE_WALLET_CONTEXTUAL_LOYALTY_CARDS)) {
            Log.i(TAG, "Entered store " + list);
            this.controller.setSuggestionCardIds(CollectionsKt___CollectionsKt.toSet(list));
        }
    }

    public WalletContextualLocationsService(CoroutineDispatcher coroutineDispatcher, WalletContextualSuggestionsController walletContextualSuggestionsController, FeatureFlags featureFlags, CoroutineScope coroutineScope) {
        this(coroutineDispatcher, walletContextualSuggestionsController, featureFlags);
        this.scope = coroutineScope;
    }
}
