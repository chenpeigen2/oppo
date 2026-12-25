package com.android.systemui.unfold;

import com.android.keyguard.KeyguardUnfoldTransition;
import com.android.systemui.shade.NotificationPanelUnfoldAnimationController;
import com.android.systemui.unfold.util.NaturalRotationUnfoldProgressProvider;
import com.android.systemui.unfold.util.ScopedUnfoldTransitionProgressProvider;
import com.android.systemui.unfold.util.UnfoldKeyguardVisibilityManager;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SysUIUnfoldComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        SysUIUnfoldComponent create(UnfoldTransitionProgressProvider unfoldTransitionProgressProvider, NaturalRotationUnfoldProgressProvider naturalRotationUnfoldProgressProvider, ScopedUnfoldTransitionProgressProvider scopedUnfoldTransitionProgressProvider, UnfoldTransitionProgressProvider unfoldTransitionProgressProvider2);
    }

    FoldAodAnimationController getFoldAodAnimationController();

    Set<FullscreenLightRevealAnimation> getFullScreenLightRevealAnimations();

    KeyguardUnfoldTransition getKeyguardUnfoldTransition();

    NaturalRotationUnfoldProgressProvider getNaturalRotationUnfoldProgressProvider();

    NotificationPanelUnfoldAnimationController getNotificationPanelUnfoldAnimationController();

    UnfoldHapticsPlayer getUnfoldHapticsPlayer();

    UnfoldKeyguardVisibilityManager getUnfoldKeyguardVisibilityManager();

    UnfoldTransitionWallpaperController getUnfoldTransitionWallpaperController();
}
