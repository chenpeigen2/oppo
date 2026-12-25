package androidx.media3.session;

import androidx.media3.common.util.BitmapLoader;
import androidx.media3.datasource.DataSourceBitmapLoader;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.invoke.VarHandle;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CacheBitmapLoader implements BitmapLoader {
    public DataSourceBitmapLoader bitmapLoader;
    public BitmapLoadRequest lastBitmapLoadRequest;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BitmapLoadRequest {
        public byte[] data;
        public ListenableFuture future;

        /* JADX INFO: Access modifiers changed from: private */
        public ListenableFuture getFuture() {
            ListenableFuture listenableFuture = this.future;
            listenableFuture.getClass();
            return listenableFuture;
        }
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public final ListenableFuture decodeBitmap(byte[] bArr) {
        byte[] bArr2;
        BitmapLoadRequest bitmapLoadRequest = this.lastBitmapLoadRequest;
        if (bitmapLoadRequest != null && (bArr2 = bitmapLoadRequest.data) != null && Arrays.equals(bArr2, bArr)) {
            return this.lastBitmapLoadRequest.getFuture();
        }
        ListenableFuture listenableFutureDecodeBitmap = this.bitmapLoader.decodeBitmap(bArr);
        BitmapLoadRequest bitmapLoadRequest2 = new BitmapLoadRequest();
        bitmapLoadRequest2.data = bArr;
        bitmapLoadRequest2.future = listenableFutureDecodeBitmap;
        VarHandle.storeStoreFence();
        this.lastBitmapLoadRequest = bitmapLoadRequest2;
        return listenableFutureDecodeBitmap;
    }
}
