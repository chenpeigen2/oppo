package androidx.room;

import androidx.room.util.DBUtil;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RoomLambdaTrackingLiveData extends RoomTrackingLiveData {
    private final Function1 lambdaFunction;

    public RoomLambdaTrackingLiveData(RoomDatabase roomDatabase, InvalidationLiveDataContainer invalidationLiveDataContainer, boolean z, String[] strArr, Function1 function1) {
        super(roomDatabase, invalidationLiveDataContainer, z, strArr);
        this.lambdaFunction = function1;
    }

    @Override // androidx.room.RoomTrackingLiveData
    public Object compute(Continuation continuation) {
        return DBUtil.performSuspending(getDatabase(), true, getInTransaction(), this.lambdaFunction, continuation);
    }
}
