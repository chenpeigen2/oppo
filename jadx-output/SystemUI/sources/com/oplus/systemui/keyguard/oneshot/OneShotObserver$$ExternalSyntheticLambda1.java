package com.oplus.systemui.keyguard.oneshot;

import android.content.Context;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OneShotObserver$$ExternalSyntheticLambda1 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj3).intValue();
        return Integer.valueOf(MultiUserContentHelper.Companion.getSystemIntValue((Context) obj, (String) obj2, iIntValue));
    }
}
