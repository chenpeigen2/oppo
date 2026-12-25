package com.android.systemui.shade;

import android.content.Context;
import android.view.ViewGroup;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shared.animation.UnfoldConstantTranslateAnimator;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.unfold.util.NaturalRotationUnfoldProgressProvider;
import com.android.systemui.unfold.util.ScopedUnfoldTransitionProgressProvider;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationPanelUnfoldAnimationController {
    private final CoroutineScope backgroundScope;
    private final Context context;
    private final Function0 filterShade;
    private final UnfoldTransitionProgressProvider progressProvider;
    private final Lazy scopedProgressProvider$delegate;
    private final dagger.Lazy shadeDisplaysInteractor;
    private final Lazy translateAnimator$delegate;
    private final Lazy translateAnimatorStatusBar$delegate;

    public static UnfoldConstantTranslateAnimator $r8$lambda$Enz9Zpn2LoxUJVEs8FrQSvDW5hE(NotificationPanelUnfoldAnimationController notificationPanelUnfoldAnimationController) {
        UnfoldConstantTranslateAnimator.Direction direction = UnfoldConstantTranslateAnimator.Direction.END;
        UnfoldConstantTranslateAnimator.ViewIdToTranslate viewIdToTranslate = new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.shade_header_system_icons, direction, notificationPanelUnfoldAnimationController.filterShade);
        UnfoldConstantTranslateAnimator.ViewIdToTranslate viewIdToTranslate2 = new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.privacy_container, direction, notificationPanelUnfoldAnimationController.filterShade);
        UnfoldConstantTranslateAnimator.ViewIdToTranslate viewIdToTranslate3 = new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.carrier_group, direction, notificationPanelUnfoldAnimationController.filterShade);
        UnfoldConstantTranslateAnimator.Direction direction2 = UnfoldConstantTranslateAnimator.Direction.START;
        return new UnfoldConstantTranslateAnimator(SetsKt__SetsKt.setOf((Object[]) new UnfoldConstantTranslateAnimator.ViewIdToTranslate[]{viewIdToTranslate, viewIdToTranslate2, viewIdToTranslate3, new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.clock, direction2, notificationPanelUnfoldAnimationController.filterShade), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.date, direction2, notificationPanelUnfoldAnimationController.filterShade)}), notificationPanelUnfoldAnimationController.progressProvider);
    }

    public static UnfoldConstantTranslateAnimator $r8$lambda$T3JNlwT6RQPuXnqTvvyt0gpwWgQ(NotificationPanelUnfoldAnimationController notificationPanelUnfoldAnimationController) {
        UnfoldConstantTranslateAnimator.Direction direction = UnfoldConstantTranslateAnimator.Direction.START;
        return new UnfoldConstantTranslateAnimator(SetsKt__SetsKt.setOf((Object[]) new UnfoldConstantTranslateAnimator.ViewIdToTranslate[]{new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.quick_settings_panel, direction, notificationPanelUnfoldAnimationController.filterShade), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.qs_footer_actions, direction, notificationPanelUnfoldAnimationController.filterShade), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.notification_stack_scroller, UnfoldConstantTranslateAnimator.Direction.END, notificationPanelUnfoldAnimationController.filterShade)}), notificationPanelUnfoldAnimationController.progressProvider);
    }

    public NotificationPanelUnfoldAnimationController(Context context, StatusBarStateController statusBarStateController, NaturalRotationUnfoldProgressProvider naturalRotationUnfoldProgressProvider, dagger.Lazy lazy, CoroutineScope coroutineScope) {
        this.context = context;
        this.shadeDisplaysInteractor = lazy;
        this.backgroundScope = coroutineScope;
        int i = 0;
        NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0 notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0 = new NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0(i);
        notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0.f$0 = naturalRotationUnfoldProgressProvider;
        VarHandle.storeStoreFence();
        this.scopedProgressProvider$delegate = LazyKt__LazyJVMKt.lazy(notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0);
        this.progressProvider = getScopedProgressProvider();
        int i2 = 1;
        NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0 notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda02 = new NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0(i2);
        notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda02.f$0 = statusBarStateController;
        VarHandle.storeStoreFence();
        this.filterShade = notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda02;
        NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda2 notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda2 = new NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda2(i);
        notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.translateAnimator$delegate = LazyKt__LazyJVMKt.lazy(notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda2);
        NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda2 notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda22 = new NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda2(i2);
        notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.translateAnimatorStatusBar$delegate = LazyKt__LazyJVMKt.lazy(notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda22);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScopedUnfoldTransitionProgressProvider getScopedProgressProvider() {
        return (ScopedUnfoldTransitionProgressProvider) this.scopedProgressProvider$delegate.getValue();
    }

    private final UnfoldConstantTranslateAnimator getTranslateAnimator() {
        return (UnfoldConstantTranslateAnimator) this.translateAnimator$delegate.getValue();
    }

    private final UnfoldConstantTranslateAnimator getTranslateAnimatorStatusBar() {
        return (UnfoldConstantTranslateAnimator) this.translateAnimatorStatusBar$delegate.getValue();
    }

    public final void setup(ViewGroup viewGroup) {
        float dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.notification_side_paddings_single);
        getTranslateAnimator().init(viewGroup, dimensionPixelSize);
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.split_shade_status_bar);
        if (viewGroup2 != null) {
            getTranslateAnimatorStatusBar().init(viewGroup2, dimensionPixelSize);
        }
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, "NotificationPanelUnfoldAnimationController", null, null, new NotificationPanelUnfoldAnimationController$listenForShadeDisplayChanges$1(this, null), 6);
    }
}
