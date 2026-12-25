package com.android.systemui.statusbar.phone;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScrimController$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ScrimController f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScrimController scrimController = this.f$0;
        boolean z = ScrimController.DEBUG;
        scrimController.setQsPosition(((Float) obj).floatValue(), ((Integer) obj2).intValue());
        return null;
    }
}
