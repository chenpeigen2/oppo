package androidx.datastore.core;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FileStorageConnection implements StorageConnection {
    private final InterProcessCoordinator coordinator;
    private final File file;
    private final Function0 onClose;
    private final Serializer serializer;
    private final AtomicBoolean closed = new AtomicBoolean(false);
    private final Mutex transactionMutex = MutexKt.Mutex(false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.FileStorageConnection$readScope$1, reason: invalid class name */
    final class AnonymousClass1<R> extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileStorageConnection.this.readScope(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.FileStorageConnection$writeScope$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    final class C11201 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C11201(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileStorageConnection.this.writeScope(null, this);
        }
    }

    public FileStorageConnection(File file, Serializer serializer, InterProcessCoordinator interProcessCoordinator, Function0 function0) {
        this.file = file;
        this.serializer = serializer;
        this.coordinator = interProcessCoordinator;
        this.onClose = function0;
    }

    @Override // androidx.datastore.core.Closeable
    public final void close() {
        this.closed.set(true);
        this.onClose.invoke();
    }

    @Override // androidx.datastore.core.StorageConnection
    public InterProcessCoordinator getCoordinator() {
        return this.coordinator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0090 A[Catch: all -> 0x0091, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0091, blocks: (B:33:0x0090, B:42:0x00a0, B:41:0x009d, B:38:0x0098), top: B:52:0x0022, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, kotlin.jvm.functions.Function3] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // androidx.datastore.core.StorageConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <R> java.lang.Object readScope(kotlin.jvm.functions.Function3 r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof androidx.datastore.core.FileStorageConnection.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            androidx.datastore.core.FileStorageConnection$readScope$1 r0 = (androidx.datastore.core.FileStorageConnection.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.FileStorageConnection$readScope$1 r0 = new androidx.datastore.core.FileStorageConnection$readScope$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L3a
            boolean r9 = r0.Z$0
            java.lang.Object r1 = r0.L$2
            androidx.datastore.core.FileReadScope r1 = (androidx.datastore.core.FileReadScope) r1
            java.lang.Object r1 = r0.L$1
            androidx.datastore.core.Closeable r1 = (androidx.datastore.core.Closeable) r1
            java.lang.Object r0 = r0.L$0
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L38
            goto L80
        L38:
            r10 = move-exception
            goto L98
        L3a:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r4
        L40:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.concurrent.atomic.AtomicBoolean r10 = r8.closed
            boolean r10 = r10.get()
            if (r10 != 0) goto Lad
            kotlinx.coroutines.sync.Mutex r10 = r8.transactionMutex
            boolean r10 = r10.tryLock(r4)
            androidx.datastore.core.FileReadScope r2 = new androidx.datastore.core.FileReadScope     // Catch: java.lang.Throwable -> La1
            java.io.File r5 = r8.file     // Catch: java.lang.Throwable -> La1
            androidx.datastore.core.Serializer r6 = r8.serializer     // Catch: java.lang.Throwable -> La1
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> La1
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r10)     // Catch: java.lang.Throwable -> L93
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)     // Catch: java.lang.Throwable -> L93
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L93
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L93
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)     // Catch: java.lang.Throwable -> L93
            r0.L$2 = r6     // Catch: java.lang.Throwable -> L93
            r0.Z$0 = r10     // Catch: java.lang.Throwable -> L93
            r6 = 0
            r0.I$0 = r6     // Catch: java.lang.Throwable -> L93
            r0.I$1 = r6     // Catch: java.lang.Throwable -> L93
            r0.label = r3     // Catch: java.lang.Throwable -> L93
            java.lang.Object r9 = r9.invoke(r2, r5, r0)     // Catch: java.lang.Throwable -> L93
            if (r9 != r1) goto L7c
            return r1
        L7c:
            r1 = r10
            r10 = r9
            r9 = r1
            r1 = r2
        L80:
            r1.close()     // Catch: java.lang.Throwable -> L85
            r0 = r4
            goto L86
        L85:
            r0 = move-exception
        L86:
            if (r0 != 0) goto L90
            if (r9 == 0) goto L8f
            kotlinx.coroutines.sync.Mutex r8 = r8.transactionMutex
            r8.unlock(r4)
        L8f:
            return r10
        L90:
            throw r0     // Catch: java.lang.Throwable -> L91
        L91:
            r10 = move-exception
            goto La5
        L93:
            r9 = move-exception
            r1 = r10
            r10 = r9
            r9 = r1
            r1 = r2
        L98:
            r1.close()     // Catch: java.lang.Throwable -> L9c
            goto La0
        L9c:
            r0 = move-exception
            kotlin.ExceptionsKt__ExceptionsKt.addSuppressed(r10, r0)     // Catch: java.lang.Throwable -> L91
        La0:
            throw r10     // Catch: java.lang.Throwable -> L91
        La1:
            r9 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
        La5:
            if (r9 == 0) goto Lac
            kotlinx.coroutines.sync.Mutex r8 = r8.transactionMutex
            r8.unlock(r4)
        Lac:
            throw r10
        Lad:
            java.lang.String r8 = "StorageConnection has already been disposed."
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.FileStorageConnection.readScope(kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f6 A[Catch: all -> 0x0102, IOException -> 0x0104, TRY_ENTER, TryCatch #1 {all -> 0x0102, blocks: (B:43:0x00f6, B:45:0x00fc, B:53:0x010d, B:62:0x011b, B:64:0x0121, B:65:0x0124, B:66:0x0144, B:60:0x0119, B:59:0x0116, B:33:0x00a6, B:34:0x00c2), top: B:73:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010d A[Catch: all -> 0x0102, IOException -> 0x0104, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0102, blocks: (B:43:0x00f6, B:45:0x00fc, B:53:0x010d, B:62:0x011b, B:64:0x0121, B:65:0x0124, B:66:0x0144, B:60:0x0119, B:59:0x0116, B:33:0x00a6, B:34:0x00c2), top: B:73:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    @Override // androidx.datastore.core.StorageConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object writeScope(kotlin.jvm.functions.Function2 r11, kotlin.coroutines.Continuation r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.FileStorageConnection.writeScope(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
