package com.android.systemui.statusbar.phone;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.unfold.FoldAodAnimationController;
import com.android.systemui.unfold.SysUIUnfoldComponent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ScreenOffAnimationController implements WakefulnessLifecycle.Observer {
    private final List<ScreenOffAnimation> animations;
    private final FoldAodAnimationController foldToAodAnimation;
    private final WakefulnessLifecycle wakefulnessLifecycle;

    public ScreenOffAnimationController(Optional<SysUIUnfoldComponent> optional, UnlockedScreenOffAnimationController unlockedScreenOffAnimationController, WakefulnessLifecycle wakefulnessLifecycle) {
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        SysUIUnfoldComponent sysUIUnfoldComponentOrElse = optional.orElse(null);
        FoldAodAnimationController foldAodAnimationController = sysUIUnfoldComponentOrElse != null ? sysUIUnfoldComponentOrElse.getFoldAodAnimationController() : null;
        this.foldToAodAnimation = foldAodAnimationController;
        this.animations = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new ScreenOffAnimation[]{foldAodAnimationController, unlockedScreenOffAnimationController});
    }

    public final boolean allowWakeUpIfDozing() {
        List<ScreenOffAnimation> list = this.animations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ScreenOffAnimation) it.next()).isAnimationPlaying()) {
                return false;
            }
        }
        return true;
    }

    public final void initialize(CentralSurfaces centralSurfaces, ShadeViewController shadeViewController, LightRevealScrim lightRevealScrim) {
        Iterator<T> it = this.animations.iterator();
        while (it.hasNext()) {
            ((ScreenOffAnimation) it.next()).initialize(centralSurfaces, shadeViewController, lightRevealScrim);
        }
        this.wakefulnessLifecycle.mObservers.add(this);
    }

    public final boolean isKeyguardHideDelayed() {
        List<ScreenOffAnimation> list = this.animations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ScreenOffAnimation) it.next()).isKeyguardHideDelayed()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isKeyguardShowDelayed() {
        List<ScreenOffAnimation> list = this.animations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ScreenOffAnimation) it.next()).isKeyguardShowDelayed()) {
                return true;
            }
        }
        return false;
    }

    public final void onAlwaysOnChanged(boolean z) {
        Iterator<T> it = this.animations.iterator();
        while (it.hasNext()) {
            ((ScreenOffAnimation) it.next()).onAlwaysOnChanged(z);
        }
    }

    public final void onScrimOpaqueChanged(boolean z) {
        Iterator<T> it = this.animations.iterator();
        while (it.hasNext()) {
            ((ScreenOffAnimation) it.next()).onScrimOpaqueChanged(z);
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        Iterator<T> it = this.animations.iterator();
        while (it.hasNext() && !((ScreenOffAnimation) it.next()).startAnimation()) {
        }
    }

    public final boolean overrideNotificationsFullyDozingOnKeyguard() {
        List<ScreenOffAnimation> list = this.animations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ScreenOffAnimation) it.next()).overrideNotificationsDozeAmount()) {
                return true;
            }
        }
        return false;
    }

    public final boolean shouldAnimateDozingChange() {
        List<ScreenOffAnimation> list = this.animations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((ScreenOffAnimation) it.next()).shouldAnimateDozingChange()) {
                return false;
            }
        }
        return true;
    }

    public final boolean shouldClampDozeScreenBrightness() {
        List<ScreenOffAnimation> list = this.animations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ScreenOffAnimation) it.next()).shouldPlayAnimation()) {
                return true;
            }
        }
        return false;
    }

    public final boolean shouldDelayDisplayDozeTransition() {
        List<ScreenOffAnimation> list = this.animations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ScreenOffAnimation) it.next()).shouldDelayDisplayDozeTransition()) {
                return true;
            }
        }
        return false;
    }

    public final boolean shouldDelayKeyguardShow() {
        List<ScreenOffAnimation> list = this.animations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ScreenOffAnimation) it.next()).shouldDelayKeyguardShow()) {
                return true;
            }
        }
        return false;
    }

    public final boolean shouldExpandNotifications() {
        List<ScreenOffAnimation> list = this.animations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ScreenOffAnimation) it.next()).isAnimationPlaying()) {
                return true;
            }
        }
        return false;
    }

    public final boolean shouldHideLightRevealScrimOnWakeUp() {
        List<ScreenOffAnimation> list = this.animations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ScreenOffAnimation) it.next()).shouldHideScrimOnWakeUp()) {
                return true;
            }
        }
        return false;
    }

    public final boolean shouldIgnoreKeyguardTouches() {
        List<ScreenOffAnimation> list = this.animations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ScreenOffAnimation) it.next()).isAnimationPlaying()) {
                return true;
            }
        }
        return false;
    }

    public final boolean shouldShowAodIconsWhenShade() {
        List<ScreenOffAnimation> list = this.animations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ScreenOffAnimation) it.next()).shouldShowAodIconsWhenShade()) {
                return true;
            }
        }
        return false;
    }

    public final boolean shouldShowLightRevealScrim() {
        List<ScreenOffAnimation> list = this.animations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ScreenOffAnimation) it.next()).shouldPlayAnimation()) {
                return true;
            }
        }
        return false;
    }
}
