package com.coui.animatekit.core.engine;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.coui.animatekit.core.listener.OnEndListener;
import com.coui.animatekit.core.log.AnimateKitLog;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SequentialAnimator extends OplusAnimatorSet {
    public static final Companion Companion = new Companion();
    public static final String TAG = "SequentialAnimator";
    public boolean anyChildCanceled;
    public final AnonymousClass1 childEndListener;
    public int currentIndex;
    public int refCount;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.animatekit.core.engine.SequentialAnimator$1, reason: invalid class name */
    public final class AnonymousClass1 implements OnEndListener {
        public /* synthetic */ List $children;
        public /* synthetic */ SequentialAnimator this$0;

        @Override // com.coui.animatekit.core.listener.OnEndListener
        public void onCancel(OplusAnimator oplusAnimator, int i) {
            OnEndListener.DefaultImpls.onCancel(this, oplusAnimator, i);
        }

        @Override // com.coui.animatekit.core.listener.OnEndListener
        public void onEnd(OplusAnimator oplusAnimator, boolean z) {
            SequentialAnimator sequentialAnimator = this.this$0;
            if (z) {
                sequentialAnimator.anyChildCanceled = true;
            }
            AnonymousClass1 anonymousClass1 = sequentialAnimator.childEndListener;
            if (anonymousClass1 == null) {
                anonymousClass1 = null;
            }
            oplusAnimator.removeEndListener(anonymousClass1);
            if (!z) {
                int i = sequentialAnimator.currentIndex + 1;
                sequentialAnimator.currentIndex = i;
                sequentialAnimator.startChild(i);
            }
            int i2 = sequentialAnimator.refCount - 1;
            sequentialAnimator.refCount = i2;
            if (i2 == 0) {
                sequentialAnimator.notifyEnd(sequentialAnimator.anyChildCanceled ? 3 : 0);
            }
        }

        @Override // com.coui.animatekit.core.listener.OnEndListener
        public void onLogicEnd(OplusAnimator oplusAnimator) {
            if (!this.$children.isEmpty() && oplusAnimator == CollectionsKt___CollectionsKt.last(this.$children) && oplusAnimator.isRunning()) {
                this.this$0.notifyLogicEnd();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SequentialAnimator(List<? extends OplusAnimator> list) {
        super(list);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$children = list;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.childEndListener = anonymousClass1;
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final void cancel(int i) {
        if (this.refCount != 0 && this.currentIndex < getChildren().size()) {
            getChildren().get(this.currentIndex).cancel(3);
        }
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final boolean isRunning() {
        return this.refCount > 0;
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final void skipToEnd() {
        Iterator<OplusAnimator> it = getChildren().iterator();
        while (it.hasNext()) {
            it.next().skipToEnd();
        }
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final void start() {
        if (isRunning()) {
            return;
        }
        this.anyChildCanceled = false;
        this.logicEndNotified = false;
        this.currentIndex = 0;
        this.refCount++;
        startChild(0);
        int i = this.refCount - 1;
        this.refCount = i;
        if (i == 0) {
            notifyEnd(this.anyChildCanceled ? 3 : 0);
        }
    }

    public final void startChild(int i) {
        if (i >= getChildren().size()) {
            return;
        }
        if (AnimateKitLog.INSTANCE.isDebug(TAG)) {
            ExifInterface$$ExternalSyntheticOutline1.m("startChild: animatorId=", hashCode(), i, " index=", TAG);
        }
        this.refCount++;
        OplusAnimator oplusAnimator = getChildren().get(i);
        AnonymousClass1 anonymousClass1 = this.childEndListener;
        if (anonymousClass1 == null) {
            anonymousClass1 = null;
        }
        oplusAnimator.addEndListener(anonymousClass1);
        getChildren().get(i).start();
    }

    public SequentialAnimator(OplusAnimator... oplusAnimatorArr) {
        this((List<? extends OplusAnimator>) ArraysKt___ArraysKt.toList(oplusAnimatorArr));
    }
}
