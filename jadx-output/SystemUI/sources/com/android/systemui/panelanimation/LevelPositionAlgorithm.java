package com.android.systemui.panelanimation;

import android.view.View;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.policy.CallbackController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class LevelPositionAlgorithm {
    public static final Companion Companion = new Companion();
    private final LevelPosition reboundAnimation;
    private final LevelPosition separatePanelAnimation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface LevelPositionAnimationListener {
        void onAnimationEnd();
    }

    public LevelPositionAlgorithm() {
        LevelPosition.EMPTY empty = LevelPosition.EMPTY.INSTANCE;
        this.reboundAnimation = empty;
        this.separatePanelAnimation = empty;
    }

    public abstract float getFirstViewMoveDistance();

    public abstract int getIndex(int i, int i2);

    public float getPaddingWithIndex(int i, int i2, View view) {
        return 0.0f;
    }

    public LevelPosition getReboundAnimation() {
        return this.reboundAnimation;
    }

    public float getScrollHeight() {
        return 0.0f;
    }

    public LevelPosition getSeparatePanelAnimation() {
        return this.separatePanelAnimation;
    }

    public void initAlgorithm(float f, int i, NotificationStackScrollLayout notificationStackScrollLayout) {
    }

    public abstract boolean isInPanelAnimation();

    public abstract void releaseAlgorithm(float f);

    public abstract void updateFraction(float f, boolean z, boolean z2);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface LevelPosition extends CallbackController {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class EMPTY implements LevelPosition {
            public static final EMPTY INSTANCE = new EMPTY();

            @Override // com.android.systemui.statusbar.policy.CallbackController
            public void addCallback(LevelPositionAnimationListener levelPositionAnimationListener) {
            }

            @Override // com.android.systemui.statusbar.policy.CallbackController
            public void removeCallback(LevelPositionAnimationListener levelPositionAnimationListener) {
            }
        }
    }
}
