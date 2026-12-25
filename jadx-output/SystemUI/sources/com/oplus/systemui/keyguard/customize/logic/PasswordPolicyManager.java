package com.oplus.systemui.keyguard.customize.logic;

import android.app.ActivityOptions;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Log;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PasswordPolicyManager {
    private static final String ACTION_CHANGE_PASSWORD = "oplus.intent.action.settings.SCREEN_LOCK";
    private static final String ACTION_RESET_FINGERPRINT = "oplus.intent.action.settings.FINGERPRINT";
    public static final Companion Companion = new Companion();
    private static final String EXTRA_LOCK_SCREEN = "from_lock_screen";
    private static final String IS_MDM_ENFORCE_FINGERPRINT_ENROLLING = "is_mdm_enforce_finger_enrolling";
    private static final String IS_MDM_ENFORCE_PASSWORD_ENROLLING = "is_mdm_enforce_password_enrolling";
    private static final String PKG_SETTINGS = "com.android.settings";
    private static final String TAG = "PasswordPolicyManager";
    private static PasswordPolicyManager sInstance;
    private final Runnable mCheckShowTask;
    private final Context mContext;
    private final Handler mHandler;
    private KeyguardUpdateMonitor mUpdateMonitor;
    public boolean mShouldShow = true;
    public boolean mAllowFingerprint = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final PasswordPolicyManager getInstance(Context context) {
            PasswordPolicyManager passwordPolicyManager;
            PasswordPolicyManager passwordPolicyManager2 = PasswordPolicyManager.sInstance;
            if (passwordPolicyManager2 != null) {
                return passwordPolicyManager2;
            }
            synchronized (PasswordPolicyManager.class) {
                passwordPolicyManager = PasswordPolicyManager.sInstance;
                if (passwordPolicyManager == null) {
                    passwordPolicyManager = new PasswordPolicyManager(context);
                    PasswordPolicyManager.sInstance = passwordPolicyManager;
                }
            }
            return passwordPolicyManager;
        }
    }

    public PasswordPolicyManager(Context context) {
        this.mContext = context;
        PasswordPolicyManager$mCheckShowTask$1 passwordPolicyManager$mCheckShowTask$1 = new PasswordPolicyManager$mCheckShowTask$1();
        passwordPolicyManager$mCheckShowTask$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCheckShowTask = passwordPolicyManager$mCheckShowTask$1;
        this.mHandler = new Handler();
    }

    public static final PasswordPolicyManager getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public final void checkNeedShow(boolean z) {
        if (this.mShouldShow) {
            this.mAllowFingerprint = z;
            int i = Settings.Secure.getInt(this.mContext.getContentResolver(), this.mContext.getString(R.string.key_user_password_policy), 3);
            if (i != 2) {
                if (i == 3 || !needChangePassword(this.mContext)) {
                    return;
                }
                int intForUser = Settings.Secure.getIntForUser(this.mContext.getContentResolver(), IS_MDM_ENFORCE_PASSWORD_ENROLLING, 0, KeyguardUpdateMonitor.getCurrentUser());
                Handler handler = this.mHandler;
                if (handler != null) {
                    if (handler.hasCallbacks(this.mCheckShowTask)) {
                        this.mHandler.removeCallbacks(this.mCheckShowTask);
                    }
                    this.mHandler.postDelayed(this.mCheckShowTask, 10000L);
                }
                if (intForUser == 0) {
                    try {
                        Intent intent = new Intent(ACTION_CHANGE_PASSWORD);
                        intent.setPackage("com.android.settings");
                        intent.putExtra(EXTRA_LOCK_SCREEN, true);
                        intent.setFlags(276856832);
                        this.mContext.startActivityAsUser(intent, ActivityOptions.makeCustomAnimation(this.mContext, 0, 0).toBundle(), UserHandle.CURRENT);
                        return;
                    } catch (ActivityNotFoundException unused) {
                        Log.w(TAG, "start settings to change password error: ActivityNotFoundException");
                        return;
                    }
                }
                return;
            }
            if (this.mAllowFingerprint) {
                if (this.mUpdateMonitor == null) {
                    this.mUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
                }
                KeyguardUpdateMonitor keyguardUpdateMonitor = this.mUpdateMonitor;
                if (keyguardUpdateMonitor != null && keyguardUpdateMonitor.isUnlockWithFingerprintPossible(KeyguardUpdateMonitor.getCurrentUser())) {
                    Handler handler2 = this.mHandler;
                    if (handler2 == null || !handler2.hasCallbacks(this.mCheckShowTask)) {
                        return;
                    }
                    this.mHandler.removeCallbacks(this.mCheckShowTask);
                    return;
                }
                int intForUser2 = Settings.Secure.getIntForUser(this.mContext.getContentResolver(), IS_MDM_ENFORCE_FINGERPRINT_ENROLLING, 0, KeyguardUpdateMonitor.getCurrentUser());
                Handler handler3 = this.mHandler;
                if (handler3 != null) {
                    if (handler3.hasCallbacks(this.mCheckShowTask)) {
                        this.mHandler.removeCallbacks(this.mCheckShowTask);
                    }
                    this.mHandler.postDelayed(this.mCheckShowTask, 10000L);
                }
                if (intForUser2 == 0) {
                    try {
                        Intent intent2 = new Intent(ACTION_RESET_FINGERPRINT);
                        intent2.setPackage("com.android.settings");
                        intent2.putExtra(EXTRA_LOCK_SCREEN, true);
                        intent2.setFlags(276856832);
                        this.mContext.startActivityAsUser(intent2, ActivityOptions.makeCustomAnimation(this.mContext, 0, 0).toBundle(), UserHandle.CURRENT);
                    } catch (ActivityNotFoundException unused2) {
                        Log.w(TAG, "start settings to enroll finger print error: ActivityNotFoundException");
                    }
                }
            }
        }
    }

    public final boolean needChangePassword(Context context) {
        LockPatternUtils lockPatternUtils = new LockPatternUtils(context);
        int i = Settings.Secure.getInt(this.mContext.getContentResolver(), context.getString(R.string.key_user_password_policy), 3);
        if (!lockPatternUtils.isSecure(KeyguardUpdateMonitor.getCurrentUser())) {
            return i == 1 || i == 0;
        }
        int keyguardStoredPasswordQuality = lockPatternUtils.getKeyguardStoredPasswordQuality(KeyguardUpdateMonitor.getCurrentUser());
        return (keyguardStoredPasswordQuality == 131072 || keyguardStoredPasswordQuality == 196608) ? i != 1 : ((keyguardStoredPasswordQuality == 262144 || keyguardStoredPasswordQuality == 327680 || keyguardStoredPasswordQuality == 393216) && i == 0) ? false : true;
    }

    public final void setShowWhenUnlock(boolean z) {
        this.mShouldShow = z;
    }
}
