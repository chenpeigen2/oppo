package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.ShadeFoldAnimator;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ToAodFoldTransitionInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG;
    private final ShadeFoldAnimator foldAnimator;
    private final KeyguardClockInteractor keyguardClockInteractor;
    private NotificationPanelViewController.ShadeFoldAnimatorImpl parentAnimator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(ToAodFoldTransitionInteractor.class).getSimpleName();
        simpleName.getClass();
        TAG = simpleName;
    }

    public ToAodFoldTransitionInteractor(KeyguardClockInteractor keyguardClockInteractor) {
        this.keyguardClockInteractor = keyguardClockInteractor;
        ToAodFoldTransitionInteractor$foldAnimator$1 toAodFoldTransitionInteractor$foldAnimator$1 = new ToAodFoldTransitionInteractor$foldAnimator$1();
        toAodFoldTransitionInteractor$foldAnimator$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.foldAnimator = toAodFoldTransitionInteractor$foldAnimator$1;
    }

    public final ShadeFoldAnimator getFoldAnimator() {
        return this.foldAnimator;
    }

    public final void initialize(ShadeFoldAnimator shadeFoldAnimator) {
        this.parentAnimator = shadeFoldAnimator instanceof NotificationPanelViewController.ShadeFoldAnimatorImpl ? (NotificationPanelViewController.ShadeFoldAnimatorImpl) shadeFoldAnimator : null;
    }
}
