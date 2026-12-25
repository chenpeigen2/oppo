package com.android.systemui.log.table;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class DiffableExtensionsKt$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ TableLogBuffer f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Diffable f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TableLogBuffer tableLogBuffer = this.f$0;
        String str = this.f$1;
        Diffable diffable = this.f$2;
        DiffableExtensionsKt$$ExternalSyntheticLambda7 diffableExtensionsKt$$ExternalSyntheticLambda7 = new DiffableExtensionsKt$$ExternalSyntheticLambda7();
        diffableExtensionsKt$$ExternalSyntheticLambda7.f$0 = diffable;
        VarHandle.storeStoreFence();
        tableLogBuffer.logChange(str, true, (Function1) diffableExtensionsKt$$ExternalSyntheticLambda7);
        return diffable;
    }
}
