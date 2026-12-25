package com.android.systemui.kairos.internal.store;

import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import com.android.systemui.kairos.internal.store.MutableMapK;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SingletonMapK implements MutableMapK {
    private Object value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory implements MutableMapK.Factory {
        public static final Factory INSTANCE = new Factory();

        @Override // com.android.systemui.kairos.internal.store.MutableMapK.Factory
        public <V> SingletonMapK create(Integer num) {
            if (num == null || num.intValue() == 0 || num.intValue() == 1) {
                return new SingletonMapK(NoValue.INSTANCE);
            }
            Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) num, "Can't use singleton store with capacity > 1. Got: ");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.store.SingletonMapK$iterator$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = SingletonMapK.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SequenceScope sequenceScope = (SequenceScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (SingletonMapK.this.getValue() != NoValue.INSTANCE) {
                    StoreEntry storeEntry = new StoreEntry(Unit.INSTANCE, SingletonMapK.this.getValue());
                    this.L$0 = SpillingKt.nullOutSpilledVariable(sequenceScope);
                    this.label = 1;
                    if (sequenceScope.yield(storeEntry, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public SingletonMapK(Object obj) {
        this.value = obj;
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public final void clear() {
        this.value = NoValue.INSTANCE;
    }

    @Override // com.android.systemui.kairos.internal.store.MapK
    public boolean containsKey(Unit unit) {
        return this.value != NoValue.INSTANCE;
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK, com.android.systemui.kairos.internal.store.MapK, com.android.systemui.kairos.internal.store.FastIterable
    public void forEach(Function2 function2) {
        if (getValue() != NoValue.INSTANCE) {
            function2.invoke(Unit.INSTANCE, getValue());
        }
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK, com.android.systemui.kairos.internal.store.MapK
    public Object get(Unit unit) {
        Object obj = this.value;
        if (obj == NoValue.INSTANCE) {
            return null;
        }
        return obj;
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public Object getOrPut(Unit unit, Function0 function0) {
        Object obj = this.value;
        if (obj != NoValue.INSTANCE) {
            return obj;
        }
        Object objInvoke = function0.invoke();
        this.value = objInvoke;
        return objInvoke;
    }

    @Override // com.android.systemui.kairos.internal.store.MapK
    public Object getValue(Unit unit) {
        Object obj = this.value;
        if (obj != NoValue.INSTANCE) {
            return obj;
        }
        throw new NoSuchElementException("No element found for key " + unit);
    }

    @Override // com.android.systemui.kairos.internal.store.MapK
    public final boolean isEmpty() {
        return this.value == NoValue.INSTANCE;
    }

    public final Iterator<Map.Entry<Unit, Object>> iterator() {
        return SequencesKt__SequenceBuilderKt.iterator(new AnonymousClass1(null));
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public SingletonMapK readOnlyCopy() {
        return new SingletonMapK(this.value);
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public Object remove(Unit unit) {
        Object obj = get(Unit.INSTANCE);
        this.value = NoValue.INSTANCE;
        return obj;
    }

    public final void setValue(Object obj) {
        this.value = obj;
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public void set(Unit unit, Object obj) {
        this.value = obj;
    }

    public final Object getValue() {
        return this.value;
    }
}
