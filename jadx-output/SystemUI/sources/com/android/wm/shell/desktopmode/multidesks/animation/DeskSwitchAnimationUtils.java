package com.android.wm.shell.desktopmode.multidesks.animation;

import android.graphics.Rect;
import android.os.SystemProperties;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.Choreographer;
import android.view.SurfaceControl;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.desktopmode.multidesks.animation.DeskSwitchAnimationUtils;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DeskSwitchAnimationUtils {
    private static final boolean DEBUG_ANIMATION;
    private static final FloatPropertyCompat DESK_BOUNDS_FROM_X;
    private static final FloatPropertyCompat DESK_BOUNDS_TO_X;
    private static final PhysicsAnimator.SpringConfig FADE_IN_SPRING_CONFIG;
    private static final float FADE_IN_SPRING_DAMPING_RATIO;
    private static final float FADE_IN_SPRING_STIFFNESS;
    private static final float FADE_IN_START_FRACTION;
    private static final float FADE_IN_VISIBILITY_THRESHOLD;
    private static final PhysicsAnimator.SpringConfig FADE_OUT_SPRING_CONFIG;
    private static final float FADE_OUT_SPRING_DAMPING_RATIO;
    private static final float FADE_OUT_SPRING_STIFFNESS;
    private static final float FADE_OUT_START_FRACTION;
    private static final float FADE_OUT_VISIBILITY_THRESHOLD;
    public static final DeskSwitchAnimationUtils INSTANCE;
    public static final float LATERAL_MOTION_SCREEN_PCT = 0.25f;
    private static final PhysicsAnimator.SpringConfig LATERAL_MOVEMENT_SPRING_CONFIG;
    private static final float LATERAL_MOVEMENT_SPRING_DAMPING_RATIO;
    private static final float LATERAL_MOVEMENT_SPRING_STIFFNESS;
    public static final String SYSTEM_PROPERTIES_GROUP = "persist.wm.debug.desktop_transitions.desk_switch";
    private static final long WALLPAPER_TRANSLATION_DURATION;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeskAlphaProperty extends FloatPropertyCompat {
        private final SurfaceControl.Transaction tx;

        public DeskAlphaProperty(SurfaceControl.Transaction transaction) {
            super("DeskAlpha");
            this.tx = transaction;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(DeskOpacityChange deskOpacityChange) {
            if (deskOpacityChange != null) {
                return deskOpacityChange.getAlpha();
            }
            return 0.0f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(DeskOpacityChange deskOpacityChange, float f) {
            deskOpacityChange.setAlpha(f);
            Iterator<T> it = deskOpacityChange.getLeashes().iterator();
            while (it.hasNext()) {
                this.tx.setAlpha((SurfaceControl) it.next(), f);
            }
            this.tx.setFrameTimeline(Choreographer.getInstance().getVsyncId());
            this.tx.apply();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeskBoundsChange {
        private final Rect fromDeskBounds;
        private final Rect toDeskBounds;

        public DeskBoundsChange(Rect rect, Rect rect2) {
            this.fromDeskBounds = rect;
            this.toDeskBounds = rect2;
        }

        public final Rect getFromDeskBounds() {
            return this.fromDeskBounds;
        }

        public final Rect getToDeskBounds() {
            return this.toDeskBounds;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeskOpacityChange {
        private float alpha;
        private final List<SurfaceControl> leashes;

        public DeskOpacityChange(List<SurfaceControl> list, float f) {
            this.leashes = list;
            this.alpha = f;
        }

        public final float getAlpha() {
            return this.alpha;
        }

        public final List<SurfaceControl> getLeashes() {
            return this.leashes;
        }

        public final void setAlpha(float f) {
            this.alpha = f;
        }
    }

    static {
        DeskSwitchAnimationUtils deskSwitchAnimationUtils = new DeskSwitchAnimationUtils();
        INSTANCE = deskSwitchAnimationUtils;
        float fPropertyValue = deskSwitchAnimationUtils.propertyValue("lateral_stiffness", 1000.0f, 800.0f);
        LATERAL_MOVEMENT_SPRING_STIFFNESS = fPropertyValue;
        float fPropertyValue$default = propertyValue$default(deskSwitchAnimationUtils, "lateral_damping_ratio", 0.0f, 1.0f, 2, (Object) null);
        LATERAL_MOVEMENT_SPRING_DAMPING_RATIO = fPropertyValue$default;
        LATERAL_MOVEMENT_SPRING_CONFIG = new PhysicsAnimator.SpringConfig(fPropertyValue, fPropertyValue$default);
        float fPropertyValue2 = deskSwitchAnimationUtils.propertyValue("fade_out_stiffness", 1000.0f, 3800.0f);
        FADE_OUT_SPRING_STIFFNESS = fPropertyValue2;
        float fPropertyValue$default2 = propertyValue$default(deskSwitchAnimationUtils, "fade_out_damping_ratio", 0.0f, 1.0f, 2, (Object) null);
        FADE_OUT_SPRING_DAMPING_RATIO = fPropertyValue$default2;
        FADE_OUT_SPRING_CONFIG = new PhysicsAnimator.SpringConfig(fPropertyValue2, fPropertyValue$default2);
        FADE_OUT_START_FRACTION = propertyValue$default(deskSwitchAnimationUtils, "fade_out_start_fraction", 0.0f, 0.1f, 2, (Object) null);
        FADE_OUT_VISIBILITY_THRESHOLD = propertyValue$default(deskSwitchAnimationUtils, "fade_out_start_fraction", 0.0f, 0.1f, 2, (Object) null);
        float fPropertyValue3 = deskSwitchAnimationUtils.propertyValue("fade_in_stiffness", 1000.0f, 800.0f);
        FADE_IN_SPRING_STIFFNESS = fPropertyValue3;
        float fPropertyValue$default3 = propertyValue$default(deskSwitchAnimationUtils, "fade_in_damping_ratio", 0.0f, 1.0f, 2, (Object) null);
        FADE_IN_SPRING_DAMPING_RATIO = fPropertyValue$default3;
        FADE_IN_SPRING_CONFIG = new PhysicsAnimator.SpringConfig(fPropertyValue3, fPropertyValue$default3);
        FADE_IN_START_FRACTION = propertyValue$default(deskSwitchAnimationUtils, "fade_in_start_fraction", 0.0f, 0.4f, 2, (Object) null);
        FADE_IN_VISIBILITY_THRESHOLD = propertyValue$default(deskSwitchAnimationUtils, "fade_in_start_fraction", 0.0f, 0.1f, 2, (Object) null);
        WALLPAPER_TRANSLATION_DURATION = propertyValue$default(deskSwitchAnimationUtils, "wallpaper_translation_duration", 0L, 250L, 2, (Object) null);
        DEBUG_ANIMATION = SystemProperties.getBoolean("persist.wm.debug.desktop_transitions.desk_switch.debug_animation_steps", false);
        DESK_BOUNDS_FROM_X = new FloatPropertyCompat() { // from class: com.android.wm.shell.desktopmode.multidesks.animation.DeskSwitchAnimationUtils$DESK_BOUNDS_FROM_X$1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public float getValue(DeskSwitchAnimationUtils.DeskBoundsChange deskBoundsChange) {
                Rect fromDeskBounds;
                if (deskBoundsChange == null || (fromDeskBounds = deskBoundsChange.getFromDeskBounds()) == null) {
                    return -3.4028235E38f;
                }
                return fromDeskBounds.left;
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public void setValue(DeskSwitchAnimationUtils.DeskBoundsChange deskBoundsChange, float f) {
                deskBoundsChange.getFromDeskBounds().offsetTo((int) f, deskBoundsChange.getFromDeskBounds().top);
            }
        };
        DESK_BOUNDS_TO_X = new FloatPropertyCompat() { // from class: com.android.wm.shell.desktopmode.multidesks.animation.DeskSwitchAnimationUtils$DESK_BOUNDS_TO_X$1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public float getValue(DeskSwitchAnimationUtils.DeskBoundsChange deskBoundsChange) {
                Rect toDeskBounds;
                if (deskBoundsChange == null || (toDeskBounds = deskBoundsChange.getToDeskBounds()) == null) {
                    return -3.4028235E38f;
                }
                return toDeskBounds.left;
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public void setValue(DeskSwitchAnimationUtils.DeskBoundsChange deskBoundsChange, float f) {
                deskBoundsChange.getToDeskBounds().offsetTo((int) f, deskBoundsChange.getToDeskBounds().top);
            }
        };
    }

    private DeskSwitchAnimationUtils() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getSYSTEM_PROPERTIES_GROUP$annotations() {
    }

    public static /* synthetic */ long propertyValue$default(DeskSwitchAnimationUtils deskSwitchAnimationUtils, String str, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 1;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = 0;
        }
        return deskSwitchAnimationUtils.propertyValue(str, j3, j2);
    }

    public final boolean getDEBUG_ANIMATION() {
        return DEBUG_ANIMATION;
    }

    public final FloatPropertyCompat getDESK_BOUNDS_FROM_X() {
        return DESK_BOUNDS_FROM_X;
    }

    public final FloatPropertyCompat getDESK_BOUNDS_TO_X() {
        return DESK_BOUNDS_TO_X;
    }

    public final PhysicsAnimator.SpringConfig getFADE_IN_SPRING_CONFIG() {
        return FADE_IN_SPRING_CONFIG;
    }

    public final float getFADE_IN_START_FRACTION() {
        return FADE_IN_START_FRACTION;
    }

    public final float getFADE_IN_VISIBILITY_THRESHOLD() {
        return FADE_IN_VISIBILITY_THRESHOLD;
    }

    public final PhysicsAnimator.SpringConfig getFADE_OUT_SPRING_CONFIG() {
        return FADE_OUT_SPRING_CONFIG;
    }

    public final float getFADE_OUT_START_FRACTION() {
        return FADE_OUT_START_FRACTION;
    }

    public final float getFADE_OUT_VISIBILITY_THRESHOLD() {
        return FADE_OUT_VISIBILITY_THRESHOLD;
    }

    public final PhysicsAnimator.SpringConfig getLATERAL_MOVEMENT_SPRING_CONFIG() {
        return LATERAL_MOVEMENT_SPRING_CONFIG;
    }

    public final long getWALLPAPER_TRANSLATION_DURATION() {
        return WALLPAPER_TRANSLATION_DURATION;
    }

    @VisibleForTesting
    public final float propertyValue(String str, float f, float f2) {
        return SystemProperties.getInt(FileProvider$$ExternalSyntheticOutline0.m("persist.wm.debug.desktop_transitions.desk_switch.", str), (int) (f2 * f)) / f;
    }

    @VisibleForTesting
    public final long propertyValue(String str, long j, long j2) {
        return SystemProperties.getLong(FileProvider$$ExternalSyntheticOutline0.m("persist.wm.debug.desktop_transitions.desk_switch.", str), j2 * j) / j;
    }

    public static /* synthetic */ float propertyValue$default(DeskSwitchAnimationUtils deskSwitchAnimationUtils, String str, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 1.0f;
        }
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        return deskSwitchAnimationUtils.propertyValue(str, f, f2);
    }
}
