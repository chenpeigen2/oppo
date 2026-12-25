package com.oplus.putt;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusPuttManager {
    public static final String PUTT_SERVICE_ACTION = "oplus.intent.action.PUTT_SERVICE";
    private static volatile OplusPuttManager sInstance;

    private OplusPuttManager() {
    }

    public static OplusPuttManager getInstance() {
        if (sInstance == null) {
            synchronized (OplusPuttManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new OplusPuttManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public List<OplusPuttEnterInfo> getEnterPuttAppInfos() {
        return null;
    }

    public boolean registerPuttObserver(IPuttObserver iPuttObserver) {
        return false;
    }

    public boolean unregisterPuttObserver(IPuttObserver iPuttObserver) {
        return false;
    }
}
