package androidx.media3.datasource;

import android.content.Context;
import android.graphics.BitmapFactory;
import androidx.media3.common.util.BitmapLoader;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DataSourceBitmapLoader implements BitmapLoader {
    public static final Supplier DEFAULT_EXECUTOR_SERVICE = Suppliers.memoize(new DataSourceBitmapLoader$$ExternalSyntheticLambda0());
    public final ListeningExecutorService listeningExecutorService;
    public final boolean makeShared;
    public final int maximumOutputDimension;
    public final BitmapFactory.Options options;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public final Context context;
        public DataSource$Factory dataSourceFactory;
        public ListeningExecutorService listeningExecutorService;
        public boolean makeShared;
        public int maximumOutputDimension = -1;
        public BitmapFactory.Options options;

        public Builder(Context context) {
            this.context = context;
        }

        public Builder setBitmapFactoryOptions(BitmapFactory.Options options) {
            this.options = options;
            return this;
        }

        public Builder setDataSourceFactory(DataSource$Factory dataSource$Factory) {
            this.dataSourceFactory = dataSource$Factory;
            return this;
        }

        public Builder setExecutorService(ListeningExecutorService listeningExecutorService) {
            this.listeningExecutorService = listeningExecutorService;
            return this;
        }

        public Builder setMakeShared(boolean z) {
            this.makeShared = z;
            return this;
        }

        public Builder setMaximumOutputDimension(int i) {
            this.maximumOutputDimension = i;
            return this;
        }
    }

    public DataSourceBitmapLoader(Builder builder) {
        if (builder.dataSourceFactory == null) {
            final Context context = builder.context;
            new DataSource$Factory(context) { // from class: androidx.media3.datasource.DefaultDataSource$Factory
                {
                    new HashMap();
                    context.getApplicationContext();
                }

                public DefaultDataSource$Factory setTransferListener(TransferListener transferListener) {
                    return this;
                }
            };
        }
        ListeningExecutorService listeningExecutorService = builder.listeningExecutorService;
        if (listeningExecutorService == null) {
            listeningExecutorService = (ListeningExecutorService) DEFAULT_EXECUTOR_SERVICE.get();
            listeningExecutorService.getClass();
        }
        this.listeningExecutorService = listeningExecutorService;
        this.options = builder.options;
        this.maximumOutputDimension = builder.maximumOutputDimension;
        this.makeShared = builder.makeShared;
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public final ListenableFuture decodeBitmap(byte[] bArr) {
        DataSourceBitmapLoader$$ExternalSyntheticLambda1 dataSourceBitmapLoader$$ExternalSyntheticLambda1 = new DataSourceBitmapLoader$$ExternalSyntheticLambda1();
        dataSourceBitmapLoader$$ExternalSyntheticLambda1.f$0 = this;
        dataSourceBitmapLoader$$ExternalSyntheticLambda1.f$1 = bArr;
        VarHandle.storeStoreFence();
        return ((MoreExecutors.ListeningDecorator) this.listeningExecutorService).submit((Callable) dataSourceBitmapLoader$$ExternalSyntheticLambda1);
    }

    @Deprecated
    public DataSourceBitmapLoader(Context context) {
        this(new Builder(context));
    }
}
