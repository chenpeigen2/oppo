package androidx.room;

import androidx.lifecycle.LiveData;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InvalidationLiveDataContainer {
    private final RoomDatabase database;
    private final Set<LiveData> liveDataSet = Collections.newSetFromMap(new IdentityHashMap());

    public InvalidationLiveDataContainer(RoomDatabase roomDatabase) {
        this.database = roomDatabase;
    }

    public final <T> LiveData create(String[] strArr, boolean z, Callable<T> callable) {
        return new RoomCallableTrackingLiveData(this.database, this, z, strArr, callable);
    }

    public final Set<LiveData> getLiveDataSet$room_runtime() {
        return this.liveDataSet;
    }

    public final void onActive(LiveData liveData) {
        this.liveDataSet.add(liveData);
    }

    public final void onInactive(LiveData liveData) {
        this.liveDataSet.remove(liveData);
    }

    public final <T> LiveData create(String[] strArr, boolean z, Function1 function1) {
        return new RoomLambdaTrackingLiveData(this.database, this, z, strArr, function1);
    }
}
