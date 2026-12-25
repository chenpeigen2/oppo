package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.TransactionalImpl;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TransactionalKt {
    public static final <A> Transactional asTransactional(State state) {
        return new Transactional(StateKt.map(state, new TransactionalKt$$ExternalSyntheticLambda0()));
    }

    public static final <A> Transactional defer(DeferredValue deferredValue) {
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        TransactionalKt$defer$$inlined$deferInline$1 transactionalKt$defer$$inlined$deferInline$1 = new TransactionalKt$defer$$inlined$deferInline$1(0);
        transactionalKt$defer$$inlined$deferInline$1.$this_defer$inlined = deferredValue;
        VarHandle.storeStoreFence();
        return new Transactional(new StateInit(new Init(nameTaggingDisabled, transactionalKt$defer$$inlined$deferInline$1)));
    }

    public static final <A> Transactional deferredTransactional(Function1 function1) {
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        TransactionalKt$defer$$inlined$deferInline$1 transactionalKt$defer$$inlined$deferInline$1 = new TransactionalKt$defer$$inlined$deferInline$1(2);
        transactionalKt$defer$$inlined$deferInline$1.$this_defer$inlined = function1;
        VarHandle.storeStoreFence();
        return new Transactional(new StateInit(new Init(nameTaggingDisabled, transactionalKt$defer$$inlined$deferInline$1)));
    }

    public static final <A> Transactional transactionalOf(A a) {
        TransactionalKt$$ExternalSyntheticLambda1 transactionalKt$$ExternalSyntheticLambda1 = new TransactionalKt$$ExternalSyntheticLambda1();
        transactionalKt$$ExternalSyntheticLambda1.f$0 = a;
        VarHandle.storeStoreFence();
        return transactionalOf(TaggingKt.toNameData(TaggingKt.nameTag(transactionalKt$$ExternalSyntheticLambda1), "transactionalOf"), a);
    }

    public static final <A> Transactional transactionally(Function1 function1) {
        TransactionalKt$$ExternalSyntheticLambda2 transactionalKt$$ExternalSyntheticLambda2 = new TransactionalKt$$ExternalSyntheticLambda2();
        transactionalKt$$ExternalSyntheticLambda2.f$0 = function1;
        VarHandle.storeStoreFence();
        return new Transactional(StateKt.stateOf(new TransactionalImpl.Impl(transactionalKt$$ExternalSyntheticLambda2)));
    }

    public static final <A> Transactional transactionalOf(NameData nameData, A a) {
        return new Transactional(StateKt.stateOf(nameData, new TransactionalImpl.Const(LazyKt__LazyKt.lazyOf(a))));
    }

    public static final <A> Transactional defer(Lazy lazy) {
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        TransactionalKt$defer$$inlined$deferInline$1 transactionalKt$defer$$inlined$deferInline$1 = new TransactionalKt$defer$$inlined$deferInline$1(1);
        transactionalKt$defer$$inlined$deferInline$1.$this_defer$inlined = lazy;
        VarHandle.storeStoreFence();
        return new Transactional(new StateInit(new Init(nameTaggingDisabled, transactionalKt$defer$$inlined$deferInline$1)));
    }
}
