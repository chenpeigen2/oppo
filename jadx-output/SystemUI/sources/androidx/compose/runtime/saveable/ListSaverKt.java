package androidx.compose.runtime.saveable;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ListSaverKt {
    public static final <Original, Saveable> Saver listSaver(Function2 function2, Function1 function1) {
        ListSaverKt$$ExternalSyntheticLambda0 listSaverKt$$ExternalSyntheticLambda0 = new ListSaverKt$$ExternalSyntheticLambda0();
        listSaverKt$$ExternalSyntheticLambda0.f$0 = function2;
        VarHandle.storeStoreFence();
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(1, function1);
        return SaverKt.Saver(listSaverKt$$ExternalSyntheticLambda0, function1);
    }
}
