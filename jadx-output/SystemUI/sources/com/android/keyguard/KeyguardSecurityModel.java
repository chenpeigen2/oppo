package com.android.keyguard;

import android.R;
import android.content.res.Resources;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.util.kotlin.JavaAdapter;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class KeyguardSecurityModel {
    public boolean mAuthenticatedInSecureLockDevice;
    public final boolean mIsPukScreenAvailable;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final LockPatternUtils mLockPatternUtils;
    public boolean mRequiresBiometricForSecureLockDevice;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class SecurityMode {
        public static final /* synthetic */ SecurityMode[] $VALUES;
        public static final SecurityMode Invalid;
        public static final SecurityMode LOCK_DEAD;
        public static final SecurityMode None;
        public static final SecurityMode PIN;
        public static final SecurityMode PINFour;
        public static final SecurityMode PINSix;
        public static final SecurityMode Password;
        public static final SecurityMode Pattern;
        public static final SecurityMode STUDY_SPACE;
        public static final SecurityMode SecureLockDeviceBiometricAuth;
        public static final SecurityMode SimPin;
        public static final SecurityMode SimPuk;

        static {
            SecurityMode securityMode = new SecurityMode("Invalid", 0);
            Invalid = securityMode;
            SecurityMode securityMode2 = new SecurityMode("None", 1);
            None = securityMode2;
            SecurityMode securityMode3 = new SecurityMode("Pattern", 2);
            Pattern = securityMode3;
            SecurityMode securityMode4 = new SecurityMode("Password", 3);
            Password = securityMode4;
            SecurityMode securityMode5 = new SecurityMode("PIN", 4);
            PIN = securityMode5;
            SecurityMode securityMode6 = new SecurityMode("SimPin", 5);
            SimPin = securityMode6;
            SecurityMode securityMode7 = new SecurityMode("SimPuk", 6);
            SimPuk = securityMode7;
            SecurityMode securityMode8 = new SecurityMode("PINFour", 7);
            PINFour = securityMode8;
            SecurityMode securityMode9 = new SecurityMode("PINSix", 8);
            PINSix = securityMode9;
            SecurityMode securityMode10 = new SecurityMode("LOCK_DEAD", 9);
            LOCK_DEAD = securityMode10;
            SecurityMode securityMode11 = new SecurityMode("STUDY_SPACE", 10);
            STUDY_SPACE = securityMode11;
            SecurityMode securityMode12 = new SecurityMode("SecureLockDeviceBiometricAuth", 11);
            SecureLockDeviceBiometricAuth = securityMode12;
            $VALUES = new SecurityMode[]{securityMode, securityMode2, securityMode3, securityMode4, securityMode5, securityMode6, securityMode7, securityMode8, securityMode9, securityMode10, securityMode11, securityMode12};
        }

        public static SecurityMode valueOf(String str) {
            return (SecurityMode) Enum.valueOf(SecurityMode.class, str);
        }

        public static SecurityMode[] values() {
            return (SecurityMode[]) $VALUES.clone();
        }
    }

    public KeyguardSecurityModel(Resources resources, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, Provider provider, Lazy lazy) {
        this.mIsPukScreenAvailable = resources.getBoolean(R.bool.config_localDisplaysMirrorContent);
        this.mLockPatternUtils = lockPatternUtils;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        JavaAdapter javaAdapter = (JavaAdapter) provider.get();
        StateFlow requiresStrongBiometricAuthForSecureLockDevice = ((SecureLockDeviceInteractor) lazy.get()).getRequiresStrongBiometricAuthForSecureLockDevice();
        KeyguardSecurityModel$$ExternalSyntheticLambda0 keyguardSecurityModel$$ExternalSyntheticLambda0 = new KeyguardSecurityModel$$ExternalSyntheticLambda0(0);
        keyguardSecurityModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(requiresStrongBiometricAuthForSecureLockDevice, keyguardSecurityModel$$ExternalSyntheticLambda0);
        JavaAdapter javaAdapter2 = (JavaAdapter) provider.get();
        StateFlow stateFlowIsAuthenticatedButPendingDismissal = ((SecureLockDeviceInteractor) lazy.get()).isAuthenticatedButPendingDismissal();
        KeyguardSecurityModel$$ExternalSyntheticLambda0 keyguardSecurityModel$$ExternalSyntheticLambda02 = new KeyguardSecurityModel$$ExternalSyntheticLambda0(1);
        keyguardSecurityModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter2.alwaysCollectFlow(stateFlowIsAuthenticatedButPendingDismissal, keyguardSecurityModel$$ExternalSyntheticLambda02);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
    
        if (r0 == 1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.keyguard.KeyguardSecurityModel.SecurityMode getSecurityMode(int r8) {
        /*
            r7 = this;
            boolean r0 = r7.mRequiresBiometricForSecureLockDevice
            if (r0 != 0) goto L9c
            boolean r0 = r7.mAuthenticatedInSecureLockDevice
            if (r0 == 0) goto La
            goto L9c
        La:
            com.android.keyguard.KeyguardUpdateMonitor r0 = r7.mKeyguardUpdateMonitor
            boolean r1 = r0.useOplusBiometricUnlock()
            if (r1 == 0) goto L27
            java.lang.Class<com.android.keyguard.OplusKeyguardDependencyEx> r8 = com.android.keyguard.OplusKeyguardDependencyEx.class
            com.android.systemui.DependencyEx r0 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r8 = r0.getDependency(r8)
            com.android.keyguard.OplusKeyguardDependencyEx r8 = (com.android.keyguard.OplusKeyguardDependencyEx) r8
            com.android.systemui.keyguard.OplusKeyguardBouncerEx r8 = r8.getOplusKeyguardBouncer()
            com.android.internal.widget.LockPatternUtils r7 = r7.mLockPatternUtils
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r7 = r8.getSecurityMode(r7)
            return r7
        L27:
            boolean r1 = r7.mIsPukScreenAvailable
            r2 = 3
            if (r1 == 0) goto L39
            int r1 = r0.getNextSubIdForState(r2)
            boolean r1 = android.telephony.SubscriptionManager.isValidSubscriptionId(r1)
            if (r1 == 0) goto L39
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r7 = com.android.keyguard.KeyguardSecurityModel.SecurityMode.SimPuk
            return r7
        L39:
            r1 = 2
            int r1 = r0.getNextSubIdForState(r1)
            boolean r3 = android.telephony.SubscriptionManager.isValidSubscriptionId(r1)
            r4 = 1
            if (r3 == 0) goto L65
            boolean r3 = android.telephony.SubscriptionManager.isValidSubscriptionId(r1)
            if (r3 != 0) goto L4c
            goto L62
        L4c:
            android.telephony.TelephonyManager r0 = r0.mTelephonyManager
            android.telephony.TelephonyManager r0 = r0.createForSubscriptionId(r1)
            int r0 = r0.getSimAutoPinManagementEnrollmentStatus()
            java.lang.String r3 = "Enrollment Status for Subscription "
            java.lang.String r5 = " is: "
            java.lang.String r6 = "KeyguardUpdateMonitor"
            androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1.m(r3, r1, r0, r5, r6)
            if (r0 != r4) goto L62
            goto L65
        L62:
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r7 = com.android.keyguard.KeyguardSecurityModel.SecurityMode.SimPin
            return r7
        L65:
            com.android.keyguard.KeyguardSecurityModel$$ExternalSyntheticLambda2 r0 = new com.android.keyguard.KeyguardSecurityModel$$ExternalSyntheticLambda2
            r0.<init>()
            r0.f$0 = r7
            r0.f$1 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r7 = com.android.systemui.DejankUtils.whitelistIpcs(r0)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r8 = -1
            if (r7 == r8) goto L99
            if (r7 == r4) goto L96
            if (r7 == r2) goto L93
            r8 = 4
            if (r7 != r8) goto L88
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r7 = com.android.keyguard.KeyguardSecurityModel.SecurityMode.Password
            return r7
        L88:
            java.lang.String r8 = "Unknown credential type:"
            java.lang.String r7 = androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0.m(r7, r8)
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L93:
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r7 = com.android.keyguard.KeyguardSecurityModel.SecurityMode.PIN
            return r7
        L96:
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r7 = com.android.keyguard.KeyguardSecurityModel.SecurityMode.Pattern
            return r7
        L99:
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r7 = com.android.keyguard.KeyguardSecurityModel.SecurityMode.None
            return r7
        L9c:
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r7 = com.android.keyguard.KeyguardSecurityModel.SecurityMode.SecureLockDeviceBiometricAuth
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardSecurityModel.getSecurityMode(int):com.android.keyguard.KeyguardSecurityModel$SecurityMode");
    }
}
