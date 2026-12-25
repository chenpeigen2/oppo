package com.android.systemui.unfold;

import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.unfold.updates.FoldProvider;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UnfoldProgressProvider implements ShellUnfoldProgressProvider {
    private final FoldProvider foldProvider;
    private final UnfoldTransitionProgressProvider unfoldProgressProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.UnfoldProgressProvider$addListener$1, reason: invalid class name */
    public final class AnonymousClass1 implements UnfoldTransitionProgressProvider.TransitionProgressListener {
        public /* synthetic */ Executor $executor;
        public /* synthetic */ ShellUnfoldProgressProvider.UnfoldListener $listener;

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionFinished() {
            Executor executor = this.$executor;
            ShellUnfoldProgressProvider.UnfoldListener unfoldListener = this.$listener;
            UnfoldProgressProvider$addListener$1$onTransitionStarted$1 unfoldProgressProvider$addListener$1$onTransitionStarted$1 = new UnfoldProgressProvider$addListener$1$onTransitionStarted$1(1);
            unfoldProgressProvider$addListener$1$onTransitionStarted$1.$listener = unfoldListener;
            VarHandle.storeStoreFence();
            executor.execute(unfoldProgressProvider$addListener$1$onTransitionStarted$1);
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionProgress(float f) {
            Executor executor = this.$executor;
            ShellUnfoldProgressProvider.UnfoldListener unfoldListener = this.$listener;
            UnfoldProgressProvider$addListener$1$onTransitionProgress$1 unfoldProgressProvider$addListener$1$onTransitionProgress$1 = new UnfoldProgressProvider$addListener$1$onTransitionProgress$1();
            unfoldProgressProvider$addListener$1$onTransitionProgress$1.$listener = unfoldListener;
            unfoldProgressProvider$addListener$1$onTransitionProgress$1.$progress = f;
            VarHandle.storeStoreFence();
            executor.execute(unfoldProgressProvider$addListener$1$onTransitionProgress$1);
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionStarted() {
            Executor executor = this.$executor;
            ShellUnfoldProgressProvider.UnfoldListener unfoldListener = this.$listener;
            UnfoldProgressProvider$addListener$1$onTransitionStarted$1 unfoldProgressProvider$addListener$1$onTransitionStarted$1 = new UnfoldProgressProvider$addListener$1$onTransitionStarted$1(0);
            unfoldProgressProvider$addListener$1$onTransitionStarted$1.$listener = unfoldListener;
            VarHandle.storeStoreFence();
            executor.execute(unfoldProgressProvider$addListener$1$onTransitionStarted$1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.UnfoldProgressProvider$addListener$2, reason: invalid class name */
    public final class AnonymousClass2 implements FoldProvider.FoldCallback {
        public /* synthetic */ ShellUnfoldProgressProvider.UnfoldListener $listener;

        @Override // com.android.systemui.unfold.updates.FoldProvider.FoldCallback
        public final void onFoldUpdated(boolean z) {
            this.$listener.onFoldStateChanged(z);
        }
    }

    public UnfoldProgressProvider(UnfoldTransitionProgressProvider unfoldTransitionProgressProvider, FoldProvider foldProvider) {
        this.unfoldProgressProvider = unfoldTransitionProgressProvider;
        this.foldProvider = foldProvider;
    }

    @Override // com.android.wm.shell.unfold.ShellUnfoldProgressProvider
    public void addListener(Executor executor, ShellUnfoldProgressProvider.UnfoldListener unfoldListener) {
        UnfoldTransitionProgressProvider unfoldTransitionProgressProvider = this.unfoldProgressProvider;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$executor = executor;
        anonymousClass1.$listener = unfoldListener;
        VarHandle.storeStoreFence();
        unfoldTransitionProgressProvider.addCallback(anonymousClass1);
        FoldProvider foldProvider = this.foldProvider;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$listener = unfoldListener;
        VarHandle.storeStoreFence();
        foldProvider.registerCallback(anonymousClass2, executor);
    }
}
