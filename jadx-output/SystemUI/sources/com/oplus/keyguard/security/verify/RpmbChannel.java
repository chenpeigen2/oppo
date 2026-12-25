package com.oplus.keyguard.security.verify;

import android.util.Log;
import com.oplus.hardware.cryptoeng.CryptoEngManager;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RpmbChannel {
    public static volatile RpmbChannel sInstance;

    public static RpmbChannel getInstance() {
        if (sInstance == null) {
            synchronized (RpmbChannel.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new RpmbChannel();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public static byte[] processCmdV2(byte[] bArr) {
        if (bArr == null) {
            Log.e("RpmbChannel", "processCmdV2: param is empty");
            return null;
        }
        try {
            return CryptoEngManager.getInstance().cryptoEngCommand(bArr);
        } catch (Exception e) {
            KgdLogUtil.w("RpmbChannel", "processCmdV2() failed, try again, e = " + e.getMessage());
            try {
                return CryptoEngManager.getInstance().cryptoEngCommand(bArr);
            } catch (Exception e2) {
                KgdLogUtil.w("RpmbChannel", "processCmdV2() failed again, ex = " + e2.getMessage());
                return null;
            }
        }
    }
}
