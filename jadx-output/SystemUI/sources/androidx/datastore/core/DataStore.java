package androidx.datastore.core;

import androidx.datastore.core.handlers.ReThrowCorruptionHandler;
import androidx.tracing.Tracer;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DataStore {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        private final CoroutineContext context;
        private CorruptionHandler corruptionHandler = new ReThrowCorruptionHandler();
        private List<? extends DataMigration> migrations = CollectionsKt__CollectionsKt.emptyList();
        private final Storage storage;
        private Tracer tracer;

        public Builder(Storage storage, CoroutineContext coroutineContext) {
            this.storage = storage;
            this.context = coroutineContext;
        }

        public final Builder addMigrations(List<? extends DataMigration> list) {
            this.migrations = CollectionsKt___CollectionsKt.plus((Collection) this.migrations, (Iterable) list);
            return this;
        }

        public final DataStore build() {
            return new DataStoreImpl(this.storage, CollectionsKt__CollectionsJVMKt.listOf(DataMigrationInitializer.Companion.getInitializer(this.migrations)), this.corruptionHandler, this.context, null);
        }

        public final Builder setCorruptionHandler(CorruptionHandler corruptionHandler) {
            this.corruptionHandler = corruptionHandler;
            return this;
        }

        public final Builder setTracer(Tracer tracer) {
            return this;
        }
    }

    Flow getData();

    Object updateData(Function2 function2, Continuation continuation);
}
