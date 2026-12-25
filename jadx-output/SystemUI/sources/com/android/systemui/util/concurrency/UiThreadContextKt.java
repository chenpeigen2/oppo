package com.android.systemui.util.concurrency;

import android.os.Handler;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class UiThreadContextKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.concurrency.UiThreadContextKt$runWithScissors$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Function0 $block;
        public /* synthetic */ AtomicReference $returnedValue;

        @Override // java.lang.Runnable
        public final void run() {
            this.$returnedValue.set(this.$block.invoke());
        }
    }

    public static final <T> T runWithScissors(Handler handler, Function0 function0) {
        AtomicReference atomicReference = new AtomicReference();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$returnedValue = atomicReference;
        anonymousClass1.$block = function0;
        VarHandle.storeStoreFence();
        handler.runWithScissors(anonymousClass1, 150L);
        T t = (T) atomicReference.get();
        t.getClass();
        return t;
    }
}
