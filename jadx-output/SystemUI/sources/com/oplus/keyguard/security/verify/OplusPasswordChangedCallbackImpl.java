package com.oplus.keyguard.security.verify;

import android.os.SystemProperties;
import android.security.keystore.KeyGenParameterSpec;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.os.IOplusPasswordChangedCallback;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import java.security.GeneralSecurityException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusPasswordChangedCallbackImpl extends IOplusPasswordChangedCallback.Stub {
    private static final String SAVE_SP_SUCCESS = "persist.sys.oplus.save_sp";
    private static final String TAG = "OplusPasswordChangedCallbackImpl";
    private final RebootSilentKeyStoreManager mKeyStoreManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.verify.OplusPasswordChangedCallbackImpl$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 {
        public final void onChecked(boolean z) {
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("save encrypted sp to tee, onChecked, matched=", OplusPasswordChangedCallbackImpl.TAG, z);
            if (z) {
                SystemProperties.set(OplusPasswordChangedCallbackImpl.SAVE_SP_SUCCESS, "1");
            }
        }
    }

    public OplusPasswordChangedCallbackImpl(RebootSilentKeyStoreManager rebootSilentKeyStoreManager) {
        this.mKeyStoreManager = rebootSilentKeyStoreManager;
    }

    public void onPasswordChanged(byte b, byte[] bArr) {
        SecretKey secretKey;
        KeyguardPasswordUtils.clearPwdLengthCache("onPasswordChanged");
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isSupportOplusRoR()) {
            KgdLogUtil.e(TAG, "TEE not support RoR.");
            return;
        }
        if (bArr == null || bArr.length == 0) {
            KgdLogUtil.e(TAG, "input syntheticPassword is invalid.");
            return;
        }
        SystemProperties.set(SAVE_SP_SUCCESS, "0");
        RebootSilentKeyStoreManager rebootSilentKeyStoreManager = this.mKeyStoreManager;
        synchronized (rebootSilentKeyStoreManager.mKeyStoreLock) {
            secretKey = rebootSilentKeyStoreManager.getSecretKey();
            if (secretKey == null) {
                try {
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                    keyGenerator.init(new KeyGenParameterSpec.Builder("reboot_silent_key_store_encryption_key", 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
                    secretKey = keyGenerator.generateKey();
                } catch (GeneralSecurityException e) {
                    KgdLogUtil.e("RebootSilentKeyStoreManager", "Unable to generate key from keystore. exception: " + e.getMessage());
                    secretKey = null;
                }
            }
        }
        if (secretKey == null) {
            KgdLogUtil.e(TAG, "Failed to generate encryption key from keystore.");
            return;
        }
        try {
            byte[] bArrEncrypt = AesEncryptionUtil.encrypt(secretKey, bArr);
            byte[] bArr2 = new byte[bArrEncrypt.length + 1];
            System.arraycopy(bArrEncrypt, 0, bArr2, 0, bArrEncrypt.length);
            bArr2[bArrEncrypt.length] = b;
            RpmbChecker.saveEncryptedSP(bArr2, new AnonymousClass1());
        } catch (Exception e2) {
            KgdLogUtil.e(TAG, "Failed to encrypt sp." + e2.getMessage());
        }
    }
}
