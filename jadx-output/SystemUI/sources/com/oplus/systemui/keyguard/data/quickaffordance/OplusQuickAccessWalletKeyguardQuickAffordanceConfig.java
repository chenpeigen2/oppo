package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.wallet.controller.QuickAccessWalletController;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.OplusPreviewInflater;
import dagger.Lazy;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQuickAccessWalletKeyguardQuickAffordanceConfig extends OplusStartButtonAffordanceConfig {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQuickAccessWalletKeyguardQuickAffordanceConfig";
    private final Lazy activityStarter;
    private final String key;
    private final Flow lockScreenState;
    private final Lazy oplusKeyguardBottomAreaControllerLazy;
    public final int pickerIconResourceId;
    private final Lazy walletController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.data.quickaffordance.OplusQuickAccessWalletKeyguardQuickAffordanceConfig$getPickerScreenState$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OplusQuickAccessWalletKeyguardQuickAffordanceConfig.this.getPickerScreenState(this);
        }
    }

    public OplusQuickAccessWalletKeyguardQuickAffordanceConfig(Context context, Lazy lazy, Lazy lazy2, Lazy lazy3) {
        super(context);
        this.walletController = lazy;
        this.oplusKeyguardBottomAreaControllerLazy = lazy2;
        this.activityStarter = lazy3;
        this.key = "wallet";
        this.pickerIconResourceId = R.drawable.affordance_pay_new;
        this.lockScreenState = FlowKt.combine(((OplusKeyguardBottomAreaController) lazy2.get()).updateQuickAffordanceFlow(), FlowConflatedKt.conflatedCallbackFlow(new OplusQuickAccessWalletKeyguardQuickAffordanceConfig$walletConfigFlow$1(this, null)), new OplusQuickAccessWalletKeyguardQuickAffordanceConfig$lockScreenState$1(this, null));
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return this.key;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ boolean getOnTriggeredWithKeyguardExit() {
        return super.getOnTriggeredWithKeyguardExit();
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return this.pickerIconResourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getPickerScreenState(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.oplus.systemui.keyguard.data.quickaffordance.OplusQuickAccessWalletKeyguardQuickAffordanceConfig.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.oplus.systemui.keyguard.data.quickaffordance.OplusQuickAccessWalletKeyguardQuickAffordanceConfig$getPickerScreenState$1 r0 = (com.oplus.systemui.keyguard.data.quickaffordance.OplusQuickAccessWalletKeyguardQuickAffordanceConfig.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.keyguard.data.quickaffordance.OplusQuickAccessWalletKeyguardQuickAffordanceConfig$getPickerScreenState$1 r0 = new com.oplus.systemui.keyguard.data.quickaffordance.OplusQuickAccessWalletKeyguardQuickAffordanceConfig$getPickerScreenState$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L87
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r7)
            dagger.Lazy r7 = r6.walletController
            java.lang.Object r7 = r7.get()
            com.android.systemui.wallet.controller.QuickAccessWalletController r7 = (com.android.systemui.wallet.controller.QuickAccessWalletController) r7
            android.service.quickaccesswallet.QuickAccessWalletClient r7 = r7.getWalletClient()
            boolean r7 = r7.isWalletServiceAvailable()
            if (r7 != 0) goto L48
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$PickerScreenState$UnavailableOnDevice r6 = com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE
            return r6
        L48:
            dagger.Lazy r7 = r6.walletController
            java.lang.Object r7 = r7.get()
            com.android.systemui.wallet.controller.QuickAccessWalletController r7 = (com.android.systemui.wallet.controller.QuickAccessWalletController) r7
            boolean r7 = r7.mWalletEnabled
            if (r7 == 0) goto L96
            r0.label = r4
            kotlinx.coroutines.CancellableContinuationImpl r7 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r0)
            r7.<init>(r2, r4)
            r7.initCancellability()
            com.oplus.systemui.keyguard.data.quickaffordance.OplusQuickAccessWalletKeyguardQuickAffordanceConfig$queryCards$2$callback$1 r2 = new com.oplus.systemui.keyguard.data.quickaffordance.OplusQuickAccessWalletKeyguardQuickAffordanceConfig$queryCards$2$callback$1
            r2.<init>()
            r2.$continuation = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            dagger.Lazy r5 = r6.walletController
            java.lang.Object r5 = r5.get()
            com.android.systemui.wallet.controller.QuickAccessWalletController r5 = (com.android.systemui.wallet.controller.QuickAccessWalletController) r5
            r5.queryWalletCards(r2, r4)
            java.lang.Object r7 = r7.getResult()
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r2) goto L84
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L84:
            if (r7 != r1) goto L87
            return r1
        L87:
            java.util.List r7 = (java.util.List) r7
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L90
            goto L96
        L90:
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$PickerScreenState$Default r6 = new com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$PickerScreenState$Default
            r6.<init>(r3)
            return r6
        L96:
            dagger.Lazy r7 = r6.walletController
            java.lang.Object r7 = r7.get()
            com.android.systemui.wallet.controller.QuickAccessWalletController r7 = (com.android.systemui.wallet.controller.QuickAccessWalletController) r7
            android.service.quickaccesswallet.QuickAccessWalletClient r7 = r7.getWalletClient()
            android.content.Intent r7 = r7.createWalletSettingsIntent()
            if (r7 == 0) goto Lbb
            android.content.Context r0 = r6.getContext()
            java.lang.String r1 = r6.pickerName()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2131953777(0x7f130871, float:1.9544035E38)
            java.lang.String r3 = r0.getString(r2, r1)
        Lbb:
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$PickerScreenState$Disabled r0 = new com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$PickerScreenState$Disabled
            android.content.Context r6 = r6.getContext()
            r1 = 2131957265(0x7f131611, float:1.955111E38)
            java.lang.String r6 = r6.getString(r1)
            r0.<init>(r6, r3, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.data.quickaffordance.OplusQuickAccessWalletKeyguardQuickAffordanceConfig.getPickerScreenState(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public View getPreview(Context context) {
        return OplusPreviewInflater.Companion.getInstance(context).inflatePreview(((QuickAccessWalletController) this.walletController.get()).getWalletClient().createWalletIntent());
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        ((QuickAccessWalletController) this.walletController.get()).startQuickAccessUiIntent((ActivityStarter) this.activityStarter.get(), expandable != null ? expandable.activityTransitionController(null) : null, true);
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return getContext().getString(R.string.accessibility_wallet_button);
    }
}
