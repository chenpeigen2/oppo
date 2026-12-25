package com.oplus.systemui.subdisplay.security;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.telephony.TelephonyManager;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubBiometricHelper {
    public static volatile SubBiometricHelper sInstance;
    public final CopyOnWriteArrayList mCallbacks = new CopyOnWriteArrayList();
    public int mCountDownState = 0;
    public final AnonymousClass1 mHandler;
    public boolean mSecure;
    public boolean mSimSecure;
    public int mSimState;
    public int mState;
    public int mStrongAuthState;

    /* JADX WARN: Type inference failed for: r2v0, types: [com.oplus.systemui.subdisplay.security.SubBiometricHelper$1] */
    public SubBiometricHelper(Context context) {
        this.mSimState = 0;
        Context applicationContext = context.getApplicationContext();
        KeyguardManager keyguardManager = (KeyguardManager) applicationContext.getSystemService(SeparateQSStatisicUtil.VALUE_KEYGUARD);
        this.mHandler = new Handler(Looper.getMainLooper()) { // from class: com.oplus.systemui.subdisplay.security.SubBiometricHelper.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i = message.what;
                SubBiometricHelper subBiometricHelper = SubBiometricHelper.this;
                if (i == 1) {
                    int i2 = message.arg1;
                    OplusLockIconView$$ExternalSyntheticOutline0.m(i2, "handleLockIconStateUpdate ", "SubBiometricHelper");
                    if (i2 != 17 || subBiometricHelper.mState != 1) {
                        subBiometricHelper.mState = i2;
                    }
                    if (i2 == 1) {
                        subBiometricHelper.mCountDownState = 12;
                    }
                    Iterator it = subBiometricHelper.mCallbacks.iterator();
                    while (it.hasNext()) {
                        SubKeyguardStateCallback subKeyguardStateCallback = (SubKeyguardStateCallback) ((WeakReference) it.next()).get();
                        if (subKeyguardStateCallback != null) {
                            subKeyguardStateCallback.onLockIconStateChanged(i2);
                        }
                    }
                    return;
                }
                if (i == 2) {
                    int i3 = message.arg1;
                    OplusLockIconView$$ExternalSyntheticOutline0.m(i3, "handleStrongAuthStateUpdate ", "SubBiometricHelper");
                    subBiometricHelper.mStrongAuthState = i3;
                    Iterator it2 = subBiometricHelper.mCallbacks.iterator();
                    while (it2.hasNext()) {
                        SubKeyguardStateCallback subKeyguardStateCallback2 = (SubKeyguardStateCallback) ((WeakReference) it2.next()).get();
                        if (subKeyguardStateCallback2 != null) {
                            subKeyguardStateCallback2.onStrongAuthStateChanged(subBiometricHelper.mStrongAuthState);
                        }
                    }
                    return;
                }
                if (i == 3) {
                    int i4 = message.arg1;
                    int i5 = message.arg2;
                    subBiometricHelper.mCountDownState = i4;
                    OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("handleCountDownInfoUpdate countDownState ", i4, i5, " currentMillis ", "SubBiometricHelper");
                    Iterator it3 = subBiometricHelper.mCallbacks.iterator();
                    while (it3.hasNext()) {
                        SubKeyguardStateCallback subKeyguardStateCallback3 = (SubKeyguardStateCallback) ((WeakReference) it3.next()).get();
                        if (subKeyguardStateCallback3 != null) {
                            subKeyguardStateCallback3.onCountDownStateChanged(i4, i5);
                        }
                    }
                    return;
                }
                if (i == 4) {
                    Object obj = message.obj;
                    if (obj instanceof Boolean) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("handleSecureStateUpdate ", "SubBiometricHelper", zBooleanValue);
                        subBiometricHelper.mSecure = zBooleanValue;
                        Iterator it4 = subBiometricHelper.mCallbacks.iterator();
                        while (it4.hasNext()) {
                        }
                        return;
                    }
                    return;
                }
                if (i != 5) {
                    return;
                }
                Object obj2 = message.obj;
                if (obj2 instanceof Boolean) {
                    boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                    int i6 = message.arg1;
                    KgdLogUtil.i("SubBiometricHelper", "handleSimSecureStateUpdate isSimPinSecure " + zBooleanValue2 + " simState " + i6);
                    subBiometricHelper.mSimSecure = zBooleanValue2;
                    subBiometricHelper.mSimState = i6;
                    Iterator it5 = subBiometricHelper.mCallbacks.iterator();
                    while (it5.hasNext()) {
                        SubKeyguardStateCallback subKeyguardStateCallback4 = (SubKeyguardStateCallback) ((WeakReference) it5.next()).get();
                        if (subKeyguardStateCallback4 != null) {
                            subKeyguardStateCallback4.onSimSecureStateChanged();
                        }
                    }
                }
            }
        };
        this.mState = !keyguardManager.isDeviceLocked() ? 1 : 0;
        LockPatternUtils lockPatternUtils = new LockPatternUtils(applicationContext);
        int currentUser = ActivityManager.getCurrentUser();
        boolean zIsSecure = lockPatternUtils.isSecure(currentUser);
        this.mSecure = zIsSecure;
        this.mStrongAuthState = zIsSecure ? lockPatternUtils.getStrongAuthForUser(currentUser) : 0;
        SubKeyguardForbidTipController.Companion.getInstance(applicationContext).setBiometricHelper(this);
        SubKeyboardTipController.Companion.getInstance(applicationContext).setBiometricHelper(this);
        SubContinueTipController.Companion.getInstance(applicationContext).setBiometricHelper(this);
        TelephonyManager telephonyManager = (TelephonyManager) applicationContext.getSystemService("phone");
        if (telephonyManager != null) {
            for (int i = 0; i < telephonyManager.getActiveModemCount(); i++) {
                int simState = telephonyManager.getSimState(i);
                if (simState == 2 || simState == 3 || simState == 7) {
                    this.mSimSecure = true;
                    this.mSimState = simState;
                    break;
                }
            }
        }
        OplusMultiUserManager.getInstance();
        StringBuilder sb = new StringBuilder("init mState = ");
        sb.append(this.mState);
        sb.append(" mSecure = ");
        sb.append(this.mSecure);
        sb.append(" mStrongAuthState:");
        RectList$$ExternalSyntheticOutline0.m(this.mStrongAuthState, currentUser, " currentUser:", " mSimSecure:", sb);
        OplusChargeAnimController$$ExternalSyntheticOutline0.m("SubBiometricHelper", sb, this.mSimSecure);
    }

    public static SubBiometricHelper getInstance(Context context) {
        if (sInstance == null) {
            synchronized (SubBiometricHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new SubBiometricHelper(context);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public final void addCallback(SubKeyguardStateCallback subKeyguardStateCallback) {
        Iterator it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() == subKeyguardStateCallback) {
                subKeyguardStateCallback.onStrongAuthStateChanged(this.mStrongAuthState);
                subKeyguardStateCallback.onLockIconStateChanged(this.mState);
                return;
            }
        }
        this.mCallbacks.add(new WeakReference(subKeyguardStateCallback));
        CopyOnWriteArrayList copyOnWriteArrayList = this.mCallbacks;
        SubBiometricHelper$$ExternalSyntheticLambda0 subBiometricHelper$$ExternalSyntheticLambda0 = new SubBiometricHelper$$ExternalSyntheticLambda0();
        subBiometricHelper$$ExternalSyntheticLambda0.f$0 = null;
        VarHandle.storeStoreFence();
        copyOnWriteArrayList.removeIf(subBiometricHelper$$ExternalSyntheticLambda0);
        subKeyguardStateCallback.onStrongAuthStateChanged(this.mStrongAuthState);
        subKeyguardStateCallback.onLockIconStateChanged(this.mState);
    }

    public int getCountDownState() {
        return this.mCountDownState;
    }

    public int getSimState() {
        return this.mSimState;
    }

    public int getStrongAuthState() {
        return this.mStrongAuthState;
    }

    public final boolean isUnlock() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
        boolean zCanSkipBouncer = keyguardUpdateMonitor.canSkipBouncer(KeyguardUpdateMonitor.getCurrentUser());
        boolean z = keyguardUpdateMonitor.mKeyguardGoingAway;
        StringBuilder sb = new StringBuilder("isUnlock, mState = ");
        sb.append(this.mState);
        sb.append(" mSecure ");
        KeyguardLogger$$ExternalSyntheticOutline0.m(" canSkipBouncer ", " isKeyguardGoingAway ", sb, this.mSecure, zCanSkipBouncer);
        OplusChargeAnimController$$ExternalSyntheticOutline0.m("SubBiometricHelper", sb, z);
        return (zCanSkipBouncer || this.mState == 1 || z) && !this.mSimSecure;
    }

    public void setLockIconState(int i) {
        obtainMessage(1, i, 0).sendToTarget();
    }

    public void setStrongAuthState(int i) {
        obtainMessage(2, i, 0).sendToTarget();
    }
}
