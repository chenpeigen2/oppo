package com.oplus.keyguard.security.verify;

import com.android.internal.annotations.GuardedBy;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import javax.crypto.SecretKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RebootSilentKeyStoreManager {
    public Object mKeyStoreLock;

    @GuardedBy({"mKeyStoreLock"})
    private SecretKey getSecretKeyLocked() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeystore");
            keyStore.load(null);
            return (SecretKey) keyStore.getKey("reboot_silent_key_store_encryption_key", null);
        } catch (Exception e) {
            KgdLogUtil.e("RebootSilentKeyStoreManager", "Unable to get encryption key from keystore. exception: " + e.getMessage());
            return null;
        }
    }

    public SecretKey getSecretKey() {
        SecretKey secretKeyLocked;
        synchronized (this.mKeyStoreLock) {
            secretKeyLocked = getSecretKeyLocked();
        }
        return secretKeyLocked;
    }
}
