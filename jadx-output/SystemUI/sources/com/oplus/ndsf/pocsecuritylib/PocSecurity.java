package com.oplus.ndsf.pocsecuritylib;

import com.heytap.accessory.constant.FastPairConstants;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.util.logging.Logger;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PocSecurity {
    public static final Logger log = Logger.getLogger("PocSecurity");
    public final KeyPair mKeyPair;
    public SecretKeySpec mKey = null;
    public byte[] mIv = null;

    public PocSecurity() throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        this.mKeyPair = null;
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
            keyPairGenerator.initialize(new ECGenParameterSpec("secp256r1"));
            this.mKeyPair = keyPairGenerator.genKeyPair();
        } catch (InvalidAlgorithmParameterException | NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void deriveKey(byte[] r8) throws java.lang.IllegalStateException, java.security.spec.InvalidKeySpecException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        /*
            r7 = this;
            java.security.KeyPair r0 = r7.mKeyPair
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L10
            java.util.logging.Logger r8 = com.oplus.ndsf.pocsecuritylib.PocSecurity.log
            java.lang.String r0 = "keySpecToPublicKey mKeyPair == null"
            r8.severe(r0)
        Le:
            r8 = r3
            goto L5c
        L10:
            int r0 = r8.length
            r4 = 64
            if (r0 == r4) goto L1d
            java.util.logging.Logger r8 = com.oplus.ndsf.pocsecuritylib.PocSecurity.log
            java.lang.String r0 = "keySpecToPublicKey invalid keySpec.length"
            r8.severe(r0)
            goto Le
        L1d:
            int r0 = r8.length
            int r0 = r0 / 2
            byte[] r0 = java.util.Arrays.copyOfRange(r8, r1, r0)
            int r4 = r8.length
            int r4 = r4 / 2
            int r5 = r8.length
            byte[] r8 = java.util.Arrays.copyOfRange(r8, r4, r5)
            java.lang.String r4 = "EC"
            java.security.KeyFactory r4 = java.security.KeyFactory.getInstance(r4)     // Catch: java.lang.Throwable -> L57
            java.security.spec.ECPoint r5 = new java.security.spec.ECPoint     // Catch: java.lang.Throwable -> L57
            java.math.BigInteger r6 = new java.math.BigInteger     // Catch: java.lang.Throwable -> L57
            r6.<init>(r2, r0)     // Catch: java.lang.Throwable -> L57
            java.math.BigInteger r0 = new java.math.BigInteger     // Catch: java.lang.Throwable -> L57
            r0.<init>(r2, r8)     // Catch: java.lang.Throwable -> L57
            r5.<init>(r6, r0)     // Catch: java.lang.Throwable -> L57
            java.security.KeyPair r8 = r7.mKeyPair     // Catch: java.lang.Throwable -> L57
            java.security.PublicKey r8 = r8.getPublic()     // Catch: java.lang.Throwable -> L57
            java.security.interfaces.ECPublicKey r8 = (java.security.interfaces.ECPublicKey) r8     // Catch: java.lang.Throwable -> L57
            java.security.spec.ECPublicKeySpec r0 = new java.security.spec.ECPublicKeySpec     // Catch: java.lang.Throwable -> L57
            java.security.spec.ECParameterSpec r8 = r8.getParams()     // Catch: java.lang.Throwable -> L57
            r0.<init>(r5, r8)     // Catch: java.lang.Throwable -> L57
            java.security.PublicKey r8 = r4.generatePublic(r0)     // Catch: java.lang.Throwable -> L57
            goto L5c
        L57:
            r8 = move-exception
            r8.printStackTrace()
            goto Le
        L5c:
            if (r8 != 0) goto L66
            java.util.logging.Logger r7 = com.oplus.ndsf.pocsecuritylib.PocSecurity.log
            java.lang.String r8 = "deriveKey keySpecToPublicKey failed"
            r7.severe(r8)
            return
        L66:
            java.security.KeyPair r0 = r7.mKeyPair
            if (r0 != 0) goto L72
            java.util.logging.Logger r7 = com.oplus.ndsf.pocsecuritylib.PocSecurity.log
            java.lang.String r8 = "deriveKey mKeyPair == null"
            r7.severe(r8)
            return
        L72:
            java.security.PrivateKey r0 = r0.getPrivate()
            java.lang.String r4 = "ECDH"
            javax.crypto.KeyAgreement r4 = javax.crypto.KeyAgreement.getInstance(r4)     // Catch: java.lang.Throwable -> L87
            r4.init(r0)     // Catch: java.lang.Throwable -> L87
            r4.doPhase(r8, r2)     // Catch: java.lang.Throwable -> L87
            byte[] r8 = r4.generateSecret()     // Catch: java.lang.Throwable -> L87
            goto L8c
        L87:
            r8 = move-exception
            r8.printStackTrace()
            r8 = r3
        L8c:
            if (r8 != 0) goto L96
            java.util.logging.Logger r7 = com.oplus.ndsf.pocsecuritylib.PocSecurity.log
            java.lang.String r8 = "deriveKey generateSecreKey failed"
            r7.severe(r8)
            return
        L96:
            byte[][] r8 = new byte[][]{r8}
            java.lang.String r0 = "SHA-256"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.security.NoSuchAlgorithmException -> Laa
            r8 = r8[r1]     // Catch: java.security.NoSuchAlgorithmException -> Laa
            r0.update(r8)     // Catch: java.security.NoSuchAlgorithmException -> Laa
            byte[] r3 = r0.digest()     // Catch: java.security.NoSuchAlgorithmException -> Laa
            goto Lae
        Laa:
            r8 = move-exception
            r8.printStackTrace()
        Lae:
            if (r3 != 0) goto Lb8
            java.util.logging.Logger r7 = com.oplus.ndsf.pocsecuritylib.PocSecurity.log
            java.lang.String r8 = "deriveKey digest failed"
            r7.severe(r8)
            return
        Lb8:
            r8 = 16
            byte[] r0 = java.util.Arrays.copyOfRange(r3, r1, r8)
            javax.crypto.spec.SecretKeySpec r1 = new javax.crypto.spec.SecretKeySpec
            java.lang.String r2 = "AES"
            r1.<init>(r0, r2)
            r7.mKey = r1
            r0 = 28
            byte[] r8 = java.util.Arrays.copyOfRange(r3, r8, r0)
            r7.mIv = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.ndsf.pocsecuritylib.PocSecurity.deriveKey(byte[]):void");
    }

    public final byte[] genKeySpec() {
        KeyPair keyPair = this.mKeyPair;
        if (keyPair == null) {
            return null;
        }
        ECPublicKey eCPublicKey = (ECPublicKey) keyPair.getPublic();
        if (eCPublicKey == null) {
            log.severe("genKeySpec ecPublicKey == null");
            return null;
        }
        BigInteger affineX = eCPublicKey.getW().getAffineX();
        BigInteger affineY = eCPublicKey.getW().getAffineY();
        byte[] bArr = new byte[64];
        byte[] byteArray = affineX.toByteArray();
        if (byteArray.length == 33) {
            System.arraycopy(byteArray, 1, bArr, 0, 32);
        } else {
            System.arraycopy(byteArray, 0, bArr, 32 - byteArray.length, byteArray.length);
        }
        byte[] byteArray2 = affineY.toByteArray();
        if (byteArray2.length == 33) {
            System.arraycopy(byteArray2, 1, bArr, 32, 32);
        } else {
            System.arraycopy(byteArray2, 0, bArr, 64 - byteArray2.length, byteArray2.length);
        }
        Logger logger = log;
        StringBuilder sb = new StringBuilder("keySpec string:");
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < 64; i++) {
            String hexString = Integer.toHexString(bArr[i] & FastPairConstants.GO_INTENT_NOT_SET);
            if (hexString.length() < 2) {
                sb2.append("0");
            }
            sb2.append(hexString);
        }
        log.info("byteArray2HexString:" + sb2.toString().toLowerCase() + " length:" + sb2.toString().toLowerCase().length());
        sb.append(sb2.toString().toLowerCase());
        logger.info(sb.toString());
        return bArr;
    }
}
