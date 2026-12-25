package androidx.datastore.core;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FileWriteScope extends FileReadScope implements WriteScope {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.FileWriteScope$writeData$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ Object $value;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Object obj, Continuation continuation) {
            super(1, continuation);
            this.$value = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return FileWriteScope.this.new AnonymousClass2(this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            java.io.Closeable closeable;
            Throwable th;
            FileOutputStream fileOutputStream;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(FileWriteScope.this.getFile());
                    FileWriteScope fileWriteScope = FileWriteScope.this;
                    Object obj2 = this.$value;
                    try {
                        Serializer serializer = fileWriteScope.getSerializer();
                        UncloseableOutputStream uncloseableOutputStream = new UncloseableOutputStream(fileOutputStream2);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(fileOutputStream2);
                        this.L$1 = fileOutputStream2;
                        this.L$2 = fileOutputStream2;
                        this.I$0 = 0;
                        this.label = 1;
                        if (serializer.writeTo(obj2, uncloseableOutputStream, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        fileOutputStream = fileOutputStream2;
                        closeable = fileOutputStream;
                    } catch (Throwable th2) {
                        closeable = fileOutputStream2;
                        th = th2;
                        throw th;
                    }
                } catch (Exception e) {
                    if (e instanceof FileNotFoundException) {
                        throw DirectBootExceptionUtilKt.wrapExceptionIfDueToDirectBoot(FileWriteScope.this.getFile().getParent(), e);
                    }
                    throw e;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fileOutputStream = (FileOutputStream) this.L$2;
                closeable = (java.io.Closeable) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(closeable, th);
                        throw th4;
                    }
                }
            }
            fileOutputStream.getFD().sync();
            CloseableKt.closeFinally(closeable, null);
            return Unit.INSTANCE;
        }
    }

    public FileWriteScope(File file, Serializer serializer) {
        super(file, serializer);
    }

    @Override // androidx.datastore.core.WriteScope
    public Object writeData(Object obj, Continuation continuation) throws IOException {
        checkNotClosed();
        Object objAccess$runFileDiagnosticsIfNotCorruption = FileStorageKt.access$runFileDiagnosticsIfNotCorruption(getFile(), new AnonymousClass2(obj, null), continuation);
        return objAccess$runFileDiagnosticsIfNotCorruption == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccess$runFileDiagnosticsIfNotCorruption : Unit.INSTANCE;
    }
}
