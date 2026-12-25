package com.android.wm.shell.bubbles;

import android.animation.ValueAnimator;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.DotRenderer;
import com.android.launcher3.icons.GraphicsUtils;
import com.android.launcher3.icons.IconNormalizer;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.model.BubbleIcon;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import java.util.EnumSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BadgedImageView extends ConstraintLayout {
    public static final float WHITE_SCRIM_ALPHA = 0.54f;
    private float mAnimatingToDotScale;
    private final ImageView mAppIcon;
    private boolean mBadgeOnLeft;
    private BubbleViewProvider mBubble;
    private final ImageView mBubbleIcon;
    private int mDotColor;
    private boolean mDotIsAnimating;
    private DotRenderer mDotRenderer;
    private float mDotScale;
    private final EnumSet<SuppressionFlag> mDotSuppressionFlags;
    private final DotRenderer.DrawParams mDrawParams;
    private BubblePositioner mPositioner;
    private final Rect mTempBounds;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    enum SuppressionFlag {
        FLYOUT_VISIBLE,
        BEHIND_STACK
    }

    public BadgedImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mDotSuppressionFlags = EnumSet.of(SuppressionFlag.FLYOUT_VISIBLE);
        this.mDotScale = 0.0f;
        this.mAnimatingToDotScale = 0.0f;
        this.mDotIsAnimating = false;
        this.mTempBounds = new Rect();
        setLayoutDirection(0);
        LayoutInflater.from(context).inflate(R.layout.badged_image_view, this);
        ImageView imageView = (ImageView) findViewById(R.id.icon_view);
        this.mBubbleIcon = imageView;
        this.mAppIcon = (ImageView) findViewById(R.id.app_icon_view);
        TypedArray typedArrayObtainStyledAttributes = ((ViewGroup) this).mContext.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.src}, i, i2);
        imageView.setImageResource(typedArrayObtainStyledAttributes.getResourceId(0, 0));
        typedArrayObtainStyledAttributes.recycle();
        DotRenderer.DrawParams drawParams = new DotRenderer.DrawParams();
        drawParams.iconBounds = new Rect();
        drawParams.shapeInfo = DotRenderer.IconShapeInfo.DEFAULT;
        this.mDrawParams = drawParams;
        drawParams.shapeInfo = DotRenderer.IconShapeInfo.DEFAULT_NORMALIZED;
        setFocusable(true);
        setClickable(true);
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.wm.shell.bubbles.BadgedImageView.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                BadgedImageView.this.getOutline(outline);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getOutline(Outline outline) {
        int bubbleSize = this.mPositioner.getBubbleSize();
        int iRound = Math.round(IconNormalizer.ICON_VISIBLE_AREA_FACTOR * bubbleSize);
        int i = (bubbleSize - iRound) / 2;
        int i2 = iRound + i;
        outline.setOval(i, i, i2, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateDotBadgePositions$0(boolean z) {
        this.mDrawParams.leftAlign = z;
        invalidate();
        animateDotScale(1.0f, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateDotScale$1(boolean z, ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        if (!z) {
            animatedFraction = 1.0f - animatedFraction;
        }
        setDotScale(animatedFraction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateDotScale$2(boolean z, Runnable runnable) {
        setDotScale(z ? 1.0f : 0.0f);
        this.mDotIsAnimating = false;
        if (runnable != null) {
            runnable.run();
        }
    }

    private boolean shouldDrawDot() {
        if (this.mDotIsAnimating) {
            return true;
        }
        return this.mBubble.showDot() && this.mDotSuppressionFlags.isEmpty();
    }

    public void addDotSuppressionFlag(SuppressionFlag suppressionFlag) {
        if (this.mDotSuppressionFlags.add(suppressionFlag)) {
            updateDotVisibility(suppressionFlag == SuppressionFlag.BEHIND_STACK);
        }
    }

    public void animateDotBadgePositions(boolean z) {
        if (z != getDotOnLeft()) {
            if (shouldDrawDot()) {
                BadgedImageView$$ExternalSyntheticLambda0 badgedImageView$$ExternalSyntheticLambda0 = new BadgedImageView$$ExternalSyntheticLambda0();
                badgedImageView$$ExternalSyntheticLambda0.f$0 = this;
                badgedImageView$$ExternalSyntheticLambda0.f$1 = z;
                VarHandle.storeStoreFence();
                animateDotScale(0.0f, badgedImageView$$ExternalSyntheticLambda0);
            } else {
                this.mDrawParams.leftAlign = z;
            }
        }
        this.mBadgeOnLeft = z;
        showBadge();
    }

    public void animateDotScale(float f, @Nullable Runnable runnable) {
        this.mDotIsAnimating = true;
        if (this.mAnimatingToDotScale == f || !shouldDrawDot()) {
            this.mDotIsAnimating = false;
            return;
        }
        this.mAnimatingToDotScale = f;
        boolean z = f > 0.0f;
        clearAnimation();
        ViewPropertyAnimator interpolator = animate().setDuration(200L).setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        BadgedImageView$$ExternalSyntheticLambda1 badgedImageView$$ExternalSyntheticLambda1 = new BadgedImageView$$ExternalSyntheticLambda1();
        badgedImageView$$ExternalSyntheticLambda1.f$0 = this;
        badgedImageView$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        ViewPropertyAnimator updateListener = interpolator.setUpdateListener(badgedImageView$$ExternalSyntheticLambda1);
        BadgedImageView$$ExternalSyntheticLambda2 badgedImageView$$ExternalSyntheticLambda2 = new BadgedImageView$$ExternalSyntheticLambda2();
        badgedImageView$$ExternalSyntheticLambda2.f$0 = this;
        badgedImageView$$ExternalSyntheticLambda2.f$1 = z;
        badgedImageView$$ExternalSyntheticLambda2.f$2 = runnable;
        VarHandle.storeStoreFence();
        updateListener.withEndAction(badgedImageView$$ExternalSyntheticLambda2).start();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws NumberFormatException {
        super.dispatchDraw(canvas);
        if (shouldDrawDot()) {
            getDrawingRect(this.mTempBounds);
            DotRenderer.DrawParams drawParams = this.mDrawParams;
            drawParams.iconBounds = this.mTempBounds;
            drawParams.scale = this.mDotScale;
            DotRenderer dotRenderer = this.mDotRenderer;
            float f = dotRenderer.mDrawnRadius;
            if (drawParams == null) {
                Log.e("DotRenderer", "Invalid null argument(s) passed in call to draw.");
                return;
            }
            dotRenderer.mCirclePaint.setColor(drawParams.mDotColor);
            Rect rect = drawParams.iconBounds;
            PointF dotPosition = drawParams.getDotPosition();
            float fWidth = (rect.width() * dotPosition.x) + rect.left;
            float fHeight = (rect.height() * dotPosition.y) + rect.top;
            Rect clipBounds = canvas.getClipBounds();
            float fMax = drawParams.leftAlign ? Math.max(fWidth - f, clipBounds.left) + f : Math.min(fWidth + f, clipBounds.right) - f;
            float fMax2 = Math.max(fHeight - f, clipBounds.top) + f;
            canvas.save();
            canvas.translate(fMax, fMax2);
            float f2 = drawParams.scale;
            canvas.scale(f2, f2);
            Bitmap bitmap = dotRenderer.mShadowBitmap;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, (Rect) null, dotRenderer.mShadowDrawRect, dotRenderer.mCirclePaint);
            }
            canvas.drawCircle(0.0f, 0.0f, dotRenderer.mCircleRadius, dotRenderer.mCirclePaint);
            canvas.restore();
        }
    }

    public float[] getDotCenter() {
        PointF dotPosition = this.mDrawParams.getDotPosition();
        getDrawingRect(this.mTempBounds);
        return new float[]{this.mTempBounds.width() * dotPosition.x, this.mTempBounds.height() * dotPosition.y};
    }

    public int getDotColor() {
        return this.mDotColor;
    }

    public boolean getDotOnLeft() {
        return this.mDrawParams.leftAlign;
    }

    public Drawable getIconDrawable() {
        return this.mBubbleIcon.getDrawable();
    }

    @Nullable
    public String getKey() {
        BubbleViewProvider bubbleViewProvider = this.mBubble;
        if (bubbleViewProvider != null) {
            return bubbleViewProvider.getKey();
        }
        return null;
    }

    public void hideBadge() {
        this.mAppIcon.setVisibility(8);
    }

    public void hideDotAndBadge(boolean z) {
        addDotSuppressionFlag(SuppressionFlag.BEHIND_STACK);
        this.mBadgeOnLeft = z;
        this.mDrawParams.leftAlign = z;
        hideBadge();
    }

    public void initialize(BubblePositioner bubblePositioner) {
        this.mPositioner = bubblePositioner;
        int bubbleSize = bubblePositioner.getBubbleSize();
        DotRenderer dotRenderer = new DotRenderer();
        dotRenderer.mCirclePaint = new Paint(3);
        float fMax = Math.max(1, Math.round(bubbleSize * 0.228f));
        float f = 0.083333336f * fMax;
        float f2 = fMax / 2.0f;
        dotRenderer.mCircleRadius = f2;
        float f3 = f2 + f;
        dotRenderer.mDrawnRadius = f3;
        float f4 = -f3;
        dotRenderer.mShadowDrawRect = new RectF(f4, f4, f3, f3);
        int iMax = Math.max(1, Math.round(f3 * 2.0f));
        Bitmap bitmapCreateBitmap = DotRenderer.sCachedShadowBitmap;
        if (bitmapCreateBitmap == null || bitmapCreateBitmap.getWidth() < iMax) {
            float f5 = iMax * 0.5f;
            RadialGradient radialGradient = new RadialGradient(f5, f5, f5, new int[]{-16777216, 0}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
            Paint paint = new Paint(3);
            paint.setShader(radialGradient);
            GraphicsUtils.noteNewBitmapCreated();
            Picture picture = new Picture();
            picture.beginRecording(iMax, iMax).drawCircle(f5, f5, f5, paint);
            picture.endRecording();
            bitmapCreateBitmap = Bitmap.createBitmap(picture);
            DotRenderer.sCachedShadowBitmap = bitmapCreateBitmap;
        }
        dotRenderer.mShadowBitmap = bitmapCreateBitmap;
        VarHandle.storeStoreFence();
        this.mDotRenderer = dotRenderer;
    }

    public void removeDotSuppressionFlag(SuppressionFlag suppressionFlag) {
        if (this.mDotSuppressionFlags.remove(suppressionFlag)) {
            updateDotVisibility(suppressionFlag == SuppressionFlag.BEHIND_STACK);
        }
    }

    public void setDotBadgeOnLeft(boolean z) {
        this.mBadgeOnLeft = z;
        this.mDrawParams.leftAlign = z;
        invalidate();
        showBadge();
    }

    public void setDotScale(float f) {
        this.mDotScale = f;
        invalidate();
    }

    public void setIconImageResource(int i) {
        this.mBubbleIcon.setImageResource(i);
    }

    public void setRenderedBubble(BubbleViewProvider bubbleViewProvider) {
        this.mBubble = bubbleViewProvider;
        bubbleViewProvider.getBubbleIcon().setOnImageView(this.mBubbleIcon);
        BitmapInfo appBadge = bubbleViewProvider.getAppBadge();
        this.mAppIcon.setImageDrawable(appBadge == null ? null : appBadge.newIcon(getContext()));
        if (this.mDotSuppressionFlags.contains(SuppressionFlag.BEHIND_STACK)) {
            hideBadge();
        } else {
            showBadge();
        }
        int dotColor = bubbleViewProvider.getDotColor();
        this.mDotColor = dotColor;
        this.mDrawParams.setDotColor(dotColor);
        invalidate();
    }

    public void showBadge() {
        BitmapInfo appBadge = this.mBubble.getAppBadge();
        BubbleViewProvider bubbleViewProvider = this.mBubble;
        boolean z = (bubbleViewProvider instanceof Bubble) && ((Bubble) bubbleViewProvider).showAppBadge() && (this.mBubble.getBubbleIcon() instanceof BubbleIcon.Custom);
        if (appBadge == null || !z) {
            this.mAppIcon.setVisibility(8);
        } else {
            this.mAppIcon.setTranslationX(this.mBadgeOnLeft ? -(((BubbleIcon.Custom) this.mBubble.getBubbleIcon()).getBitmap().getWidth() - appBadge.icon.getWidth()) : 0);
            this.mAppIcon.setVisibility(0);
        }
    }

    public void showDotAndBadge(boolean z) {
        removeDotSuppressionFlag(SuppressionFlag.BEHIND_STACK);
        animateDotBadgePositions(z);
    }

    @Override // android.view.View
    public String toString() {
        return "BadgedImageView{" + this.mBubble + "}";
    }

    public void updateDotVisibility(boolean z) {
        float f = shouldDrawDot() ? 1.0f : 0.0f;
        this.mDotScale = f;
        this.mAnimatingToDotScale = f;
        invalidate();
    }

    public BadgedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BadgedImageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public BadgedImageView(Context context) {
        this(context, null);
    }
}
