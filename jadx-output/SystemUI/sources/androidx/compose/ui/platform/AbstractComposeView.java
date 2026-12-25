package androidx.compose.ui.platform;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.node.Owner;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class AbstractComposeView extends ViewGroup {
    public static final /* synthetic */ int $r8$clinit = 0;
    private WeakReference<CompositionContext> cachedViewTreeCompositionContext;
    private ComposeViewContext composeViewContext;
    private Composition composition;
    public boolean creatingComposition;
    private Function0 disposeViewCompositionStrategy;
    public boolean isTransitionGroupSet;
    private CompositionContext parentContext;
    private IBinder previousAttachedWindowToken;
    public boolean showLayoutBounds;

    public AbstractComposeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        this.disposeViewCompositionStrategy = ViewCompositionStrategy.Companion.getDefault().installFor(this);
    }

    public static /* synthetic */ void getComposeViewContext$ui$annotations() {
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(CompositionContext compositionContext) {
        if (this.parentContext != compositionContext) {
            this.parentContext = compositionContext;
            if (compositionContext != null) {
                this.cachedViewTreeCompositionContext = null;
            }
            Composition composition = this.composition;
            if (composition != null) {
                composition.dispose();
                this.composition = null;
                if (isAttachedToWindow()) {
                    ensureCompositionCreated();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.previousAttachedWindowToken != iBinder) {
            this.previousAttachedWindowToken = iBinder;
            this.cachedViewTreeCompositionContext = null;
        }
    }

    public abstract void Content(Composer composer, int i);

    @Override // android.view.ViewGroup
    public void addView(View view) {
        checkAddView();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        checkAddView();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void attachedToWindow() {
        if (isAttachedToWindow()) {
            setPreviousAttachedWindowToken(getWindowToken());
            if (this.composeViewContext == null) {
                AndroidComposeView androidComposeView = null;
                if (getChildCount() != 0) {
                    View childAt = getChildAt(0);
                    if (childAt instanceof AndroidComposeView) {
                        androidComposeView = (AndroidComposeView) childAt;
                    }
                }
                if (androidComposeView != null) {
                    androidComposeView.setComposeViewContext(updateAutoCreatedComposeViewContext(ComposeView_androidKt.findViewTreeComposeViewRoot(this), androidComposeView.getComposeViewContext()));
                }
            }
            if (getShouldCreateCompositionOnAttachedToWindow()) {
                ensureCompositionCreated();
            }
        }
    }

    public final void checkAddView() {
        if (this.creatingComposition) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void createComposition() {
        ComposeViewContext composeViewContext;
        View view$ui;
        if (this.parentContext == null && !isAttachedToWindow() && ((composeViewContext = this.composeViewContext) == null || (view$ui = composeViewContext.getView$ui()) == null || !view$ui.isAttachedToWindow())) {
            Path$$ExternalSyntheticBUOutline0.m$1("createComposition requires a previous call to createComposition(ComposeViewContext), a parent reference, or the View to be attached to a window. Attach the View or call setParentCompositionReference.");
        } else {
            ensureCompositionCreated();
        }
    }

    public final void disposeComposition() {
        View childAt = getChildAt(0);
        AndroidComposeView androidComposeView = childAt instanceof AndroidComposeView ? (AndroidComposeView) childAt : null;
        if (androidComposeView != null && androidComposeView.composeViewContextIncrementedDuringInit) {
            androidComposeView.getComposeViewContext().decrementViewCount$ui();
            androidComposeView.composeViewContextIncrementedDuringInit = false;
        }
        Composition composition = this.composition;
        if (composition != null) {
            composition.dispose();
        }
        this.composition = null;
        requestLayout();
    }

    public final void ensureCompositionCreated() {
        if (this.composition == null) {
            try {
                this.creatingComposition = true;
                Trace.beginSection("Compose:initializeView");
                try {
                    ComposeViewContext composeViewContextResolveComposeViewContext = this.composeViewContext;
                    if (composeViewContextResolveComposeViewContext == null) {
                        composeViewContextResolveComposeViewContext = resolveComposeViewContext();
                    }
                    this.composition = Wrapper_androidKt.setContent(this, composeViewContextResolveComposeViewContext, ComposableLambdaKt.composableLambdaInstance(1003123809, true, new Function2() { // from class: androidx.compose.ui.platform.AbstractComposeView$ensureCompositionCreated$1$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer = (Composer) obj;
                            int iIntValue = ((Number) obj2).intValue();
                            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1003123809, iIntValue, -1, "androidx.compose.ui.platform.AbstractComposeView.ensureCompositionCreated.<anonymous>.<anonymous> (ComposeView.android.kt:340)");
                                }
                                this.this$0.Content(composer, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            } else {
                                composer.skipToGroupEnd();
                            }
                            return Unit.INSTANCE;
                        }
                    }));
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } finally {
                this.creatingComposition = false;
            }
        }
    }

    /* renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m4006getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(R.id.auto_clear_focus_behavior_tag);
        AutoClearFocusBehavior autoClearFocusBehavior = tag instanceof AutoClearFocusBehavior ? (AutoClearFocusBehavior) tag : null;
        return autoClearFocusBehavior != null ? autoClearFocusBehavior.value : AutoClearFocusBehavior.Companion.m4024getDefault4UtRPd4();
    }

    public final ComposeViewContext getComposeViewContext$ui() {
        return this.composeViewContext;
    }

    public final boolean getHasComposition() {
        return this.composition != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    public void internalOnLayout$ui(int i, int i2, int i3, int i4, boolean z) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public void internalOnMeasure$ui(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.isTransitionGroupSet || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (WindowRecomposer_androidKt.getContentChild(this).getParent() != null) {
            attachedToWindow();
            return;
        }
        Handler handler = getHandler();
        AbstractComposeView$$ExternalSyntheticLambda0 abstractComposeView$$ExternalSyntheticLambda0 = new AbstractComposeView$$ExternalSyntheticLambda0();
        abstractComposeView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.postAtFrontOfQueue(abstractComposeView$$ExternalSyntheticLambda0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        internalOnLayout$ui(i, i2, i3, i4, z);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ensureCompositionCreated();
        internalOnMeasure$ui(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.ui.platform.ComposeViewContext resolveComposeViewContext() {
        /*
            r8 = this;
            int r0 = r8.getChildCount()
            r1 = 0
            if (r0 != 0) goto L9
        L7:
            r0 = r1
            goto L1c
        L9:
            r0 = 0
            android.view.View r0 = r8.getChildAt(r0)
            boolean r2 = r0 instanceof androidx.compose.ui.platform.AndroidComposeView
            if (r2 == 0) goto L15
            androidx.compose.ui.platform.AndroidComposeView r0 = (androidx.compose.ui.platform.AndroidComposeView) r0
            goto L16
        L15:
            r0 = r1
        L16:
            if (r0 == 0) goto L7
            androidx.compose.ui.platform.ComposeViewContext r0 = r0.getComposeViewContext()
        L1c:
            android.view.View r3 = androidx.compose.ui.platform.ComposeView_androidKt.findViewTreeComposeViewRoot(r8)
            androidx.compose.ui.platform.ComposeViewContext r2 = androidx.compose.ui.platform.ComposeView_androidKt.getComposeViewContext(r3)
            if (r2 != 0) goto L72
            androidx.compose.runtime.CompositionContext r4 = r8.resolveParentCompositionContext()
            androidx.lifecycle.LifecycleOwner r8 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r3)
            if (r8 != 0) goto L3a
            if (r0 == 0) goto L37
            androidx.lifecycle.LifecycleOwner r8 = r0.getLifecycleOwner$ui()
            goto L38
        L37:
            r8 = r1
        L38:
            if (r8 == 0) goto L3c
        L3a:
            r5 = r8
            goto L42
        L3c:
            java.lang.String r8 = "Composed into the View which doesn't propagate ViewTreeLifecycleOwner!"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r1
        L42:
            androidx.savedstate.SavedStateRegistryOwner r8 = androidx.savedstate.ViewTreeSavedStateRegistryOwner.get(r3)
            if (r8 != 0) goto L52
            if (r0 == 0) goto L4f
            androidx.savedstate.SavedStateRegistryOwner r8 = r0.getSavedStateRegistryOwner$ui()
            goto L50
        L4f:
            r8 = r1
        L50:
            if (r8 == 0) goto L54
        L52:
            r6 = r8
            goto L5a
        L54:
            java.lang.String r8 = "Composed into the View which doesn't propagate ViewTreeSavedStateRegistryOwner!"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r1
        L5a:
            androidx.lifecycle.ViewModelStoreOwner r8 = androidx.lifecycle.ViewTreeViewModelStoreOwner.get(r3)
            if (r8 != 0) goto L68
            if (r0 == 0) goto L66
            androidx.lifecycle.ViewModelStoreOwner r1 = r0.getViewModelStoreOwner$ui()
        L66:
            r7 = r1
            goto L69
        L68:
            r7 = r8
        L69:
            androidx.compose.ui.platform.ComposeViewContext r2 = new androidx.compose.ui.platform.ComposeViewContext
            r2.<init>(r3, r4, r5, r6, r7)
            androidx.compose.ui.platform.ComposeView_androidKt.setComposeViewContext(r3, r2)
            return r2
        L72:
            androidx.compose.ui.platform.ComposeViewContext r8 = r8.updateAutoCreatedComposeViewContext(r3, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AbstractComposeView.resolveComposeViewContext():androidx.compose.ui.platform.ComposeViewContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.runtime.CompositionContext] */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.runtime.CompositionContext] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.runtime.CompositionContext] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [androidx.compose.runtime.Recomposer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.runtime.CompositionContext resolveParentCompositionContext() {
        /*
            r4 = this;
            androidx.compose.runtime.CompositionContext r0 = r4.parentContext
            if (r0 != 0) goto L80
            androidx.compose.runtime.CompositionContext r0 = androidx.compose.ui.platform.WindowRecomposer_androidKt.findViewTreeCompositionContext(r4)
            r1 = 0
            if (r0 == 0) goto L32
            boolean r2 = r0 instanceof androidx.compose.runtime.Recomposer
            if (r2 == 0) goto L27
            r2 = r0
            androidx.compose.runtime.Recomposer r2 = (androidx.compose.runtime.Recomposer) r2
            kotlinx.coroutines.flow.StateFlow r2 = r2.getCurrentState()
            java.lang.Object r2 = r2.getValue()
            androidx.compose.runtime.Recomposer$State r2 = (androidx.compose.runtime.Recomposer.State) r2
            androidx.compose.runtime.Recomposer$State r3 = androidx.compose.runtime.Recomposer.State.ShuttingDown
            int r2 = r2.compareTo(r3)
            if (r2 <= 0) goto L25
            goto L27
        L25:
            r2 = r1
            goto L28
        L27:
            r2 = r0
        L28:
            if (r2 == 0) goto L33
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r2)
            r4.cachedViewTreeCompositionContext = r3
            goto L33
        L32:
            r0 = r1
        L33:
            if (r0 != 0) goto L80
            java.lang.ref.WeakReference<androidx.compose.runtime.CompositionContext> r0 = r4.cachedViewTreeCompositionContext
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r0.get()
            androidx.compose.runtime.CompositionContext r0 = (androidx.compose.runtime.CompositionContext) r0
            if (r0 == 0) goto L5b
            boolean r2 = r0 instanceof androidx.compose.runtime.Recomposer
            if (r2 == 0) goto L5c
            r2 = r0
            androidx.compose.runtime.Recomposer r2 = (androidx.compose.runtime.Recomposer) r2
            kotlinx.coroutines.flow.StateFlow r2 = r2.getCurrentState()
            java.lang.Object r2 = r2.getValue()
            androidx.compose.runtime.Recomposer$State r2 = (androidx.compose.runtime.Recomposer.State) r2
            androidx.compose.runtime.Recomposer$State r3 = androidx.compose.runtime.Recomposer.State.ShuttingDown
            int r2 = r2.compareTo(r3)
            if (r2 <= 0) goto L5b
            goto L5c
        L5b:
            r0 = r1
        L5c:
            if (r0 != 0) goto L80
            androidx.compose.runtime.Recomposer r0 = androidx.compose.ui.platform.WindowRecomposer_androidKt.getWindowRecomposer(r4)
            if (r0 == 0) goto L76
            kotlinx.coroutines.flow.StateFlow r2 = r0.getCurrentState()
            java.lang.Object r2 = r2.getValue()
            androidx.compose.runtime.Recomposer$State r2 = (androidx.compose.runtime.Recomposer.State) r2
            androidx.compose.runtime.Recomposer$State r3 = androidx.compose.runtime.Recomposer.State.ShuttingDown
            int r2 = r2.compareTo(r3)
            if (r2 <= 0) goto L77
        L76:
            r1 = r0
        L77:
            if (r1 == 0) goto L80
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r1)
            r4.cachedViewTreeCompositionContext = r2
        L80:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AbstractComposeView.resolveParentCompositionContext():androidx.compose.runtime.CompositionContext");
    }

    /* renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m4007setAutoClearFocusBehavior17tfJxM(int i) {
        AutoClearFocusBehavior autoClearFocusBehavior = new AutoClearFocusBehavior();
        autoClearFocusBehavior.value = i;
        VarHandle.storeStoreFence();
        setTag(R.id.auto_clear_focus_behavior_tag, autoClearFocusBehavior);
    }

    public final void setComposeViewContext$ui(ComposeViewContext composeViewContext) {
        if (this.composeViewContext != composeViewContext) {
            if (composeViewContext == null) {
                disposeComposition();
            } else if (getChildCount() != 0) {
                View childAt = getChildAt(0);
                AndroidComposeView androidComposeView = childAt instanceof AndroidComposeView ? (AndroidComposeView) childAt : null;
                if (androidComposeView != null) {
                    if (androidComposeView.getCoroutineContext() != composeViewContext.getCompositionContext$ui().getEffectCoroutineContext()) {
                        disposeComposition();
                    }
                    androidComposeView.setComposeViewContext(composeViewContext);
                }
            }
            this.composeViewContext = composeViewContext;
        }
    }

    public final void setParentCompositionContext(CompositionContext compositionContext) {
        setParentContext(compositionContext);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.showLayoutBounds = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((Owner) childAt).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.isTransitionGroupSet = true;
    }

    public final void setViewCompositionStrategy(ViewCompositionStrategy viewCompositionStrategy) {
        Function0 function0 = this.disposeViewCompositionStrategy;
        if (function0 != null) {
            function0.invoke();
        }
        this.disposeViewCompositionStrategy = viewCompositionStrategy.installFor(this);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final ComposeViewContext updateAutoCreatedComposeViewContext(View view, ComposeViewContext composeViewContext) {
        CompositionContext compositionContextResolveParentCompositionContext = resolveParentCompositionContext();
        LifecycleOwner lifecycleOwner$ui = ViewTreeLifecycleOwner.get(view);
        ViewModelStoreOwner viewModelStoreOwner = ViewTreeViewModelStoreOwner.get(view);
        SavedStateRegistryOwner savedStateRegistryOwner$ui = ViewTreeSavedStateRegistryOwner.get(view);
        if (compositionContextResolveParentCompositionContext == composeViewContext.getCompositionContext$ui() && lifecycleOwner$ui == composeViewContext.getLifecycleOwner$ui() && viewModelStoreOwner == composeViewContext.getViewModelStoreOwner$ui() && savedStateRegistryOwner$ui == composeViewContext.getSavedStateRegistryOwner$ui()) {
            return composeViewContext;
        }
        if (compositionContextResolveParentCompositionContext.getEffectCoroutineContext() != composeViewContext.getCompositionContext$ui().getEffectCoroutineContext()) {
            disposeComposition();
        }
        if (lifecycleOwner$ui == null) {
            lifecycleOwner$ui = composeViewContext.getLifecycleOwner$ui();
        }
        LifecycleOwner lifecycleOwner = lifecycleOwner$ui;
        if (savedStateRegistryOwner$ui == null) {
            savedStateRegistryOwner$ui = composeViewContext.getSavedStateRegistryOwner$ui();
        }
        ComposeViewContext composeViewContextCopy = composeViewContext.copy(view, compositionContextResolveParentCompositionContext, lifecycleOwner, savedStateRegistryOwner$ui, viewModelStoreOwner);
        ComposeView_androidKt.setComposeViewContext(view, composeViewContextCopy);
        return composeViewContextCopy;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        checkAddView();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        checkAddView();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        checkAddView();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        checkAddView();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        checkAddView();
        super.addView(view, i, layoutParams);
    }

    public AbstractComposeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public AbstractComposeView(Context context) {
        this(context, null, 6, 0);
    }

    public /* synthetic */ AbstractComposeView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public final void createComposition(ComposeViewContext composeViewContext) {
        if (composeViewContext.getView$ui().isAttachedToWindow()) {
            setComposeViewContext$ui(composeViewContext);
            ensureCompositionCreated();
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("createComposition requires the ComposeViewContext's view to be attached to a window.");
        }
    }
}
