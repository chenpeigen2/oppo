package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.InsetsSource;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.window.TransitionInfo;
import com.android.internal.policy.TransitionAnimation;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.shared.TransitionUtil;
import com.google.android.collect.Sets;
import com.oplus.content.OplusFeatureConfigManager;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class TransitionAnimationHelper {
    private static final boolean IS_LIGHT_OS = OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.lightos_disable_preload_splash");
    private static final Set<String> SETTINGS_ACTIVITIES = Sets.newHashSet(new String[]{"com.android.settings/com.oplus.settings.feature.homepage.OplusSettingsHomepageActivity", "com.android.settings/com.android.settings.Settings"});
    private static final String SET_IS_OPLUS_ANIM_RES = "setIsOplusAnimRes";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class RoundedContentPerDisplay implements DisplayInsetsController.OnInsetsChangedListener {
        final Rect mBounds = new Rect();

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void insetsChanged(InsetsState insetsState) {
            Insets insetsMax = Insets.NONE;
            for (int iSourceSize = insetsState.sourceSize() - 1; iSourceSize >= 0; iSourceSize--) {
                InsetsSource insetsSourceSourceAt = insetsState.sourceAt(iSourceSize);
                if (insetsSourceSourceAt.hasFlags(2)) {
                    Rect displayFrame = insetsState.getDisplayFrame();
                    insetsMax = Insets.max(insetsSourceSourceAt.calculateInsets(displayFrame, displayFrame, false), insetsMax);
                }
            }
            this.mBounds.set(insetsState.getDisplayFrame());
            this.mBounds.inset(insetsMax);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class RoundedContentTracker implements DisplayController.OnDisplaysChangedListener {
        final DisplayController mDisplayController;
        final DisplayInsetsController mDisplayInsetsController;
        final SparseArray<RoundedContentPerDisplay> mPerDisplay = new SparseArray<>();

        public RoundedContentTracker(DisplayController displayController, DisplayInsetsController displayInsetsController) {
            this.mDisplayController = displayController;
            this.mDisplayInsetsController = displayInsetsController;
        }

        public RoundedContentPerDisplay forDisplay(int i) {
            return this.mPerDisplay.get(i);
        }

        public void init() {
            this.mDisplayController.addDisplayWindowListener(this);
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public void onDisplayAdded(int i) {
            RoundedContentPerDisplay roundedContentPerDisplay = new RoundedContentPerDisplay();
            this.mDisplayInsetsController.addInsetsChangedListener(i, roundedContentPerDisplay);
            this.mPerDisplay.put(i, roundedContentPerDisplay);
            DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i);
            roundedContentPerDisplay.mBounds.set(0, 0, displayLayout.width(), displayLayout.height());
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public void onDisplayRemoved(int i) {
            RoundedContentPerDisplay roundedContentPerDisplay = (RoundedContentPerDisplay) this.mPerDisplay.removeReturnOld(i);
            if (roundedContentPerDisplay != null) {
                this.mDisplayInsetsController.removeInsetsChangedListener(i, roundedContentPerDisplay);
            }
        }
    }

    public static void addBackgroundToTransition(@NonNull SurfaceControl surfaceControl, int i, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
        if (i == 0) {
            return;
        }
        Color colorValueOf = Color.valueOf(i);
        float[] fArr = {colorValueOf.red(), colorValueOf.green(), colorValueOf.blue()};
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName("Animation Background").setParent(surfaceControl).setColorLayer().setOpaque(true).setCallsite("TransitionAnimationHelper.addBackgroundToTransition").build();
        transaction.setLayer(surfaceControlBuild, Integer.MIN_VALUE).setColor(surfaceControlBuild, fArr).show(surfaceControlBuild);
        transaction2.remove(surfaceControlBuild);
    }

    public static TransitionInfo.AnimationOptions.CustomActivityTransition getCustomActivityTransition(int i, TransitionInfo.AnimationOptions animationOptions) {
        boolean z;
        if (i == 4 || i == 5) {
            z = true;
        } else {
            if (i != 6 && i != 7) {
                return null;
            }
            z = false;
        }
        return animationOptions.getCustomActivityTransition(z);
    }

    public static int getTransitionBackgroundColorIfSet(@NonNull TransitionInfo.Change change, @NonNull Animation animation, int i) {
        if (animation.getShowBackdrop()) {
            if (animation.getBackdropColor() != 0) {
                return animation.getBackdropColor();
            }
            if (change.getBackgroundColor() != 0) {
                return change.getBackgroundColor();
            }
        }
        return i;
    }

    public static int getTransitionTypeFromInfo(@NonNull TransitionInfo transitionInfo) {
        int type = transitionInfo.getType();
        if ((type == 13 || type == 14) && !transitionInfo.getChanges().isEmpty()) {
            return TransitionUtil.isOpeningMode(((TransitionInfo.Change) transitionInfo.getChanges().get(0)).getMode()) ? 1 : 2;
        }
        if (type == 1) {
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                if ((change.getTaskInfo() == null && !change.hasFlags(32)) || TransitionUtil.isStationary(change)) {
                    if (change.getTaskInfo() == null || !change.hasFlags(65826)) {
                        if (change.getMode() == 1) {
                            return type;
                        }
                    }
                }
            }
            return 2;
        }
        return type;
    }

    public static boolean isCoveredByOpaqueFullscreenChange(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        boolean z;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            TransitionInfo.Change change2 = (TransitionInfo.Change) it.next();
            if (change2 == change) {
                return false;
            }
            if ((change2.getFlags() & 4) == 0 && change2.getTaskInfo() != null) {
                z = true;
                if (change2.getTaskInfo().getWindowingMode() == 1) {
                    break;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x010d  */
    @android.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.animation.Animation loadAttributeAnimation(int r18, @android.annotation.NonNull android.window.TransitionInfo r19, @android.annotation.NonNull android.window.TransitionInfo.Change r20, int r21, @android.annotation.NonNull com.android.internal.policy.TransitionAnimation r22, boolean r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.TransitionAnimationHelper.loadAttributeAnimation(int, android.window.TransitionInfo, android.window.TransitionInfo$Change, int, com.android.internal.policy.TransitionAnimation, boolean, boolean):android.view.animation.Animation");
    }

    public static Animation loadCustomActivityTransition(@NonNull TransitionInfo.AnimationOptions.CustomActivityTransition customActivityTransition, TransitionInfo.AnimationOptions animationOptions, boolean z, TransitionAnimation transitionAnimation) {
        Animation animationLoadAppTransitionAnimation = transitionAnimation.loadAppTransitionAnimation(animationOptions.getPackageName(), z ? customActivityTransition.getCustomEnterResId() : customActivityTransition.getCustomExitResId());
        if (animationLoadAppTransitionAnimation != null && customActivityTransition.getCustomBackgroundColor() != 0) {
            animationLoadAppTransitionAnimation.setBackdropColor(customActivityTransition.getCustomBackgroundColor());
        }
        return animationLoadAppTransitionAnimation;
    }

    @Nullable
    public static Animation loadAttributeAnimation(int i, @NonNull TransitionInfo transitionInfo, @NonNull TransitionInfo.Change change, int i2, @NonNull TransitionAnimation transitionAnimation, boolean z) {
        return loadAttributeAnimation(i, transitionInfo, change, i2, transitionAnimation, z, false);
    }
}
