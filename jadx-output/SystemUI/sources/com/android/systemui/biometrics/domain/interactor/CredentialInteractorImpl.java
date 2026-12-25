package com.android.systemui.biometrics.domain.interactor;

import android.app.admin.DevicePolicyManager;
import android.app.admin.DevicePolicyResourcesManager;
import android.content.Context;
import android.content.pm.UserInfo;
import android.os.UserManager;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.systemui.R;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CredentialInteractorImpl implements CredentialInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CredentialInteractorImpl";
    private final Context applicationContext;
    private final DevicePolicyManager devicePolicyManager;
    private final LockPatternUtils lockPatternUtils;
    private final SystemClock systemClock;
    private final UserManager userManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.domain.interactor.CredentialInteractorImpl$checkTimeOut$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ BiometricPromptRequest.Credential $request;
        long J$0;
        long J$1;
        long J$2;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BiometricPromptRequest.Credential credential, Continuation continuation) {
            super(2, continuation);
            this.$request = credential;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = CredentialInteractorImpl.this.new AnonymousClass1(this.$request, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x00d8, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(r9, r18) != r2) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x010b, code lost:
        
            if (r1.emit(r3, r18) == r2) goto L27;
         */
        /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00ee  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00d8 -> B:24:0x00db). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 273
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.domain.interactor.CredentialInteractorImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.domain.interactor.CredentialInteractorImpl$verifyCredential$1, reason: invalid class name and case insensitive filesystem */
    final class C12091 extends SuspendLambda implements Function2 {
        final /* synthetic */ LockscreenCredential $credential;
        final /* synthetic */ BiometricPromptRequest.Credential $request;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        long J$0;
        long J$1;
        long J$2;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ CredentialInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12091(BiometricPromptRequest.Credential credential, CredentialInteractorImpl credentialInteractorImpl, LockscreenCredential lockscreenCredential, Continuation continuation) {
            super(2, continuation);
            this.$request = credential;
            this.this$0 = credentialInteractorImpl;
            this.$credential = lockscreenCredential;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C12091 c12091 = new C12091(this.$request, this.this$0, this.$credential, continuation);
            c12091.L$0 = obj;
            return c12091;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12091) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0124, code lost:
        
            if (r1.emit(r12, r18) == r2) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x01e2, code lost:
        
            if (kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r5, r18) != r2) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0219, code lost:
        
            if (r1.emit(r4, r18) == r2) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0286, code lost:
        
            if (r1.emit(r4, r18) == r2) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0289, code lost:
        
            r1 = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x02ac, code lost:
        
            if (r1.emit(r6, r18) == r2) goto L61;
         */
        /* JADX WARN: Removed duplicated region for block: B:36:0x017f  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x01f1  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x01e2 -> B:8:0x0032). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 718
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.domain.interactor.CredentialInteractorImpl.C12091.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public CredentialInteractorImpl(Context context, LockPatternUtils lockPatternUtils, UserManager userManager, DevicePolicyManager devicePolicyManager, SystemClock systemClock) {
        this.applicationContext = context;
        this.lockPatternUtils = lockPatternUtils;
        this.userManager = userManager;
        this.devicePolicyManager = devicePolicyManager;
        this.systemClock = systemClock;
    }

    public static final String access$fetchFinalAttemptMessageOrNull(CredentialInteractorImpl credentialInteractorImpl, BiometricPromptRequest.Credential credential, Integer num) {
        String string;
        int i;
        String str;
        String string2;
        int i2;
        credentialInteractorImpl.getClass();
        if (num == null || num.intValue() > 1) {
            return null;
        }
        Context context = credentialInteractorImpl.applicationContext;
        DevicePolicyManager devicePolicyManager = credentialInteractorImpl.devicePolicyManager;
        UserInfo userInfo = credentialInteractorImpl.userManager.getUserInfo(devicePolicyManager.getProfileWithMinimumFailedPasswordsForWipe(credential.getUserInfo().getDeviceCredentialOwnerId()));
        UserType userType = (userInfo == null || userInfo.isPrimary()) ? UserType.PRIMARY : userInfo.isManagedProfile() ? UserType.MANAGED_PROFILE : UserType.SECONDARY;
        int iIntValue = num.intValue();
        if (iIntValue != 1) {
            if (iIntValue > 0) {
                return "";
            }
            String str2 = CredentialInteractorKt$WhenMappings.$EnumSwitchMapping$0[userType.ordinal()] == 2 ? "SystemUi.BIOMETRIC_DIALOG_WORK_LOCK_FAILED_ATTEMPTS" : "UNDEFINED";
            final CredentialInteractorKt$$ExternalSyntheticLambda1 credentialInteractorKt$$ExternalSyntheticLambda1 = new CredentialInteractorKt$$ExternalSyntheticLambda1(0);
            credentialInteractorKt$$ExternalSyntheticLambda1.f$0 = userType;
            credentialInteractorKt$$ExternalSyntheticLambda1.f$1 = context;
            VarHandle.storeStoreFence();
            DevicePolicyResourcesManager resources = devicePolicyManager.getResources();
            return (resources == null || (string = resources.getString(str2, new Supplier() { // from class: com.android.systemui.biometrics.domain.interactor.CredentialInteractorKt$sam$java_util_function_Supplier$0
                @Override // java.util.function.Supplier
                public final /* synthetic */ Object get() {
                    return credentialInteractorKt$$ExternalSyntheticLambda1.invoke();
                }
            })) == null) ? (String) credentialInteractorKt$$ExternalSyntheticLambda1.invoke() : string;
        }
        int iOrdinal = userType.ordinal();
        if (iOrdinal == 0) {
            if (credential instanceof BiometricPromptRequest.Credential.Pin) {
                i = R.string.biometric_dialog_last_pin_attempt_before_wipe_device;
            } else if (credential instanceof BiometricPromptRequest.Credential.Pattern) {
                i = R.string.biometric_dialog_last_pattern_attempt_before_wipe_device;
            } else {
                if (!(credential instanceof BiometricPromptRequest.Credential.Password)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                i = R.string.biometric_dialog_last_password_attempt_before_wipe_device;
            }
            return context.getString(i);
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            if (credential instanceof BiometricPromptRequest.Credential.Pin) {
                i2 = R.string.biometric_dialog_last_pin_attempt_before_wipe_user;
            } else if (credential instanceof BiometricPromptRequest.Credential.Pattern) {
                i2 = R.string.biometric_dialog_last_pattern_attempt_before_wipe_user;
            } else {
                if (!(credential instanceof BiometricPromptRequest.Credential.Password)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                i2 = R.string.biometric_dialog_last_password_attempt_before_wipe_user;
            }
            return context.getString(i2);
        }
        if (credential instanceof BiometricPromptRequest.Credential.Pin) {
            str = "SystemUi.BIOMETRIC_DIALOG_WORK_PIN_LAST_ATTEMPT";
        } else if (credential instanceof BiometricPromptRequest.Credential.Pattern) {
            str = "SystemUi.BIOMETRIC_DIALOG_WORK_PATTERN_LAST_ATTEMPT";
        } else {
            if (!(credential instanceof BiometricPromptRequest.Credential.Password)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            str = "SystemUi.BIOMETRIC_DIALOG_WORK_PASSWORD_LAST_ATTEMPT";
        }
        final CredentialInteractorKt$$ExternalSyntheticLambda1 credentialInteractorKt$$ExternalSyntheticLambda12 = new CredentialInteractorKt$$ExternalSyntheticLambda1(1);
        credentialInteractorKt$$ExternalSyntheticLambda12.f$0 = credential;
        credentialInteractorKt$$ExternalSyntheticLambda12.f$1 = context;
        VarHandle.storeStoreFence();
        DevicePolicyResourcesManager resources2 = devicePolicyManager.getResources();
        return (resources2 == null || (string2 = resources2.getString(str, new Supplier() { // from class: com.android.systemui.biometrics.domain.interactor.CredentialInteractorKt$sam$java_util_function_Supplier$0
            @Override // java.util.function.Supplier
            public final /* synthetic */ Object get() {
                return credentialInteractorKt$$ExternalSyntheticLambda12.invoke();
            }
        })) == null) ? (String) credentialInteractorKt$$ExternalSyntheticLambda12.invoke() : string2;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.CredentialInteractor
    public Flow checkTimeOut(BiometricPromptRequest.Credential credential) {
        return FlowKt.flow(new AnonymousClass1(credential, null));
    }

    public final int getCredentialOwnerOrSelfId(int i) {
        return this.userManager.getCredentialOwnerProfile(i);
    }

    public final int getParentProfileIdOrSelfId(int i) {
        UserInfo profileParent = this.userManager.getProfileParent(i);
        return profileParent != null ? profileParent.id : this.userManager.getCredentialOwnerProfile(i);
    }

    public final boolean isStealthModeActive(int i) {
        return !this.lockPatternUtils.isVisiblePatternEnabled(i);
    }

    @Override // com.android.systemui.biometrics.domain.interactor.CredentialInteractor
    public Flow verifyCredential(BiometricPromptRequest.Credential credential, LockscreenCredential lockscreenCredential) {
        return FlowKt.flow(new C12091(credential, this, lockscreenCredential, null));
    }
}
