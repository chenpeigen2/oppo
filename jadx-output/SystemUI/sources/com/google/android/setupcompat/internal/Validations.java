package com.google.android.setupcompat.internal;

import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.google.android.setupcompat.util.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class Validations {
    public static final Logger LOG = new Logger("Validations");

    public static void assertLengthInRange(int i, int i2, String str, String str2) {
        Logger logger = LOG;
        if (str == null) {
            logger.e("Input of " + str2 + " cannot be null");
            return;
        }
        if (str.length() > i2 || str.length() < i) {
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "Length of \"", str, "\" should be in the range [", "-");
            sbM4621m.append(i2);
            sbM4621m.append("]");
            logger.e(sbM4621m.toString());
        }
    }
}
