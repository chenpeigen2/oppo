package com.android.systemui.log.table;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DiffableExtensionsKt$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ TableLogBuffer f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TableLogBuffer tableLogBuffer = this.f$0;
        String str = this.f$1;
        String str2 = this.f$2;
        int i = this.f$3;
        tableLogBuffer.logChange(str, str2, Integer.valueOf(i), true);
        return Integer.valueOf(i);
    }
}
