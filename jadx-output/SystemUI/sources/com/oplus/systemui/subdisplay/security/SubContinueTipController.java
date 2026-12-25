package com.oplus.systemui.subdisplay.security;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.os.Handler;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.face.FaceSwitchHelper;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.keyguard.familymode.OplusFamilyModeHelper;
import com.oplus.systemui.scene.OplusSceneModeObserver;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubContinueTipController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SubContinueTipController";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile SubContinueTipController sInstance;
    private final Context context;
    private final CopyOnWriteArrayList<WeakReference<KeyguardTipsCallback>> mCallbacks;
    public int mCountDownState;
    public int mCurrentMillis;
    public int mLockIconState;
    private final Runnable mResetTipTitle;
    public int mStrongAuthState;
    private SubBiometricHelper mSubBiometricHelper;
    private final SubKeyguardStateCallback mSubKeyguardStateCallback;
    private String mTipsContent;
    private String mTipsTitle;
    private final Handler mUIHandler;
    private final Lazy mUpdateMonitor$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SubContinueTipController getInstance(Context context) {
            if (SubContinueTipController.sInstance == null) {
                synchronized (SubContinueTipController.class) {
                    if (SubContinueTipController.sInstance == null) {
                        SubContinueTipController.sInstance = new SubContinueTipController(context.getApplicationContext());
                    }
                }
            }
            SubContinueTipController subContinueTipController = SubContinueTipController.sInstance;
            subContinueTipController.getClass();
            return subContinueTipController;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface KeyguardTipsCallback {
        void updateKeyguardTips(String str, String str2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubContinueTipController$notifyTipsUpdateInner$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return (KeyguardTipsCallback) ((WeakReference) obj).get();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubContinueTipController$notifyTipsUpdateInner$2, reason: invalid class name */
    public final class AnonymousClass2 implements Consumer {
        public /* synthetic */ String $tipsContent;
        public /* synthetic */ String $tipsTitle;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            KeyguardTipsCallback keyguardTipsCallback = (KeyguardTipsCallback) obj;
            if (keyguardTipsCallback != null) {
                ((OplusSubDisplayKeyguardContinueViewController$keyguardTipsCallback$1) keyguardTipsCallback).updateKeyguardTips(this.$tipsTitle, this.$tipsContent);
            }
        }
    }

    public SubContinueTipController(Context context) {
        this.context = context;
        SubContinueTipController$mSubKeyguardStateCallback$1 subContinueTipController$mSubKeyguardStateCallback$1 = new SubContinueTipController$mSubKeyguardStateCallback$1();
        subContinueTipController$mSubKeyguardStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSubKeyguardStateCallback = subContinueTipController$mSubKeyguardStateCallback$1;
        this.mCountDownState = 12;
        this.mCallbacks = new CopyOnWriteArrayList<>();
        this.mUpdateMonitor$delegate = LazyKt__LazyJVMKt.lazy(new SubContinueTipController$$ExternalSyntheticLambda0());
        this.mUIHandler = Handler.getMain();
        SubContinueTipController$mResetTipTitle$1 subContinueTipController$mResetTipTitle$1 = new SubContinueTipController$mResetTipTitle$1();
        subContinueTipController$mResetTipTitle$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mResetTipTitle = subContinueTipController$mResetTipTitle$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$notifyTipsUpdateCallbacks(com.oplus.systemui.subdisplay.security.SubContinueTipController r5, int r6, boolean r7) {
        /*
            r0 = 0
            r1 = 2131953813(0x7f130895, float:1.9544108E38)
            r2 = 2131953803(0x7f13088b, float:1.9544087E38)
            if (r7 == 0) goto L46
            r7 = 6
            if (r6 != r7) goto L13
            android.content.Context r3 = r5.context
            java.lang.String r3 = r3.getString(r2)
            goto L3a
        L13:
            r3 = 5
            if (r6 != r3) goto L17
            goto L2f
        L17:
            java.lang.Class<com.android.keyguard.OplusKeyguardDependencyEx> r3 = com.android.keyguard.OplusKeyguardDependencyEx.class
            com.android.systemui.DependencyEx r4 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r3 = r4.getDependency(r3)
            com.android.keyguard.OplusKeyguardDependencyEx r3 = (com.android.keyguard.OplusKeyguardDependencyEx) r3
            com.android.systemui.biometrics.OplusBiometricAuthControllerEx r3 = r3.getOplusBiometricAuthController()
            boolean r3 = r3.isNoFaceDetected()
            r4 = 17
            if (r6 != r4) goto L36
            if (r3 == 0) goto L36
        L2f:
            android.content.Context r3 = r5.context
            java.lang.String r3 = r3.getString(r1)
            goto L3a
        L36:
            java.lang.String r3 = r5.getDefaultTipTitle()
        L3a:
            r5.mTipsTitle = r3
            if (r6 != r7) goto L3f
            r0 = 1
        L3f:
            java.lang.String r6 = r5.getTipContent(r0)
            r5.mTipsContent = r6
            goto L52
        L46:
            java.lang.String r6 = r5.getDefaultTipTitle()
            r5.mTipsTitle = r6
            java.lang.String r6 = r5.getTipContent(r0)
            r5.mTipsContent = r6
        L52:
            android.os.Handler r6 = r5.mUIHandler
            java.lang.Runnable r7 = r5.mResetTipTitle
            r6.removeCallbacks(r7)
            java.lang.String r6 = r5.mTipsTitle
            java.lang.String r7 = r5.mTipsContent
            r5.notifyTipsUpdateInner(r6, r7)
            java.lang.String r6 = r5.mTipsTitle
            android.content.Context r7 = r5.context
            r0 = 2131953822(0x7f13089e, float:1.9544126E38)
            java.lang.String r7 = r7.getString(r0)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 != 0) goto L8f
            java.lang.String r6 = r5.mTipsTitle
            android.content.Context r7 = r5.context
            java.lang.String r7 = r7.getString(r1)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 != 0) goto L8f
            java.lang.String r6 = r5.mTipsTitle
            android.content.Context r7 = r5.context
            java.lang.String r7 = r7.getString(r2)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L8e
            goto L8f
        L8e:
            return
        L8f:
            android.os.Handler r6 = r5.mUIHandler
            java.lang.Runnable r5 = r5.mResetTipTitle
            r0 = 3000(0xbb8, double:1.482E-320)
            r6.postDelayed(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.subdisplay.security.SubContinueTipController.access$notifyTipsUpdateCallbacks(com.oplus.systemui.subdisplay.security.SubContinueTipController, int, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDefaultTipTitle() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.mCountDownState, "mCountDownState ", "SubContinueTipController-->", "SystemUi--Keyguard");
        }
        boolean zIsFpUnlockPossible = isFpUnlockPossible();
        boolean z = FaceSwitchHelper.getInstance(this.context).mFaceUnlockEnable && getMUpdateMonitor().isFaceEnrolled() && getMUpdateMonitor().isUnlockingWithBiometricAllowed(BiometricSourceType.FACE);
        int i = this.mCountDownState;
        if (i == 13) {
            return this.context.getString(R.string.keyguard_password_lockout);
        }
        if (i == 15) {
            return this.context.getString(R.string.keyguard_face_lockout);
        }
        if (i == 14) {
            return this.context.getString(R.string.keyguard_fingerprint_lockout);
        }
        if (i == 16) {
            return this.context.getString(R.string.keyguard_fingerprint_face_lockout);
        }
        SubBiometricHelper subBiometricHelper = this.mSubBiometricHelper;
        return (subBiometricHelper == null || !subBiometricHelper.mSimSecure) ? (subBiometricHelper == null || !subBiometricHelper.mSecure || (1 & subBiometricHelper.mStrongAuthState) == 0) ? (this.mStrongAuthState & 16) != 0 ? this.context.getString(R.string.keyguard_strong_auth_timeout) : showSubFamilyContinueTip() ? this.context.getString(R.string.keyguard_family_open_tip) : (zIsFpUnlockPossible && z && !getMUpdateMonitor().isOplusFaceLockedOutPermanent()) ? this.context.getString(R.string.keyguard_verify_use_fingerprint_or_face) : zIsFpUnlockPossible ? this.context.getString(R.string.keyguard_verify_use_fingerprint) : (zIsFpUnlockPossible || !getMUpdateMonitor().isOplusFaceLockedOutPermanent()) ? (!z || getMUpdateMonitor().isOplusFaceLockedOutPermanent()) ? this.context.getString(R.string.keyguard_unlock_with_password) : this.context.getString(R.string.keyguard_verify_use_face) : this.context.getString(R.string.sub_display_kgd_not_support_continue_sub_title) : this.context.getString(R.string.keyguard_verify_password_when_reboot) : this.context.getString(R.string.sim_secure_title);
    }

    private final KeyguardUpdateMonitor getMUpdateMonitor() {
        return (KeyguardUpdateMonitor) this.mUpdateMonitor$delegate.getValue();
    }

    public final void addCallback(KeyguardTipsCallback keyguardTipsCallback) {
        Iterator<WeakReference<KeyguardTipsCallback>> it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            if (it.next().get() == keyguardTipsCallback) {
                ((OplusSubDisplayKeyguardContinueViewController$keyguardTipsCallback$1) keyguardTipsCallback).updateKeyguardTips(this.mTipsTitle, this.mTipsContent);
                return;
            }
        }
        this.mCallbacks.add(new WeakReference<>(keyguardTipsCallback));
        removeCallback(null);
        ((OplusSubDisplayKeyguardContinueViewController$keyguardTipsCallback$1) keyguardTipsCallback).updateKeyguardTips(this.mTipsTitle, this.mTipsContent);
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getTipContent(boolean z) {
        boolean zIsFpUnlockPossible = isFpUnlockPossible();
        if (this.mCountDownState != 12) {
            Resources resources = this.context.getResources();
            int i = this.mCurrentMillis;
            return resources.getQuantityString(R.plurals.keyguard_countdown_password_times, i, Integer.valueOf(i));
        }
        if (showSubFamilyContinueTip()) {
            ((OplusFamilyModeHelper) DependencyEx.sDependency.getDependency(OplusFamilyModeHelper.class)).setShowFamilyOpenTip(false);
            return "";
        }
        if (getMUpdateMonitor().isOplusFaceLockedOutPermanent() && !zIsFpUnlockPossible && z) {
            String string = this.context.getString(R.string.sub_display_kgd_not_support_continue_sub_title);
            string.getClass();
            return string;
        }
        if (getMUpdateMonitor().isOplusFaceLockedOutPermanent() && !zIsFpUnlockPossible) {
            return "";
        }
        String string2 = this.context.getString(R.string.sub_display_kgd_not_support_continue_sub_title);
        string2.getClass();
        return string2;
    }

    public final boolean isFpUnlockPossible() {
        return FingerSwitchHelper.Companion.getInstance(this.context).isFingerprintUnlockEnable() && getMUpdateMonitor().isUnlockWithFingerprintPossible(KeyguardUpdateMonitor.getCurrentUser()) && getMUpdateMonitor().isUnlockingWithBiometricAllowed(BiometricSourceType.FINGERPRINT) && !OplusSceneModeObserver.Companion.getInstance(this.context).isInBrickMode;
    }

    public final void notifyTipsUpdateInner(String str, String str2) {
        Stream map = this.mCallbacks.stream().map(AnonymousClass1.INSTANCE);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$tipsTitle = str;
        anonymousClass2.$tipsContent = str2;
        VarHandle.storeStoreFence();
        map.forEach(anonymousClass2);
    }

    public final void removeCallback(final KeyguardTipsCallback keyguardTipsCallback) {
        this.mCallbacks.removeIf(new Predicate() { // from class: com.oplus.systemui.subdisplay.security.SubContinueTipController.removeCallback.1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((WeakReference) obj).get() == keyguardTipsCallback;
            }
        });
    }

    public final void setBiometricHelper(SubBiometricHelper subBiometricHelper) {
        this.mSubBiometricHelper = subBiometricHelper;
        if (subBiometricHelper != null) {
            subBiometricHelper.addCallback(this.mSubKeyguardStateCallback);
        }
    }

    public final boolean showSubFamilyContinueTip() {
        return this.mLockIconState == 10 && ((OplusFamilyModeHelper) DependencyEx.sDependency.getDependency(OplusFamilyModeHelper.class)).getShowFamilyOpenTip() && OplusSubDisplayUtils.Companion.getInstance(this.context).getSubDisplayShow();
    }
}
