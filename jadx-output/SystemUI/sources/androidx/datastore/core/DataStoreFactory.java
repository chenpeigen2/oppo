package androidx.datastore.core;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.handlers.ReThrowCorruptionHandler;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.core.util.DataStoreScopeUtilKt;
import androidx.tracing.Tracer;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DataStoreFactory {
    public static final DataStoreFactory INSTANCE = new DataStoreFactory();

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataStore create$default(DataStoreFactory dataStoreFactory, Serializer serializer, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List list, CoroutineScope coroutineScope, Function0 function0, int i) {
        if ((i & 2) != 0) {
            replaceFileCorruptionHandler = null;
        }
        if ((i & 4) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((i & 8) != 0) {
            coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob(null)));
        }
        return dataStoreFactory.create(serializer, replaceFileCorruptionHandler, list, coroutineScope, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataStore createInDeviceProtectedStorage$default(DataStoreFactory dataStoreFactory, Context context, String str, Serializer serializer, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List list, int i) {
        if ((i & 8) != 0) {
            replaceFileCorruptionHandler = null;
        }
        if ((i & 16) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        return dataStoreFactory.createInDeviceProtectedStorage(context, str, serializer, replaceFileCorruptionHandler, list, CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob(null))));
    }

    public static DataStore createWithTracing$default(DataStoreFactory dataStoreFactory, Storage storage, CorruptionHandler corruptionHandler, List list, int i) {
        if ((i & 4) != 0) {
            corruptionHandler = new ReThrowCorruptionHandler();
        }
        CorruptionHandler corruptionHandler2 = corruptionHandler;
        if ((i & 8) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        return dataStoreFactory.createWithTracing(storage, null, corruptionHandler2, list, CoroutineScopeKt.CoroutineScope(Actual_jvmKt.ioDispatcher().plus(SupervisorKt.SupervisorJob(null))));
    }

    public final <T> DataStore create(Storage storage, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List<? extends DataMigration> list, CoroutineScope coroutineScope) {
        DataStore.Builder builder = new DataStore.Builder(storage, DataStoreScopeUtilKt.getContextFromScope(coroutineScope));
        if (replaceFileCorruptionHandler != null) {
            builder.setCorruptionHandler(replaceFileCorruptionHandler);
        }
        return builder.addMigrations(list).build();
    }

    public final <T> DataStore createInDeviceProtectedStorage(Context context, String str, Serializer serializer, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List<? extends DataMigration> list, CoroutineScope coroutineScope) {
        DataStoreFactory$$ExternalSyntheticLambda0 dataStoreFactory$$ExternalSyntheticLambda0 = new DataStoreFactory$$ExternalSyntheticLambda0();
        dataStoreFactory$$ExternalSyntheticLambda0.f$0 = context;
        dataStoreFactory$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        DataStore.Builder builder = new DataStore.Builder(new FileStorage(serializer, dataStoreFactory$$ExternalSyntheticLambda0), DataStoreScopeUtilKt.getContextFromScope(coroutineScope));
        if (replaceFileCorruptionHandler != null) {
            builder.setCorruptionHandler(replaceFileCorruptionHandler);
        }
        return builder.addMigrations(list).build();
    }

    public final <T> DataStore createWithTracing(Storage storage, Tracer tracer, CorruptionHandler corruptionHandler, List<? extends DataMigration> list, CoroutineScope coroutineScope) {
        return new DataStore.Builder(storage, DataStoreScopeUtilKt.getContextFromScope(coroutineScope)).setCorruptionHandler(corruptionHandler).addMigrations(list).setTracer(tracer).build();
    }

    public final <T> DataStore create(Serializer serializer, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, Function0 function0) {
        return create$default(this, serializer, replaceFileCorruptionHandler, null, null, function0, 12);
    }

    public final <T> DataStore create(Serializer serializer, Function0 function0) {
        return create$default(this, serializer, null, null, null, function0, 14);
    }

    public final <T> DataStore create(Storage storage) {
        return create$default(this, storage, null, null, 14);
    }

    public final <T> DataStore create(Storage storage, ReplaceFileCorruptionHandler replaceFileCorruptionHandler) {
        return create$default(this, storage, replaceFileCorruptionHandler, null, 12);
    }

    public final <T> DataStore createWithTracing(Storage storage, Tracer tracer, CorruptionHandler corruptionHandler) {
        return createWithTracing$default(this, storage, corruptionHandler, null, 24);
    }

    public final <T> DataStore create(Storage storage, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List<? extends DataMigration> list) {
        return create$default(this, storage, replaceFileCorruptionHandler, list, 8);
    }

    public final <T> DataStore createWithTracing(Storage storage, Tracer tracer, CorruptionHandler corruptionHandler, List<? extends DataMigration> list) {
        return createWithTracing$default(this, storage, corruptionHandler, list, 16);
    }

    public final <T> DataStore create(Serializer serializer, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List<? extends DataMigration> list, CoroutineScope coroutineScope, Function0 function0) {
        return create(new FileStorage(serializer, function0), replaceFileCorruptionHandler, list, coroutineScope);
    }

    public final <T> DataStore createWithTracing(Storage storage, Tracer tracer) {
        return createWithTracing$default(this, storage, null, null, 28);
    }

    public final <T> DataStore create(Serializer serializer, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List<? extends DataMigration> list, Function0 function0) {
        return create$default(this, serializer, replaceFileCorruptionHandler, list, null, function0, 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataStore create$default(DataStoreFactory dataStoreFactory, Storage storage, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List list, int i) {
        if ((i & 2) != 0) {
            replaceFileCorruptionHandler = null;
        }
        if ((i & 4) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        return dataStoreFactory.create(storage, replaceFileCorruptionHandler, (List<? extends DataMigration>) list, CoroutineScopeKt.CoroutineScope(Actual_jvmKt.ioDispatcher().plus(SupervisorKt.SupervisorJob(null))));
    }

    public final <T> DataStore createInDeviceProtectedStorage(Context context, String str, Serializer serializer, ReplaceFileCorruptionHandler replaceFileCorruptionHandler) {
        return createInDeviceProtectedStorage$default(this, context, str, serializer, replaceFileCorruptionHandler, null, 48);
    }

    public final <T> DataStore createInDeviceProtectedStorage(Context context, String str, Serializer serializer, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List<? extends DataMigration> list) {
        return createInDeviceProtectedStorage$default(this, context, str, serializer, replaceFileCorruptionHandler, list, 32);
    }

    public final <T> DataStore createInDeviceProtectedStorage(Context context, String str, Serializer serializer) {
        return createInDeviceProtectedStorage$default(this, context, str, serializer, null, null, 56);
    }
}
