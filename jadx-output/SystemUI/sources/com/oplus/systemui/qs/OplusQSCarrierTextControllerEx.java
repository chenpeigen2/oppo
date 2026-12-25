package com.oplus.systemui.qs;

import android.content.Context;
import android.telephony.CarrierConfigManager;
import android.util.SparseArray;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusQSCarrierTextControllerEx {
    public static volatile OplusQSCarrierTextControllerEx sInstance;
    public final CarrierConfigManager mConfigMgr;
    public boolean mListening;
    public final SparseArray mConfigMap = new SparseArray(2);
    public final SparseArray mLastConfigMap = new SparseArray(2);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Config {
        public String mWfcSpnCustomize;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Config.class != obj.getClass()) {
                return false;
            }
            return Objects.equals(this.mWfcSpnCustomize, ((Config) obj).mWfcSpnCustomize);
        }

        public final int hashCode() {
            return Objects.hash(this.mWfcSpnCustomize);
        }

        public final String toString() {
            return "wfcSpnCustomize=" + this.mWfcSpnCustomize;
        }
    }

    public OplusQSCarrierTextControllerEx(Context context) {
        this.mConfigMgr = (CarrierConfigManager) context.getApplicationContext().getSystemService("carrier_config");
    }

    public static Config getConfig(SparseArray sparseArray, int i) {
        return sparseArray.contains(i) ? (Config) sparseArray.get(i) : new Config();
    }

    public static OplusQSCarrierTextControllerEx getInstance(Context context) {
        if (sInstance == null) {
            synchronized (OplusQSCarrierTextControllerEx.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new OplusQSCarrierTextControllerEx(context);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public void setListening(boolean z) {
        this.mListening = z;
    }
}
