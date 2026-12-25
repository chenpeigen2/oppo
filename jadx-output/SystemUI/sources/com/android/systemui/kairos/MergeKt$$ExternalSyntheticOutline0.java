package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.util.NameData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class MergeKt$$ExternalSyntheticOutline0 {
    public static String m(String str, String str2, NameData nameData, String str3) {
        return str + str2 + nameData + str3;
    }

    public static Object m(StateImpl stateImpl, EvalScope evalScope) {
        return stateImpl.getStore().getCurrentWithEpoch(evalScope).getFirst();
    }
}
