package androidx.datastore.core;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class FileReadScope implements ReadScope {
    private final AtomicBoolean closed = new AtomicBoolean(false);
    private final File file;
    private final Serializer serializer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.FileReadScope$readData$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return FileReadScope.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
        
            if (r8 == r0) goto L36;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v8, types: [java.io.Closeable] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Exception {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 0
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L39
                if (r1 == r4) goto L2b
                if (r1 != r3) goto L24
                java.lang.Object r0 = r7.L$2
                java.io.FileInputStream r0 = (java.io.FileInputStream) r0
                java.lang.Object r0 = r7.L$1
                java.io.Closeable r0 = (java.io.Closeable) r0
                java.lang.Object r1 = r7.L$0
                java.io.FileNotFoundException r1 = (java.io.FileNotFoundException) r1
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L21
                goto La3
            L21:
                r8 = move-exception
                goto Lab
            L24:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L2b:
                java.lang.Object r1 = r7.L$1
                java.io.FileInputStream r1 = (java.io.FileInputStream) r1
                java.lang.Object r1 = r7.L$0
                java.io.Closeable r1 = (java.io.Closeable) r1
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L37
                goto L60
            L37:
                r8 = move-exception
                goto L66
            L39:
                kotlin.ResultKt.throwOnFailure(r8)
                java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L64
                androidx.datastore.core.FileReadScope r8 = androidx.datastore.core.FileReadScope.this     // Catch: java.io.FileNotFoundException -> L64
                java.io.File r8 = r8.getFile()     // Catch: java.io.FileNotFoundException -> L64
                r1.<init>(r8)     // Catch: java.io.FileNotFoundException -> L64
                androidx.datastore.core.FileReadScope r8 = androidx.datastore.core.FileReadScope.this     // Catch: java.io.FileNotFoundException -> L64
                androidx.datastore.core.Serializer r8 = r8.getSerializer()     // Catch: java.lang.Throwable -> L37
                r7.L$0 = r1     // Catch: java.lang.Throwable -> L37
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)     // Catch: java.lang.Throwable -> L37
                r7.L$1 = r6     // Catch: java.lang.Throwable -> L37
                r7.I$0 = r2     // Catch: java.lang.Throwable -> L37
                r7.label = r4     // Catch: java.lang.Throwable -> L37
                java.lang.Object r8 = r8.readFrom(r1, r7)     // Catch: java.lang.Throwable -> L37
                if (r8 != r0) goto L60
                goto La1
            L60:
                kotlin.io.CloseableKt.closeFinally(r1, r5)     // Catch: java.io.FileNotFoundException -> L64
                return r8
            L64:
                r8 = move-exception
                goto L6c
            L66:
                throw r8     // Catch: java.lang.Throwable -> L67
            L67:
                r4 = move-exception
                kotlin.io.CloseableKt.closeFinally(r1, r8)     // Catch: java.io.FileNotFoundException -> L64
                throw r4     // Catch: java.io.FileNotFoundException -> L64
            L6c:
                androidx.datastore.core.FileReadScope r1 = androidx.datastore.core.FileReadScope.this
                java.io.File r1 = r1.getFile()
                boolean r1 = r1.exists()
                if (r1 == 0) goto Lc4
                java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Exception -> La7
                androidx.datastore.core.FileReadScope r4 = androidx.datastore.core.FileReadScope.this     // Catch: java.lang.Exception -> La7
                java.io.File r4 = r4.getFile()     // Catch: java.lang.Exception -> La7
                r1.<init>(r4)     // Catch: java.lang.Exception -> La7
                androidx.datastore.core.FileReadScope r4 = androidx.datastore.core.FileReadScope.this     // Catch: java.lang.Exception -> La7
                androidx.datastore.core.Serializer r4 = r4.getSerializer()     // Catch: java.lang.Throwable -> La9
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Throwable -> La9
                r7.L$0 = r8     // Catch: java.lang.Throwable -> La9
                r7.L$1 = r1     // Catch: java.lang.Throwable -> La9
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)     // Catch: java.lang.Throwable -> La9
                r7.L$2 = r8     // Catch: java.lang.Throwable -> La9
                r7.I$0 = r2     // Catch: java.lang.Throwable -> La9
                r7.label = r3     // Catch: java.lang.Throwable -> La9
                java.lang.Object r8 = r4.readFrom(r1, r7)     // Catch: java.lang.Throwable -> La9
                if (r8 != r0) goto La2
            La1:
                return r0
            La2:
                r0 = r1
            La3:
                kotlin.io.CloseableKt.closeFinally(r0, r5)     // Catch: java.lang.Exception -> La7
                goto Lce
            La7:
                r8 = move-exception
                goto Lb1
            La9:
                r8 = move-exception
                r0 = r1
            Lab:
                throw r8     // Catch: java.lang.Throwable -> Lac
            Lac:
                r1 = move-exception
                kotlin.io.CloseableKt.closeFinally(r0, r8)     // Catch: java.lang.Exception -> La7
                throw r1     // Catch: java.lang.Exception -> La7
            Lb1:
                boolean r0 = r8 instanceof java.io.FileNotFoundException
                if (r0 == 0) goto Lc3
                androidx.datastore.core.FileReadScope r7 = androidx.datastore.core.FileReadScope.this
                java.io.File r7 = r7.getFile()
                java.lang.String r7 = r7.getParent()
                java.lang.Exception r8 = androidx.datastore.core.DirectBootExceptionUtilKt.wrapExceptionIfDueToDirectBoot(r7, r8)
            Lc3:
                throw r8
            Lc4:
                androidx.datastore.core.FileReadScope r7 = androidx.datastore.core.FileReadScope.this
                androidx.datastore.core.Serializer r7 = r7.getSerializer()
                java.lang.Object r8 = r7.getDefaultValue()
            Lce:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.FileReadScope.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public FileReadScope(File file, Serializer serializer) {
        this.file = file;
        this.serializer = serializer;
    }

    public final void checkNotClosed() {
        if (this.closed.get()) {
            Path$$ExternalSyntheticBUOutline0.m$1("This scope has already been closed.");
        }
    }

    @Override // androidx.datastore.core.Closeable
    public final void close() {
        this.closed.set(true);
    }

    public final File getFile() {
        return this.file;
    }

    public final Serializer getSerializer() {
        return this.serializer;
    }

    @Override // androidx.datastore.core.ReadScope
    public Object readData(Continuation continuation) {
        checkNotClosed();
        return FileStorageKt.access$runFileDiagnosticsIfNotCorruption(this.file, new AnonymousClass2(null), continuation);
    }
}
