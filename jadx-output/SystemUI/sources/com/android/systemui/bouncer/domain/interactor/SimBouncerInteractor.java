package com.android.systemui.bouncer.domain.interactor;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.UserHandle;
import android.telephony.SubscriptionInfo;
import android.telephony.TelephonyManager;
import android.telephony.euicc.EuiccManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.bouncer.data.repository.SimBouncerRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.util.PluralMessageFormaterKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SimBouncerInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BouncerSimInteractor";
    private final MutableSharedFlow _bouncerMessageChanged;
    private final Context applicationContext;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final SharedFlow bouncerMessageChanged;
    private final StateFlow errorDialogMessage;
    private final EuiccManager euiccManager;
    private final StateFlow isAnySimSecure;
    private final StateFlow isLockedEsim;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final SimBouncerRepository repository;
    private final Resources resources;
    private final StateFlow subId;
    private final TelephonyManager telephonyManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.domain.interactor.SimBouncerInteractor$disableEsim$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SubscriptionInfo $activeSubscription;
        final /* synthetic */ PendingIntent $callbackIntent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SubscriptionInfo subscriptionInfo, PendingIntent pendingIntent, Continuation continuation) {
            super(2, continuation);
            this.$activeSubscription = subscriptionInfo;
            this.$callbackIntent = pendingIntent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SimBouncerInteractor.this.new AnonymousClass1(this.$activeSubscription, this.$callbackIntent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (SimBouncerInteractor.this.euiccManager != null) {
                SimBouncerInteractor.this.euiccManager.switchToSubscription(-1, this.$activeSubscription.getPortIndex(), this.$callbackIntent);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.domain.interactor.SimBouncerInteractor$resetSimPukUserInput$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12481 extends SuspendLambda implements Function2 {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C12481(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12481) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            System.gc();
            System.runFinalization();
            System.gc();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.domain.interactor.SimBouncerInteractor$verifySimPin$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12491 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C12491(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SimBouncerInteractor.this.verifySimPin(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.domain.interactor.SimBouncerInteractor$verifySimPuk$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12501 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C12501(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SimBouncerInteractor.this.verifySimPuk(null, this);
        }
    }

    public SimBouncerInteractor(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, SimBouncerRepository simBouncerRepository, TelephonyManager telephonyManager, Resources resources, KeyguardUpdateMonitor keyguardUpdateMonitor, EuiccManager euiccManager, MobileConnectionsRepository mobileConnectionsRepository) {
        this.applicationContext = context;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.repository = simBouncerRepository;
        this.telephonyManager = telephonyManager;
        this.resources = resources;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.euiccManager = euiccManager;
        this.subId = simBouncerRepository.getSubscriptionId();
        this.isAnySimSecure = FlowKt.stateIn(mobileConnectionsRepository.isAnySimSecure(), coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.valueOf(mobileConnectionsRepository.getIsAnySimSecure()));
        this.isLockedEsim = simBouncerRepository.isLockedEsim();
        this.errorDialogMessage = simBouncerRepository.getErrorDialogMessage();
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._bouncerMessageChanged = mutableSharedFlowMutableSharedFlow$default;
        this.bouncerMessageChanged = mutableSharedFlowMutableSharedFlow$default;
    }

    public final void disableEsim() {
        SubscriptionInfo subscriptionInfo = (SubscriptionInfo) this.repository.getActiveSubscriptionInfo().getValue();
        if (subscriptionInfo == null) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(((Number) this.repository.getSubscriptionId().getValue()).intValue(), "No active subscription with subscriptionId: ", TAG);
            return;
        }
        Intent intent = new Intent("com.android.keyguard.disable_esim");
        intent.setPackage(this.applicationContext.getPackageName());
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.backgroundDispatcher, null, new AnonymousClass1(subscriptionInfo, PendingIntent.getBroadcastAsUser(this.applicationContext, 0, intent, 167772160, UserHandle.SYSTEM), null), 5);
    }

    public final SharedFlow getBouncerMessageChanged() {
        return this.bouncerMessageChanged;
    }

    public final String getDefaultMessage() throws Resources.NotFoundException {
        String string;
        Boolean bool = (Boolean) this.repository.isLockedEsim().getValue();
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        boolean zBooleanValue2 = ((Boolean) this.repository.isSimPukLocked().getValue()).booleanValue();
        if (((Number) this.repository.getSubscriptionId().getValue()).intValue() == -1) {
            Log.e(TAG, "Trying to get default message from unknown sub id");
            return "";
        }
        int activeModemCount = this.telephonyManager.getActiveModemCount();
        SubscriptionInfo subscriptionInfo = (SubscriptionInfo) this.repository.getActiveSubscriptionInfo().getValue();
        CharSequence displayName = subscriptionInfo != null ? subscriptionInfo.getDisplayName() : null;
        if (activeModemCount < 2 && zBooleanValue2) {
            String enteredSimPuk = this.repository.getSimPukInputModel().getEnteredSimPuk();
            if (enteredSimPuk == null || enteredSimPuk.length() == 0) {
                string = this.resources.getString(R.string.kg_puk_enter_puk_hint);
            } else {
                String enteredSimPin = this.repository.getSimPukInputModel().getEnteredSimPin();
                string = (enteredSimPin == null || enteredSimPin.length() == 0) ? this.resources.getString(R.string.kg_puk_enter_pin_hint) : this.resources.getString(R.string.kg_enter_confirm_pin_hint);
            }
        } else if (activeModemCount < 2) {
            string = this.resources.getString(R.string.kg_sim_pin_instructions);
        } else if (!TextUtils.isEmpty(displayName) && zBooleanValue2) {
            string = this.resources.getString(R.string.kg_puk_enter_puk_hint_multi, displayName);
        } else if (TextUtils.isEmpty(displayName)) {
            Resources resources = this.resources;
            string = zBooleanValue2 ? resources.getString(R.string.kg_puk_enter_puk_hint) : resources.getString(R.string.kg_sim_pin_instructions);
        } else {
            string = this.resources.getString(R.string.kg_sim_pin_instructions_multi, displayName);
        }
        return zBooleanValue ? this.resources.getString(R.string.kg_sim_lock_esim_instructions, string) : string;
    }

    public final StateFlow getErrorDialogMessage() {
        return this.errorDialogMessage;
    }

    public final String getPinPasswordErrorMessage(int i) throws Resources.NotFoundException {
        String string;
        if (i == 0) {
            string = this.resources.getString(R.string.kg_password_wrong_pin_code_pukked);
            string.getClass();
        } else {
            Resources resources = this.resources;
            if (i > 0) {
                string = PluralMessageFormaterKt.icuMessageFormat(resources, R.string.kg_password_default_pin_message, i);
            } else {
                string = resources.getString(R.string.kg_sim_pin_instructions);
                string.getClass();
            }
        }
        return Intrinsics.areEqual(this.repository.isLockedEsim().getValue(), Boolean.TRUE) ? this.resources.getString(R.string.kg_sim_lock_esim_instructions, string) : string;
    }

    public final String getPukPasswordErrorMessage(int i, boolean z) throws Resources.NotFoundException {
        String string;
        if (i == 0) {
            string = this.resources.getString(R.string.kg_password_wrong_puk_code_dead);
            string.getClass();
        } else {
            Resources resources = this.resources;
            if (i > 0) {
                string = PluralMessageFormaterKt.icuMessageFormat(resources, R.string.kg_password_wrong_puk_code, i);
            } else {
                string = resources.getString(R.string.kg_password_puk_failed);
                string.getClass();
            }
        }
        return z ? this.resources.getString(R.string.kg_sim_lock_esim_instructions, string) : string;
    }

    public final StateFlow getSubId() {
        return this.subId;
    }

    public final StateFlow isAnySimSecure() {
        return this.isAnySimSecure;
    }

    public final StateFlow isLockedEsim() {
        return this.isLockedEsim;
    }

    public final void onErrorDialogDismissed() {
        this.repository.setSimVerificationErrorMessage(null);
    }

    public final void resetSimPukUserInput() {
        SimBouncerRepository.setSimPukUserInput$default(this.repository, null, 3);
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.backgroundDispatcher, null, new C12481(2, null), 5);
    }

    public final Object verifySim(List<? extends Object> list, Continuation continuation) throws Resources.NotFoundException {
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, "", null, null, null, 62);
        if (((Boolean) this.repository.isSimPukLocked().getValue()).booleanValue()) {
            Object objVerifySimPuk = verifySimPuk(strJoinToString$default, continuation);
            return objVerifySimPuk == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objVerifySimPuk : Unit.INSTANCE;
        }
        Object objVerifySimPin = verifySimPin(strJoinToString$default, continuation);
        return objVerifySimPin == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objVerifySimPin : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e4, code lost:
    
        if (r12.emit(null, r0) != r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x011d, code lost:
    
        if (r12.emit(null, r0) == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0141, code lost:
    
        if (r4.emit(r12, r0) == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0163, code lost:
    
        if (r2.emit(r12, r0) == r1) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object verifySimPin(java.lang.String r13, kotlin.coroutines.Continuation r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.domain.interactor.SimBouncerInteractor.verifySimPin(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0123, code lost:
    
        if (r5.emit(r0, r7) == r8) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x014c, code lost:
    
        if (r0.emit(r1, r7) == r8) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0189, code lost:
    
        if (r0.emit(r1, r7) == r8) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x01b2, code lost:
    
        if (r0.emit(r1, r7) == r8) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01ff, code lost:
    
        if (r5.emit(r0, r7) == r8) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x026c, code lost:
    
        if (r6.emit(r1, r7) == r8) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x02ba, code lost:
    
        if (r1.emit(null, r7) == r8) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x02fc, code lost:
    
        if (r6.emit(r1, r7) == r8) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x032a, code lost:
    
        if (r1.emit(null, r7) == r8) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object verifySimPuk(java.lang.String r16, kotlin.coroutines.Continuation r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.domain.interactor.SimBouncerInteractor.verifySimPuk(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
