package com.android.systemui.unfold.progress;

import android.os.Handler;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MainThreadUnfoldTransitionProgressProvider implements UnfoldTransitionProgressProvider {
    private final Map<UnfoldTransitionProgressProvider.TransitionProgressListener, UnfoldTransitionProgressProvider.TransitionProgressListener> listenerMap = Collections.synchronizedMap(new LinkedHashMap());
    private final Handler mainHandler;
    private final UnfoldTransitionProgressProvider rootProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        MainThreadUnfoldTransitionProgressProvider create(UnfoldTransitionProgressProvider unfoldTransitionProgressProvider);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransitionProgressListerProxy implements UnfoldTransitionProgressProvider.TransitionProgressListener {
        private final UnfoldTransitionProgressProvider.TransitionProgressListener listener;

        public TransitionProgressListerProxy(UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener) {
            this.listener = transitionProgressListener;
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionFinished() {
            Handler handler = MainThreadUnfoldTransitionProgressProvider.this.mainHandler;
            MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1 mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1 = new MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1(1);
            mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1);
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionFinishing() {
            Handler handler = MainThreadUnfoldTransitionProgressProvider.this.mainHandler;
            MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1 mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1 = new MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1(2);
            mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1);
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionProgress(float f) {
            Handler handler = MainThreadUnfoldTransitionProgressProvider.this.mainHandler;
            MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionProgress$1 mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionProgress$1 = new MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionProgress$1();
            mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionProgress$1.this$0 = this;
            mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionProgress$1.$progress = f;
            VarHandle.storeStoreFence();
            handler.post(mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionProgress$1);
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionStarted() {
            Handler handler = MainThreadUnfoldTransitionProgressProvider.this.mainHandler;
            MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1 mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1 = new MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1(0);
            mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1);
        }
    }

    public MainThreadUnfoldTransitionProgressProvider(Handler handler, UnfoldTransitionProgressProvider unfoldTransitionProgressProvider) {
        this.mainHandler = handler;
        this.rootProvider = unfoldTransitionProgressProvider;
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public void addCallback(UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener) {
        TransitionProgressListerProxy transitionProgressListerProxy = new TransitionProgressListerProxy(transitionProgressListener);
        this.rootProvider.addCallback(transitionProgressListerProxy);
        this.listenerMap.put(transitionProgressListener, transitionProgressListerProxy);
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public void removeCallback(UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener) {
        UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListenerRemove = this.listenerMap.remove(transitionProgressListener);
        if (transitionProgressListenerRemove == null) {
            return;
        }
        this.rootProvider.removeCallback(transitionProgressListenerRemove);
    }
}
