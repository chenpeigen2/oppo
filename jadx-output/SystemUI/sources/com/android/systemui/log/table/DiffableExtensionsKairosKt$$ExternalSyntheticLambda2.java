package com.android.systemui.log.table;

import com.android.systemui.kairos.DeferredValue;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DiffableExtensionsKairosKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ TableLogBuffer f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ DeferredValue f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TableLogBuffer tableLogBuffer = this.f$0;
        String str = this.f$1;
        DeferredValue deferredValue = this.f$2;
        DiffableExtensionsKairosKt$$ExternalSyntheticLambda6 diffableExtensionsKairosKt$$ExternalSyntheticLambda6 = new DiffableExtensionsKairosKt$$ExternalSyntheticLambda6();
        diffableExtensionsKairosKt$$ExternalSyntheticLambda6.f$0 = deferredValue;
        VarHandle.storeStoreFence();
        tableLogBuffer.logChange(str, true, (Function1) diffableExtensionsKairosKt$$ExternalSyntheticLambda6);
        return Unit.INSTANCE;
    }
}
