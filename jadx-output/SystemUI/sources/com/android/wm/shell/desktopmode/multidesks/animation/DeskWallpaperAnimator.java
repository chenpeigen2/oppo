package com.android.wm.shell.desktopmode.multidesks.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.WallpaperManager;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Slog;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DeskWallpaperAnimator {
    public static final Companion Companion = new Companion(null);
    public static final int JUMP_CUT_ANIMATION = 0;
    public static final int SLIDE_ANIMATION = 1;
    private static final String TAG = "DeskWallpaperAnimator";
    private final Animation animation;
    private final WallpaperManager wallpaperManager;
    private final IBinder windowToken;

    private DeskWallpaperAnimator(WallpaperManager wallpaperManager, IBinder iBinder, Animation animation) {
        this.wallpaperManager = wallpaperManager;
        this.windowToken = iBinder;
        this.animation = animation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setWallpaperOffset(float f, float f2) {
        this.wallpaperManager.setWallpaperOffsetSteps(f, 1.0f);
        try {
            this.wallpaperManager.setWallpaperOffsets(this.windowToken, f2, 0.5f);
        } catch (IllegalArgumentException e) {
            Slog.e(TAG, "Error updating wallpaper offset", e);
        }
    }

    private final void startAnimation(Animation.SlideAnimation slideAnimation) {
        final float numberOfDesks = 1.0f / (slideAnimation.getNumberOfDesks() - 1);
        final float fromDeskIndex = slideAnimation.getFromDeskIndex() * numberOfDesks;
        final float toDeskIndex = slideAnimation.getToDeskIndex() * numberOfDesks;
        DeskSwitchAnimationUtils deskSwitchAnimationUtils = DeskSwitchAnimationUtils.INSTANCE;
        if (deskSwitchAnimationUtils.getDEBUG_ANIMATION()) {
            logD("startAnimation: offsetStep=%f initialOffset=%f finalOffset=%f", Float.valueOf(numberOfDesks), Float.valueOf(fromDeskIndex), Float.valueOf(toDeskIndex));
        }
        ValueAnimator duration = ValueAnimator.ofFloat(fromDeskIndex, toDeskIndex).setDuration(deskSwitchAnimationUtils.getWALLPAPER_TRANSLATION_DURATION());
        duration.getClass();
        duration.addListener(new Animator.AnimatorListener(toDeskIndex, numberOfDesks, this, fromDeskIndex, numberOfDesks) { // from class: com.android.wm.shell.desktopmode.multidesks.animation.DeskWallpaperAnimator$startAnimation$lambda$2$$inlined$addListener$default$1
            final /* synthetic */ float $finalOffset$inlined;
            final /* synthetic */ float $initialOffset$inlined;
            final /* synthetic */ float $offsetStep$inlined;
            final /* synthetic */ float $offsetStep$inlined$1;

            {
                this.$initialOffset$inlined = fromDeskIndex;
                this.$offsetStep$inlined$1 = numberOfDesks;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (DeskSwitchAnimationUtils.INSTANCE.getDEBUG_ANIMATION()) {
                    this.this$0.logD("startAnimation(end): finalOffset=%f", Float.valueOf(this.$finalOffset$inlined));
                }
                this.this$0.setWallpaperOffset(this.$offsetStep$inlined, this.$finalOffset$inlined);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (DeskSwitchAnimationUtils.INSTANCE.getDEBUG_ANIMATION()) {
                    this.this$0.logD("startAnimation(start): initialOffset=%f", Float.valueOf(this.$initialOffset$inlined));
                }
                this.this$0.setWallpaperOffset(this.$offsetStep$inlined$1, this.$initialOffset$inlined);
            }
        });
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.desktopmode.multidesks.animation.DeskWallpaperAnimator$startAnimation$1$3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Float f = (Float) valueAnimator.getAnimatedValue();
                float fFloatValue = f.floatValue();
                if (DeskSwitchAnimationUtils.INSTANCE.getDEBUG_ANIMATION()) {
                    this.this$0.logD("startAnimation(update): offset=%f", f);
                }
                this.this$0.setWallpaperOffset(numberOfDesks, fFloatValue);
            }
        });
        duration.start();
    }

    public final void start() {
        Animation animation = this.animation;
        if (animation instanceof Animation.JumpCutAnimation) {
            startAnimation((Animation.JumpCutAnimation) animation);
        } else if (animation instanceof Animation.SlideAnimation) {
            startAnimation((Animation.SlideAnimation) animation);
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    abstract class Animation {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class JumpCutAnimation extends Animation {
            private final int numberOfDesks;
            private final int toDeskIndex;

            public JumpCutAnimation(int i, int i2) {
                super(null);
                this.numberOfDesks = i;
                this.toDeskIndex = i2;
            }

            public final int getNumberOfDesks() {
                return this.numberOfDesks;
            }

            public final int getToDeskIndex() {
                return this.toDeskIndex;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class SlideAnimation extends Animation {
            private final int fromDeskIndex;
            private final int numberOfDesks;
            private final int toDeskIndex;

            public SlideAnimation(int i, int i2, int i3) {
                super(null);
                this.numberOfDesks = i;
                this.fromDeskIndex = i2;
                this.toDeskIndex = i3;
            }

            public final int getFromDeskIndex() {
                return this.fromDeskIndex;
            }

            public final int getNumberOfDesks() {
                return this.numberOfDesks;
            }

            public final int getToDeskIndex() {
                return this.toDeskIndex;
            }
        }

        public /* synthetic */ Animation(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Animation() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DeskWallpaperAnimator jumpCutAnimator(WallpaperManager wallpaperManager, IBinder iBinder, int i, int i2) {
            return new DeskWallpaperAnimator(wallpaperManager, iBinder, new Animation.JumpCutAnimation(i, i2), null);
        }

        public final DeskWallpaperAnimator slideAnimator(WallpaperManager wallpaperManager, IBinder iBinder, int i, int i2, int i3) {
            return new DeskWallpaperAnimator(wallpaperManager, iBinder, new Animation.SlideAnimation(i, i2, i3), null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ DeskWallpaperAnimator(WallpaperManager wallpaperManager, IBinder iBinder, Animation animation, DefaultConstructorMarker defaultConstructorMarker) {
        this(wallpaperManager, iBinder, animation);
    }

    private final void startAnimation(Animation.JumpCutAnimation jumpCutAnimation) {
        float numberOfDesks = 1.0f / (jumpCutAnimation.getNumberOfDesks() - 1);
        float toDeskIndex = jumpCutAnimation.getToDeskIndex() * numberOfDesks;
        if (DeskSwitchAnimationUtils.INSTANCE.getDEBUG_ANIMATION()) {
            logD("startAnimation: offsetStep=%f finalOffset=%f", Float.valueOf(numberOfDesks), Float.valueOf(toDeskIndex));
        }
        setWallpaperOffset(numberOfDesks, toDeskIndex);
    }
}
