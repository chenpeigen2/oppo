package com.oplus.systemui.subdisplay.security;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardTipView$keyguardTipsCallback$1;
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
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubKeyguardForbidTipController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SubKeyguardForbidTipController";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile SubKeyguardForbidTipController sInstance;
    private final Context context;
    private final CopyOnWriteArrayList<WeakReference<KeyguardTipsCallback>> mCallbacks;
    public int mCountDownState;
    public int mCurrentMillis;
    public int mStrongAuthState;
    private SubBiometricHelper mSubBiometricHelper;
    private final SubKeyguardStateCallback mSubKeyguardStateCallback;
    private String mTipsContent;
    private String mTipsTitle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SubKeyguardForbidTipController getInstance(Context context) {
            if (SubKeyguardForbidTipController.sInstance == null) {
                synchronized (SubKeyguardForbidTipController.class) {
                    if (SubKeyguardForbidTipController.sInstance == null) {
                        SubKeyguardForbidTipController.sInstance = new SubKeyguardForbidTipController(context.getApplicationContext());
                    }
                }
            }
            SubKeyguardForbidTipController subKeyguardForbidTipController = SubKeyguardForbidTipController.sInstance;
            subKeyguardForbidTipController.getClass();
            return subKeyguardForbidTipController;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface KeyguardTipsCallback {
        void updateKeyguardTips(String str, String str2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubKeyguardForbidTipController$notifyButtonDisableInner$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return (KeyguardTipsCallback) ((WeakReference) obj).get();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubKeyguardForbidTipController$notifyButtonDisableInner$2, reason: invalid class name */
    public final class AnonymousClass2 implements Consumer {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            AutoConfigCOUIButton autoConfigCOUIButton;
            KeyguardTipsCallback keyguardTipsCallback = (KeyguardTipsCallback) obj;
            if (keyguardTipsCallback == null || (autoConfigCOUIButton = ((SubDisplayKeyguardTipView$keyguardTipsCallback$1) keyguardTipsCallback).this$0.inputPasswordButton) == null) {
                return;
            }
            autoConfigCOUIButton.setEnabled(false);
        }
    }

    public SubKeyguardForbidTipController(Context context) {
        this.context = context;
        SubKeyguardForbidTipController$mSubKeyguardStateCallback$1 subKeyguardForbidTipController$mSubKeyguardStateCallback$1 = new SubKeyguardForbidTipController$mSubKeyguardStateCallback$1();
        subKeyguardForbidTipController$mSubKeyguardStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSubKeyguardStateCallback = subKeyguardForbidTipController$mSubKeyguardStateCallback$1;
        this.mCountDownState = 12;
        this.mCallbacks = new CopyOnWriteArrayList<>();
    }

    public static final void access$notifyTipsUpdateCallbacks(SubKeyguardForbidTipController subKeyguardForbidTipController) {
        subKeyguardForbidTipController.mTipsTitle = subKeyguardForbidTipController.getTipsTitle();
        String tipContent = subKeyguardForbidTipController.getTipContent();
        subKeyguardForbidTipController.mTipsContent = tipContent;
        String str = subKeyguardForbidTipController.mTipsTitle;
        Stream map = subKeyguardForbidTipController.mCallbacks.stream().map(SubKeyguardForbidTipController$notifyTipsUpdateInner$1.INSTANCE);
        SubKeyguardForbidTipController$notifyTipsUpdateInner$2 subKeyguardForbidTipController$notifyTipsUpdateInner$2 = new SubKeyguardForbidTipController$notifyTipsUpdateInner$2();
        subKeyguardForbidTipController$notifyTipsUpdateInner$2.$tipsTitle = str;
        subKeyguardForbidTipController$notifyTipsUpdateInner$2.$tipsContent = tipContent;
        VarHandle.storeStoreFence();
        map.forEach(subKeyguardForbidTipController$notifyTipsUpdateInner$2);
    }

    private final String getTipContent() {
        if (this.mCountDownState == 12) {
            return "";
        }
        Resources resources = this.context.getResources();
        int i = this.mCurrentMillis;
        return resources.getQuantityString(R.plurals.keyguard_countdown_password_times, i, Integer.valueOf(i));
    }

    private final String getTipsTitle() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.mCountDownState, "mCountDownState ", "SubKeyguardForbidTipController-->", "SystemUi--Keyguard");
        }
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
        if (subBiometricHelper != null && subBiometricHelper.mSecure && (subBiometricHelper.mStrongAuthState & 1) != 0) {
            return this.context.getString(R.string.keyguard_verify_password_when_reboot);
        }
        int i2 = this.mStrongAuthState & 16;
        Context context = this.context;
        return i2 != 0 ? context.getString(R.string.keyguard_strong_auth_timeout) : context.getString(R.string.keyguard_password_lockout);
    }

    public final void addCallback(KeyguardTipsCallback keyguardTipsCallback) {
        Iterator<WeakReference<KeyguardTipsCallback>> it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            if (it.next().get() == keyguardTipsCallback) {
                ((SubDisplayKeyguardTipView$keyguardTipsCallback$1) keyguardTipsCallback).updateKeyguardTips(this.mTipsTitle, this.mTipsContent);
                return;
            }
        }
        this.mCallbacks.add(new WeakReference<>(keyguardTipsCallback));
        removeCallback(null);
        ((SubDisplayKeyguardTipView$keyguardTipsCallback$1) keyguardTipsCallback).updateKeyguardTips(this.mTipsTitle, this.mTipsContent);
        if (this.mCountDownState == 13 || Intrinsics.areEqual(this.mTipsTitle, this.context.getString(R.string.keyguard_password_lockout))) {
            notifyButtonDisableInner();
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final void notifyButtonDisableInner() {
        this.mCallbacks.stream().map(AnonymousClass1.INSTANCE).forEach(AnonymousClass2.INSTANCE);
    }

    public final void removeCallback(final KeyguardTipsCallback keyguardTipsCallback) {
        this.mCallbacks.removeIf(new Predicate() { // from class: com.oplus.systemui.subdisplay.security.SubKeyguardForbidTipController.removeCallback.1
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
}
