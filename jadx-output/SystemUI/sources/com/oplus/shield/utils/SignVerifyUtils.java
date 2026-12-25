package com.oplus.shield.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.shield.authcode.info.PublicKeyInfo;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class SignVerifyUtils {
    private static List<PublicKeyInfo> getPublicKeyInfos() {
        ArrayList arrayList = new ArrayList();
        PublicKeyInfo publicKeyInfo = new PublicKeyInfo();
        publicKeyInfo.setPublicKey("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEvE0DoqARwzQKOb/b0cx7B0BQ4Ux8mTdND8rX9KHproZAuOP/M049VdcJ53sjVujUF1URD4IGMtkId2QYwXoDHw==");
        publicKeyInfo.setStatus("OK");
        arrayList.add(publicKeyInfo);
        return arrayList;
    }

    public static boolean isSignerSuccess(String str, Signature signature, byte[] bArr, byte[] bArr2) throws InvalidKeySpecException, SignatureException, InvalidKeyException {
        PublicKey publicKeyGeneratePublic;
        try {
            publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(str)));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            e.printStackTrace();
            PLog.e("convertPublicKey get exception - " + e.getMessage());
            publicKeyGeneratePublic = null;
        }
        if (publicKeyGeneratePublic == null) {
            return false;
        }
        signature.initVerify(publicKeyGeneratePublic);
        signature.update(bArr);
        return signature.verify(bArr2);
    }

    public static boolean isVerify(Context context, String str, byte[] bArr, int i, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        String certificateWithAlgorithm = CertUtils.getCertificateWithAlgorithm(context, "SHA1", str);
        if (certificateWithAlgorithm.contains(UserA11yQsShortcutsRepository.SETTING_SEPARATOR)) {
            certificateWithAlgorithm = certificateWithAlgorithm.replaceAll(UserA11yQsShortcutsRepository.SETTING_SEPARATOR, "");
        }
        byte[] bytes = Bundler$$ExternalSyntheticOutline0.m(str, certificateWithAlgorithm).getBytes(StandardCharsets.UTF_8);
        byte[] bArr6 = new byte[bytes.length + i + 10];
        boolean z = false;
        System.arraycopy(bArr, 0, bArr6, 0, 1);
        System.arraycopy(bArr2, 0, bArr6, 1, 1);
        System.arraycopy(bytes, 0, bArr6, 2, bytes.length);
        System.arraycopy(bArr3, 0, bArr6, bytes.length + 2, 4);
        System.arraycopy(bArr4, 0, bArr6, bytes.length + 6, i);
        System.arraycopy(new byte[]{(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255)}, 0, bArr6, bytes.length + i + 6, 4);
        try {
            Signature signature = Signature.getInstance("SHA256withECDSA");
            List<PublicKeyInfo> publicKeyInfos = getPublicKeyInfos();
            boolean zIsSignerSuccess = false;
            for (int i2 = 0; i2 < publicKeyInfos.size(); i2++) {
                try {
                    if ("OK".equals(publicKeyInfos.get(i2).getStatus()) && (zIsSignerSuccess = isSignerSuccess(publicKeyInfos.get(i2).getPublicKey(), signature, bArr6, bArr5))) {
                        return true;
                    }
                } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e) {
                    e = e;
                    z = zIsSignerSuccess;
                    e.printStackTrace();
                    PLog.e("Verify signing get an exception is " + e.getMessage());
                    return z;
                }
            }
            return zIsSignerSuccess;
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e2) {
            e = e2;
        }
    }
}
