package com.android.systemui.statusbar.ui.binder;

import android.view.View;
import androidx.core.animation.Animator;
import com.android.systemui.statusbar.phone.fragment.StatusBarSystemEventDefaultAnimator;
import com.android.systemui.statusbar.pipeline.shared.ui.model.SystemInfoCombinedVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel;
import com.android.systemui.statusbar.ui.viewmodel.KeyguardStatusBarViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class KeyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardStatusBarViewModel f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ Ref$ObjectRef f$2;
    public /* synthetic */ Ref$ObjectRef f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r10v3, types: [T, androidx.core.animation.Animator] */
    /* JADX WARN: Type inference failed for: r10v5, types: [T, androidx.core.animation.Animator] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Animator animator;
        KeyguardStatusBarViewModel keyguardStatusBarViewModel = this.f$0;
        View view = this.f$1;
        Ref$ObjectRef ref$ObjectRef = this.f$2;
        Ref$ObjectRef ref$ObjectRef2 = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        SystemInfoCombinedVisibilityModel systemInfoCombinedVis = keyguardStatusBarViewModel.getSystemInfoCombinedVis();
        VisibilityModel visibilityModelComponent1 = systemInfoCombinedVis.component1();
        ?? Component2 = systemInfoCombinedVis.component2();
        view.setVisibility(visibilityModelComponent1.getVisibility());
        if (Component2 != ref$ObjectRef.element && (animator = (Animator) ref$ObjectRef2.element) != null) {
            animator.cancel();
        }
        KeyguardStatusBarViewBinder.INSTANCE.getClass();
        int iOrdinal = Component2.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
            int iOrdinal2 = Component2.ordinal();
            if (iOrdinal2 == 2) {
                StatusBarSystemEventDefaultAnimator.Companion companion = StatusBarSystemEventDefaultAnimator.Companion;
                KeyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda1 keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda1 = new KeyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda1(0);
                keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda1.f$0 = view;
                VarHandle.storeStoreFence();
                KeyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda1 keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda12 = new KeyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda1(1);
                keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda12.f$0 = view;
                VarHandle.storeStoreFence();
                ?? defaultStatusBarAnimationForChipEnter = companion.getDefaultStatusBarAnimationForChipEnter(i, keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda1, keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda12);
                defaultStatusBarAnimationForChipEnter.start();
                ref$ObjectRef2.element = defaultStatusBarAnimationForChipEnter;
            } else if (iOrdinal2 == 3) {
                view.setAlpha(0.0f);
                ref$ObjectRef2.element = null;
            } else if (iOrdinal2 == 4) {
                StatusBarSystemEventDefaultAnimator.Companion companion2 = StatusBarSystemEventDefaultAnimator.Companion;
                KeyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda1 keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda13 = new KeyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda1(2);
                keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda13.f$0 = view;
                VarHandle.storeStoreFence();
                KeyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda1 keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda14 = new KeyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda1(3);
                keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda14.f$0 = view;
                VarHandle.storeStoreFence();
                ?? defaultStatusBarAnimationForChipExit = companion2.getDefaultStatusBarAnimationForChipExit(i2, keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda13, keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda14);
                defaultStatusBarAnimationForChipExit.start();
                ref$ObjectRef2.element = defaultStatusBarAnimationForChipExit;
            }
        } else {
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
        }
        ref$ObjectRef.element = Component2;
        return Unit.INSTANCE;
    }
}
