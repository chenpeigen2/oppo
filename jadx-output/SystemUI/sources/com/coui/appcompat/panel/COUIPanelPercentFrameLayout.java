package com.coui.appcompat.panel;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowInsets;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.grid.COUIPercentWidthFrameLayout;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.panel.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIPanelPercentFrameLayout extends COUIPercentWidthFrameLayout {
    private static final int MAX_ALPHA = 255;
    public static final float MEDIUM_AND_LARGE_SCREEN = 2.0f;
    public static final float SMALL_SCREEN = 1.0f;
    private static final String TAG = "COUIPanelPercentFrameLayout";
    private static final int UNSET_WIDTH = -1;
    private Bitmap mBitmap;
    private int mBottomDiff;
    private final Paint mClipPaint;
    private boolean mHasAnchor;
    private boolean mIsHandlePanel;
    protected boolean mIsInTinyScreen;
    private boolean mIsSupportSmoothRoundCorner;
    private int mMaxHeight;
    private int mMaxHeightOfAttr;
    private int mMaxWidth;
    private final Rect mMeasureRect;
    private Rect mOplusOutLineRect;
    private ViewOutlineProvider mOutlineProvider;
    private int mPanelMaxWidthPx;
    private final Path mPath;
    private int mPreferWidth;
    private float mRadius;
    private float mRatio;
    private final RectF mRectF;
    private Drawable mShadowEdgeDrawable;
    private boolean mUseBackgroundBlur;
    private boolean mUseNormalSmoothCorner;
    private float mWeight;
    private float mWeightForOS16_1;

    public COUIPanelPercentFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPath = new Path();
        this.mRectF = new RectF();
        Paint paint = new Paint(1);
        this.mClipPaint = paint;
        this.mRatio = 1.0f;
        this.mHasAnchor = false;
        this.mPreferWidth = -1;
        this.mIsSupportSmoothRoundCorner = false;
        this.mBitmap = null;
        this.mOplusOutLineRect = new Rect();
        this.mOutlineProvider = new ViewOutlineProvider() { // from class: com.coui.appcompat.panel.COUIPanelPercentFrameLayout.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) throws Resources.NotFoundException, ClassNotFoundException {
                COUIPanelPercentFrameLayout.this.enforceChangeScreenWidth();
                int iUpdateBottomCornerRadius = COUIPanelPercentFrameLayout.this.updateBottomCornerRadius();
                int height = COUIPanelPercentFrameLayout.this.mBottomDiff + view.getHeight();
                if (!COUIPanelPercentFrameLayout.this.mIsSupportSmoothRoundCorner) {
                    outline.setRoundRect(0, 0, view.getWidth(), height + iUpdateBottomCornerRadius, COUIPanelPercentFrameLayout.this.mRadius);
                    return;
                }
                if (RoundCornerUtil.getSmoothStyleType() == 0) {
                    new OplusOutline(outline).setSmoothRoundRect(0, 0, view.getWidth(), height + iUpdateBottomCornerRadius, COUIPanelPercentFrameLayout.this.mRadius, COUIPanelPercentFrameLayout.this.mWeight);
                    return;
                }
                if (RoundCornerUtil.getSmoothStyleType() == 1) {
                    OplusOutlineAdapter oplusOutlineAdapter = new OplusOutlineAdapter(outline, RoundCornerUtil.getSmoothStyleType());
                    COUIPanelPercentFrameLayout.this.mOplusOutLineRect.left = 0;
                    COUIPanelPercentFrameLayout.this.mOplusOutLineRect.top = 0;
                    COUIPanelPercentFrameLayout.this.mOplusOutLineRect.right = view.getWidth();
                    COUIPanelPercentFrameLayout.this.mOplusOutLineRect.bottom = height + iUpdateBottomCornerRadius;
                    int oSVersionCode = COUIVersionUtil.getOSVersionCode();
                    COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = COUIPanelPercentFrameLayout.this;
                    if (oSVersionCode > 37) {
                        oplusOutlineAdapter.setSmoothRoundRect(cOUIPanelPercentFrameLayout.mOplusOutLineRect, COUIPanelPercentFrameLayout.this.mRadius, COUIPanelPercentFrameLayout.this.mWeight);
                    } else {
                        oplusOutlineAdapter.setSmoothRoundRect(cOUIPanelPercentFrameLayout.mOplusOutLineRect, COUIPanelPercentFrameLayout.this.mRadius);
                    }
                }
            }
        };
        initAttr(attributeSet);
        this.mMeasureRect = new Rect();
        if (COUIVersionUtil.getOSVersionCode() < 37) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
    }

    private Bitmap createClipSmoothRoundBitmap() {
        if (this.mRectF.width() <= 0.0f || this.mRectF.height() <= 0.0f) {
            COUILog.i(TAG, "createClipSmoothRoundBitmap return for width and height must be > 0");
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) this.mRectF.width(), (int) this.mRectF.height(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        canvas.drawPath(this.mPath, paint);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enforceChangeScreenWidth() {
        if (this.mPreferWidth == -1) {
            return;
        }
        try {
            Resources resources = getContext().getResources();
            Configuration configuration = resources.getConfiguration();
            int i = configuration.screenWidthDp;
            int i2 = this.mPreferWidth;
            if (i == i2) {
                return;
            }
            configuration.screenWidthDp = i2;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            Log.d(TAG, "enforceChangeScreenWidth : PreferWidth:" + this.mPreferWidth);
        } catch (Exception unused) {
            Log.d(TAG, "enforceChangeScreenWidth : failed to updateConfiguration");
        }
    }

    private void initAttr(AttributeSet attributeSet) {
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIPanelPercentFrameLayout);
            this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mMaxHeightOfAttr = this.mMaxHeight;
        this.mWeightForOS16_1 = getResources().getFloat(R.dimen.weight_16_1_large);
        this.mPanelMaxWidthPx = getResources().getDimensionPixelSize(R.dimen.coui_panel_max_width);
        this.mRatio = COUIPanelMultiWindowUtils.isSmallScreen(getContext(), null) ? 1.0f : 2.0f;
        initRadiusAndWeight();
    }

    private void initRadiusAndWeight() {
        boolean z = RoundCornerUtil.isPathSupportSingleCorner() && RoundCornerUtil.isSmoothRoundRectOn() && !this.mUseNormalSmoothCorner;
        this.mIsSupportSmoothRoundCorner = z;
        int i = R.attr.couiRoundCornerXXXXL;
        if (!z) {
            Context context = getContext();
            if (this.mIsInTinyScreen) {
                i = R.attr.couiRoundCornerXXXL;
            }
            this.mRadius = COUIContextUtil.getAttrDimens(i, context);
            this.mWeight = 0.0f;
            updateClipToOutline(true);
            return;
        }
        if (RoundCornerUtil.getSmoothStyleType() == 0) {
            if (this.mIsInTinyScreen) {
                this.mRadius = COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerXXXLRadius, getContext());
                this.mWeight = COUIContextUtil.getAttrFloat(R.attr.couiRoundCornerXXXLWeight, getContext());
                return;
            } else {
                this.mRadius = COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerXXXXLRadius, getContext());
                this.mWeight = COUIContextUtil.getAttrFloat(R.attr.couiRoundCornerXXXXLWeight, getContext());
                return;
            }
        }
        if (RoundCornerUtil.getSmoothStyleType() == 1) {
            updateClipToOutline(false);
            if (COUIVersionUtil.getOSVersionCode() > 37) {
                this.mRadius = getResources().getDimension(this.mIsInTinyScreen ? R.dimen.coui_round_corner_xxxl_radius_large_16_1 : R.dimen.coui_round_corner_xxxxl_radius_large_16_1);
                this.mWeight = this.mWeightForOS16_1;
                return;
            }
            Context context2 = getContext();
            if (this.mIsInTinyScreen) {
                i = R.attr.couiRoundCornerXXXL;
            }
            this.mRadius = COUIContextUtil.getAttrDimens(i, context2);
            this.mWeight = 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int updateBottomCornerRadius() throws Resources.NotFoundException {
        if (this.mIsHandlePanel) {
            return getContext().getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_bg_top_corner_radius);
        }
        int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_bg_bottom_corner_radius);
        Activity activityContextToActivity = UIUtil.contextToActivity(getContext());
        if (activityContextToActivity != null) {
            int requestedOrientation = activityContextToActivity.getRequestedOrientation();
            if (requestedOrientation == 1 && (activityContextToActivity.getResources().getConfiguration().screenLayout & 48) == 32) {
                return getContext().getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_bg_top_corner_radius);
            }
            if (requestedOrientation == 0) {
                return 0;
            }
        }
        return dimensionPixelOffset;
    }

    private void updatePath() throws Resources.NotFoundException {
        this.mPath.reset();
        int iUpdateBottomCornerRadius = updateBottomCornerRadius();
        Path path = this.mPath;
        RectF rectF = this.mRectF;
        if (iUpdateBottomCornerRadius == 0) {
            COUIShapePath.getSmoothRoundRectPath(path, rectF, this.mRadius, this.mWeight);
        } else {
            COUIShapePath.getSmoothRoundRectPath(path, rectF, this.mRadius, this.mWeight, false, false);
        }
    }

    public void delPreferWidth() {
        this.mPreferWidth = -1;
        Log.d(TAG, "delPreferWidth");
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (getClipToOutline()) {
            super.draw(canvas);
            Drawable drawable = this.mShadowEdgeDrawable;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        if (this.mBitmap == null || COUIVersionUtil.getOSVersionCode() >= 37) {
            canvas.save();
            canvas.clipPath(this.mPath);
            super.draw(canvas);
            canvas.restore();
        } else {
            int iSaveLayer = canvas.saveLayer(null, null);
            super.draw(canvas);
            canvas.drawBitmap(this.mBitmap, 0.0f, 0.0f, this.mClipPaint);
            canvas.restoreToCount(iSaveLayer);
        }
        Drawable drawable2 = this.mShadowEdgeDrawable;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    public int getGridNumber() {
        return this.mGridNumber;
    }

    public boolean getHasAnchor() {
        return this.mHasAnchor;
    }

    public int getPaddingSize() {
        return this.mPaddingSize;
    }

    public int getPaddingType() {
        return this.mPaddingType;
    }

    public float getRatio() {
        if (this.mIsHandlePanel) {
            return 1.0f;
        }
        return this.mRatio;
    }

    public boolean isIsHandlePanel() {
        return this.mIsHandlePanel;
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        int paddingBottom = getPaddingBottom();
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        if (paddingBottom != 0 && getPaddingBottom() == 0) {
            setPaddingRelative(getPaddingStart(), getPaddingTop(), getPaddingEnd(), paddingBottom);
        }
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mRatio = COUIPanelMultiWindowUtils.isSmallScreen(getContext(), null) ? 1.0f : 2.0f;
    }

    @Override // com.coui.appcompat.grid.COUIPercentWidthFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        getWindowVisibleDisplayFrame(this.mMeasureRect);
        int iHeight = this.mMeasureRect.height();
        int i3 = this.mMaxHeight;
        if (iHeight > i3 && i3 > 0 && i3 < View.MeasureSpec.getSize(i2)) {
            i2 = View.MeasureSpec.makeMeasureSpec(this.mMaxHeight, View.MeasureSpec.getMode(i2));
        }
        if (this.mMaxWidth != 0) {
            setPercentIndentEnabled(false);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.mMaxWidth, View.MeasureSpec.getMode(i)), i2);
            return;
        }
        setPercentIndentEnabled((COUIPanelMultiWindowUtils.isSmallScreen(getContext(), null) || View.MeasureSpec.getSize(i) >= this.mMeasureRect.width()) && !COUIResponsiveUtils.isSmallScreen(getContext(), this.mMeasureRect.width()) && this.mMaxWidth == 0);
        super.onMeasure(i, i2);
        if (getMeasuredWidth() > this.mPanelMaxWidthPx) {
            setPercentIndentEnabled(false);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.mPanelMaxWidthPx, 1073741824), i2);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        super.onSizeChanged(i, i2, i3, i4);
        enforceChangeScreenWidth();
        if (getClipToOutline()) {
            return;
        }
        this.mRectF.set(0.0f, 0.0f, i, i2);
        updatePath();
        if (this.mIsSupportSmoothRoundCorner) {
            if (!(this.mBitmap != null && i == i3 && i2 == i4) && COUIVersionUtil.getOSVersionCode() < 37) {
                this.mBitmap = createClipSmoothRoundBitmap();
            }
        }
    }

    public void restoreDefaultMaxSize() {
        if (this.mMaxWidth == 0) {
            return;
        }
        this.mMaxWidth = 0;
        this.mMaxHeight = this.mMaxHeightOfAttr;
        requestLayout();
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        if (!this.mUseBackgroundBlur || getBackground() == null) {
            return;
        }
        getBackground().setAlpha((int) (f * 255.0f));
    }

    public void setHasAnchor(boolean z) {
        if (this.mHasAnchor != z) {
            this.mHasAnchor = z;
            updateClipToOutline(z);
        }
    }

    public void setIsHandlePanel(boolean z) {
        this.mIsHandlePanel = z;
    }

    public void setIsInTinyScreen(boolean z) {
        if (this.mIsInTinyScreen != z) {
            this.mIsInTinyScreen = z;
            initRadiusAndWeight();
        }
    }

    public void setMaxHeight(int i) {
        if (this.mMaxHeight != i) {
            this.mMaxHeight = i;
            requestLayout();
        }
    }

    public void setMaxSize(int i, int i2) {
        if (i2 == this.mMaxHeight && i == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i;
        this.mMaxHeight = i2;
        requestLayout();
    }

    public void setOutlineBottomOffset(int i) {
        this.mBottomDiff = i;
    }

    @Override // android.view.View
    public void setOutlineProvider(ViewOutlineProvider viewOutlineProvider) {
    }

    public void setPreferWidth(int i) {
        this.mPreferWidth = i;
        Fragment$5$$ExternalSyntheticOutline0.m(this.mPreferWidth, TAG, new StringBuilder("setPreferWidth =："));
    }

    public void setShadowEdgeDrawable(Drawable drawable) {
        if (this.mShadowEdgeDrawable == drawable) {
            return;
        }
        this.mShadowEdgeDrawable = drawable;
        if (drawable != null) {
            setWillNotDraw(false);
        } else {
            setWillNotDraw(true);
        }
        invalidate();
    }

    public void setUseBackgroundBlur(boolean z) {
        this.mUseBackgroundBlur = z;
    }

    public void setUseNormalSmoothCorner(boolean z) {
        if (this.mUseNormalSmoothCorner != z) {
            this.mUseNormalSmoothCorner = z;
            initRadiusAndWeight();
        }
    }

    public void updateClipToOutline(boolean z) {
        COUILog.i(TAG, "updateClipToOutline setOutlineProvider=" + z);
        if (z) {
            super.setOutlineProvider(this.mOutlineProvider);
            setClipToOutline(true);
        } else {
            super.setOutlineProvider(null);
            setClipToOutline(false);
        }
    }

    public void updateLayoutWhileConfigChange(Configuration configuration) {
        this.mRatio = COUIPanelMultiWindowUtils.isSmallScreen(getContext(), configuration) ? 1.0f : 2.0f;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mShadowEdgeDrawable;
    }

    public COUIPanelPercentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIPanelPercentFrameLayout(Context context) {
        this(context, null);
    }
}
