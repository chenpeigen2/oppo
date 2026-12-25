package com.android.systemui.util;

import android.os.Trace;
import com.android.app.tracing.TraceUtilsKt;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Predicate;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NamedListenerSet implements IListenerSet {
    private final Function1 getName;
    private final CopyOnWriteArrayList<NamedListener> listeners;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NamedListener {
        private final Object listener;
        private final String name;

        public NamedListener(NamedListenerSet namedListenerSet, Object obj) {
            this.listener = obj;
            this.name = (String) namedListenerSet.getName.invoke(obj);
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            return (obj instanceof NamedListener) && Intrinsics.areEqual(this.listener, ((NamedListener) obj).listener);
        }

        public final Object getListener() {
            return this.listener;
        }

        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.listener.hashCode();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.NamedListenerSet$iterator$1, reason: invalid class name */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = NamedListenerSet.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Iterator it;
            Iterator it2;
            int i;
            SequenceScope sequenceScope = (SequenceScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                it = NamedListenerSet.this.listeners.iterator();
                it2 = it;
                i = 0;
            } else {
                if (i2 != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.I$0;
                it = (Iterator) this.L$2;
                it2 = (Iterator) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            while (it.hasNext()) {
                Object next = it.next();
                NamedListener namedListener = (NamedListener) next;
                Object listener = namedListener.getListener();
                this.L$0 = sequenceScope;
                this.L$1 = SpillingKt.nullOutSpilledVariable(it2);
                this.L$2 = it;
                this.L$3 = SpillingKt.nullOutSpilledVariable(next);
                this.L$4 = SpillingKt.nullOutSpilledVariable(namedListener);
                this.I$0 = i;
                this.I$1 = 0;
                this.label = 1;
                if (sequenceScope.yield(listener, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.NamedListenerSet$remove$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    public final class C17261 implements Predicate {
        public /* synthetic */ Object $element;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return Intrinsics.areEqual(((NamedListener) obj).getListener(), this.$element);
        }
    }

    public NamedListenerSet(Function1 function1) {
        this.getName = function1;
        this.listeners = new CopyOnWriteArrayList<>();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // com.android.systemui.util.IListenerSet
    public boolean addIfAbsent(Object obj) {
        return this.listeners.addIfAbsent(new NamedListener(this, obj));
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        Object next;
        if (obj == null) {
            return false;
        }
        Iterator<T> it = this.listeners.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((NamedListener) next).getListener(), obj)) {
                break;
            }
        }
        return next != null;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        int i;
        CopyOnWriteArrayList<NamedListener> copyOnWriteArrayList = this.listeners;
        if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
            Iterator<T> it = copyOnWriteArrayList.iterator();
            i = 0;
            while (it.hasNext()) {
                if (collection.contains(((NamedListener) it.next()).getListener()) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                    throw null;
                }
            }
        } else {
            i = 0;
        }
        return i == collection.size();
    }

    public final void forEachNamed(Function2 function2) {
        Iterator<NamedListener> itNamedIterator = namedIterator();
        while (itNamedIterator.hasNext()) {
            NamedListener next = itNamedIterator.next();
            function2.invoke(next.getName(), next.getListener());
        }
    }

    public final void forEachTraced(Function1 function1) {
        Iterator<NamedListener> itNamedIterator = namedIterator();
        while (itNamedIterator.hasNext()) {
            NamedListener next = itNamedIterator.next();
            String name = next.getName();
            Object listener = next.getListener();
            if (!Trace.isTagEnabled(4096L)) {
                name = null;
            }
            boolean z = name != null;
            if (z) {
                TraceUtilsKt.beginSlice(4096L, name);
            }
            try {
                function1.invoke(listener);
                if (z) {
                    Trace.traceEnd(4096L);
                }
            } catch (Throwable th) {
                if (z) {
                    Trace.traceEnd(4096L);
                }
                throw th;
            }
        }
    }

    public int getSize() {
        return this.listeners.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.listeners.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator<Object> iterator() {
        return SequencesKt__SequenceBuilderKt.iterator(new AnonymousClass1(null));
    }

    public final Iterator<NamedListener> namedIterator() {
        return this.listeners.iterator();
    }

    @Override // com.android.systemui.util.IListenerSet, java.util.Set
    public boolean remove(Object obj) {
        if (obj == null) {
            return false;
        }
        CopyOnWriteArrayList<NamedListener> copyOnWriteArrayList = this.listeners;
        C17261 c17261 = new C17261();
        c17261.$element = obj;
        VarHandle.storeStoreFence();
        return copyOnWriteArrayList.removeIf(c17261);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return CollectionToArray.toArray(this, objArr);
    }

    public NamedListenerSet() {
        this(new NamedListenerSet$$ExternalSyntheticLambda0());
    }

    public final void forEachTraced(Consumer<Object> consumer) {
        Iterator<NamedListener> itNamedIterator = namedIterator();
        while (itNamedIterator.hasNext()) {
            NamedListener next = itNamedIterator.next();
            String name = next.getName();
            Object listener = next.getListener();
            if (!Trace.isTagEnabled(4096L)) {
                name = null;
            }
            boolean z = name != null;
            if (z) {
                TraceUtilsKt.beginSlice(4096L, name);
            }
            try {
                consumer.accept(listener);
                if (z) {
                    Trace.traceEnd(4096L);
                }
            } catch (Throwable th) {
                if (z) {
                    Trace.traceEnd(4096L);
                }
                throw th;
            }
        }
    }
}
