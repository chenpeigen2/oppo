package com.google.common.collect;

import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class CollectPreconditions {
    public static void checkNonnegative(int i, String str) {
        if (i >= 0) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m(PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(i, str, " cannot be negative but was: "));
    }
}
