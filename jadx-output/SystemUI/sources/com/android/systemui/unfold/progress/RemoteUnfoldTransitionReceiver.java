package com.android.systemui.unfold.progress;

import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.unfold.progress.IUnfoldTransitionListener;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RemoteUnfoldTransitionReceiver extends IUnfoldTransitionListener.Stub implements UnfoldTransitionProgressProvider {
    private final Executor executor;
    private final UnfoldTransitionProgressProvider.TransitionProgressListener filter;
    private final Set<UnfoldTransitionProgressProvider.TransitionProgressListener> listeners = new LinkedHashSet();
    private final ProcessedProgressListener outputProgressListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ProcessedProgressListener implements UnfoldTransitionProgressProvider.TransitionProgressListener {
        public /* synthetic */ RemoteUnfoldTransitionReceiver this$0;

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionFinished() {
            RemoteUnfoldTransitionReceiver remoteUnfoldTransitionReceiver = this.this$0;
            remoteUnfoldTransitionReceiver.log(new RemoteUnfoldTransitionReceiver$ProcessedProgressListener$$ExternalSyntheticLambda0(1));
            Iterator it = remoteUnfoldTransitionReceiver.listeners.iterator();
            while (it.hasNext()) {
                ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionFinished();
            }
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionProgress(float f) {
            RemoteUnfoldTransitionReceiver remoteUnfoldTransitionReceiver = this.this$0;
            remoteUnfoldTransitionReceiver.log(new RemoteUnfoldTransitionReceiver$ProcessedProgressListener$$ExternalSyntheticLambda0(0));
            Iterator it = remoteUnfoldTransitionReceiver.listeners.iterator();
            while (it.hasNext()) {
                ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionProgress(f);
            }
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionStarted() {
            RemoteUnfoldTransitionReceiver remoteUnfoldTransitionReceiver = this.this$0;
            remoteUnfoldTransitionReceiver.log(new RemoteUnfoldTransitionReceiver$ProcessedProgressListener$$ExternalSyntheticLambda0(2));
            Iterator it = remoteUnfoldTransitionReceiver.listeners.iterator();
            while (it.hasNext()) {
                ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionStarted();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.progress.RemoteUnfoldTransitionReceiver$onTransitionProgress$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ float $progress;
        public /* synthetic */ RemoteUnfoldTransitionReceiver this$0;

        @Override // java.lang.Runnable
        public final void run() {
            UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener = this.this$0.filter;
            if (transitionProgressListener != null) {
                transitionProgressListener.onTransitionProgress(this.$progress);
            } else {
                this.this$0.outputProgressListener.onTransitionProgress(this.$progress);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.progress.RemoteUnfoldTransitionReceiver$onTransitionStarted$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC16971 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ RemoteUnfoldTransitionReceiver this$0;

        public /* synthetic */ RunnableC16971(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener = this.this$0.filter;
                    if (transitionProgressListener == null) {
                        this.this$0.outputProgressListener.onTransitionStarted();
                        break;
                    } else {
                        transitionProgressListener.onTransitionStarted();
                        break;
                    }
                default:
                    UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener2 = this.this$0.filter;
                    if (transitionProgressListener2 == null) {
                        this.this$0.outputProgressListener.onTransitionFinished();
                        break;
                    } else {
                        transitionProgressListener2.onTransitionFinished();
                        break;
                    }
            }
        }
    }

    public RemoteUnfoldTransitionReceiver(boolean z, Executor executor) {
        this.executor = executor;
        ProcessedProgressListener processedProgressListener = new ProcessedProgressListener();
        processedProgressListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.outputProgressListener = processedProgressListener;
        this.filter = z ? new UnfoldRemoteFilter(processedProgressListener) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(Function0 function0) {
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public void addCallback(UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener) {
        this.listeners.add(transitionProgressListener);
    }

    public void destroy() {
        this.listeners.clear();
    }

    @Override // com.android.systemui.unfold.progress.IUnfoldTransitionListener
    public void onTransitionFinished() {
        Executor executor = this.executor;
        RunnableC16971 runnableC16971 = new RunnableC16971(1);
        runnableC16971.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC16971);
    }

    @Override // com.android.systemui.unfold.progress.IUnfoldTransitionListener
    public void onTransitionProgress(float f) {
        Executor executor = this.executor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$progress = f;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    @Override // com.android.systemui.unfold.progress.IUnfoldTransitionListener
    public void onTransitionStarted() {
        Executor executor = this.executor;
        RunnableC16971 runnableC16971 = new RunnableC16971(0);
        runnableC16971.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC16971);
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public void removeCallback(UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener) {
        this.listeners.remove(transitionProgressListener);
    }
}
