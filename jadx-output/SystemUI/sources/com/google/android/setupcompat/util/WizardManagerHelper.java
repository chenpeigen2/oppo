package com.google.android.setupcompat.util;

import android.content.Intent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class WizardManagerHelper {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum SuwLifeCycleEnum {
        UNKNOWN(0),
        /* JADX INFO: Fake field, exist only in values array */
        INITIALIZATION(1),
        /* JADX INFO: Fake field, exist only in values array */
        PREDEFERRED(2),
        /* JADX INFO: Fake field, exist only in values array */
        DEFERRED(3),
        /* JADX INFO: Fake field, exist only in values array */
        PORTAL(4),
        /* JADX INFO: Fake field, exist only in values array */
        RESTORE_ANYTIME(5);

        public final int value;

        SuwLifeCycleEnum(int i) {
            this.value = i;
        }
    }

    public static boolean isAnySetupWizard(Intent intent) {
        if (intent == null) {
            return false;
        }
        return intent.getBooleanExtra("isSetupFlow", false);
    }
}
