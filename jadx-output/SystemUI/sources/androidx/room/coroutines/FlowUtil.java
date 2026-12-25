package androidx.room.coroutines;

import androidx.room.RoomDatabase;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class FlowUtil {
    public static final <R> Flow createFlow(RoomDatabase roomDatabase, boolean z, String[] strArr, Function1 function1) {
        Flow flowConflate = FlowKt.conflate(roomDatabase.getInvalidationTracker().createFlow((String[]) Arrays.copyOf(strArr, strArr.length), true));
        FlowUtil$createFlow$$inlined$map$1 flowUtil$createFlow$$inlined$map$1 = new FlowUtil$createFlow$$inlined$map$1();
        flowUtil$createFlow$$inlined$map$1.$this_unsafeTransform$inlined = flowConflate;
        flowUtil$createFlow$$inlined$map$1.$db$inlined = roomDatabase;
        flowUtil$createFlow$$inlined$map$1.$inTransaction$inlined = z;
        flowUtil$createFlow$$inlined$map$1.$block$inlined = function1;
        VarHandle.storeStoreFence();
        return flowUtil$createFlow$$inlined$map$1;
    }
}
