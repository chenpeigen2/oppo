package androidx.concurrent.futures;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0;
import androidx.concurrent.futures.AbstractResolvableFuture;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CallbackToFutureAdapter {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Completer {
        public boolean attemptedSetting;
        public ResolvableFuture cancellationFuture;
        public SafeFuture future;
        public Object tag;

        public final void finalize() {
            ResolvableFuture resolvableFuture;
            SafeFuture safeFuture = this.future;
            if (safeFuture != null && !safeFuture.delegate.isDone()) {
                safeFuture.setException(new FutureGarbageCollectedException("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.tag));
            }
            if (this.attemptedSetting || (resolvableFuture = this.cancellationFuture) == null) {
                return;
            }
            resolvableFuture.set(null);
        }

        public boolean set(Object obj) {
            this.attemptedSetting = true;
            SafeFuture safeFuture = this.future;
            boolean z = safeFuture != null && safeFuture.set(obj);
            if (z) {
                this.tag = null;
                this.future = null;
                this.cancellationFuture = null;
            }
            return z;
        }

        public boolean setException(Throwable th) {
            this.attemptedSetting = true;
            SafeFuture safeFuture = this.future;
            boolean z = safeFuture != null && safeFuture.setException(th);
            if (z) {
                this.tag = null;
                this.future = null;
                this.cancellationFuture = null;
            }
            return z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class FutureGarbageCollectedException extends Throwable {
        public FutureGarbageCollectedException(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public final synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Resolver {
        Object attachCompleter(Completer completer);
    }

    public static SafeFuture getFuture(Resolver resolver) {
        Completer completer = new Completer();
        completer.cancellationFuture = new ResolvableFuture();
        SafeFuture safeFuture = new SafeFuture();
        SafeFuture.AnonymousClass1 anonymousClass1 = new SafeFuture.AnonymousClass1();
        anonymousClass1.this$0 = safeFuture;
        VarHandle.storeStoreFence();
        safeFuture.delegate = anonymousClass1;
        safeFuture.completerWeakReference = new WeakReference(completer);
        VarHandle.storeStoreFence();
        completer.future = safeFuture;
        completer.tag = resolver.getClass();
        try {
            Object objAttachCompleter = resolver.attachCompleter(completer);
            if (objAttachCompleter == null) {
                return safeFuture;
            }
            completer.tag = objAttachCompleter;
            return safeFuture;
        } catch (Exception e) {
            safeFuture.setException(e);
            return safeFuture;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SafeFuture implements ListenableFuture {
        public WeakReference completerWeakReference;
        public AnonymousClass1 delegate;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture$1, reason: invalid class name */
        public final class AnonymousClass1 extends AbstractResolvableFuture {
            public /* synthetic */ SafeFuture this$0;

            @Override // androidx.concurrent.futures.AbstractResolvableFuture
            public final String pendingToString() {
                Completer completer = (Completer) this.this$0.completerWeakReference.get();
                return completer == null ? "Completer object has been garbage collected, future will fail soon" : PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(new StringBuilder("tag=["), completer.tag, "]");
            }
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public final void addListener(Executor executor, Runnable runnable) {
            this.delegate.addListener(executor, runnable);
        }

        @Override // java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            Completer completer = (Completer) this.completerWeakReference.get();
            boolean zCancel = this.delegate.cancel(z);
            if (zCancel && completer != null) {
                completer.tag = null;
                completer.future = null;
                completer.cancellationFuture.set(null);
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.delegate.get();
        }

        @Override // java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.delegate.value instanceof AbstractResolvableFuture.Cancellation;
        }

        @Override // java.util.concurrent.Future
        public final boolean isDone() {
            return this.delegate.isDone();
        }

        public boolean set(Object obj) {
            return this.delegate.set(obj);
        }

        public boolean setException(Throwable th) {
            return this.delegate.setException(th);
        }

        public final String toString() {
            return this.delegate.toString();
        }

        @Override // java.util.concurrent.Future
        public final Object get(long j, TimeUnit timeUnit) {
            return this.delegate.get(j, timeUnit);
        }
    }
}
