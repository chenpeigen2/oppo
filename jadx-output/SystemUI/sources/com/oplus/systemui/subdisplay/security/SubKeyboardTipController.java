package com.oplus.systemui.subdisplay.security;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.biometrics.BiometricSourceType;
import android.os.Handler;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.scene.OplusSceneModeObserver;
import com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback;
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
public final class SubKeyboardTipController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SubKeyboardTipController";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile SubKeyboardTipController sInstance;
    private final Context context;
    private final CopyOnWriteArrayList<WeakReference<KeyguardTipsCallback>> mCallbacks;
    public int mLockIconState;
    private final Runnable mResetTipTitle;
    private SubBiometricHelper mSubBiometricHelper;
    private final SubKeyguardStateCallback mSubKeyguardStateCallback;
    private String mTipsTitle;
    private final Handler mUIHandler;
    private final Lazy mUpdateMonitor$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SubKeyboardTipController getInstance(Context context) {
            if (SubKeyboardTipController.sInstance == null) {
                synchronized (SubKeyboardTipController.class) {
                    if (SubKeyboardTipController.sInstance == null) {
                        SubKeyboardTipController.sInstance = new SubKeyboardTipController(context.getApplicationContext());
                    }
                }
            }
            SubKeyboardTipController subKeyboardTipController = SubKeyboardTipController.sInstance;
            subKeyboardTipController.getClass();
            return subKeyboardTipController;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface KeyguardTipsCallback {
        void updateKeyguardTips(String str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KeyguardSecurityModel.SecurityMode.values().length];
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubKeyboardTipController$notifyTipsUpdateInner$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return (KeyguardTipsCallback) ((WeakReference) obj).get();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubKeyboardTipController$notifyTipsUpdateInner$2, reason: invalid class name */
    public final class AnonymousClass2 implements Consumer {
        public /* synthetic */ String $tipsTitle;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            KeyguardTipsCallback keyguardTipsCallback = (KeyguardTipsCallback) obj;
            if (keyguardTipsCallback != null) {
                keyguardTipsCallback.updateKeyguardTips(this.$tipsTitle);
            }
        }
    }

    public SubKeyboardTipController(Context context) {
        this.context = context;
        SubKeyboardTipController$mSubKeyguardStateCallback$1 subKeyboardTipController$mSubKeyguardStateCallback$1 = new SubKeyboardTipController$mSubKeyguardStateCallback$1();
        subKeyboardTipController$mSubKeyguardStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSubKeyguardStateCallback = subKeyboardTipController$mSubKeyguardStateCallback$1;
        this.mCallbacks = new CopyOnWriteArrayList<>();
        this.mUpdateMonitor$delegate = LazyKt__LazyJVMKt.lazy(new SubKeyboardTipController$$ExternalSyntheticLambda0());
        this.mTipsTitle = getDefaultTipTitle();
        this.mUIHandler = Handler.getMain();
        SubKeyboardTipController$mResetTipTitle$1 subKeyboardTipController$mResetTipTitle$1 = new SubKeyboardTipController$mResetTipTitle$1();
        subKeyboardTipController$mResetTipTitle$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mResetTipTitle = subKeyboardTipController$mResetTipTitle$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KeyguardUpdateMonitor getMUpdateMonitor() {
        return (KeyguardUpdateMonitor) this.mUpdateMonitor$delegate.getValue();
    }

    public final void addCallback(KeyguardTipsCallback keyguardTipsCallback) {
        Iterator<WeakReference<KeyguardTipsCallback>> it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            if (it.next().get() == keyguardTipsCallback) {
                keyguardTipsCallback.updateKeyguardTips(getDefaultTipTitle());
                return;
            }
        }
        this.mCallbacks.add(new WeakReference<>(keyguardTipsCallback));
        removeCallback(null);
        keyguardTipsCallback.updateKeyguardTips(getDefaultTipTitle());
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getDefaultTipTitle() {
        KeyguardSecurityModel.SecurityMode securityMode = ((KeyguardSecurityModel) Dependency.sDependency.getDependencyInner(KeyguardSecurityModel.class)).getSecurityMode(KeyguardUpdateMonitor.getCurrentUser());
        boolean z = FingerSwitchHelper.Companion.getInstance(this.context).isFingerprintUnlockEnable() && getMUpdateMonitor().isUnlockWithFingerprintPossible(KeyguardUpdateMonitor.getCurrentUser()) && getMUpdateMonitor().isUnlockingWithBiometricAllowed(BiometricSourceType.FINGERPRINT) && !OplusSceneModeObserver.Companion.getInstance(this.context).isInBrickMode;
        if ((securityMode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[securityMode.ordinal()]) == 1) {
            Context context = this.context;
            if (z) {
                String string = context.getString(R.string.keyguard_fingerprint_pattern_tip);
                string.getClass();
                return string;
            }
            String string2 = context.getString(R.string.keyguard_unlock_with_pattern);
            string2.getClass();
            return string2;
        }
        Context context2 = this.context;
        if (z) {
            String string3 = context2.getString(R.string.keyguard_verify_use_password_or_fingerprint);
            string3.getClass();
            return string3;
        }
        String string4 = context2.getString(R.string.keyguard_unlock_with_password);
        string4.getClass();
        return string4;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void notifyTipsUpdateCallbacks(int r11) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.subdisplay.security.SubKeyboardTipController.notifyTipsUpdateCallbacks(int):void");
    }

    public final void notifyTipsUpdateInner(String str) {
        Stream map = this.mCallbacks.stream().map(AnonymousClass1.INSTANCE);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$tipsTitle = str;
        VarHandle.storeStoreFence();
        map.forEach(anonymousClass2);
    }

    public final void removeCallback(final KeyguardTipsCallback keyguardTipsCallback) {
        this.mCallbacks.removeIf(new Predicate() { // from class: com.oplus.systemui.subdisplay.security.SubKeyboardTipController.removeCallback.1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((WeakReference) obj).get() == keyguardTipsCallback;
            }
        });
    }

    public final void removeResetRunnable() {
        this.mUIHandler.removeCallbacks(this.mResetTipTitle);
        this.mTipsTitle = getDefaultTipTitle();
    }

    public final void setBiometricHelper(SubBiometricHelper subBiometricHelper) {
        this.mSubBiometricHelper = subBiometricHelper;
        if (subBiometricHelper != null) {
            subBiometricHelper.addCallback(this.mSubKeyguardStateCallback);
        }
    }
}
