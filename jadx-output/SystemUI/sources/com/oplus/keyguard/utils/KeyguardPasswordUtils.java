package com.oplus.keyguard.utils;

import android.content.Context;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.internal.widget.ILockSettings;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.KeyguardSecurityModel;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.KeyguardSecurityStatistic;
import com.oplus.os.OplusSyntheticPasswordManager;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardPasswordUtils {
    private static final String PIN_PASSWORD_LENGTH = "lockscreen.pin_password_length";
    private static final String PROP_LOCKSETTINGS_UI_TYPE = "persist.sys.ls.ui_type";
    private static final String TAG = "KeyguardPasswordUtils";
    public static boolean passwordVerifying;
    public static long passwordVerifyingStartTime;
    public static final KeyguardPasswordUtils INSTANCE = new KeyguardPasswordUtils();
    private static final ConcurrentHashMap<Integer, PwdLengthCacheEntry> pwdLengthCache = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PwdLengthCacheEntry {
        public final long cachedAt;
        public final int length;

        public PwdLengthCacheEntry(int i, long j) {
            this.length = i;
            this.cachedAt = j;
        }

        public final PwdLengthCacheEntry copy(int i, long j) {
            return new PwdLengthCacheEntry(i, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PwdLengthCacheEntry)) {
                return false;
            }
            PwdLengthCacheEntry pwdLengthCacheEntry = (PwdLengthCacheEntry) obj;
            return this.length == pwdLengthCacheEntry.length && this.cachedAt == pwdLengthCacheEntry.cachedAt;
        }

        public final long getCachedAt() {
            return this.cachedAt;
        }

        public final int getLength() {
            return this.length;
        }

        public final int hashCode() {
            return Long.hashCode(this.cachedAt) + (Integer.hashCode(this.length) * 31);
        }

        public String toString() {
            return "PwdLengthCacheEntry(length=" + this.length + ", cachedAt=" + this.cachedAt + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PwdLengthLoadResult {
        public final int length;
        public final boolean success;

        public PwdLengthLoadResult(int i, boolean z) {
            this.length = i;
            this.success = z;
        }

        public final PwdLengthLoadResult copy(int i, boolean z) {
            return new PwdLengthLoadResult(i, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PwdLengthLoadResult)) {
                return false;
            }
            PwdLengthLoadResult pwdLengthLoadResult = (PwdLengthLoadResult) obj;
            return this.length == pwdLengthLoadResult.length && this.success == pwdLengthLoadResult.success;
        }

        public final int getLength() {
            return this.length;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.success) + (Integer.hashCode(this.length) * 31);
        }

        public String toString() {
            return "PwdLengthLoadResult(length=" + this.length + ", success=" + this.success + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.utils.KeyguardPasswordUtils$triggerPasswordChannelOpen$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Runnable {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.lang.Runnable
        public final void run() {
            try {
                KgdLogUtil.i(KeyguardPasswordUtils.TAG, "triggerPasswordChannelOpen");
                OplusSyntheticPasswordManager.triggerChannelOpen();
            } catch (Exception e) {
                KgdLogUtil.e(KeyguardPasswordUtils.TAG, "triggerPasswordChannelOpen error", e);
            } catch (NoClassDefFoundError unused) {
                KgdLogUtil.w(KeyguardPasswordUtils.TAG, "triggerPasswordChannelOpen NoClassDefFoundError");
            }
        }
    }

    public static final void clearPwdLengthCache(int i, String str) {
        pwdLengthCache.remove(Integer.valueOf(i));
        StringBuilder sb = new StringBuilder("clearPwdLengthCache userId=");
        sb.append(i);
        sb.append(" reason=");
        KeyguardVFXController$$ExternalSyntheticOutline0.m(sb, str, TAG);
    }

    public static final LockscreenCredential getCredential(KeyguardSecurityModel.SecurityMode securityMode, String str) {
        int iOrdinal = securityMode.ordinal();
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? (iOrdinal == 4 || iOrdinal == 7 || iOrdinal == 8) ? LockscreenCredential.createPinOrNone(str) : LockscreenCredential.createNone() : LockscreenCredential.createPasswordOrNone(str);
        }
        LockscreenCredential lockscreenCredentialCreatePattern = LockscreenCredential.createPattern(LockPatternUtils.byteArrayToPattern(str != null ? str.getBytes(StandardCharsets.UTF_8) : null));
        lockscreenCredentialCreatePattern.getClass();
        return lockscreenCredentialCreatePattern;
    }

    public static final int getNumericPwdLength(Context context, int i) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        PwdLengthLoadResult pwdLengthLoadResult;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        PwdLengthCacheEntry pwdLengthCacheEntry = pwdLengthCache.get(Integer.valueOf(i));
        if (pwdLengthCacheEntry != null) {
            if (jElapsedRealtime - pwdLengthCacheEntry.getCachedAt() > 30000) {
                pwdLengthCacheEntry = null;
            }
            if (pwdLengthCacheEntry != null) {
                return pwdLengthCacheEntry.getLength();
            }
        }
        INSTANCE.getClass();
        try {
            if (SystemProperties.getInt(PROP_LOCKSETTINGS_UI_TYPE, 0) == 1) {
                try {
                    try {
                        try {
                            Class<?> cls = Class.forName("com.oplus.os.OplusLockPatternUtils");
                            Class<?> cls2 = Integer.TYPE;
                            Object objInvoke = cls.getMethod("getLockPasswordMinLength", cls2, cls2).invoke(cls.newInstance(), 0, Integer.valueOf(i));
                            Integer num = objInvoke instanceof Integer ? (Integer) objInvoke : null;
                            if (num == null) {
                                KgdLogUtil.w(TAG, "getLockPasswordMinLength: result is null");
                                pwdLengthLoadResult = new PwdLengthLoadResult(0, false);
                            } else {
                                pwdLengthLoadResult = new PwdLengthLoadResult(num.intValue(), true);
                            }
                        } catch (IllegalArgumentException e) {
                            KgdLogUtil.e(TAG, "getLockPasswordMinLength: exception:" + e.getMessage());
                            pwdLengthLoadResult = new PwdLengthLoadResult(0, false);
                        }
                    } catch (NoSuchMethodException unused) {
                        KgdLogUtil.w(TAG, "getLockPasswordMinLength: method not found");
                        pwdLengthLoadResult = new PwdLengthLoadResult(0, false);
                    }
                } catch (ClassNotFoundException unused2) {
                    KgdLogUtil.w(TAG, "getLockPasswordMinLength: Class(OplusLockPatternUtils) not found");
                    pwdLengthLoadResult = new PwdLengthLoadResult(0, false);
                } catch (ReflectiveOperationException e2) {
                    KgdLogUtil.e(TAG, "getLockPasswordMinLength: exception:" + e2.getMessage());
                    pwdLengthLoadResult = new PwdLengthLoadResult(0, false);
                }
            } else {
                pwdLengthLoadResult = new PwdLengthLoadResult(Settings.System.getIntForUser(context.getContentResolver(), "PASSWORD_LENGTH", i), true);
            }
        } catch (Settings.SettingNotFoundException e3) {
            KgdLogUtil.e(TAG, "getNumericPwdLength(), e=" + e3.getMessage(), e3);
            pwdLengthLoadResult = new PwdLengthLoadResult(0, false);
        }
        if (pwdLengthLoadResult.getSuccess()) {
            pwdLengthCache.put(Integer.valueOf(i), new PwdLengthCacheEntry(pwdLengthLoadResult.getLength(), SystemClock.elapsedRealtime()));
        }
        return pwdLengthLoadResult.getLength();
    }

    public static int getPINPasswordLength(LockPatternUtils lockPatternUtils, int i) {
        try {
            return (int) lockPatternUtils.getLockSettings().getLong(PIN_PASSWORD_LENGTH, -1L, i);
        } catch (Exception e) {
            Fragment$5$$ExternalSyntheticOutline0.m("getLong error: ", e.getMessage(), "savePINPasswordLength");
            return -1;
        }
    }

    public static final String getPasswordTypeLable(KeyguardSecurityModel.SecurityMode securityMode) {
        switch (securityMode.ordinal()) {
            case 2:
                return KeyguardSecurityStatistic.PATTERN_TYPE;
            case 3:
                return "password";
            case 4:
                return "numeric";
            case 5:
                return "sim_pin";
            case 6:
                return "sim_puk";
            case 7:
                return "pin";
            case 8:
                return "pin_six";
            case 9:
                return "lock_dead";
            default:
                return "";
        }
    }

    public static final int getPasswordTypeQuality(KeyguardSecurityModel.SecurityMode securityMode) {
        int iOrdinal = securityMode.ordinal();
        if (iOrdinal == 2) {
            return OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if (iOrdinal == 3) {
            return 327680;
        }
        if (iOrdinal != 4) {
            return (iOrdinal == 7 || iOrdinal == 8) ? 131072 : 0;
        }
        return 196608;
    }

    public static final boolean getPasswordVerifying() {
        return passwordVerifying;
    }

    public static /* synthetic */ void getPasswordVerifying$annotations() {
    }

    public static final long getPasswordVerifyingStartTime() {
        return passwordVerifyingStartTime;
    }

    public static /* synthetic */ void getPasswordVerifyingStartTime$annotations() {
    }

    public static final void setPasswordVerifying(boolean z) {
        passwordVerifying = z;
    }

    public static final void setPasswordVerifyingStartTime(long j) {
        passwordVerifyingStartTime = j;
    }

    public static final void triggerPasswordChannelOpen() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isWeaverLockSettings()) {
            SystemUIThreadUtil.getWorkHandler().post(AnonymousClass1.INSTANCE);
        } else {
            KgdLogUtil.i(TAG, "Don't support triggerPasswordChannelOpen");
        }
    }

    public final void doAutoPINCompat(LockPatternUtils lockPatternUtils, int i, Context context) {
        Log.d(TAG, "userId: " + i);
        if (Settings.System.getIntForUser(context.getContentResolver(), "PASSWORD_LENGTH", -1, i) == -1) {
            if (lockPatternUtils == null) {
                Log.d(TAG, "Fail to do data compatable");
                return;
            }
            int pINPasswordLength = getPINPasswordLength(lockPatternUtils, i);
            ExifInterface$$ExternalSyntheticOutline1.m(pINPasswordLength, "getPINPasswordLength:", TAG);
            if (pINPasswordLength != -1) {
                if (pINPasswordLength >= 4) {
                    Settings.System.putIntForUser(context.getContentResolver(), "PASSWORD_LENGTH", pINPasswordLength, i);
                } else {
                    Settings.System.putIntForUser(context.getContentResolver(), "PASSWORD_LENGTH", 0, i);
                }
                try {
                    ILockSettings lockSettings = lockPatternUtils.getLockSettings();
                    if (lockSettings != null) {
                        lockSettings.setLong(PIN_PASSWORD_LENGTH, -1L, i);
                    }
                } catch (Exception e) {
                    Fragment$5$$ExternalSyntheticOutline0.m("saveLong error: ", e.getMessage(), "savePINPasswordLength");
                }
                Log.d(TAG, "getPINPasswordLength:" + getPINPasswordLength(lockPatternUtils, i));
                clearPwdLengthCache(i, "doAutoPINCompat");
            }
        }
    }

    public static final void clearPwdLengthCache(String str) {
        pwdLengthCache.clear();
        KgdLogUtil.i(TAG, "clearPwdLengthCache: " + str);
    }
}
