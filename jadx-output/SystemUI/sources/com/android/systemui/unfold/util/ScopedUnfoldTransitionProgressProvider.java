package com.android.systemui.unfold.util;

import android.os.Handler;
import android.os.Looper;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.text.StringsKt__IndentKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ScopedUnfoldTransitionProgressProvider implements UnfoldTransitionProgressProvider, UnfoldTransitionProgressProvider.TransitionProgressListener {
    private static final Companion Companion = new Companion();
    public boolean isReadyToHandleTransition;
    public boolean isTransitionRunning;
    private Handler progressHandler;
    private UnfoldTransitionProgressProvider source;
    private final CopyOnWriteArrayList<UnfoldTransitionProgressProvider.TransitionProgressListener> listeners = new CopyOnWriteArrayList<>();
    private final Object lock = new Object();
    public float lastTransitionProgress = -1.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public ScopedUnfoldTransitionProgressProvider(UnfoldTransitionProgressProvider unfoldTransitionProgressProvider) {
        setSourceProvider(unfoldTransitionProgressProvider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setReadyToHandleTransition$lambda$1$lambda$0(ScopedUnfoldTransitionProgressProvider scopedUnfoldTransitionProgressProvider) {
        scopedUnfoldTransitionProgressProvider.assertInProgressThread$1();
        synchronized (scopedUnfoldTransitionProgressProvider.lock) {
            try {
                if (scopedUnfoldTransitionProgressProvider.isTransitionRunning) {
                    if (scopedUnfoldTransitionProgressProvider.isReadyToHandleTransition) {
                        Iterator<T> it = scopedUnfoldTransitionProgressProvider.listeners.iterator();
                        while (it.hasNext()) {
                            ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionStarted();
                        }
                        if (scopedUnfoldTransitionProgressProvider.lastTransitionProgress != -1.0f) {
                            Iterator<T> it2 = scopedUnfoldTransitionProgressProvider.listeners.iterator();
                            while (it2.hasNext()) {
                                ((UnfoldTransitionProgressProvider.TransitionProgressListener) it2.next()).onTransitionProgress(scopedUnfoldTransitionProgressProvider.lastTransitionProgress);
                            }
                        }
                    } else {
                        scopedUnfoldTransitionProgressProvider.isTransitionRunning = false;
                        Iterator<T> it3 = scopedUnfoldTransitionProgressProvider.listeners.iterator();
                        while (it3.hasNext()) {
                            ((UnfoldTransitionProgressProvider.TransitionProgressListener) it3.next()).onTransitionFinished();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    public final void assertInProgressThread$1() {
        Handler handler = this.progressHandler;
        if (handler == null) {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                this.progressHandler = new Handler(looperMyLooper);
                return;
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("This thread is expected to have a looper.");
                return;
            }
        }
        if (handler.getLooper().isCurrentThread()) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m((Object) StringsKt__IndentKt.trimMargin("Receiving unfold transition callback from different threads.\n                    |Current: " + Thread.currentThread() + "\n                    |expected: " + handler.getLooper().getThread(), "|"));
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinished() {
        assertInProgressThread$1();
        synchronized (this.lock) {
            try {
                if (this.isReadyToHandleTransition) {
                    Iterator<T> it = this.listeners.iterator();
                    while (it.hasNext()) {
                        ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionFinished();
                    }
                }
                this.isTransitionRunning = false;
                this.lastTransitionProgress = -1.0f;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinishing() {
        assertInProgressThread$1();
        synchronized (this.lock) {
            if (this.isReadyToHandleTransition) {
                Iterator<T> it = this.listeners.iterator();
                while (it.hasNext()) {
                    ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionFinishing();
                }
            }
        }
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionProgress(float f) {
        assertInProgressThread$1();
        synchronized (this.lock) {
            try {
                if (this.isReadyToHandleTransition) {
                    Iterator<T> it = this.listeners.iterator();
                    while (it.hasNext()) {
                        ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionProgress(f);
                    }
                }
                this.lastTransitionProgress = f;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionStarted() {
        assertInProgressThread$1();
        synchronized (this.lock) {
            this.isTransitionRunning = true;
            if (this.isReadyToHandleTransition) {
                Iterator<T> it = this.listeners.iterator();
                while (it.hasNext()) {
                    ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionStarted();
                }
            }
        }
    }

    public final void setReadyToHandleTransition(boolean z) {
        synchronized (this.lock) {
            this.isReadyToHandleTransition = z;
            Handler handler = this.progressHandler;
            if (handler != null) {
                ScopedUnfoldTransitionProgressProvider$$ExternalSyntheticLambda0 scopedUnfoldTransitionProgressProvider$$ExternalSyntheticLambda0 = new ScopedUnfoldTransitionProgressProvider$$ExternalSyntheticLambda0();
                scopedUnfoldTransitionProgressProvider$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                if (handler.getLooper().isCurrentThread()) {
                    scopedUnfoldTransitionProgressProvider$$ExternalSyntheticLambda0.invoke();
                } else {
                    ScopedUnfoldTransitionProgressProvider$sam$java_lang_Runnable$0 scopedUnfoldTransitionProgressProvider$sam$java_lang_Runnable$0 = new ScopedUnfoldTransitionProgressProvider$sam$java_lang_Runnable$0();
                    scopedUnfoldTransitionProgressProvider$sam$java_lang_Runnable$0.function = scopedUnfoldTransitionProgressProvider$$ExternalSyntheticLambda0;
                    VarHandle.storeStoreFence();
                    handler.post(scopedUnfoldTransitionProgressProvider$sam$java_lang_Runnable$0);
                }
            }
        }
    }

    public final void setSourceProvider(UnfoldTransitionProgressProvider unfoldTransitionProgressProvider) {
        UnfoldTransitionProgressProvider unfoldTransitionProgressProvider2 = this.source;
        if (unfoldTransitionProgressProvider2 != null) {
            unfoldTransitionProgressProvider2.removeCallback(this);
        }
        if (unfoldTransitionProgressProvider == null) {
            this.source = null;
        } else {
            this.source = unfoldTransitionProgressProvider;
            unfoldTransitionProgressProvider.addCallback(this);
        }
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public void addCallback(UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener) {
        this.listeners.add(transitionProgressListener);
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public void removeCallback(UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener) {
        this.listeners.remove(transitionProgressListener);
    }
}
