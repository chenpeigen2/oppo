package com.verizon.loginenginesvc.clientsdk.internal;

import android.content.ComponentName;
import android.content.pm.Signature;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class Settings {
    public static final ComponentName[] SVC_COMPONENTS = {new ComponentName("com.verizon.mips.services", "com.verizon.loginenginesvc.LoginEngineService"), new ComponentName("com.verizon.loginengine.unbranded", "com.verizon.loginenginesvc.LoginEngineService"), new ComponentName("com.motricity.verizon.ssoengine", "com.verizon.loginenginesvc.LoginEngineService")};
    public static final List ALLOWED_SVC_CERTS = Arrays.asList("0B:A7:6D:BD:55:0A:4C:76:68:BD:7C:85:60:C1:2D:AF:95:14:CC:02", "A1:F6:F0:8B:5D:91:99:55:DD:51:DA:94:88:38:87:14:29:B1:E9:36", "03:FE:29:EF:A0:6C:0B:D8:64:3A:A1:A7:C3:EC:91:A1:A6:57:00:E6", "89:F8:F2:11:15:3C:A6:BB:DE:56:4C:8F:7F:17:2D:72:06:8F:A5:66");

    public static String getCertFingerprint(Signature signature) throws IOException {
        if (signature == null) {
            return null;
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(signature.toByteArray());
            try {
                byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(byteArrayInputStream)).getEncoded());
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    if (sb.length() > 0) {
                        sb.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                    }
                    sb.append(String.format(Locale.ENGLISH, "%02X", Byte.valueOf(b)));
                }
                String string = sb.toString();
                byteArrayInputStream.close();
                return string;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | NoSuchAlgorithmException | CertificateException unused) {
            return null;
        }
    }
}
