package androidx.room;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class RoomDatabase$closeBarrier$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        RoomDatabase roomDatabase = (RoomDatabase) this.receiver;
        CoroutineScope coroutineScope = roomDatabase.coroutineScope;
        if (coroutineScope == null) {
            coroutineScope = null;
        }
        CoroutineScopeKt.cancel(coroutineScope, null);
        roomDatabase.getInvalidationTracker().stop$room_runtime();
        RoomConnectionManager roomConnectionManager = roomDatabase.connectionManager;
        (roomConnectionManager != null ? roomConnectionManager : null).close();
        return Unit.INSTANCE;
    }
}
