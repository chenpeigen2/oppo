package com.coui.appcompat.cardlist;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.android.systemui.R;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.list.ConfigurationChangedListener;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.state.DrawableStateProxy;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.graphics.OplusPathAdapter;
import com.support.preference.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUICardListSelectedItemLayout extends ListSelectedItemLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final int HEAD_OR_TAIL_PADDING;
    public boolean mApplyOutline;
    public boolean mBottomRounded;
    public final int mCardBackgroundColor;
    public final AnonymousClass1 mCardBackgroundDrawable;
    public final RectF mCardRect;
    public int mHorizontalMargin;
    public final int mInitPaddingBottom;
    public final int mInitPaddingTop;
    public boolean mIsSelected;
    public View mMainLayoutToSetExtraPadding;
    public final int mMinimumHeight;
    public OplusPathAdapter mOplusPathAdapter;
    public final AnonymousClass2 mOutLineProvider;
    public Path mPath;
    public final float[] mRadii;
    public float mRadius;
    public boolean mTopRounded;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.coui.appcompat.cardlist.COUICardListSelectedItemLayout$2] */
    public COUICardListSelectedItemLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.HEAD_OR_TAIL_PADDING = getResources().getDimensionPixelOffset(R.dimen.coui_list_card_head_or_tail_padding);
        this.mCardRect = new RectF();
        new Paint();
        Drawable drawable = new Drawable() { // from class: com.coui.appcompat.cardlist.COUICardListSelectedItemLayout.1
            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = COUICardListSelectedItemLayout.this;
                int i3 = COUICardListSelectedItemLayout.$r8$clinit;
                canvas.drawColor(cOUICardListSelectedItemLayout.mCardBackgroundColor);
            }

            @Override // android.graphics.drawable.Drawable
            public int getOpacity() {
                return 0;
            }

            @Override // android.graphics.drawable.Drawable
            public void setAlpha(int i3) {
            }

            @Override // android.graphics.drawable.Drawable
            public void setColorFilter(ColorFilter colorFilter) {
            }
        };
        this.mOutLineProvider = new ViewOutlineProvider() { // from class: com.coui.appcompat.cardlist.COUICardListSelectedItemLayout.2
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                outline.setPath(COUICardListSelectedItemLayout.this.mPath);
                COUICardListSelectedItemLayout.this.mApplyOutline = true;
            }
        };
        this.mTopRounded = true;
        this.mBottomRounded = true;
        this.mApplyOutline = false;
        this.mRadii = new float[8];
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICardListSelectedItemLayout, i, i2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(2, false);
        float dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerXL, context));
        if (RoundCornerUtil.getSmoothStyleType() == 1 && COUIVersionUtil.getOSVersionCode() > 37) {
            dimensionPixelOffset = getResources().getDimensionPixelSize(R.dimen.coui_round_corner_xl_radius_normal_16_1);
        }
        this.mRadius = dimensionPixelOffset;
        Context context2 = getContext();
        if (z) {
            this.mHorizontalMargin = context2.getResources().getDimensionPixelOffset(R.dimen.coui_preference_card_margin_horizontal_tiny);
        } else {
            this.mHorizontalMargin = context2.getResources().getDimensionPixelOffset(R.dimen.coui_preference_card_margin_horizontal);
        }
        this.mCardBackgroundColor = COUIContextUtil.getAttrColor(context2, R.attr.couiColorCardBackground);
        this.mMinimumHeight = getMinimumHeight();
        this.mInitPaddingTop = getPaddingTop();
        this.mInitPaddingBottom = getPaddingBottom();
        setBackground(drawable);
        this.mHorizontalMargin = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, this.mHorizontalMargin);
        typedArrayObtainStyledAttributes.recycle();
        if (getId() != -1) {
            try {
                if ("single_card".equals(getContext().getResources().getResourceEntryName(getId()))) {
                    this.mConsumeDispatchingEventForState = true;
                }
            } catch (Resources.NotFoundException e) {
                COUILog.e("COUICardListSelectedItemLayout", e.getMessage());
            }
        }
    }

    private void setCardRadiusStyle(int i) {
        if (i == 4) {
            this.mTopRounded = true;
            this.mBottomRounded = true;
        } else if (i == 1) {
            this.mTopRounded = true;
            this.mBottomRounded = false;
        } else if (i == 3) {
            this.mTopRounded = false;
            this.mBottomRounded = true;
        } else {
            this.mTopRounded = false;
            this.mBottomRounded = false;
        }
    }

    private void setPadding(int i) {
        int i2;
        if (i == 1) {
            i = this.HEAD_OR_TAIL_PADDING;
            i2 = 0;
        } else if (i == 3) {
            i2 = this.HEAD_OR_TAIL_PADDING;
        } else {
            i = i == 4 ? this.HEAD_OR_TAIL_PADDING : 0;
            i2 = i;
        }
        setMinimumHeight(this.mMinimumHeight + i + i2);
        View view = this.mMainLayoutToSetExtraPadding;
        if (view != null) {
            view.setPaddingRelative(view.getPaddingStart(), getPaddingTop() + i, this.mMainLayoutToSetExtraPadding.getPaddingEnd(), getPaddingBottom() + i2);
        } else {
            setPaddingRelative(getPaddingStart(), this.mInitPaddingTop + i, getPaddingEnd(), this.mInitPaddingBottom + i2);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) throws ClassNotFoundException {
        if (this.mApplyOutline) {
            updatePath();
            super.draw(canvas);
        } else {
            canvas.save();
            canvas.clipPath(this.mPath);
            super.draw(canvas);
            canvas.restore();
        }
    }

    public boolean getIsSelected() {
        return this.mIsSelected;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public Path getLayoutPath() {
        if (this.mPath == null) {
            this.mPath = new Path();
        }
        return this.mPath;
    }

    public int getMarginHorizontal() {
        return this.mHorizontalMargin;
    }

    public float getRadius() {
        return this.mRadius;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) throws ClassNotFoundException {
        super.onSizeChanged(i, i2, i3, i4);
        updatePath();
        setOutlineProvider(this.mOutLineProvider);
        setClipToOutline(true);
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, com.coui.appcompat.list.ICardListSelectedItem
    public void setConfigurationChangeListener(ConfigurationChangedListener configurationChangedListener) {
    }

    public void setIsSelected(boolean z) {
        if (this.mIsSelected != z) {
            this.mIsSelected = z;
            Drawable background = getBackground();
            if (background instanceof COUIStateEffectDrawable) {
                COUIStateEffectDrawable cOUIStateEffectDrawable = (COUIStateEffectDrawable) background;
                for (int i = 0; i < cOUIStateEffectDrawable.getNumberOfLayers(); i++) {
                    Object drawable = cOUIStateEffectDrawable.getDrawable(i);
                    if (drawable instanceof DrawableStateProxy) {
                        ((DrawableStateProxy) drawable).setStateLocked(1, z, z, false);
                    }
                }
            }
        }
    }

    public void setMainLayoutToSetExtraPadding(View view) {
        this.mMainLayoutToSetExtraPadding = view;
    }

    public void setMarginHorizontal(int i) {
        this.mHorizontalMargin = i;
        requestLayout();
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, com.coui.appcompat.list.ICardListSelectedItem
    public void setPositionInGroup(int i) throws ClassNotFoundException {
        if (i > 0) {
            setPadding(i);
            setCardRadiusStyle(i);
            updatePath();
        }
    }

    public void setRadius(float f) throws ClassNotFoundException {
        this.mRadius = f;
        updatePath();
        invalidate();
    }

    public final void updatePath() throws ClassNotFoundException {
        this.mPath.reset();
        this.mCardRect.set(this.mHorizontalMargin, 0.0f, getWidth() - this.mHorizontalMargin, getHeight());
        if (RoundCornerUtil.getSmoothStyleType() != 1) {
            Path path = this.mPath;
            RectF rectF = this.mCardRect;
            float f = this.mRadius;
            boolean z = this.mTopRounded;
            boolean z2 = this.mBottomRounded;
            COUIShapePath.getRoundRectPath(path, rectF, f, z, z, z2, z2);
            return;
        }
        if (this.mOplusPathAdapter == null) {
            this.mOplusPathAdapter = new OplusPathAdapter(this.mPath, 1);
        }
        float[] fArr = this.mRadii;
        boolean z3 = this.mTopRounded;
        fArr[0] = z3 ? this.mRadius : 0.0f;
        fArr[1] = z3 ? this.mRadius : 0.0f;
        fArr[2] = z3 ? this.mRadius : 0.0f;
        fArr[3] = z3 ? this.mRadius : 0.0f;
        boolean z4 = this.mBottomRounded;
        fArr[4] = z4 ? this.mRadius : 0.0f;
        fArr[5] = z4 ? this.mRadius : 0.0f;
        fArr[6] = z4 ? this.mRadius : 0.0f;
        fArr[7] = z4 ? this.mRadius : 0.0f;
        int oSVersionCode = COUIVersionUtil.getOSVersionCode();
        OplusPathAdapter oplusPathAdapter = this.mOplusPathAdapter;
        RectF rectF2 = this.mCardRect;
        if (oSVersionCode > 37) {
            oplusPathAdapter.addSmoothRoundRect(rectF2, this.mRadii, Path.Direction.CCW, 2.5f);
        } else {
            oplusPathAdapter.addSmoothRoundRect(rectF2, this.mRadii, Path.Direction.CCW);
        }
    }

    public COUICardListSelectedItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICardListSelectedItemLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUICardListSelectedItemLayout(Context context) {
        this(context, null);
    }
}
