package androidx.compose.runtime.saveable;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MapSaverKt {
    public static final <T> Saver mapSaver(Function2 function2, Function1 function1) {
        MapSaverKt$$ExternalSyntheticLambda0 mapSaverKt$$ExternalSyntheticLambda0 = new MapSaverKt$$ExternalSyntheticLambda0();
        mapSaverKt$$ExternalSyntheticLambda0.f$0 = function2;
        VarHandle.storeStoreFence();
        MapSaverKt$$ExternalSyntheticLambda1 mapSaverKt$$ExternalSyntheticLambda1 = new MapSaverKt$$ExternalSyntheticLambda1();
        mapSaverKt$$ExternalSyntheticLambda1.f$0 = function1;
        VarHandle.storeStoreFence();
        return ListSaverKt.listSaver(mapSaverKt$$ExternalSyntheticLambda0, mapSaverKt$$ExternalSyntheticLambda1);
    }
}
