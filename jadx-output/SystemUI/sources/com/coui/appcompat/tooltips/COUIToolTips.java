package com.coui.appcompat.tooltips;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.poplist.COUIPopupWindow;
import com.coui.appcompat.poplist.WindowSpacingControlHelper;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.tips.R$styleable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class COUIToolTips extends COUIPopupWindow {
    public View mAnchor;
    public Drawable mArrowDownDrawable;
    public Drawable mArrowDownLeftDrawable;
    public Drawable mArrowDownRightDrawable;
    public Drawable mArrowLeftDownDrawable;
    public Drawable mArrowLeftDrawable;
    public Drawable mArrowLeftUpDrawable;
    public int mArrowOverflow;
    public Drawable mArrowRightDownDrawable;
    public Drawable mArrowRightDrawable;
    public Drawable mArrowRightUpDrawable;
    public int mArrowType;
    public final Drawable mArrowUpDrawable;
    public Drawable mArrowUpLeftDrawable;
    public final Drawable mArrowUpRightDrawable;
    public ImageView mArrowView;
    public final int mBubbleHorizontalPadding;
    public final COUIIBubbleStyle mBubbleStyle;
    public final AnonymousClass6 mCheckAnimateExit;
    public final ViewGroup mContentContainer;
    public Rect mContentRectOnScreen;
    public final Context mContext;
    public final Point mCoordsOnWindow;
    public final int mEdgeExtraDistance;
    public boolean mHasIndicator;
    public boolean mIfNeedResetTouchableToTrue;
    public final int mIndicatorEmbedDistance;
    public boolean mIsDismissing;
    public boolean mIsEntering;
    public final ViewGroup mMainPanel;
    public OnCloseIconClickListener mOnCloseIconClickListener;
    public final AnonymousClass3 mOnLayoutChangeListener;
    public final AnonymousClass4 mOnPopupWindowDismissListener;
    public View mParent;
    public Rect mParentRectOnScreen;
    public float mPivotX;
    public float mPivotY;
    public final int mRadius17dpForOS16_1;
    public int mShowDirection;
    public final int[] mTmpCoords;
    public final AnonymousClass1 mToolTipsAlphaProperty;
    public float mToolTipsAnimationAlphaProgress;
    public float mToolTipsAnimationScaleProgress;
    public final AnonymousClass1 mToolTipsScaleProperty;
    public final Rect mViewPortOnScreen;
    public final Rect mViewportOffset;
    public final int[] mWindowLocationOnScreen;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.tooltips.COUIToolTips$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 implements View.OnLayoutChangeListener {
        public /* synthetic */ COUIToolTips this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Rect rect = new Rect(i, i2, i3, i4);
            Rect rect2 = new Rect(i5, i6, i7, i8);
            if (!this.this$0.isShowing() || rect.equals(rect2) || this.this$0.mAnchor == null) {
                return;
            }
            COUIToolTips$3$$ExternalSyntheticLambda0 cOUIToolTips$3$$ExternalSyntheticLambda0 = new COUIToolTips$3$$ExternalSyntheticLambda0();
            cOUIToolTips$3$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            view.post(cOUIToolTips$3$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.tooltips.COUIToolTips$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass4 implements PopupWindow.OnDismissListener {
        public /* synthetic */ COUIToolTips this$0;

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            this.this$0.mContentContainer.removeAllViews();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.tooltips.COUIToolTips$5, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass5 {
        public /* synthetic */ COUIToolTips this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.tooltips.COUIToolTips$6, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass6 implements Runnable {
        public /* synthetic */ COUIToolTips this$0;

        @Override // java.lang.Runnable
        public final void run() {
            COUIToolTips cOUIToolTips = this.this$0;
            if (cOUIToolTips.mIsDismissing) {
                cOUIToolTips.dismissPopupWindow();
                this.this$0.mIsDismissing = false;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OnCloseIconClickListener {
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.coui.appcompat.tooltips.COUIToolTips$1] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.coui.appcompat.tooltips.COUIToolTips$1] */
    public COUIToolTips(Context context, int i, COUIIBubbleStyle cOUIIBubbleStyle) {
        super(context);
        this.mTmpCoords = new int[2];
        this.mCoordsOnWindow = new Point();
        this.mIfNeedResetTouchableToTrue = false;
        this.mToolTipsScaleProperty = new FloatPropertyCompat(this, 0) { // from class: com.coui.appcompat.tooltips.COUIToolTips.1
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ COUIToolTips this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("toolTipsScaleProperty");
                this.$r8$classId = i;
                switch (i) {
                    case 1:
                        this.this$0 = this;
                        super("toolTipsAlphaProperty");
                        break;
                    default:
                        this.this$0 = this;
                        break;
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                int i2 = this.$r8$classId;
                COUIToolTips cOUIToolTips = this.this$0;
                switch (i2) {
                    case 0:
                        return cOUIToolTips.mToolTipsAnimationScaleProgress;
                    default:
                        return cOUIToolTips.mToolTipsAnimationAlphaProgress;
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                int i2 = this.$r8$classId;
                COUIToolTips cOUIToolTips = this.this$0;
                switch (i2) {
                    case 0:
                        cOUIToolTips.setToolTipsScaleProgress(f);
                        break;
                    default:
                        cOUIToolTips.setToolTipsAlphaProgress(f);
                        break;
                }
            }
        };
        this.mToolTipsAlphaProperty = new FloatPropertyCompat(this, 1) { // from class: com.coui.appcompat.tooltips.COUIToolTips.1
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ COUIToolTips this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("toolTipsScaleProperty");
                this.$r8$classId = i;
                switch (i) {
                    case 1:
                        this.this$0 = this;
                        super("toolTipsAlphaProperty");
                        break;
                    default:
                        this.this$0 = this;
                        break;
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                int i2 = this.$r8$classId;
                COUIToolTips cOUIToolTips = this.this$0;
                switch (i2) {
                    case 0:
                        return cOUIToolTips.mToolTipsAnimationScaleProgress;
                    default:
                        return cOUIToolTips.mToolTipsAnimationAlphaProgress;
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                int i2 = this.$r8$classId;
                COUIToolTips cOUIToolTips = this.this$0;
                switch (i2) {
                    case 0:
                        cOUIToolTips.setToolTipsScaleProgress(f);
                        break;
                    default:
                        cOUIToolTips.setToolTipsAlphaProgress(f);
                        break;
                }
            }
        };
        this.mViewPortOnScreen = new Rect();
        this.mShowDirection = 4;
        this.mWindowLocationOnScreen = new int[2];
        this.mArrowType = -1;
        this.mToolTipsAnimationScaleProgress = 0.0f;
        this.mToolTipsAnimationAlphaProgress = 0.0f;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnLayoutChangeListener = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCheckAnimateExit = anonymousClass6;
        this.mContext = context;
        this.mBubbleStyle = cOUIIBubbleStyle;
        cOUIIBubbleStyle.setToolTipsAction(anonymousClass5, context, i);
        int i2 = cOUIIBubbleStyle.getDefStyleParams()[0];
        int i3 = cOUIIBubbleStyle.getDefStyleParams()[1];
        boolean z = cOUIIBubbleStyle instanceof COUIDefaultBubbleStyleImpl;
        int i4 = R.drawable.coui_white_sharp_edges_arrow_up_right;
        int i5 = R.drawable.coui_white_sharp_middle_arrow_up;
        if (z) {
            this.mArrowUpDrawable = context.getDrawable(i == 0 ? R.drawable.coui_blue_sharp_middle_arrow_up : i5);
            this.mArrowUpRightDrawable = context.getDrawable(i == 0 ? R.drawable.coui_blue_sharp_edges_arrow_up_right : i4);
        } else {
            this.mArrowUpDrawable = context.getDrawable(R.drawable.coui_white_sharp_middle_arrow_up);
            this.mArrowUpRightDrawable = context.getDrawable(R.drawable.coui_white_sharp_edges_arrow_up_right);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.COUIToolTips, i2, i3);
        int color = typedArrayObtainStyledAttributes.getColor(6, 0);
        final int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, -1);
        final int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, -1);
        final int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, -1);
        final int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, -1);
        this.mArrowOverflow = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        int dimensionPixelSize6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0);
        int dimensionPixelSize7 = typedArrayObtainStyledAttributes.getDimensionPixelSize(20, 0);
        int dimensionPixelSize8 = typedArrayObtainStyledAttributes.getDimensionPixelSize(21, 0);
        int dimensionPixelSize9 = typedArrayObtainStyledAttributes.getDimensionPixelSize(19, 0);
        int dimensionPixelSize10 = typedArrayObtainStyledAttributes.getDimensionPixelSize(18, 0);
        typedArrayObtainStyledAttributes.recycle();
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(cOUIIBubbleStyle.getLayoutId(), (ViewGroup) null);
        this.mMainPanel = viewGroup;
        viewGroup.setMinimumWidth(dimensionPixelSize6);
        final float attrDimensFloat = COUIContextUtil.getAttrDimensFloat(RoundCornerUtil.getSmoothStyleType() == 0 ? R.attr.couiRoundCornerMRadius : R.attr.couiRoundCornerM, context);
        this.mMainPanel.setBackgroundColor(color);
        this.mMainPanel.setPaddingRelative(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        this.mMainPanel.setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.tooltips.COUIToolTips.7
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Rect rect = new Rect(dimensionPixelSize, dimensionPixelSize2, view.getWidth() - dimensionPixelSize3, view.getHeight() - dimensionPixelSize4);
                if (RoundCornerUtil.getSmoothStyleType() != 1) {
                    if (RoundCornerUtil.getSmoothStyleType() == 0) {
                        new OplusOutline(outline).setSmoothRoundRect(rect, attrDimensFloat, COUIContextUtil.getFloat(R.dimen.coui_round_corner_m_weight, COUIToolTips.this.mContext));
                        return;
                    } else {
                        outline.setRoundRect(rect, attrDimensFloat);
                        return;
                    }
                }
                OplusOutlineAdapter oplusOutlineAdapter = new OplusOutlineAdapter(outline, 1);
                if (COUIVersionUtil.getOSVersionCode() > 37) {
                    oplusOutlineAdapter.setSmoothRoundRect(rect, COUIToolTips.this.mRadius17dpForOS16_1, 3.0f);
                } else {
                    oplusOutlineAdapter.setSmoothRoundRect(rect, attrDimensFloat);
                }
            }
        });
        this.mMainPanel.setClipToOutline(true);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.mContentContainer = frameLayout;
        frameLayout.setForceDarkAllowed(false);
        cOUIIBubbleStyle.initBubbleStyle(this.mMainPanel);
        if (this.mMainPanel.getLayoutDirection() == 1) {
            this.mViewportOffset = new Rect(dimensionPixelSize9, dimensionPixelSize8, dimensionPixelSize7, dimensionPixelSize10);
        } else {
            this.mViewportOffset = new Rect(dimensionPixelSize7, dimensionPixelSize8, dimensionPixelSize9, dimensionPixelSize10);
        }
        setClippingEnabled(false);
        setAnimationStyle(0);
        setElevation(context.getResources().getDimensionPixelOffset(R.dimen.support_shadow_size_level_four));
        setOnDismissListener(anonymousClass4);
        ImageView imageView = this.mArrowView;
        if (imageView != null) {
            imageView.setBackground(this.mArrowUpDrawable);
        }
        this.mIsOutLineBackgroundInPopupWindow = false;
        setElevationInPopupwindow(false);
        int dimensionPixelSize11 = context.getResources().getDimensionPixelSize(R.dimen.coui_tooltips_vertical_and_horizontal_gap_top) + dimensionPixelSize5;
        int dimensionPixelSize12 = context.getResources().getDimensionPixelSize(R.dimen.coui_tooltips_vertical_and_horizontal_gap_bottom) + dimensionPixelSize5;
        addSpacingControlUtil(dimensionPixelSize11, WindowSpacingControlHelper.AnchorViewTypeEnum.TOP);
        addSpacingControlUtil(dimensionPixelSize12, WindowSpacingControlHelper.AnchorViewTypeEnum.BOTTOM);
        addSpacingControlUtil(dimensionPixelSize5, WindowSpacingControlHelper.AnchorViewTypeEnum.START);
        addSpacingControlUtil(dimensionPixelSize5, WindowSpacingControlHelper.AnchorViewTypeEnum.END);
        addSpacingControlUtil(context.getResources().getDimensionPixelSize(R.dimen.coui_tooltips_navigation_margin), WindowSpacingControlHelper.AnchorViewTypeEnum.NAVIGATION);
        addSpacingControlUtil(context.getResources().getDimensionPixelSize(R.dimen.coui_tooltips_toolbar_margin), WindowSpacingControlHelper.AnchorViewTypeEnum.TOOLBAR);
        this.mIndicatorEmbedDistance = context.getResources().getDimensionPixelSize(R.dimen.coui_tooltips_indicator_embed_distance);
        this.mBubbleHorizontalPadding = context.getResources().getDimensionPixelSize(R.dimen.coui_tooltips_bubble_horizontal_padding);
        this.mEdgeExtraDistance = context.getResources().getDimensionPixelSize(R.dimen.coui_tooltips_edge_extra_distance);
        this.mRadius17dpForOS16_1 = context.getResources().getDimensionPixelSize(R.dimen.coui_tooltips_os_16_1_radius_17_dp);
    }

    private int getViewportHeight() {
        int height = getHeight();
        Rect rect = this.mViewportOffset;
        return (height - rect.top) + rect.bottom;
    }

    private int getViewportWidth() {
        int width = getWidth();
        Rect rect = this.mViewportOffset;
        return (width - rect.left) + rect.right;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setToolTipsAlphaProgress(float f) {
        float f2 = f / 10000.0f;
        this.mToolTipsAnimationAlphaProgress = f2;
        float f3 = 1.0f;
        float f4 = 0.0f;
        if (this.mIsEntering) {
            f4 = 1.0f;
            f3 = 0.0f;
        }
        this.mContentContainer.setAlpha(UIUtil.getConvertedFraction(f3, f4, f2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setToolTipsScaleProgress(float f) {
        float f2 = f / 10000.0f;
        this.mToolTipsAnimationScaleProgress = f2;
        float f3 = 1.0f;
        float f4 = 0.0f;
        if (this.mIsEntering) {
            f4 = 1.0f;
            f3 = 0.0f;
        }
        this.mContentContainer.setScaleX(UIUtil.getConvertedFraction(f3, f4, f2));
        this.mContentContainer.setScaleY(UIUtil.getConvertedFraction(f3, f4, this.mToolTipsAnimationScaleProgress));
    }

    public final void animateSpring(boolean z) {
        this.mIsEntering = z;
        this.mContentContainer.setPivotX(this.mPivotX * getWidth());
        this.mContentContainer.setPivotY(this.mPivotY * getHeight());
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this.mToolTipsScaleProperty, Float.valueOf(this.mToolTipsAnimationScaleProgress));
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(0.2f);
        cOUISpringForce.setResponse(0.4f);
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setStartValue(0.0f);
        cOUISpringAnimation.animateToFinalPosition(10000.0f);
        COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(this.mToolTipsAlphaProperty, Float.valueOf(this.mToolTipsAnimationAlphaProgress));
        COUISpringForce cOUISpringForce2 = new COUISpringForce();
        cOUISpringForce2.setBounce(0.2f);
        cOUISpringForce2.setResponse(0.3f);
        cOUISpringAnimation2.setSpring(cOUISpringForce2);
        cOUISpringAnimation2.setStartValue(0.0f);
        cOUISpringAnimation2.animateToFinalPosition(10000.0f);
    }

    public final void calculatePosition() throws Resources.NotFoundException {
        int viewportWidth;
        int iMax;
        int viewportHeight;
        int i;
        this.mParent.getWindowVisibleDisplayFrame(this.mViewPortOnScreen);
        View view = this.mParent;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.mOnLayoutChangeListener);
        }
        this.mParent.addOnLayoutChangeListener(this.mOnLayoutChangeListener);
        Rect rect = new Rect();
        this.mContentRectOnScreen = rect;
        this.mAnchor.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        this.mParentRectOnScreen = rect2;
        this.mParent.getGlobalVisibleRect(rect2);
        int[] iArr = new int[2];
        this.mParent.getLocationOnScreen(iArr);
        this.mContentRectOnScreen.offset(iArr[0], iArr[1]);
        this.mParentRectOnScreen.offset(iArr[0], iArr[1]);
        int[] iArr2 = new int[2];
        Rect rect3 = this.mContentRectOnScreen;
        this.mWindowSpacingControlHelper.setOriginCenterPoint(new int[]{rect3.left, rect3.top}, iArr2, this.mAnchor);
        int width = this.mAnchor.getWidth();
        int height = this.mAnchor.getHeight();
        Rect rect4 = this.mContentRectOnScreen;
        int i2 = iArr2[0];
        int i3 = width / 2;
        rect4.left = i2 - i3;
        int i4 = iArr2[1];
        int i5 = height / 2;
        rect4.top = i4 - i5;
        rect4.right = i2 + i3;
        rect4.bottom = i4 + i5;
        Rect rect5 = this.mViewPortOnScreen;
        rect5.left = Math.max(rect5.left, this.mParentRectOnScreen.left);
        Rect rect6 = this.mViewPortOnScreen;
        rect6.top = Math.max(rect6.top, this.mParentRectOnScreen.top);
        Rect rect7 = this.mViewPortOnScreen;
        rect7.right = Math.min(rect7.right, this.mParentRectOnScreen.right);
        Rect rect8 = this.mViewPortOnScreen;
        rect8.bottom = Math.min(rect8.bottom, this.mParentRectOnScreen.bottom);
        int paddingRight = this.mMainPanel.getPaddingRight() + this.mMainPanel.getPaddingLeft() + this.mBubbleStyle.getMaxWidth();
        int i6 = this.mShowDirection;
        if (i6 == 8) {
            paddingRight = Math.min((this.mMainPanel.getPaddingRight() + ((this.mViewPortOnScreen.right - this.mContentRectOnScreen.right) - this.mArrowOverflow)) - this.mBubbleHorizontalPadding, paddingRight);
        } else if (i6 == 16) {
            paddingRight = Math.min(((this.mContentRectOnScreen.left - this.mViewPortOnScreen.left) - this.mArrowOverflow) - (this.mBubbleHorizontalPadding - this.mMainPanel.getPaddingLeft()), paddingRight);
        }
        Rect rect9 = this.mViewPortOnScreen;
        int iMax2 = Math.max(Math.min(rect9.right - rect9.left, paddingRight), 0);
        this.mBubbleStyle.sizeBubbleStyle(iMax2, this.mMainPanel);
        this.mMainPanel.measure(0, 0);
        setWidth(this.mBubbleStyle.getRealWidth(iMax2, this.mMainPanel));
        int measuredHeight = this.mMainPanel.getMeasuredHeight();
        Rect rect10 = this.mViewPortOnScreen;
        setHeight(Math.min(measuredHeight, rect10.bottom - rect10.top));
        if (((this.mContentRectOnScreen.centerY() - (((this.mMainPanel.getPaddingTop() + getViewportHeight()) - this.mMainPanel.getPaddingBottom()) / 2)) + getViewportHeight()) - this.mMainPanel.getPaddingBottom() >= this.mViewPortOnScreen.bottom) {
            this.mShowDirection = 4;
            int paddingRight2 = this.mMainPanel.getPaddingRight() + this.mMainPanel.getPaddingLeft() + this.mBubbleStyle.getMaxWidth();
            Rect rect11 = this.mViewPortOnScreen;
            int iMax3 = Math.max(Math.min(rect11.right - rect11.left, paddingRight2), 0);
            this.mBubbleStyle.sizeBubbleStyle(iMax3, this.mMainPanel);
            this.mMainPanel.measure(0, 0);
            setWidth(this.mBubbleStyle.getRealWidth(iMax3, this.mMainPanel));
            setHeight(this.mMainPanel.getMeasuredHeight());
        }
        Rect rect12 = this.mContentRectOnScreen;
        this.mArrowType = -1;
        int anchorViewSpacing = this.mWindowSpacingControlHelper.isUtilMapInit() ? this.mWindowSpacingControlHelper.getAnchorViewSpacing(this.mWindowSpacingControlHelper.getAnchorViewTypeEnum(this.mAnchor)) : 0;
        int i7 = this.mShowDirection;
        if (i7 == 4) {
            viewportWidth = Math.min(rect12.centerX() - (getViewportWidth() / 2), this.mViewPortOnScreen.right - ((getViewportWidth() - this.mMainPanel.getPaddingRight()) + this.mBubbleHorizontalPadding));
            int i8 = rect12.top;
            Rect rect13 = this.mViewPortOnScreen;
            int i9 = i8 - rect13.top;
            int i10 = (rect13.bottom - rect12.bottom) - anchorViewSpacing;
            viewportHeight = getViewportHeight();
            if (i9 >= viewportHeight) {
                this.mArrowType = 4;
                i = rect12.top;
                iMax = i - viewportHeight;
            } else if (i10 >= viewportHeight) {
                this.mArrowType = 128;
                iMax = rect12.bottom;
            } else if (i9 > i10) {
                this.mArrowType = 4;
                iMax = this.mViewPortOnScreen.top;
                setHeight(i9);
            } else {
                this.mArrowType = 128;
                iMax = rect12.bottom;
                setHeight(i10);
            }
        } else if (i7 == 128) {
            viewportWidth = Math.min(rect12.centerX() - (getViewportWidth() / 2), this.mViewPortOnScreen.right - ((getViewportWidth() - this.mMainPanel.getPaddingRight()) + this.mBubbleHorizontalPadding));
            int i11 = rect12.top;
            Rect rect14 = this.mViewPortOnScreen;
            int i12 = i11 - rect14.top;
            int i13 = (rect14.bottom - rect12.bottom) - anchorViewSpacing;
            viewportHeight = getViewportHeight();
            if (i13 >= viewportHeight) {
                this.mArrowType = 128;
                iMax = rect12.bottom;
            } else if (i12 >= viewportHeight) {
                this.mArrowType = 4;
                i = rect12.top;
                iMax = i - viewportHeight;
            } else if (i12 > i13) {
                this.mArrowType = 4;
                iMax = this.mViewPortOnScreen.top;
                setHeight(i12);
            } else {
                this.mArrowType = 128;
                iMax = rect12.bottom;
                setHeight(i13);
            }
        } else {
            viewportWidth = i7 == 16 ? rect12.left - getViewportWidth() : rect12.right;
            iMax = Math.max(rect12.centerY() - (((this.mMainPanel.getPaddingTop() + getViewportHeight()) - this.mMainPanel.getPaddingBottom()) / 2), (this.mViewPortOnScreen.top + this.mViewportOffset.top) - this.mMainPanel.getPaddingTop());
        }
        this.mParent.getRootView().getLocationOnScreen(this.mTmpCoords);
        int[] iArr3 = this.mTmpCoords;
        int i14 = iArr3[0];
        int i15 = iArr3[1];
        this.mParent.getRootView().getLocationInWindow(this.mTmpCoords);
        int[] iArr4 = this.mTmpCoords;
        int i16 = iArr4[0];
        int i17 = iArr4[1];
        int[] iArr5 = this.mWindowLocationOnScreen;
        int i18 = i14 - i16;
        iArr5[0] = i18;
        int i19 = i15 - i17;
        iArr5[1] = i19;
        int i20 = viewportWidth - i18;
        Rect rect15 = this.mViewportOffset;
        int i21 = i20 - rect15.left;
        int i22 = (iMax - i19) - rect15.top;
        int i23 = this.mShowDirection;
        if (i23 == 8) {
            checkViewTypeEnum(WindowSpacingControlHelper.AnchorViewTypeEnum.END);
            i21 += this.mArrowOverflow;
        } else if (i23 == 16) {
            checkViewTypeEnum(WindowSpacingControlHelper.AnchorViewTypeEnum.START);
            i21 -= this.mArrowOverflow;
        } else {
            int i24 = this.mArrowType;
            if (i24 == 4) {
                checkViewTypeEnum(WindowSpacingControlHelper.AnchorViewTypeEnum.TOP);
                i22 -= this.mArrowOverflow;
            } else if (i24 == 128) {
                checkViewTypeEnum(WindowSpacingControlHelper.AnchorViewTypeEnum.BOTTOM);
                i22 += this.mArrowOverflow;
            }
        }
        this.mCoordsOnWindow.set(Math.max(this.mBubbleHorizontalPadding - this.mMainPanel.getPaddingLeft(), i21), Math.max(0, i22));
        Rect rect16 = this.mContentRectOnScreen;
        boolean z = this.mHasIndicator;
        this.mContentContainer.removeAllViews();
        this.mContentContainer.addView(this.mMainPanel);
        if (z) {
            int i25 = this.mAnchor.getLayoutDirection() == 1 ? -0 : 0;
            int i26 = this.mShowDirection;
            if (i26 != 128 && i26 != 4) {
                i25 = 0;
            }
            this.mArrowView = new ImageView(this.mContext);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            int i27 = this.mShowDirection;
            int i28 = R.attr.couiRoundCornerM;
            if (i27 == 4 || i27 == 128) {
                this.mParent.getRootView().getLocationOnScreen(this.mTmpCoords);
                int i29 = this.mTmpCoords[0];
                this.mParent.getRootView().getLocationInWindow(this.mTmpCoords);
                layoutParams.leftMargin = (((rect16.centerX() - this.mCoordsOnWindow.x) - (i29 - this.mTmpCoords[0])) - (this.mArrowUpDrawable.getIntrinsicWidth() / 2)) + i25;
                layoutParams.rightMargin = (getWidth() - layoutParams.leftMargin) - this.mArrowUpDrawable.getIntrinsicWidth();
                int i30 = rect16.top - this.mWindowLocationOnScreen[1];
                Context context = this.mContext;
                if (RoundCornerUtil.isVersionSupport()) {
                    i28 = R.attr.couiRoundCornerMRadius;
                }
                float attrDimensFloat = COUIContextUtil.getAttrDimensFloat(i28, context);
                float paddingLeft = this.mMainPanel.getPaddingLeft();
                float paddingRight3 = this.mMainPanel.getPaddingRight();
                if (this.mCoordsOnWindow.y >= i30) {
                    float f = layoutParams.leftMargin;
                    float f2 = this.mEdgeExtraDistance;
                    if (f < paddingLeft + attrDimensFloat + f2) {
                        if (this.mArrowUpLeftDrawable == null) {
                            this.mArrowUpLeftDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 0.0f, true);
                        }
                        this.mArrowView.setBackground(this.mArrowUpLeftDrawable);
                        layoutParams.leftMargin = Math.max((int) (attrDimensFloat + paddingRight3 + this.mEdgeExtraDistance), this.mContentRectOnScreen.centerX());
                        layoutParams.rightMargin = (getWidth() - layoutParams.leftMargin) - this.mArrowUpLeftDrawable.getIntrinsicWidth();
                        layoutParams.topMargin = (this.mMainPanel.getPaddingTop() - this.mArrowUpLeftDrawable.getIntrinsicHeight()) + this.mIndicatorEmbedDistance;
                    } else {
                        float f3 = layoutParams.rightMargin;
                        float f4 = attrDimensFloat + paddingRight3;
                        float f5 = f2 + f4;
                        ImageView imageView = this.mArrowView;
                        if (f3 < f5) {
                            imageView.setBackground(this.mArrowUpRightDrawable);
                            layoutParams.rightMargin = Math.max((int) (f4 + this.mEdgeExtraDistance), UIUtil.getScreenWidthMetrics(this.mContext) - this.mContentRectOnScreen.centerX());
                            layoutParams.leftMargin = (getWidth() - layoutParams.rightMargin) - this.mArrowUpRightDrawable.getIntrinsicWidth();
                            layoutParams.topMargin = (this.mMainPanel.getPaddingTop() - this.mArrowUpRightDrawable.getIntrinsicHeight()) + this.mIndicatorEmbedDistance;
                        } else {
                            imageView.setBackground(this.mArrowUpDrawable);
                            layoutParams.topMargin = (this.mMainPanel.getPaddingTop() - this.mArrowUpDrawable.getIntrinsicHeight()) + this.mIndicatorEmbedDistance;
                        }
                    }
                    layoutParams.topMargin += 0;
                } else {
                    layoutParams.gravity = 80;
                    if (layoutParams.leftMargin < paddingLeft + attrDimensFloat + this.mEdgeExtraDistance) {
                        if (this.mArrowDownLeftDrawable == null) {
                            this.mArrowDownLeftDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 180.0f, false);
                        }
                        this.mArrowView.setBackground(this.mArrowDownLeftDrawable);
                        layoutParams.leftMargin = Math.max((int) (attrDimensFloat + paddingRight3 + this.mEdgeExtraDistance), this.mContentRectOnScreen.centerX());
                        layoutParams.rightMargin = (getWidth() - layoutParams.leftMargin) - this.mArrowDownLeftDrawable.getIntrinsicWidth();
                        layoutParams.bottomMargin = (this.mMainPanel.getPaddingBottom() - this.mArrowDownLeftDrawable.getIntrinsicHeight()) + this.mIndicatorEmbedDistance;
                    } else {
                        float f6 = attrDimensFloat + paddingRight3;
                        if (layoutParams.rightMargin < f6) {
                            if (this.mArrowDownRightDrawable == null) {
                                this.mArrowDownRightDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 180.0f, true);
                            }
                            this.mArrowView.setBackground(this.mArrowDownRightDrawable);
                            layoutParams.rightMargin = Math.max((int) (f6 + this.mEdgeExtraDistance), UIUtil.getScreenWidthMetrics(this.mContext) - this.mContentRectOnScreen.centerX());
                            layoutParams.leftMargin = (getWidth() - layoutParams.rightMargin) - this.mArrowDownRightDrawable.getIntrinsicWidth();
                            layoutParams.bottomMargin = (this.mMainPanel.getPaddingBottom() - this.mArrowDownRightDrawable.getIntrinsicHeight()) + this.mIndicatorEmbedDistance;
                        } else {
                            if (this.mArrowDownDrawable == null) {
                                this.mArrowDownDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpDrawable, 180.0f, false);
                            }
                            this.mArrowView.setBackground(this.mArrowDownDrawable);
                            layoutParams.bottomMargin = (this.mMainPanel.getPaddingBottom() - this.mArrowDownDrawable.getIntrinsicHeight()) + this.mIndicatorEmbedDistance;
                        }
                    }
                    layoutParams.bottomMargin -= 0;
                }
            } else if (i27 == 16) {
                if (this.mArrowRightDrawable == null) {
                    this.mArrowRightDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpDrawable, 90.0f, false);
                }
                layoutParams.rightMargin = ((this.mMainPanel.getPaddingRight() - this.mArrowRightDrawable.getIntrinsicWidth()) - i25) + this.mIndicatorEmbedDistance;
                layoutParams.leftMargin = ((getWidth() - layoutParams.rightMargin) - this.mArrowRightDrawable.getIntrinsicWidth()) - this.mIndicatorEmbedDistance;
                layoutParams.topMargin = ((rect16.centerY() - this.mCoordsOnWindow.y) - this.mWindowLocationOnScreen[1]) - (this.mArrowRightDrawable.getIntrinsicHeight() / 2);
                layoutParams.bottomMargin = (getHeight() - layoutParams.topMargin) - this.mArrowRightDrawable.getIntrinsicHeight();
                Context context2 = this.mContext;
                if (RoundCornerUtil.isVersionSupport()) {
                    i28 = R.attr.couiRoundCornerMRadius;
                }
                float attrDimensFloat2 = COUIContextUtil.getAttrDimensFloat(i28, context2);
                float paddingTop = this.mMainPanel.getPaddingTop();
                float paddingBottom = this.mMainPanel.getPaddingBottom();
                float f7 = paddingTop + attrDimensFloat2;
                if (layoutParams.topMargin < f7) {
                    if (this.mArrowRightUpDrawable == null) {
                        this.mArrowRightUpDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 90.0f, true);
                    }
                    this.mArrowView.setBackground(this.mArrowRightUpDrawable);
                    layoutParams.topMargin = (int) f7;
                    layoutParams.bottomMargin = (getHeight() - layoutParams.topMargin) - this.mArrowRightUpDrawable.getIntrinsicHeight();
                } else {
                    float f8 = attrDimensFloat2 + paddingBottom;
                    if (layoutParams.bottomMargin < f8) {
                        if (this.mArrowRightDownDrawable == null) {
                            this.mArrowRightDownDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 90.0f, false);
                        }
                        this.mArrowView.setBackground(this.mArrowRightDownDrawable);
                        layoutParams.bottomMargin = (int) f8;
                        layoutParams.topMargin = (getHeight() - layoutParams.bottomMargin) - this.mArrowRightDownDrawable.getIntrinsicHeight();
                    } else {
                        this.mArrowView.setBackground(this.mArrowRightDrawable);
                    }
                }
                layoutParams.topMargin += 0;
            } else {
                if (this.mArrowLeftDrawable == null) {
                    this.mArrowLeftDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpDrawable, 270.0f, false);
                }
                layoutParams.leftMargin = (this.mMainPanel.getPaddingLeft() - this.mArrowLeftDrawable.getIntrinsicWidth()) + i25 + this.mIndicatorEmbedDistance;
                layoutParams.rightMargin = ((getWidth() - layoutParams.leftMargin) - this.mArrowLeftDrawable.getIntrinsicWidth()) - this.mIndicatorEmbedDistance;
                layoutParams.topMargin = ((rect16.centerY() - this.mCoordsOnWindow.y) - this.mWindowLocationOnScreen[1]) - (this.mArrowLeftDrawable.getIntrinsicHeight() / 2);
                layoutParams.bottomMargin = (getHeight() - layoutParams.topMargin) - this.mArrowLeftDrawable.getIntrinsicHeight();
                Context context3 = this.mContext;
                if (RoundCornerUtil.isVersionSupport()) {
                    i28 = R.attr.couiRoundCornerMRadius;
                }
                float attrDimensFloat3 = COUIContextUtil.getAttrDimensFloat(i28, context3);
                float paddingTop2 = this.mMainPanel.getPaddingTop();
                float paddingBottom2 = this.mMainPanel.getPaddingBottom();
                float f9 = paddingTop2 + attrDimensFloat3;
                if (layoutParams.topMargin < f9) {
                    if (this.mArrowLeftUpDrawable == null) {
                        this.mArrowLeftUpDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 270.0f, false);
                    }
                    this.mArrowView.setBackground(this.mArrowLeftUpDrawable);
                    layoutParams.topMargin = (int) f9;
                    layoutParams.bottomMargin = (getHeight() - layoutParams.topMargin) - this.mArrowLeftUpDrawable.getIntrinsicHeight();
                } else if (layoutParams.bottomMargin < attrDimensFloat3 + paddingBottom2) {
                    if (this.mArrowLeftDownDrawable == null) {
                        this.mArrowLeftDownDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 270.0f, true);
                    }
                    this.mArrowView.setBackground(this.mArrowLeftDownDrawable);
                    layoutParams.bottomMargin = (int) f9;
                    layoutParams.topMargin = (getHeight() - layoutParams.bottomMargin) - this.mArrowLeftDownDrawable.getIntrinsicHeight();
                } else {
                    this.mArrowView.setBackground(this.mArrowLeftDrawable);
                }
                layoutParams.topMargin += 0;
            }
            this.mContentContainer.addView(this.mArrowView, layoutParams);
            ImageView imageView2 = this.mArrowView;
            if (imageView2 != null) {
                imageView2.forceHasOverlappingRendering(false);
            }
        }
        setContentView(this.mContentContainer);
        int i31 = this.mShowDirection;
        if (i31 == 4 || i31 == 128) {
            if ((this.mContentRectOnScreen.centerX() - this.mWindowLocationOnScreen[0]) - this.mCoordsOnWindow.x >= getViewportWidth()) {
                this.mPivotX = 1.0f;
            } else if (getViewportWidth() != 0) {
                int iCenterX = (this.mContentRectOnScreen.centerX() - this.mWindowLocationOnScreen[0]) - this.mCoordsOnWindow.x;
                if (iCenterX <= 0) {
                    iCenterX = -iCenterX;
                }
                this.mPivotX = iCenterX / getViewportWidth();
            } else {
                this.mPivotX = 0.5f;
            }
            if (this.mCoordsOnWindow.y >= this.mContentRectOnScreen.top - this.mWindowLocationOnScreen[1]) {
                this.mPivotY = 0.0f;
            } else {
                this.mPivotY = 1.0f;
            }
        } else {
            this.mPivotX = i31 == 16 ? 1.0f : 0.0f;
            this.mPivotY = ((this.mContentRectOnScreen.centerY() - this.mCoordsOnWindow.y) - this.mWindowLocationOnScreen[1]) / getViewportHeight();
        }
        ViewGroup viewGroup = this.mMainPanel;
        int dimensionPixelOffset = this.mContext.getResources().getDimensionPixelOffset(R.dimen.support_shadow_size_level_four);
        this.mContext.getResources().getDimensionPixelOffset(R.dimen.support_shadow_size_level_two);
        ShadowUtils.setElevationToView(viewGroup, 3, dimensionPixelOffset, this.mContext.getColor(R.color.coui_tool_tips_shadow_color));
        ImageView imageView3 = this.mArrowView;
        int dimensionPixelOffset2 = this.mContext.getResources().getDimensionPixelOffset(R.dimen.support_shadow_size_level_four);
        this.mContext.getResources().getDimensionPixelOffset(R.dimen.support_shadow_size_level_two);
        ShadowUtils.setElevationToView(imageView3, 3, dimensionPixelOffset2, this.mContext.getColor(R.color.coui_tool_tips_shadow_color));
        animateSpring(true);
        boolean z2 = this.mAnchor.getLayoutDirection() == 1;
        Point point = this.mCoordsOnWindow;
        if (z2) {
            point.x = point.x;
        } else {
            point.x = point.x;
        }
        point.y = point.y;
    }

    public final void checkViewTypeEnum(WindowSpacingControlHelper.AnchorViewTypeEnum anchorViewTypeEnum) {
        WindowSpacingControlHelper.AnchorViewTypeEnum anchorViewTypeEnum2 = this.mWindowSpacingControlHelper.getAnchorViewTypeEnum(this.mAnchor);
        if (anchorViewTypeEnum2 == WindowSpacingControlHelper.AnchorViewTypeEnum.TOOLBAR || anchorViewTypeEnum2 == WindowSpacingControlHelper.AnchorViewTypeEnum.NAVIGATION) {
            return;
        }
        this.mArrowOverflow = this.mWindowSpacingControlHelper.isUtilMapInit() ? this.mWindowSpacingControlHelper.getAnchorViewSpacing(anchorViewTypeEnum) : 0;
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        View view = this.mParent;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.mOnLayoutChangeListener);
        }
        if (this.mIsDismissing) {
            dismissPopupWindow();
            this.mIsDismissing = false;
            return;
        }
        ShadowUtils.clearShadow(this.mMainPanel);
        ShadowUtils.clearShadow(this.mArrowView);
        animateSpring(false);
        this.mIsDismissing = true;
        if (isTouchable()) {
            setTouchable(false);
            update();
            this.mIfNeedResetTouchableToTrue = true;
        }
        this.mContentContainer.removeCallbacks(this.mCheckAnimateExit);
        this.mContentContainer.postDelayed(this.mCheckAnimateExit, 320L);
    }

    public final void dismissPopupWindow() {
        this.mBubbleStyle.dismissWindow();
        View view = this.mParent;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.mOnLayoutChangeListener);
        }
        this.mParent = null;
        super.dismiss();
        this.mContentContainer.removeAllViews();
        this.mContentContainer.removeCallbacks(this.mCheckAnimateExit);
    }

    @Deprecated
    public TextView getContentTv() {
        return this.mBubbleStyle.getContentView();
    }

    @Deprecated
    public ImageView getDismissIv() {
        return this.mBubbleStyle.getDismissIv();
    }

    @Override // com.coui.appcompat.poplist.COUIPopupWindow
    public final void initPopupWindowBackground(Context context, TypedArray typedArray) {
        setBackgroundDrawable(new ColorDrawable(0));
    }

    public final void refreshWhileLayoutChange() {
        Activity activityContextToActivity = UIUtil.contextToActivity(this.mContext);
        if (activityContextToActivity != null && (activityContextToActivity.isFinishing() || activityContextToActivity.isDestroyed())) {
            COUILog.e("COUIToolTips", "activity is not active when refreshWhileLayoutChange");
            return;
        }
        View view = this.mAnchor;
        if (view != null) {
            boolean localVisibleRect = view.getLocalVisibleRect(new Rect());
            int visibility = view.getVisibility();
            boolean zIsShown = view.isShown();
            if (localVisibleRect && visibility == 0 && zIsShown) {
                calculatePosition();
                Point point = this.mCoordsOnWindow;
                update(point.x, point.y, getWidth(), getHeight());
                return;
            }
        }
        dismissPopupWindow();
        this.mIsDismissing = false;
        COUILog.e("COUIToolTips", "mAnchor is now visible, so dismiss it.");
    }

    public void setArrowOverflow(int i) {
        this.mArrowOverflow = i;
    }

    public void setBackgroundColor(ColorStateList colorStateList) {
        ViewGroup viewGroup = this.mMainPanel;
        if (viewGroup != null) {
            this.mMainPanel.setBackgroundColor(colorStateList.getColorForState(viewGroup.getDrawableState(), 0));
        }
        ImageView imageView = this.mArrowView;
        if (imageView != null) {
            Drawable background = imageView.getBackground();
            if ((background instanceof VectorDrawable) || (background instanceof BitmapDrawable)) {
                background.setTintList(colorStateList);
                this.mArrowView.invalidate();
            }
        }
    }

    public void setContent(CharSequence charSequence) {
        this.mBubbleStyle.setContentText(charSequence);
    }

    public void setContentRes(int i) {
        this.mBubbleStyle.setContentTextRes(i);
    }

    @Deprecated
    public void setContentTextColor(int i) {
        setContentTextColor(ColorStateList.valueOf(i));
    }

    @Deprecated
    public void setDelay(int i) {
    }

    public void setDismissOnTouchOutside(boolean z) {
        if (z) {
            setTouchable(true);
            setFocusable(true);
            setOutsideTouchable(true);
        } else {
            setFocusable(false);
            setOutsideTouchable(false);
        }
        update();
    }

    public void setDismissTextRes(int i) {
        this.mBubbleStyle.setDismissTextRes(i);
    }

    public void setOnCloseIconClickListener(OnCloseIconClickListener onCloseIconClickListener) {
        this.mOnCloseIconClickListener = onCloseIconClickListener;
    }

    public void setTitleRes(int i) {
        this.mBubbleStyle.setTitleRes(i);
    }

    public final void showToolTips() throws Resources.NotFoundException {
        Activity activityContextToActivity = UIUtil.contextToActivity(this.mContext);
        if (activityContextToActivity == null || !(activityContextToActivity.isFinishing() || activityContextToActivity.isDestroyed())) {
            calculatePosition();
            View view = this.mParent;
            Point point = this.mCoordsOnWindow;
            showAtLocation(view, 0, point.x, point.y);
            ViewGroup viewGroup = this.mContentContainer;
            if (viewGroup != null) {
                viewGroup.forceHasOverlappingRendering(false);
            }
            for (ViewParent parent = this.mContentContainer.getParent(); parent != null && (parent instanceof ViewGroup); parent = parent.getParent()) {
                ViewGroup viewGroup2 = (ViewGroup) parent;
                viewGroup2.setClipToOutline(false);
                viewGroup2.setClipChildren(false);
                ((View) parent).forceHasOverlappingRendering(false);
            }
        }
    }

    public final void showWithDirection(View view, int i, boolean z) {
        if (isShowing()) {
            return;
        }
        if (this.mIfNeedResetTouchableToTrue) {
            setTouchable(true);
            update();
            this.mIfNeedResetTouchableToTrue = false;
        }
        WindowSpacingControlHelper.AnchorViewTypeEnum anchorViewTypeEnum = this.mWindowSpacingControlHelper.getAnchorViewTypeEnum(view);
        if (anchorViewTypeEnum == WindowSpacingControlHelper.AnchorViewTypeEnum.TOOLBAR) {
            this.mArrowOverflow = this.mWindowSpacingControlHelper.isUtilMapInit() ? this.mWindowSpacingControlHelper.getAnchorViewSpacing(anchorViewTypeEnum) : 0;
        } else if (anchorViewTypeEnum == WindowSpacingControlHelper.AnchorViewTypeEnum.NAVIGATION) {
            this.mArrowOverflow = this.mWindowSpacingControlHelper.isUtilMapInit() ? this.mWindowSpacingControlHelper.getAnchorViewSpacing(view, anchorViewTypeEnum) : 0;
        }
        this.mParent = view.getRootView();
        this.mHasIndicator = z;
        this.mShowDirection = i;
        if (i == 32 || i == 64) {
            int layoutDirection = view.getLayoutDirection();
            int i2 = this.mShowDirection;
            if (layoutDirection == 1) {
                this.mShowDirection = i2 == 32 ? 8 : 16;
            } else {
                this.mShowDirection = i2 != 32 ? 8 : 16;
            }
        } else if (i == 256) {
            this.mShowDirection = 4;
        }
        this.mAnchor = view;
        try {
            showToolTips();
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("showToolTips fail,e:"), "COUIToolTips");
        }
        this.mContentContainer.removeCallbacks(this.mCheckAnimateExit);
    }

    public void setContent(View view) {
        this.mBubbleStyle.setContentView(view);
    }

    @Deprecated
    public void setContentTextColor(ColorStateList colorStateList) {
        this.mBubbleStyle.setContentTextColor(colorStateList);
    }

    public void setBackgroundColor(int i) {
        setBackgroundColor(ColorStateList.valueOf(i));
    }

    public COUIToolTips(Context context) {
        this(context, 0);
    }

    public COUIToolTips(Context context, int i) {
        COUIDefaultBubbleStyleImpl cOUIDefaultBubbleStyleImpl = new COUIDefaultBubbleStyleImpl();
        cOUIDefaultBubbleStyleImpl.mDefStyleParams = new int[2];
        cOUIDefaultBubbleStyleImpl.mContentText = null;
        cOUIDefaultBubbleStyleImpl.mContentTextResId = 0;
        this(context, i, cOUIDefaultBubbleStyleImpl);
    }
}
