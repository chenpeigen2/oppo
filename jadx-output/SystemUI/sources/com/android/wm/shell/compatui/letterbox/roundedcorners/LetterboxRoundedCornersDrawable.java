package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.android.wm.shell.common.ShellExecutor;
import kotlin.Deprecated;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxRoundedCornersDrawable extends Drawable {
    private final Path circlePath;
    private Color cornerColor;
    private final RectF currentBounds;
    private float currentRadius;
    private boolean horizontalFlipped;
    private final Paint paint;
    private final Path path;
    private final float[] radii;
    private float radius;
    private final Path squarePath;
    private final Paint trPaint;
    private boolean verticalFlipped;
    public static final Companion Companion = new Companion(null);
    private static final long ANIMATION_DURATION = 350;
    private static final long ANIMATION_DELAY = 200;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FlipType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FlipType[] $VALUES;
        public static final FlipType FLIP_VERTICAL = new FlipType("FLIP_VERTICAL", 0);
        public static final FlipType FLIP_HORIZONTAL = new FlipType("FLIP_HORIZONTAL", 1);

        private static final /* synthetic */ FlipType[] $values() {
            return new FlipType[]{FLIP_VERTICAL, FLIP_HORIZONTAL};
        }

        static {
            FlipType[] flipTypeArr$values = $values();
            $VALUES = flipTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(flipTypeArr$values);
        }

        private FlipType(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static FlipType valueOf(String str) {
            return (FlipType) Enum.valueOf(FlipType.class, str);
        }

        public static FlipType[] values() {
            return (FlipType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlipType.values().length];
            try {
                iArr[FlipType.FLIP_VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlipType.FLIP_HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LetterboxRoundedCornersDrawable(Color color, float f) {
        this.cornerColor = color;
        this.radius = f;
        this.currentBounds = new RectF();
        Paint paint = new Paint(1);
        paint.setColor(this.cornerColor.toArgb());
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.paint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(0);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.trPaint = paint2;
        this.squarePath = new Path();
        this.circlePath = new Path();
        this.path = new Path();
        this.radii = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    @SuppressLint({"Recycle"})
    private final void animateRadius(ShellExecutor shellExecutor, final float f, final float f2) {
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(ANIMATION_DURATION);
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.compatui.letterbox.roundedcorners.LetterboxRoundedCornersDrawable$animateRadius$1$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.this$0.currentRadius = f;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.this$0.currentRadius = f2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.compatui.letterbox.roundedcorners.LetterboxRoundedCornersDrawable$animateRadius$1$2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.this$0.updatePath(((Float) valueAnimator.getAnimatedValue()).floatValue());
                this.this$0.invalidateSelf();
            }
        });
        shellExecutor.executeDelayed(new Runnable() { // from class: com.android.wm.shell.compatui.letterbox.roundedcorners.LetterboxRoundedCornersDrawable$animateRadius$1$3
            @Override // java.lang.Runnable
            public final void run() {
                valueAnimatorOfFloat.start();
            }
        }, ANIMATION_DELAY);
    }

    private final void flip(Path path) {
        Matrix matrix = new Matrix();
        if (this.horizontalFlipped) {
            matrix.preScale(-1.0f, 1.0f, getBounds().centerX(), getBounds().centerY());
        }
        if (this.verticalFlipped) {
            matrix.preScale(1.0f, -1.0f, getBounds().centerX(), getBounds().centerY());
        }
        path.transform(matrix);
    }

    public static /* synthetic */ void hide$default(LetterboxRoundedCornersDrawable letterboxRoundedCornersDrawable, ShellExecutor shellExecutor, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        letterboxRoundedCornersDrawable.hide(shellExecutor, z);
    }

    public static /* synthetic */ void show$default(LetterboxRoundedCornersDrawable letterboxRoundedCornersDrawable, ShellExecutor shellExecutor, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        letterboxRoundedCornersDrawable.show(shellExecutor, z);
    }

    private final Rect toRect(RectF rectF) {
        return new Rect((int) rectF.top, (int) rectF.left, (int) rectF.right, (int) rectF.bottom);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePath(float f) {
        this.path.reset();
        this.circlePath.reset();
        float[] fArr = this.radii;
        fArr[0] = f;
        fArr[1] = f;
        this.circlePath.addRoundRect(this.currentBounds, fArr, Path.Direction.CCW);
        this.path.op(this.squarePath, this.circlePath, Path.Op.DIFFERENCE);
        flip(this.path);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawPath(this.path, this.paint);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public int getOpacity() {
        return -3;
    }

    public final float[] getRadii() {
        return this.radii;
    }

    public final void hide(ShellExecutor shellExecutor, boolean z) {
        if (!z) {
            animateRadius(shellExecutor, this.currentRadius, 0.0f);
            return;
        }
        this.currentRadius = 0.0f;
        updatePath(0.0f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.squarePath.reset();
        this.path.reset();
        this.currentBounds.set(rect);
        this.squarePath.addRect(this.currentBounds, Path.Direction.CW);
        updatePath(this.currentRadius);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.trPaint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.trPaint.setColorFilter(colorFilter);
    }

    public final void setCornerColor(int i) {
        this.path.reset();
        this.paint.setColor(i);
        onBoundsChange(toRect(this.currentBounds));
        invalidateSelf();
    }

    public final void show(ShellExecutor shellExecutor, boolean z) {
        if (!z) {
            animateRadius(shellExecutor, this.currentRadius, this.radius);
            return;
        }
        float f = this.radius;
        this.currentRadius = f;
        updatePath(f);
        invalidateSelf();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static /* synthetic */ void getANIMATION_DELAY$annotations() {
        }

        private static /* synthetic */ void getANIMATION_DURATION$annotations() {
        }

        private Companion() {
        }
    }

    public final LetterboxRoundedCornersDrawable flip(FlipType flipType) {
        int i = WhenMappings.$EnumSwitchMapping$0[flipType.ordinal()];
        if (i == 1) {
            this.verticalFlipped = !this.verticalFlipped;
            return this;
        }
        if (i == 2) {
            this.horizontalFlipped = !this.horizontalFlipped;
            return this;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public /* synthetic */ LetterboxRoundedCornersDrawable(Color color, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(color, (i & 2) != 0 ? 0.0f : f);
    }
}
