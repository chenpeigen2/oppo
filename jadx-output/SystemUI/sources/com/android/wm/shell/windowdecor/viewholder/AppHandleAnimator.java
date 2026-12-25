package com.android.wm.shell.windowdecor.viewholder;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.SystemProperties;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageButton;
import android.window.DesktopExperienceFlags;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.HexExtensionsKt;
import kotlin.text.HexFormat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppHandleAnimator {
    private static final long HANDLE_ANIMATION_DURATION = 100;
    private ObjectAnimator animator;
    private final ImageButton captionHandle;
    private final ColorAnimator colorAnimator;
    private final VisibilityAnimator visibilityAnimator;
    public static final Companion Companion = new Companion(null);
    private static final boolean DEBUG_ANIMATOR_STEPS = SystemProperties.getBoolean("persist.wm.debug.window_decoration_app_handle_visibility_anim_debug_steps", false);
    private static final long APP_HANDLE_ALPHA_FADE_IN_ANIMATION_DURATION_MS = SystemProperties.getLong("persist.wm.debug.window_decoration_app_handle_fade_in_duration_ms", 275);
    private static final long APP_HANDLE_ALPHA_FADE_OUT_ANIMATION_DURATION_MS = SystemProperties.getLong("persist.wm.debug.window_decoration_app_handle_fade_out_duration_ms", 340);
    private static final long APP_HANDLE_COLOR_ANIMATION_DURATION_MS = SystemProperties.getLong("persist.wm.debug.window_decoration_app_handle_color_duration_ms", 275);
    private static final PathInterpolator APP_HANDLE_FADE_ANIMATION_INTERPOLATOR = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
    private static final Interpolator HANDLE_ANIMATION_INTERPOLATOR = Interpolators.FAST_OUT_SLOW_IN;

    public AppHandleAnimator(View view, ImageButton imageButton) {
        this.captionHandle = imageButton;
        this.visibilityAnimator = new VisibilityAnimator(view);
        this.colorAnimator = new ColorAnimator(imageButton);
    }

    private final void cancelCaptionHandleAlphaAnimation() {
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.animator;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        this.animator = null;
    }

    public final void animateCaptionHandleAlpha(float f, float f2) {
        if (DesktopExperienceFlags.ENABLE_DRAWING_APP_HANDLE.isTrue()) {
            return;
        }
        cancelCaptionHandleAlphaAnimation();
        this.visibilityAnimator.cancel();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.captionHandle, (Property<ImageButton, Float>) View.ALPHA, f, f2);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setInterpolator(HANDLE_ANIMATION_INTERPOLATOR);
        objectAnimatorOfFloat.start();
        this.animator = objectAnimatorOfFloat;
    }

    public final void animateColorChange(int i) {
        this.colorAnimator.animate(i);
    }

    public final void animateVisibilityChange(boolean z) {
        cancelCaptionHandleAlphaAnimation();
        this.visibilityAnimator.animate(z);
    }

    public final void cancel() {
        this.visibilityAnimator.cancel();
        this.colorAnimator.cancel();
        cancelCaptionHandleAlphaAnimation();
    }

    @VisibleForTesting
    public final ValueAnimator getAnimator() {
        return this.visibilityAnimator.getAnimator();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ColorAnimator {
        public static final Companion Companion = new Companion(null);
        private static final String TAG = "AppHandleColorAnimator";
        private ValueAnimator currentAnimator;
        private Integer currentTarget;
        private final ImageButton targetView;

        public ColorAnimator(ImageButton imageButton) {
            this.targetView = imageButton;
        }

        private final Integer getCurrentColor() {
            ColorStateList imageTintList = this.targetView.getImageTintList();
            if (imageTintList != null) {
                return Integer.valueOf(imageTintList.getDefaultColor());
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void logD(String str, Object... objArr) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
            ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }

        private final ValueAnimator newAnimator(int i, int i2) {
            ValueAnimator duration = ValueAnimator.ofArgb(i, i2).setDuration(AppHandleAnimator.APP_HANDLE_COLOR_ANIMATION_DURATION_MS);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleAnimator$ColorAnimator$newAnimator$1$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.this$0.targetView.setImageTintList(ColorStateList.valueOf(((Integer) valueAnimator.getAnimatedValue()).intValue()));
                    if (AppHandleAnimator.DEBUG_ANIMATOR_STEPS) {
                        this.this$0.logD("update: animator=ValueAnimator@%s f=%f color=%s", HexExtensionsKt.toHexString(valueAnimator.hashCode(), HexFormat.Companion.getDefault()), Float.valueOf(valueAnimator.getAnimatedFraction()), this.this$0.toArgbString(((Integer) valueAnimator.getAnimatedValue()).intValue()));
                    }
                }
            });
            duration.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleAnimator$ColorAnimator$newAnimator$lambda$3$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (AppHandleAnimator.DEBUG_ANIMATOR_STEPS) {
                        this.this$0.logD("end: animator=ValueAnimator@%s", HexExtensionsKt.toHexString(animator.hashCode(), HexFormat.Companion.getDefault()));
                    }
                    this.this$0.reset();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
            return duration;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void reset() {
            this.currentAnimator = null;
            this.currentTarget = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String toArgbString(int i) {
            return String.format("#%02X%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf(Color.alpha(i)), Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i))}, 4));
        }

        public final void animate(int i) {
            Integer num = this.currentTarget;
            if (num != null && i == num.intValue()) {
                logD("skipping animation, already animating to target", new Object[0]);
                return;
            }
            if (num != null) {
                logD("was animating to other target, cancelling first", new Object[0]);
                ValueAnimator valueAnimator = this.currentAnimator;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    valueAnimator.cancel();
                }
                this.currentAnimator = null;
            }
            Integer currentColor = getCurrentColor();
            if (currentColor != null && currentColor.intValue() == i) {
                logD("skipping animation, already at target", new Object[0]);
                return;
            }
            if (currentColor == null) {
                logD("skipping animation, no current color to animate from", new Object[0]);
                this.targetView.setImageTintList(ColorStateList.valueOf(i));
                return;
            }
            logD("animate from=%s to=%s", toArgbString(currentColor.intValue()), toArgbString(i));
            ValueAnimator valueAnimatorNewAnimator = newAnimator(currentColor.intValue(), i);
            valueAnimatorNewAnimator.start();
            this.currentAnimator = valueAnimatorNewAnimator;
            this.currentTarget = Integer.valueOf(i);
        }

        public final void cancel() {
            ValueAnimator valueAnimator = this.currentAnimator;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
            }
            ValueAnimator valueAnimator2 = this.currentAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            reset();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class VisibilityAnimator {
        public static final Companion Companion = new Companion(null);
        private static final String TAG = "AppHandleVisibilityAnimator";
        private ObjectAnimator currentAnimator;
        private Target currentTarget;
        private final DoOnEnd doOnEnd;
        private final View targetView;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Target {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Target[] $VALUES;
            public static final Target INVISIBLE;
            public static final Target VISIBLE;
            private final long duration;
            private final float end;
            private final float start;
            private final int viewVisibility;

            private static final /* synthetic */ Target[] $values() {
                return new Target[]{VISIBLE, INVISIBLE};
            }

            static {
                Companion companion = AppHandleAnimator.Companion;
                VISIBLE = new Target("VISIBLE", 0, 0.0f, 1.0f, 0, companion.getAPP_HANDLE_ALPHA_FADE_IN_ANIMATION_DURATION_MS());
                INVISIBLE = new Target("INVISIBLE", 1, 1.0f, 0.0f, 8, companion.getAPP_HANDLE_ALPHA_FADE_OUT_ANIMATION_DURATION_MS());
                Target[] targetArr$values = $values();
                $VALUES = targetArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(targetArr$values);
            }

            private Target(String str, int i, float f, float f2, int i2, long j) {
                this.start = f;
                this.end = f2;
                this.viewVisibility = i2;
                this.duration = j;
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static Target valueOf(String str) {
                return (Target) Enum.valueOf(Target.class, str);
            }

            public static Target[] values() {
                return (Target[]) $VALUES.clone();
            }

            public final long getDuration() {
                return this.duration;
            }

            public final float getEnd() {
                return this.end;
            }

            public final float getStart() {
                return this.start;
            }

            public final int getViewVisibility() {
                return this.viewVisibility;
            }
        }

        public VisibilityAnimator(View view) {
            this.targetView = view;
            this.doOnEnd = new DoOnEnd(view);
        }

        private final void animate(Target target) {
            Target target2 = this.currentTarget;
            logD("animate from=%s to=%s", target2 != null ? target2.name() : null, target.name());
            if (target2 == null) {
                if (this.targetView.getVisibility() == target.getViewVisibility()) {
                    logD("skipping animation, already at target", new Object[0]);
                    return;
                }
                logD("animating from start", new Object[0]);
                this.targetView.setVisibility(0);
                this.targetView.setAlpha(target.getStart());
                this.doOnEnd.setTarget(target);
                ObjectAnimator objectAnimatorNewAnimator = newAnimator(target);
                objectAnimatorNewAnimator.start();
                this.currentAnimator = objectAnimatorNewAnimator;
            } else {
                if (target == target2) {
                    logD("skipping animation, already animating to target", new Object[0]);
                    return;
                }
                logD("was animating to opposite target, reversing", new Object[0]);
                this.doOnEnd.setTarget(target);
                ObjectAnimator objectAnimator = this.currentAnimator;
                if (objectAnimator != null) {
                    objectAnimator.reverse();
                }
            }
            this.currentTarget = target;
        }

        @VisibleForTesting
        public static /* synthetic */ void getAnimator$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void logD(String str, Object... objArr) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
            ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }

        private final ObjectAnimator newAnimator(Target target) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.targetView, (Property<View, Float>) View.ALPHA, target.getEnd());
            objectAnimatorOfFloat.setDuration(target.getDuration());
            objectAnimatorOfFloat.setInterpolator(AppHandleAnimator.Companion.getAPP_HANDLE_FADE_ANIMATION_INTERPOLATOR());
            if (AppHandleAnimator.DEBUG_ANIMATOR_STEPS) {
                objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleAnimator$VisibilityAnimator$newAnimator$1$1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        this.this$0.logD("update: animator=ObjectAnimator@%s f=%f alpha=%s", HexExtensionsKt.toHexString(valueAnimator.hashCode(), HexFormat.Companion.getDefault()), Float.valueOf(valueAnimator.getAnimatedFraction()), valueAnimator.getAnimatedValue());
                    }
                });
            }
            final DoOnEnd doOnEnd = this.doOnEnd;
            objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleAnimator$VisibilityAnimator$newAnimator$lambda$1$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    doOnEnd.invoke(animator);
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
            return objectAnimatorOfFloat;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void reset() {
            this.currentAnimator = null;
            this.currentTarget = null;
        }

        public final void cancel() {
            ObjectAnimator objectAnimator = this.currentAnimator;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
            }
            ObjectAnimator objectAnimator2 = this.currentAnimator;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            reset();
        }

        public final ValueAnimator getAnimator() {
            return this.currentAnimator;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class DoOnEnd implements Function1 {
            private Target target;
            private final View targetView;

            public DoOnEnd(View view) {
                this.targetView = view;
            }

            public final Target getTarget() {
                return this.target;
            }

            public void invoke(Animator animator) {
                if (AppHandleAnimator.DEBUG_ANIMATOR_STEPS) {
                    VisibilityAnimator.this.logD("end: target=%s", this.target);
                }
                Target target = this.target;
                if (target != null) {
                    this.targetView.setVisibility(target.getViewVisibility());
                }
                this.target = null;
                VisibilityAnimator.this.reset();
            }

            public final void setTarget(Target target) {
                this.target = target;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Animator) obj);
                return Unit.INSTANCE;
            }
        }

        public final void animate(boolean z) {
            animate(z ? Target.VISIBLE : Target.INVISIBLE);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getAPP_HANDLE_ALPHA_FADE_IN_ANIMATION_DURATION_MS$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getAPP_HANDLE_ALPHA_FADE_OUT_ANIMATION_DURATION_MS$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getAPP_HANDLE_FADE_ANIMATION_INTERPOLATOR$annotations() {
        }

        public final long getAPP_HANDLE_ALPHA_FADE_IN_ANIMATION_DURATION_MS() {
            return AppHandleAnimator.APP_HANDLE_ALPHA_FADE_IN_ANIMATION_DURATION_MS;
        }

        public final long getAPP_HANDLE_ALPHA_FADE_OUT_ANIMATION_DURATION_MS() {
            return AppHandleAnimator.APP_HANDLE_ALPHA_FADE_OUT_ANIMATION_DURATION_MS;
        }

        public final PathInterpolator getAPP_HANDLE_FADE_ANIMATION_INTERPOLATOR() {
            return AppHandleAnimator.APP_HANDLE_FADE_ANIMATION_INTERPOLATOR;
        }

        private Companion() {
        }
    }
}
