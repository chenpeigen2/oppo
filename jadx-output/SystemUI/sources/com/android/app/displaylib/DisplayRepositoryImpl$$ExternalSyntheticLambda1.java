package com.android.app.displaylib;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DisplayRepositoryImpl$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ DisplayRepositoryImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DisplayRepositoryImpl displayRepositoryImpl = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        String str = DisplayRepositoryImpl.TAG;
        return displayRepositoryImpl.getDisplayFromDisplayManager(iIntValue);
    }
}
