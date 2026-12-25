package okio.internal;

import java.io.FileNotFoundException;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import okio.FileMetadata;
import okio.FileSystem;
import okio.JvmSystemFileSystem$$ExternalSyntheticOutline1;
import okio.Path;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: okio.internal.-FileSystem, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class FileSystem {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: okio.internal.-FileSystem$collectRecursively$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileSystem.collectRecursively(null, null, null, null, false, false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: okio.internal.-FileSystem$commonListRecursively$1, reason: invalid class name and case insensitive filesystem */
    final class C23741 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Path $dir;
        final /* synthetic */ boolean $followSymlinks;
        final /* synthetic */ okio.FileSystem $this_commonListRecursively;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23741(Path path, okio.FileSystem fileSystem, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$dir = path;
            this.$this_commonListRecursively = fileSystem;
            this.$followSymlinks = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23741 c23741 = new C23741(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, continuation);
            c23741.L$0 = obj;
            return c23741;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23741) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x006e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0069 -> B:14:0x006c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = r9.L$0
                r1 = r0
                kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r9.label
                r8 = 1
                if (r2 == 0) goto L29
                if (r2 != r8) goto L22
                java.lang.Object r2 = r9.L$3
                okio.Path r2 = (okio.Path) r2
                java.lang.Object r2 = r9.L$2
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r3 = r9.L$1
                kotlin.collections.ArrayDeque r3 = (kotlin.collections.ArrayDeque) r3
                kotlin.ResultKt.throwOnFailure(r10)
                r7 = r9
                r10 = r2
                goto L6c
            L22:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                r9 = 0
                return r9
            L29:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlin.collections.ArrayDeque r10 = new kotlin.collections.ArrayDeque
                r10.<init>()
                okio.Path r2 = r9.$dir
                r10.addLast(r2)
                okio.FileSystem r2 = r9.$this_commonListRecursively
                okio.Path r3 = r9.$dir
                java.util.List r2 = r2.list(r3)
                java.util.Iterator r2 = r2.iterator()
                r3 = r10
                r10 = r2
            L44:
                boolean r2 = r10.hasNext()
                if (r2 == 0) goto L6e
                java.lang.Object r2 = r10.next()
                r4 = r2
                okio.Path r4 = (okio.Path) r4
                okio.FileSystem r2 = r9.$this_commonListRecursively
                boolean r5 = r9.$followSymlinks
                r9.L$0 = r1
                r9.L$1 = r3
                r9.L$2 = r10
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r9.L$3 = r6
                r9.label = r8
                r6 = 0
                r7 = r9
                java.lang.Object r9 = okio.internal.FileSystem.collectRecursively(r1, r2, r3, r4, r5, r6, r7)
                if (r9 != r0) goto L6c
                return r0
            L6c:
                r9 = r7
                goto L44
            L6e:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.internal.FileSystem.C23741.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c6, code lost:
    
        if (r17.yield(r1, r4) == r5) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0103, code lost:
    
        if (r0 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0105, code lost:
    
        if (r12 != 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0107, code lost:
    
        r6.addLast(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010e, code lost:
    
        r14 = r1;
        r1 = r6;
        r6 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0180, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0181, code lost:
    
        r13 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01bd, code lost:
    
        if (r11.yield(r1, r4) == r5) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011a A[Catch: all -> 0x0172, TRY_LEAVE, TryCatch #1 {all -> 0x0172, blocks: (B:49:0x0114, B:51:0x011a), top: B:80:0x0114 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0166 -> B:19:0x0085). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object collectRecursively(kotlin.sequences.SequenceScope r17, okio.FileSystem r18, kotlin.collections.ArrayDeque r19, okio.Path r20, boolean r21, boolean r22, kotlin.coroutines.Continuation r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.FileSystem.collectRecursively(kotlin.sequences.SequenceScope, okio.FileSystem, kotlin.collections.ArrayDeque, okio.Path, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0032 A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #5 {all -> 0x002c, blocks: (B:3:0x0005, B:22:0x0032, B:28:0x003d, B:17:0x0028, B:5:0x000e, B:14:0x0023), top: B:48:0x0005, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003d A[Catch: all -> 0x002c, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x002c, blocks: (B:3:0x0005, B:22:0x0032, B:28:0x003d, B:17:0x0028, B:5:0x000e, B:14:0x0023), top: B:48:0x0005, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void commonCopy(okio.FileSystem r2, okio.Path r3, okio.Path r4) {
        /*
            okio.Source r3 = r2.source(r3)
            r0 = 0
            okio.Sink r2 = r2.sink(r4, r0)     // Catch: java.lang.Throwable -> L2c
            okio.BufferedSink r2 = okio.Okio.buffer(r2)     // Catch: java.lang.Throwable -> L2c
            r4 = 0
            long r0 = r2.writeAll(r3)     // Catch: java.lang.Throwable -> L20
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto L1e
            r2.close()     // Catch: java.lang.Throwable -> L1c
            goto L1e
        L1c:
            r2 = move-exception
            goto L30
        L1e:
            r2 = r4
            goto L30
        L20:
            r0 = move-exception
            if (r2 == 0) goto L2e
            r2.close()     // Catch: java.lang.Throwable -> L27
            goto L2e
        L27:
            r2 = move-exception
            kotlin.ExceptionsKt__ExceptionsKt.addSuppressed(r0, r2)     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2c:
            r2 = move-exception
            goto L3e
        L2e:
            r2 = r0
            r0 = r4
        L30:
            if (r2 != 0) goto L3d
            r0.longValue()     // Catch: java.lang.Throwable -> L2c
            if (r3 == 0) goto L49
            r3.close()     // Catch: java.lang.Throwable -> L3b
            goto L49
        L3b:
            r4 = move-exception
            goto L49
        L3d:
            throw r2     // Catch: java.lang.Throwable -> L2c
        L3e:
            if (r3 == 0) goto L48
            r3.close()     // Catch: java.lang.Throwable -> L44
            goto L48
        L44:
            r3 = move-exception
            kotlin.ExceptionsKt__ExceptionsKt.addSuppressed(r2, r3)
        L48:
            r4 = r2
        L49:
            if (r4 != 0) goto L4c
            return
        L4c:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.FileSystem.commonCopy(okio.FileSystem, okio.Path, okio.Path):void");
    }

    public static final void commonCreateDirectories(okio.FileSystem fileSystem, Path path, boolean z) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (Path pathParent = path; pathParent != null && !fileSystem.exists(pathParent); pathParent = pathParent.parent()) {
            arrayDeque.addFirst(pathParent);
        }
        if (z && arrayDeque.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m((Object) path, (Object) " already exists.");
            return;
        }
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            Path path2 = (Path) it.next();
            FileSystem.Companion companion = okio.FileSystem.Companion;
            fileSystem.createDirectory(path2, false);
        }
    }

    public static final void commonDeleteRecursively(okio.FileSystem fileSystem, Path path, boolean z) {
        Iterator<Object> it = SequencesKt__SequenceBuilderKt.sequence(new FileSystem$commonDeleteRecursively$sequence$1(fileSystem, path, null)).iterator();
        while (it.hasNext()) {
            fileSystem.delete((Path) it.next(), z && !it.hasNext());
        }
    }

    public static final boolean commonExists(okio.FileSystem fileSystem, Path path) {
        return fileSystem.metadataOrNull(path) != null;
    }

    public static final Sequence commonListRecursively(okio.FileSystem fileSystem, Path path, boolean z) {
        return SequencesKt__SequenceBuilderKt.sequence(new C23741(path, fileSystem, z, null));
    }

    public static final FileMetadata commonMetadata(okio.FileSystem fileSystem, Path path) throws FileNotFoundException {
        FileMetadata fileMetadataMetadataOrNull = fileSystem.metadataOrNull(path);
        if (fileMetadataMetadataOrNull != null) {
            return fileMetadataMetadataOrNull;
        }
        throw new FileNotFoundException(JvmSystemFileSystem$$ExternalSyntheticOutline1.m("no such file: ", path));
    }

    public static final Path symlinkTarget(okio.FileSystem fileSystem, Path path) {
        Path symlinkTarget = fileSystem.metadata(path).getSymlinkTarget();
        if (symlinkTarget == null) {
            return null;
        }
        Path pathParent = path.parent();
        pathParent.getClass();
        return pathParent.resolve(symlinkTarget);
    }
}
