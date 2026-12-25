package com.android.compose.animation;

import android.view.View;
import android.view.ViewGroupOverlay;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.ComposableControllerFactory;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.TransitionSource;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ExpandableControllerImpl implements ExpandableController {
    private ActivityTransitionAnimator.Controller activityControllerForDisposal;
    private final BorderStroke borderStroke;
    private final Function0 color;
    private final View composeViewRoot;
    public final long contentColor;
    private DrawModifierNode currentNodeInOverlay;
    private final Density density;
    private final State isAnimating$delegate;
    private final Function0 isComposed;
    private final LayoutDirection layoutDirection;
    private final ExpandableControllerImpl$mMutableTransitionState$1 mMutableTransitionState;
    private final Shape shape;
    private final ComposableControllerFactory transitionControllerFactory;
    private final TransitionDelegate transitionDelegate;
    private final MutableState animatorState$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState isDialogShowing$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState overlay$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState currentComposeViewInOverlay$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState boundsInComposeViewRoot$delegate = SnapshotStateKt.mutableStateOf(Rect.Companion.getZero(), SnapshotStateKt.structuralEqualityPolicy());

    public ExpandableControllerImpl(Function0 function0, long j, Shape shape, BorderStroke borderStroke, View view, Density density, ComposableControllerFactory composableControllerFactory, LayoutDirection layoutDirection, ExpandableControllerKt$$ExternalSyntheticLambda0 expandableControllerKt$$ExternalSyntheticLambda0) {
        this.color = function0;
        this.contentColor = j;
        this.shape = shape;
        this.borderStroke = borderStroke;
        this.composeViewRoot = view;
        this.density = density;
        this.transitionControllerFactory = composableControllerFactory;
        this.layoutDirection = layoutDirection;
        this.isComposed = expandableControllerKt$$ExternalSyntheticLambda0;
        ExpandableControllerImpl$$ExternalSyntheticLambda0 expandableControllerImpl$$ExternalSyntheticLambda0 = new ExpandableControllerImpl$$ExternalSyntheticLambda0();
        expandableControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isAnimating$delegate = SnapshotStateKt.derivedStateOf(expandableControllerImpl$$ExternalSyntheticLambda0);
        ExpandableControllerImpl$mMutableTransitionState$1 expandableControllerImpl$mMutableTransitionState$1 = new ExpandableControllerImpl$mMutableTransitionState$1();
        expandableControllerImpl$mMutableTransitionState$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMutableTransitionState = expandableControllerImpl$mMutableTransitionState$1;
        this.transitionDelegate = new TransitionDelegate(getShape(), getComposeViewRoot(), getDensity(), layoutDirection, expandableControllerKt$$ExternalSyntheticLambda0, expandableControllerImpl$mMutableTransitionState$1);
    }

    @Override // com.android.compose.animation.ExpandableController
    public TransitionAnimator.State getAnimatorState() {
        return (TransitionAnimator.State) this.animatorState$delegate.getValue();
    }

    @Override // com.android.compose.animation.ExpandableController
    public BorderStroke getBorderStroke() {
        return this.borderStroke;
    }

    @Override // com.android.compose.animation.ExpandableController
    public Rect getBoundsInComposeViewRoot() {
        return (Rect) this.boundsInComposeViewRoot$delegate.getValue();
    }

    @Override // com.android.compose.animation.ExpandableController
    public Function0 getColor() {
        return this.color;
    }

    @Override // com.android.compose.animation.ExpandableController
    public View getComposeViewRoot() {
        return this.composeViewRoot;
    }

    @Override // com.android.compose.animation.ExpandableController
    /* renamed from: getContentColor-0d7_KjU */
    public long mo4847getContentColor0d7_KjU() {
        return this.contentColor;
    }

    @Override // com.android.compose.animation.ExpandableController
    public View getCurrentComposeViewInOverlay() {
        return (View) this.currentComposeViewInOverlay$delegate.getValue();
    }

    @Override // com.android.compose.animation.ExpandableController
    public DrawModifierNode getCurrentNodeInOverlay() {
        return this.currentNodeInOverlay;
    }

    @Override // com.android.compose.animation.ExpandableController
    public Density getDensity() {
        return this.density;
    }

    @Override // com.android.compose.animation.ExpandableController
    public ViewGroupOverlay getOverlay() {
        return (ViewGroupOverlay) this.overlay$delegate.getValue();
    }

    @Override // com.android.compose.animation.ExpandableController
    public Shape getShape() {
        return this.shape;
    }

    @Override // com.android.compose.animation.ExpandableController
    public ComposableControllerFactory getTransitionControllerFactory() {
        return this.transitionControllerFactory;
    }

    @Override // com.android.compose.animation.ExpandableController
    public TransitionSource getTransitionSource() {
        return this.transitionDelegate.getSource$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore();
    }

    public final boolean isAnimating() {
        return ((Boolean) this.isAnimating$delegate.getValue()).booleanValue();
    }

    public final boolean isDialogShowing() {
        return ((Boolean) this.isDialogShowing$delegate.getValue()).booleanValue();
    }

    public final void onDispose() {
        this.transitionDelegate.disposeController();
    }

    @Override // com.android.compose.animation.ExpandableController
    public void setAnimatorState(TransitionAnimator.State state) {
        this.animatorState$delegate.setValue(state);
    }

    @Override // com.android.compose.animation.ExpandableController
    public void setBoundsInComposeViewRoot(Rect rect) {
        this.boundsInComposeViewRoot$delegate.setValue(rect);
    }

    @Override // com.android.compose.animation.ExpandableController
    public void setCurrentComposeViewInOverlay(View view) {
        this.currentComposeViewInOverlay$delegate.setValue(view);
    }

    @Override // com.android.compose.animation.ExpandableController
    public void setCurrentNodeInOverlay(DrawModifierNode drawModifierNode) {
        this.currentNodeInOverlay = drawModifierNode;
    }

    @Override // com.android.compose.animation.ExpandableController
    public void setDialogShowing(boolean z) {
        this.isDialogShowing$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.compose.animation.ExpandableController
    public void setOverlay(ViewGroupOverlay viewGroupOverlay) {
        this.overlay$delegate.setValue(viewGroupOverlay);
    }
}
