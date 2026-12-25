package com.android.systemui.animation;

import android.content.ComponentName;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class Expandable {
    public static final Companion Companion = new Companion();
    public boolean isSourceVisible;
    private View sourceView;
    private final Set<TransitionSource> transitionSources;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Expandable fromView(View view) {
            Expandable expandable = new Expandable(TransitionSource.Companion.fromView(view));
            expandable.sourceView = view;
            return expandable;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.Expandable$addSource$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Expandable.access$updateSourceVisibility((Expandable) this.receiver, ((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.Expandable$dialogTransitionController$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class C11931 implements DialogTransitionAnimator.Controller {
        public /* synthetic */ DialogTransitionAnimator.Controller $$delegate_0;
        public /* synthetic */ Expandable this$0;

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final TransitionAnimator.Controller createExitController() {
            return this.$$delegate_0.createExitController();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final TransitionAnimator.Controller createTransitionController() {
            return this.$$delegate_0.createTransitionController();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public DialogCuj getCuj() {
            return this.$$delegate_0.getCuj();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public Object getDialogIdentity() {
            return this.this$0;
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public ViewRootImpl getViewRoot() {
            return this.$$delegate_0.getViewRoot();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final InteractionJankMonitor.Configuration.Builder jankConfigurationBuilder() {
            return this.$$delegate_0.jankConfigurationBuilder();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final void onExitAnimationCancelled() {
            this.$$delegate_0.onExitAnimationCancelled();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final boolean shouldAnimateExit() {
            return this.$$delegate_0.shouldAnimateExit();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final void startDrawingInOverlayOf(ViewGroup viewGroup) {
            this.$$delegate_0.startDrawingInOverlayOf(viewGroup);
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final void stopDrawingInOverlay() {
            this.$$delegate_0.stopDrawingInOverlay();
        }
    }

    public Expandable(Set<TransitionSource> set) {
        this.transitionSources = set;
        this.isSourceVisible = true;
    }

    public static final void access$updateSourceVisibility(Expandable expandable, boolean z) {
        expandable.isSourceVisible = z;
        Iterator<T> it = expandable.transitionSources.iterator();
        while (it.hasNext()) {
            ((TransitionSource) it.next()).setSourceVisible(z);
        }
    }

    public static final Expandable fromView(View view) {
        return Companion.fromView(view);
    }

    public final ActivityTransitionAnimator.Controller activityTransitionController(Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num2, boolean z) {
        TransitionSource transitionSource = (TransitionSource) CollectionsKt___CollectionsKt.firstOrNull(this.transitionSources);
        TransitionAnimator.Companion.getClass();
        if (transitionSource != null) {
            return transitionSource.activityTransitionController(num, transitionCookie, componentName, num2, z);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("No TransitionSource found with dynamicTargetResolution flag disabled");
        return null;
    }

    public final void addSource(TransitionSource transitionSource) {
        transitionSource.setSourceVisible(this.isSourceVisible);
        transitionSource.setOnSourceVisibilityChanged(new AnonymousClass1(1, this, Expandable.class, "updateSourceVisibility", "updateSourceVisibility(Z)V", 0));
        this.transitionSources.add(transitionSource);
    }

    public final DialogTransitionAnimator.Controller dialogTransitionController(DialogCuj dialogCuj) {
        TransitionSource transitionSource = (TransitionSource) CollectionsKt___CollectionsKt.firstOrNull(this.transitionSources);
        TransitionAnimator.Companion.getClass();
        if (transitionSource == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("No TransitionSource found with dynamicTargetResolution flag disabled");
            return null;
        }
        DialogTransitionAnimator.Controller controllerDialogTransitionController = transitionSource.dialogTransitionController(dialogCuj);
        if (controllerDialogTransitionController == null) {
            return null;
        }
        C11931 c11931 = new C11931();
        c11931.this$0 = this;
        c11931.$$delegate_0 = controllerDialogTransitionController;
        VarHandle.storeStoreFence();
        return c11931;
    }

    public final Set<TransitionSource> getTransitionSources() {
        return this.transitionSources;
    }

    public final View getView() {
        return this.sourceView;
    }

    public final void removeSource(TransitionSource transitionSource) {
        this.transitionSources.remove(transitionSource);
    }

    public /* synthetic */ Expandable() {
        this(new LinkedHashSet());
    }

    public Expandable(TransitionSource transitionSource) {
        this();
        this.transitionSources.add(transitionSource);
    }

    public final ActivityTransitionAnimator.Controller activityTransitionController(Integer num) {
        return activityTransitionController(num, null, null, null, true);
    }
}
