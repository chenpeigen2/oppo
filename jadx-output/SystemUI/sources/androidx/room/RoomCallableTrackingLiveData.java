package androidx.room;

import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RoomCallableTrackingLiveData extends RoomTrackingLiveData {
    private final Callable<Object> callableFunction;

    public RoomCallableTrackingLiveData(RoomDatabase roomDatabase, InvalidationLiveDataContainer invalidationLiveDataContainer, boolean z, String[] strArr, Callable<Object> callable) {
        super(roomDatabase, invalidationLiveDataContainer, z, strArr);
        this.callableFunction = callable;
    }

    @Override // androidx.room.RoomTrackingLiveData
    public Object compute(Continuation continuation) {
        return this.callableFunction.call();
    }
}
