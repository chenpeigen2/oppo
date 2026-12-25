package com.coui.animatekit.core.engine;

import com.coui.animatekit.core.listener.OnEndListener;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ParallelAnimator extends OplusAnimatorSet {
    public boolean anyChildCanceled;
    public final AnonymousClass1 childEndListener;
    public int logicRefCount;
    public int refCount;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.animatekit.core.engine.ParallelAnimator$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements OnEndListener {
        public /* synthetic */ ParallelAnimator this$0;

        @Override // com.coui.animatekit.core.listener.OnEndListener
        public void onCancel(OplusAnimator oplusAnimator, int i) {
            OnEndListener.DefaultImpls.onCancel(this, oplusAnimator, i);
        }

        @Override // com.coui.animatekit.core.listener.OnEndListener
        public void onEnd(OplusAnimator oplusAnimator, boolean z) {
            ParallelAnimator parallelAnimator = this.this$0;
            if (z) {
                parallelAnimator.anyChildCanceled = true;
            }
            AnonymousClass1 anonymousClass1 = parallelAnimator.childEndListener;
            if (anonymousClass1 == null) {
                anonymousClass1 = null;
            }
            oplusAnimator.removeEndListener(anonymousClass1);
            int i = parallelAnimator.refCount - 1;
            parallelAnimator.refCount = i;
            if (i == 0) {
                parallelAnimator.notifyEnd(parallelAnimator.anyChildCanceled ? 3 : 0);
            }
        }

        @Override // com.coui.animatekit.core.listener.OnEndListener
        public void onLogicEnd(OplusAnimator oplusAnimator) {
            ParallelAnimator parallelAnimator = this.this$0;
            int i = parallelAnimator.logicRefCount - 1;
            parallelAnimator.logicRefCount = i;
            if (i == 0) {
                parallelAnimator.notifyLogicEnd();
            }
        }
    }

    public ParallelAnimator(List<? extends OplusAnimator> list) {
        super(list);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.childEndListener = anonymousClass1;
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final void cancel(int i) {
        if (this.refCount == 0) {
            return;
        }
        List<OplusAnimator> children = getChildren();
        ArrayList arrayList = new ArrayList();
        for (Object obj : children) {
            if (((OplusAnimator) obj).isRunning()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ((OplusAnimator) obj2).cancel(3);
        }
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final boolean isRunning() {
        return this.refCount > 0;
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final void skipToEnd() {
        Iterator<T> it = getChildren().iterator();
        while (it.hasNext()) {
            ((OplusAnimator) it.next()).skipToEnd();
        }
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final void start() {
        if (isRunning()) {
            cancel(1);
        }
        this.anyChildCanceled = false;
        this.logicEndNotified = false;
        this.refCount++;
        this.logicRefCount = 1;
        for (OplusAnimator oplusAnimator : getChildren()) {
            this.refCount++;
            this.logicRefCount++;
            AnonymousClass1 anonymousClass1 = this.childEndListener;
            if (anonymousClass1 == null) {
                anonymousClass1 = null;
            }
            oplusAnimator.addEndListener(anonymousClass1);
            oplusAnimator.start();
        }
        int i = this.logicRefCount - 1;
        this.logicRefCount = i;
        if (i == 0) {
            notifyLogicEnd();
        }
        int i2 = this.refCount - 1;
        this.refCount = i2;
        if (i2 == 0) {
            notifyEnd(this.anyChildCanceled ? 3 : 0);
        }
    }

    public ParallelAnimator(OplusAnimator... oplusAnimatorArr) {
        this((List<? extends OplusAnimator>) ArraysKt___ArraysKt.toList(oplusAnimatorArr));
    }
}
