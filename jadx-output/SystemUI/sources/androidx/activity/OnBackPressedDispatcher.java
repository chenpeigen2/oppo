package androidx.activity;

import android.window.OnBackInvokedDispatcher;
import androidx.activity.OnBackPressedCallback;
import androidx.core.util.Consumer;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.navigationevent.NavigationEvent;
import androidx.navigationevent.NavigationEventDispatcher;
import androidx.navigationevent.NavigationEventInput;
import androidx.navigationevent.OnBackInvokedDefaultInput;
import androidx.navigationevent.OnBackInvokedOverlayInput;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OnBackPressedDispatcher {
    private final Lazy eventInput$delegate;
    private final Runnable fallbackOnBackPressed;
    private final Consumer onHasEnabledCallbacksChanged;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnBackPressedEventInput extends NavigationEventInput {
        private final NavigationEventDispatcher dispatcher;

        public OnBackPressedEventInput() {
            OnBackPressedDispatcher$OnBackPressedEventInput$$ExternalSyntheticLambda0 onBackPressedDispatcher$OnBackPressedEventInput$$ExternalSyntheticLambda0 = new OnBackPressedDispatcher$OnBackPressedEventInput$$ExternalSyntheticLambda0();
            onBackPressedDispatcher$OnBackPressedEventInput$$ExternalSyntheticLambda0.f$0 = OnBackPressedDispatcher.this;
            VarHandle.storeStoreFence();
            NavigationEventDispatcher navigationEventDispatcher = new NavigationEventDispatcher(onBackPressedDispatcher$OnBackPressedEventInput$$ExternalSyntheticLambda0);
            navigationEventDispatcher.addInput(this);
            this.dispatcher = navigationEventDispatcher;
        }

        public final void backProgressed(NavigationEvent navigationEvent) {
            dispatchOnBackProgressed(navigationEvent);
        }

        public final void backStarted(NavigationEvent navigationEvent) {
            dispatchOnBackStarted(navigationEvent);
        }

        public final NavigationEventDispatcher getDispatcher() {
            return this.dispatcher;
        }

        @Override // androidx.navigationevent.NavigationEventInput
        public final void onHasEnabledHandlersChanged(boolean z) {
            Consumer consumer = OnBackPressedDispatcher.this.onHasEnabledCallbacksChanged;
            if (consumer != null) {
                consumer.accept(Boolean.valueOf(z));
            }
        }
    }

    public OnBackPressedDispatcher(Runnable runnable, Consumer consumer) {
        this.fallbackOnBackPressed = runnable;
        this.onHasEnabledCallbacksChanged = consumer;
        OnBackPressedDispatcher$$ExternalSyntheticLambda0 onBackPressedDispatcher$$ExternalSyntheticLambda0 = new OnBackPressedDispatcher$$ExternalSyntheticLambda0();
        onBackPressedDispatcher$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.eventInput$delegate = LazyKt__LazyJVMKt.lazy(onBackPressedDispatcher$$ExternalSyntheticLambda0);
    }

    private final OnBackPressedEventInput getEventInput() {
        return (OnBackPressedEventInput) this.eventInput$delegate.getValue();
    }

    public final void addCallback(LifecycleOwner lifecycleOwner, OnBackPressedCallback onBackPressedCallback) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        OnBackPressedCallback.OnBackPressedEventHandler onBackPressedEventHandlerCreateNavigationEventHandler$activity = onBackPressedCallback.createNavigationEventHandler$activity(new OnBackPressedCallbackInfo(onBackPressedCallback, lifecycleOwner));
        onBackPressedEventHandlerCreateNavigationEventHandler$activity.setLifecycleActive(false);
        getEventDispatcher$activity().addHandler(onBackPressedEventHandlerCreateNavigationEventHandler$activity, 1);
        OnBackPressedDispatcher$addCallback$observer$1 onBackPressedDispatcher$addCallback$observer$1 = new OnBackPressedDispatcher$addCallback$observer$1();
        onBackPressedDispatcher$addCallback$observer$1.$eventHandler = onBackPressedEventHandlerCreateNavigationEventHandler$activity;
        onBackPressedDispatcher$addCallback$observer$1.$lifecycle = lifecycle;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(onBackPressedDispatcher$addCallback$observer$1);
        OnBackPressedDispatcher$$ExternalSyntheticLambda1 onBackPressedDispatcher$$ExternalSyntheticLambda1 = new OnBackPressedDispatcher$$ExternalSyntheticLambda1();
        onBackPressedDispatcher$$ExternalSyntheticLambda1.f$0 = lifecycle;
        onBackPressedDispatcher$$ExternalSyntheticLambda1.f$1 = onBackPressedDispatcher$addCallback$observer$1;
        VarHandle.storeStoreFence();
        onBackPressedCallback.addCloseable$activity(onBackPressedDispatcher$$ExternalSyntheticLambda1);
    }

    public final void dispatchOnBackProgressed(BackEventCompat backEventCompat) {
        getEventInput().backProgressed(backEventCompat.toNavigationEvent());
    }

    public final void dispatchOnBackStarted(BackEventCompat backEventCompat) {
        getEventInput().backStarted(backEventCompat.toNavigationEvent());
    }

    public final NavigationEventDispatcher getEventDispatcher$activity() {
        return getEventInput().getDispatcher();
    }

    public final void onBackPressed() {
        getEventInput().dispatchOnBackCompleted();
    }

    public final void setOnBackInvokedDispatcher(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        getEventDispatcher$activity().addInput(new OnBackInvokedDefaultInput(onBackInvokedDispatcher), 1);
        getEventDispatcher$activity().addInput(new OnBackInvokedOverlayInput(onBackInvokedDispatcher), 0);
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, null);
    }

    public final void addCallback(OnBackPressedCallback onBackPressedCallback) {
        getEventDispatcher$activity().addHandler(onBackPressedCallback.createNavigationEventHandler$activity(new OnBackPressedCallbackInfo(onBackPressedCallback, null)), 1);
    }
}
