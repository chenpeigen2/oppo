package com.android.wifitrackerlib;

import android.net.wifi.MloLink;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class Utils$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        MloLink mloLink = (MloLink) obj;
        switch (this.$r8$classId) {
            case 0:
                if (mloLink.getState() == 3) {
                }
                break;
            default:
                if (mloLink.getState() == 3) {
                }
                break;
        }
        return false;
    }
}
