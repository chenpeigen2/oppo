package com.android.keyguard;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.keyguard.ui.view.KeyguardRootView;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shared.animation.UnfoldConstantTranslateAnimator;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyguardUnfoldTransition {
    private final Context context;
    private final Function0 filterKeyguard;
    private final Function0 filterKeyguardAndSplitShadeOnly;
    private final KeyguardRootView keyguardRootView;
    private final NotificationShadeWindowView shadeWindowView;
    private final Lazy shortcutButtonsAnimator$delegate;
    public boolean statusViewCentered;
    private final Lazy translateAnimator$delegate;

    public static UnfoldConstantTranslateAnimator $r8$lambda$WQqVaDetX1WLDzwwlpPR2BpFQ78(KeyguardUnfoldTransition keyguardUnfoldTransition, UnfoldTransitionProgressProvider unfoldTransitionProgressProvider) {
        KeyguardUnfoldTransition$$ExternalSyntheticLambda4 keyguardUnfoldTransition$$ExternalSyntheticLambda4 = new KeyguardUnfoldTransition$$ExternalSyntheticLambda4();
        UnfoldConstantTranslateAnimator.Direction direction = UnfoldConstantTranslateAnimator.Direction.START;
        Set of = SetsKt__SetsKt.setOf((Object[]) new UnfoldConstantTranslateAnimator.ViewIdToTranslate[]{new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.date_smartspace_view, direction, keyguardUnfoldTransition.filterKeyguard, keyguardUnfoldTransition$$ExternalSyntheticLambda4), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.bc_smartspace_view, direction, keyguardUnfoldTransition.filterKeyguard, keyguardUnfoldTransition$$ExternalSyntheticLambda4), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.weather_smartspace_view, direction, keyguardUnfoldTransition.filterKeyguard, keyguardUnfoldTransition$$ExternalSyntheticLambda4)});
        ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
        return new UnfoldConstantTranslateAnimator(SetsKt___SetsKt.plus(SetsKt__SetsKt.setOf((Object[]) new UnfoldConstantTranslateAnimator.ViewIdToTranslate[]{new UnfoldConstantTranslateAnimator.ViewIdToTranslate(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), direction, keyguardUnfoldTransition.filterKeyguardAndSplitShadeOnly), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), direction, keyguardUnfoldTransition.filterKeyguard), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.notification_stack_scroller, UnfoldConstantTranslateAnimator.Direction.END, keyguardUnfoldTransition.filterKeyguardAndSplitShadeOnly)}), (Iterable) of), unfoldTransitionProgressProvider);
    }

    /* renamed from: $r8$lambda$oCFUYjMZ-wpltaOr-1d0r8EOdPc, reason: not valid java name */
    public static UnfoldConstantTranslateAnimator m5129$r8$lambda$oCFUYjMZwpltaOr1d0r8EOdPc(KeyguardUnfoldTransition keyguardUnfoldTransition, UnfoldTransitionProgressProvider unfoldTransitionProgressProvider) {
        return new UnfoldConstantTranslateAnimator(SetsKt__SetsKt.setOf((Object[]) new UnfoldConstantTranslateAnimator.ViewIdToTranslate[]{new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.start_button, UnfoldConstantTranslateAnimator.Direction.START, keyguardUnfoldTransition.filterKeyguard), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.end_button, UnfoldConstantTranslateAnimator.Direction.END, keyguardUnfoldTransition.filterKeyguard)}), unfoldTransitionProgressProvider);
    }

    public KeyguardUnfoldTransition(Context context, KeyguardRootView keyguardRootView, NotificationShadeWindowView notificationShadeWindowView, StatusBarStateController statusBarStateController, UnfoldTransitionProgressProvider unfoldTransitionProgressProvider) {
        this.context = context;
        this.keyguardRootView = keyguardRootView;
        this.shadeWindowView = notificationShadeWindowView;
        KeyguardUnfoldTransition$$ExternalSyntheticLambda2 keyguardUnfoldTransition$$ExternalSyntheticLambda2 = new KeyguardUnfoldTransition$$ExternalSyntheticLambda2(2);
        keyguardUnfoldTransition$$ExternalSyntheticLambda2.f$1 = statusBarStateController;
        keyguardUnfoldTransition$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.filterKeyguardAndSplitShadeOnly = keyguardUnfoldTransition$$ExternalSyntheticLambda2;
        KeyguardUnfoldTransition$$ExternalSyntheticLambda1 keyguardUnfoldTransition$$ExternalSyntheticLambda1 = new KeyguardUnfoldTransition$$ExternalSyntheticLambda1();
        keyguardUnfoldTransition$$ExternalSyntheticLambda1.f$0 = statusBarStateController;
        VarHandle.storeStoreFence();
        this.filterKeyguard = keyguardUnfoldTransition$$ExternalSyntheticLambda1;
        KeyguardUnfoldTransition$$ExternalSyntheticLambda2 keyguardUnfoldTransition$$ExternalSyntheticLambda22 = new KeyguardUnfoldTransition$$ExternalSyntheticLambda2(0);
        keyguardUnfoldTransition$$ExternalSyntheticLambda22.f$0 = this;
        keyguardUnfoldTransition$$ExternalSyntheticLambda22.f$1 = unfoldTransitionProgressProvider;
        VarHandle.storeStoreFence();
        this.translateAnimator$delegate = LazyKt__LazyJVMKt.lazy(keyguardUnfoldTransition$$ExternalSyntheticLambda22);
        KeyguardUnfoldTransition$$ExternalSyntheticLambda2 keyguardUnfoldTransition$$ExternalSyntheticLambda23 = new KeyguardUnfoldTransition$$ExternalSyntheticLambda2(1);
        keyguardUnfoldTransition$$ExternalSyntheticLambda23.f$0 = this;
        keyguardUnfoldTransition$$ExternalSyntheticLambda23.f$1 = unfoldTransitionProgressProvider;
        VarHandle.storeStoreFence();
        this.shortcutButtonsAnimator$delegate = LazyKt__LazyJVMKt.lazy(keyguardUnfoldTransition$$ExternalSyntheticLambda23);
    }

    private final UnfoldConstantTranslateAnimator getShortcutButtonsAnimator() {
        return (UnfoldConstantTranslateAnimator) this.shortcutButtonsAnimator$delegate.getValue();
    }

    private final UnfoldConstantTranslateAnimator getTranslateAnimator() {
        return (UnfoldConstantTranslateAnimator) this.translateAnimator$delegate.getValue();
    }

    public final boolean getStatusViewCentered() {
        return this.statusViewCentered;
    }

    public final void setStatusViewCentered(boolean z) {
        this.statusViewCentered = z;
    }

    public final void setup() {
        float dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_unfold_translation_x);
        getTranslateAnimator().init(this.shadeWindowView, dimensionPixelSize);
        getShortcutButtonsAnimator().init(this.keyguardRootView, dimensionPixelSize);
    }
}
