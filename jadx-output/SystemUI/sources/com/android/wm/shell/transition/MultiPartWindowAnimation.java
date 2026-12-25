package com.android.wm.shell.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.NonNull;
import android.util.ArraySet;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.annotations.ShellAnimationThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
class MultiPartWindowAnimation extends WindowAnimation {
    private final List<Animator> mAnimators;
    private final Set<Animator> mFinished;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.transition.MultiPartWindowAnimation$1, reason: invalid class name */
    class AnonymousClass1 extends AnimatorListenerAdapter {
        final /* synthetic */ Consumer val$finishCallback;
        final /* synthetic */ ShellExecutor val$mainExecutor;

        public AnonymousClass1(ShellExecutor shellExecutor, Consumer consumer) {
            this.val$mainExecutor = shellExecutor;
            this.val$finishCallback = consumer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationEnd$0(Consumer consumer) {
            consumer.accept(MultiPartWindowAnimation.this);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            onAnimationEnd(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (MultiPartWindowAnimation.this.mFinished.add(animator) && MultiPartWindowAnimation.this.mFinished.size() == MultiPartWindowAnimation.this.mAnimators.size()) {
                ShellExecutor shellExecutor = this.val$mainExecutor;
                Consumer consumer = this.val$finishCallback;
                MultiPartWindowAnimation$$ExternalSyntheticLambda0 multiPartWindowAnimation$$ExternalSyntheticLambda0 = new MultiPartWindowAnimation$$ExternalSyntheticLambda0(1);
                multiPartWindowAnimation$$ExternalSyntheticLambda0.f$0 = this;
                multiPartWindowAnimation$$ExternalSyntheticLambda0.f$1 = consumer;
                VarHandle.storeStoreFence();
                shellExecutor.execute(multiPartWindowAnimation$$ExternalSyntheticLambda0);
            }
        }
    }

    @ShellMainThread
    public MultiPartWindowAnimation(@NonNull WindowAnimation windowAnimation, @NonNull List<Animator> list) {
        super(windowAnimation.mChange, windowAnimation.mCornerRadius, windowAnimation.getAnimation(), windowAnimation.getAnimator());
        this.mFinished = new ArraySet();
        ArrayList arrayList = new ArrayList();
        this.mAnimators = arrayList;
        arrayList.add(windowAnimation.getAnimator());
        arrayList.addAll(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addFinishCallback$0(Consumer consumer) {
        consumer.accept(this);
    }

    @Override // com.android.wm.shell.transition.WindowAnimation
    @ShellMainThread
    public void addFinishCallback(@NonNull Consumer<WindowAnimation> consumer, @NonNull ShellExecutor shellExecutor) {
        int i = 0;
        if (!this.mAnimators.isEmpty()) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(shellExecutor, consumer);
            while (i < this.mAnimators.size()) {
                this.mAnimators.get(i).addListener(anonymousClass1);
                i++;
            }
            return;
        }
        MultiPartWindowAnimation$$ExternalSyntheticLambda0 multiPartWindowAnimation$$ExternalSyntheticLambda0 = new MultiPartWindowAnimation$$ExternalSyntheticLambda0(i);
        multiPartWindowAnimation$$ExternalSyntheticLambda0.f$0 = this;
        multiPartWindowAnimation$$ExternalSyntheticLambda0.f$1 = consumer;
        VarHandle.storeStoreFence();
        shellExecutor.execute(multiPartWindowAnimation$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.transition.WindowAnimation
    @ShellAnimationThread
    public void end() {
        for (int i = 0; i < this.mAnimators.size(); i++) {
            Animator animator = this.mAnimators.get(i);
            if (!this.mFinished.contains(animator)) {
                animator.end();
            }
        }
    }

    @Override // com.android.wm.shell.transition.WindowAnimation
    @ShellAnimationThread
    public void start() {
        this.mAnimators.forEach(new MultiPartWindowAnimation$$ExternalSyntheticLambda1());
    }
}
