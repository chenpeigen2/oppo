package androidx.compose.ui.platform;

import android.os.Looper;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionServiceKey;
import androidx.compose.runtime.CompositionServices;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WrappedComposition implements Composition, LifecycleEventObserver, CompositionServices {
    private Lifecycle addedToLifecycle;
    public boolean disposed;
    private Function2 lastContent = ComposableSingletons$Wrapper_androidKt.INSTANCE.m4027getLambda$1759434350$ui();
    private final Composition original;
    private final AndroidComposeView owner;

    public WrappedComposition(AndroidComposeView androidComposeView, Composition composition) {
        this.owner = androidComposeView;
        this.original = composition;
    }

    @Override // androidx.compose.runtime.Composition
    public final void dispose() {
        if (!this.disposed) {
            this.disposed = true;
            this.owner.getView().setTag(R.id.wrapped_composition_tag, null);
            Lifecycle lifecycle = this.addedToLifecycle;
            if (lifecycle != null) {
                lifecycle.removeObserver(this);
            }
            this.addedToLifecycle = null;
        }
        this.original.dispose();
    }

    @Override // androidx.compose.runtime.CompositionServices
    public <T> T getCompositionService(CompositionServiceKey compositionServiceKey) {
        Composition composition = this.original;
        CompositionServices compositionServices = composition instanceof CompositionServices ? (CompositionServices) composition : null;
        if (compositionServices != null) {
            return (T) compositionServices.getCompositionService(compositionServiceKey);
        }
        return null;
    }

    @Override // androidx.compose.runtime.Composition, androidx.compose.runtime.ReusableComposition, androidx.compose.runtime.PausableComposition
    public boolean getHasInvalidations() {
        return this.original.getHasInvalidations();
    }

    public final Composition getOriginal() {
        return this.original;
    }

    public final AndroidComposeView getOwner() {
        return this.owner;
    }

    @Override // androidx.compose.runtime.Composition
    public final boolean isDisposed() {
        return this.original.isDisposed();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            dispose();
        } else {
            if (event != Lifecycle.Event.ON_CREATE || this.disposed) {
                return;
            }
            setContent(this.lastContent);
        }
    }

    @Override // androidx.compose.runtime.Composition, androidx.compose.runtime.ReusableComposition, androidx.compose.runtime.PausableComposition
    public void setContent(final Function2 function2) {
        this.owner.setOnReadyForComposition(new Function1() { // from class: androidx.compose.ui.platform.WrappedComposition.setContent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                final ComposeViewContext composeViewContext = (ComposeViewContext) obj;
                if (!WrappedComposition.this.disposed) {
                    Lifecycle lifecycle = composeViewContext.getLifecycleOwner$ui().getLifecycle();
                    WrappedComposition.this.lastContent = function2;
                    if (WrappedComposition.this.addedToLifecycle == null) {
                        if (Intrinsics.areEqual(Looper.myLooper(), composeViewContext.getView$ui().getHandler().getLooper())) {
                            WrappedComposition.this.addedToLifecycle = lifecycle;
                            lifecycle.addObserver(WrappedComposition.this);
                        } else {
                            View view$ui = composeViewContext.getView$ui();
                            WrappedComposition wrappedComposition = WrappedComposition.this;
                            WrappedComposition$setContent$1$$ExternalSyntheticLambda0 wrappedComposition$setContent$1$$ExternalSyntheticLambda0 = new WrappedComposition$setContent$1$$ExternalSyntheticLambda0();
                            wrappedComposition$setContent$1$$ExternalSyntheticLambda0.f$0 = wrappedComposition;
                            wrappedComposition$setContent$1$$ExternalSyntheticLambda0.f$1 = lifecycle;
                            VarHandle.storeStoreFence();
                            view$ui.post(wrappedComposition$setContent$1$$ExternalSyntheticLambda0);
                        }
                    } else if (lifecycle.getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                        Composition original = WrappedComposition.this.getOriginal();
                        final WrappedComposition wrappedComposition2 = WrappedComposition.this;
                        final Function2 function22 = function2;
                        original.setContent(ComposableLambdaKt.composableLambdaInstance(-1723985096, true, new Function2() { // from class: androidx.compose.ui.platform.WrappedComposition.setContent.1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                Composer composer = (Composer) obj2;
                                int iIntValue = ((Number) obj3).intValue();
                                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1723985096, iIntValue, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous> (Wrapper.android.kt:126)");
                                    }
                                    AndroidComposeView owner = wrappedComposition2.getOwner();
                                    boolean zChangedInstance = composer.changedInstance(wrappedComposition2);
                                    WrappedComposition wrappedComposition3 = wrappedComposition2;
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                                        objRememberedValue = new WrappedComposition$setContent$1$2$1$1(wrappedComposition3, null);
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    EffectsKt.LaunchedEffect(owner, (Function2) objRememberedValue, composer, 0);
                                    AndroidComposeView owner2 = wrappedComposition2.getOwner();
                                    boolean zChangedInstance2 = composer.changedInstance(wrappedComposition2);
                                    WrappedComposition wrappedComposition4 = wrappedComposition2;
                                    Object objRememberedValue2 = composer.rememberedValue();
                                    if (zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                                        objRememberedValue2 = new WrappedComposition$setContent$1$2$2$1(wrappedComposition4, null);
                                        composer.updateRememberedValue(objRememberedValue2);
                                    }
                                    EffectsKt.LaunchedEffect(owner2, (Function2) objRememberedValue2, composer, 0);
                                    composeViewContext.ProvideCompositionLocals$ui(wrappedComposition2.getOwner(), function22, composer, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                } else {
                                    composer.skipToGroupEnd();
                                }
                                return Unit.INSTANCE;
                            }
                        }));
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
