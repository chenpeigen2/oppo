package com.oplus.shield.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class CertUtils {
    public static String byte2HexFormatted(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            String hexString = Integer.toHexString(bArr[i]);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0".concat(hexString);
            }
            if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb.append(hexString.toUpperCase());
            if (i < bArr.length - 1) {
                sb.append(':');
            }
        }
        return sb.toString();
    }

    private static CertificateFactory getCertificateFactory() {
        try {
            return CertificateFactory.getInstance("X509");
        } catch (Exception e) {
            PLog.e("get instance of CertificateFactory exception " + e.getMessage());
            return null;
        }
    }

    public static String getCertificateWithAlgorithm(Context context, String str, String str2) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str2, 134217728);
        } catch (PackageManager.NameNotFoundException e) {
            PLog.e("get packageInfo exception " + e.getMessage());
            packageInfo = null;
        }
        SigningInfo signingInfo = packageInfo != null ? packageInfo.signingInfo : null;
        if (signingInfo == null) {
            return "";
        }
        Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
        if (apkContentsSigners.length != 1 && signingInfo.hasMultipleSigners()) {
            int length = apkContentsSigners.length;
            String[] strArr = new String[length];
            for (int i = 0; i < apkContentsSigners.length; i++) {
                strArr[i] = getSingleCertificate(apkContentsSigners[i].toByteArray(), str);
            }
            Arrays.sort(strArr);
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 != length - 1) {
                    sb.append(strArr[i2]);
                    sb.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                } else {
                    sb.append(strArr[i2]);
                }
            }
            return sb.toString();
        }
        return getSingleCertificate(apkContentsSigners[0].toByteArray(), str);
    }

    public static String getSingleCertificate(byte[] bArr, String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        CertificateFactory certificateFactory = getCertificateFactory();
        X509Certificate x509Certificate = null;
        if (certificateFactory != null) {
            try {
                x509Certificate = (X509Certificate) certificateFactory.generateCertificate(byteArrayInputStream);
            } catch (Exception e) {
                PLog.e("get X509Certificate from CertificateFactory exception " + e.getMessage());
            }
        }
        try {
            return x509Certificate != null ? byte2HexFormatted(MessageDigest.getInstance(str).digest(x509Certificate.getEncoded())) : "";
        } catch (NoSuchAlgorithmException | CertificateEncodingException e2) {
            PLog.e("getHexStringCertificate from X509Certificate exception " + e2.getMessage());
            return "";
        }
    }
}
