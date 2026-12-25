package com.coui.appcompat.snackbar;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class COUISnackBar extends RelativeLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final int DEFAULT_ACTION_MARGIN_HORIZONTAL_END;
    public final int DEFAULT_ACTION_MARGIN_TOP_HORIZONTAL;
    public final int DEFAULT_ACTION_MARGIN_TOP_HORIZONTAL_TINY;
    public final int DEFAULT_CONTENT_MARGIN_HORIZONTAL;
    public final int DEFAULT_CONTEXT_MARGIN_START_WITH_ICON;
    public final int DEFAULT_ICON_WIDTH;
    public final boolean isAdjustLayout;
    public TextView mActionView;
    public AutoDismissRunnable mAutoDismissRunnable;
    public ViewGroup mCOUISnackBarParent;
    public int mCardMarginEnd;
    public int mCardMarginStart;
    public String mContentText;
    public int mContentTextWidth;
    public TextView mContentView;
    public int mDuration;
    public ImageView mIconDrawableView;
    public boolean mIsDefaultRadius;
    public boolean mIsEntering;
    public boolean mIsTiny;
    public int mLastLayoutType;
    public OnStatusChangeListener mOnStatusChangeListener;
    public final Rect mRect;
    public final ResponsiveUIModel mResponsiveUIModel;
    public View mRootView;
    public float mSnackBarAnimationProgress;
    public ViewGroup mSnackBarLayout;
    public final AnonymousClass2 mSnackBarProperty;
    public COUISpringAnimation mSpringAnimation;
    public boolean mWithoutAnima;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.snackbar.COUISnackBar$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements COUIDynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ COUISnackBar this$0;
        public /* synthetic */ boolean val$isEntering;

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            if (this.val$isEntering) {
                return;
            }
            COUISnackBar cOUISnackBar = this.this$0;
            int i = COUISnackBar.$r8$clinit;
            ViewGroup viewGroup = cOUISnackBar.mSnackBarLayout;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            ViewGroup viewGroup2 = cOUISnackBar.mCOUISnackBarParent;
            if (viewGroup2 != null) {
                viewGroup2.removeView(cOUISnackBar.mRootView);
            }
            OnStatusChangeListener onStatusChangeListener = cOUISnackBar.mOnStatusChangeListener;
            if (onStatusChangeListener != null) {
                onStatusChangeListener.onDismissed(cOUISnackBar);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.snackbar.COUISnackBar$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass3 implements View.OnClickListener {
        public /* synthetic */ COUISnackBar this$0;
        public /* synthetic */ View.OnClickListener val$listener;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.val$listener.onClick(view);
            COUISnackBar cOUISnackBar = this.this$0;
            cOUISnackBar.dismiss(cOUISnackBar.mWithoutAnima);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class AutoDismissRunnable implements Runnable {
        public /* synthetic */ COUISnackBar this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.dismiss();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnStatusChangeListener {
        void onDismissed(COUISnackBar cOUISnackBar);

        void onShown(COUISnackBar cOUISnackBar);
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [com.coui.appcompat.snackbar.COUISnackBar$2] */
    public COUISnackBar(Context context) throws Resources.NotFoundException {
        super(context);
        getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_max_width);
        getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_child_margin_vertical);
        this.DEFAULT_CONTENT_MARGIN_HORIZONTAL = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_child_margin_horizontal_start);
        getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_margin_vertical);
        this.DEFAULT_CONTEXT_MARGIN_START_WITH_ICON = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_context_margin_start_with_icon);
        this.DEFAULT_ICON_WIDTH = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_icon_width);
        this.DEFAULT_ACTION_MARGIN_TOP_HORIZONTAL = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_margin_top_horizontal);
        this.DEFAULT_ACTION_MARGIN_TOP_HORIZONTAL_TINY = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_margin_top_horizontal_tiny);
        getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_margin_horizontal_start);
        this.DEFAULT_ACTION_MARGIN_HORIZONTAL_END = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_margin_horizontal_end);
        this.mWithoutAnima = false;
        this.mRect = new Rect();
        this.mResponsiveUIModel = new ResponsiveUIModel(getContext(), 0, 0);
        this.mIsDefaultRadius = true;
        this.isAdjustLayout = true;
        this.mSnackBarAnimationProgress = 0.0f;
        this.mLastLayoutType = -1;
        this.mSnackBarProperty = new FloatPropertyCompat() { // from class: com.coui.appcompat.snackbar.COUISnackBar.2
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                return COUISnackBar.this.mSnackBarAnimationProgress;
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                COUISnackBar.this.setSnackBarProgress(f);
            }
        };
        initCOUISnackBar(context, null);
    }

    private int getContainerWidth() {
        int paddingRight = this.mSnackBarLayout.getPaddingRight() + this.mSnackBarLayout.getPaddingLeft() + this.mContentTextWidth;
        if (this.mActionView.getVisibility() == 0) {
            paddingRight += this.mActionView.getMeasuredWidth() + this.DEFAULT_ACTION_MARGIN_HORIZONTAL_END;
        }
        return this.mIconDrawableView.getDrawable() != null ? this.DEFAULT_ICON_WIDTH + this.DEFAULT_CONTEXT_MARGIN_START_WITH_ICON + paddingRight : paddingRight;
    }

    private int getMaxWidth() {
        getWindowVisibleDisplayFrame(this.mRect);
        this.mResponsiveUIModel.rebuild(Math.max(0, this.mRect.width()), Math.max(0, this.mRect.height())).chooseMargin(MarginType.MARGIN_SMALL);
        return this.mResponsiveUIModel.calculateGridWidth(6);
    }

    public static int getViewTotalHeight(View view) {
        if (view == null) {
            return 0;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[LOOP:0: B:3:0x0011->B:44:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.coui.appcompat.snackbar.COUISnackBar make(android.view.View r6, java.lang.String r7) throws android.content.res.Resources.NotFoundException {
        /*
            android.content.Context r0 = r6.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r2 = 2131167527(0x7f070927, float:1.794933E38)
            int r1 = r1.getDimensionPixelSize(r2)
            r2 = 0
            r3 = r2
        L11:
            boolean r4 = r6 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            if (r4 == 0) goto L18
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            goto L3a
        L18:
            boolean r4 = r6 instanceof android.widget.FrameLayout
            if (r4 == 0) goto L2b
            int r3 = r6.getId()
            r4 = 16908290(0x1020002, float:2.3877235E-38)
            if (r3 != r4) goto L28
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            goto L3a
        L28:
            r3 = r6
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
        L2b:
            android.view.ViewParent r6 = r6.getParent()
            boolean r4 = r6 instanceof android.view.View
            if (r4 == 0) goto L36
            android.view.View r6 = (android.view.View) r6
            goto L37
        L36:
            r6 = r2
        L37:
            if (r6 != 0) goto L11
            r6 = r3
        L3a:
            if (r6 == 0) goto Lbc
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r0.getTheme()
            r4 = 2130969328(0x7f0402f0, float:1.7547335E38)
            r5 = 1
            boolean r3 = r3.resolveAttribute(r4, r2, r5)
            if (r3 == 0) goto L5c
            android.content.res.Resources$Theme r3 = r0.getTheme()
            r4 = 2130969314(0x7f0402e2, float:1.7547306E38)
            boolean r2 = r3.resolveAttribute(r4, r2, r5)
            if (r2 != 0) goto L6c
        L5c:
            android.view.ContextThemeWrapper r2 = new android.view.ContextThemeWrapper
            r3 = 2132019095(0x7f140797, float:1.9676515E38)
            r2.<init>(r0, r3)
            java.lang.String r0 = "COUISnackBar"
            java.lang.String r3 = "Expected theme to define couiColorSurfaceTop and couiColorPrimaryNeutral."
            android.util.Log.e(r0, r3)
            r0 = r2
        L6c:
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r2 = 2131558725(0x7f0d0145, float:1.8742774E38)
            r3 = 0
            android.view.View r0 = r0.inflate(r2, r6, r3)
            com.coui.appcompat.snackbar.COUISnackBar r0 = (com.coui.appcompat.snackbar.COUISnackBar) r0
            r0.setContentText(r7)
            r0.setDuration(r3)
            r0.setParent(r6)
            android.view.ViewGroup$LayoutParams r7 = r0.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            r7.bottomMargin = r1
            int r2 = r0.getHeight()
            int r2 = r2 + r1
            float r1 = (float) r2
            r0.setTranslationY(r1)
            r1 = r3
            r2 = r1
        L96:
            int r4 = r6.getChildCount()
            if (r1 >= r4) goto Lb6
            android.view.View r4 = r6.getChildAt(r1)
            boolean r4 = r4 instanceof com.coui.appcompat.snackbar.COUISnackBar
            if (r4 == 0) goto Lb3
            android.view.View r2 = r6.getChildAt(r1)
            int r2 = r2.getVisibility()
            r4 = 8
            if (r2 == r4) goto Lb2
            r2 = r5
            goto Lb3
        Lb2:
            r2 = r3
        Lb3:
            int r1 = r1 + 1
            goto L96
        Lb6:
            if (r2 != 0) goto Lbb
            r6.addView(r0, r7)
        Lbb:
            return r0
        Lbc:
            java.lang.String r6 = "No suitable parent found from the given view. Please provide a valid view."
            okio.Path$$ExternalSyntheticBUOutline0.m(r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.snackbar.COUISnackBar.make(android.view.View, java.lang.String):com.coui.appcompat.snackbar.COUISnackBar");
    }

    private void setActionText(String str) {
        this.mActionView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSnackBarProgress(float f) {
        float f2;
        this.mSnackBarAnimationProgress = f;
        float f3 = f / 10000.0f;
        float f4 = 0.8f;
        float f5 = 0.0f;
        float f6 = 1.0f;
        if (this.mIsEntering) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
            f5 = 1.0f;
            f6 = 0.8f;
            f4 = 1.0f;
        }
        this.mSnackBarLayout.setScaleX(UIUtil.getConvertedFraction(f4, f6, f3));
        this.mSnackBarLayout.setScaleY(UIUtil.getConvertedFraction(f4, f6, f3));
        this.mSnackBarLayout.setAlpha(UIUtil.getConvertedFraction(f5, f2, f3));
    }

    private void setTinyParams(TextView textView) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        marginLayoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_margin_bottom_single_lines_tiny);
        marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_margin_bottom_single_lines_tiny);
        textView.setLayoutParams(marginLayoutParams);
        textView.setPadding(textView.getPaddingStart(), 0, textView.getPaddingEnd(), 0);
    }

    public final void alignCenter(int i, View view) {
        if (view == null || getViewTotalHeight(view) == i) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        int measuredHeight = (i - view.getMeasuredHeight()) / 2;
        if (this.mLastLayoutType != 0) {
            view.offsetTopAndBottom(measuredHeight - layoutParams.topMargin);
        }
        layoutParams.topMargin = measuredHeight;
        layoutParams.bottomMargin = measuredHeight;
    }

    public final void animateSpring(boolean z) {
        this.mIsEntering = z;
        this.mSpringAnimation = new COUISpringAnimation(this.mSnackBarProperty, Float.valueOf(this.mSnackBarAnimationProgress));
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(0.0f);
        if (z) {
            cOUISpringForce.setResponse(0.3f);
        } else {
            cOUISpringForce.setResponse(0.25f);
        }
        this.mSpringAnimation.setSpring(cOUISpringForce);
        COUISpringAnimation cOUISpringAnimation = this.mSpringAnimation;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$isEntering = z;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(anonymousClass1);
        this.mSpringAnimation.setStartValue(0.0f);
        this.mSpringAnimation.animateToFinalPosition(10000.0f);
    }

    public final void dismiss(boolean z) {
        if (!z) {
            dismiss();
            return;
        }
        COUISpringAnimation cOUISpringAnimation = this.mSpringAnimation;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning && !this.mIsEntering) {
            cOUISpringAnimation.cancel();
        }
        AutoDismissRunnable autoDismissRunnable = this.mAutoDismissRunnable;
        if (autoDismissRunnable != null) {
            removeCallbacks(autoDismissRunnable);
        }
        ViewGroup viewGroup = this.mSnackBarLayout;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.mCOUISnackBarParent;
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.mRootView);
        }
        OnStatusChangeListener onStatusChangeListener = this.mOnStatusChangeListener;
        if (onStatusChangeListener != null) {
            onStatusChangeListener.onDismissed(this);
        }
    }

    public String getActionText() {
        return String.valueOf(this.mActionView.getText());
    }

    public TextView getActionView() {
        return this.mActionView;
    }

    public String getContentText() {
        return String.valueOf(this.mContentView.getText());
    }

    public TextView getContentView() {
        return this.mContentView;
    }

    public int getDuration() {
        return this.mDuration;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(2:37|3)|34|19|(1:21)|26|27|30|31|(2:(0)|(1:36))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00bf, code lost:
    
        android.util.Log.e("COUISnackBar", "Failure setting COUISnackBar " + r0.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009e A[Catch: all -> 0x00ae, Exception -> 0x00b2, TryCatch #2 {Exception -> 0x00b2, blocks: (B:19:0x0098, B:21:0x009e, B:26:0x00b4), top: B:34:0x0098, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initCOUISnackBar(android.content.Context r12, android.util.AttributeSet r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.snackbar.COUISnackBar.initCOUISnackBar(android.content.Context, android.util.AttributeSet):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.mAutoDismissRunnable);
        this.mCOUISnackBarParent = null;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        Resources resources;
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.isAdjustLayout) {
            boolean z2 = getContainerWidth() > this.mSnackBarLayout.getMeasuredWidth();
            if (this.mContentView.getLineCount() <= 1 && !z2) {
                this.mIsDefaultRadius = true;
                int iMax = Math.max(getViewTotalHeight(this.mContentView), getViewTotalHeight(this.mActionView));
                if (this.mIsTiny) {
                    setTinyParams(this.mContentView);
                    setTinyParams(this.mActionView);
                } else {
                    if (this.mIconDrawableView.getDrawable() != null) {
                        iMax = Math.max(getViewTotalHeight(this.mIconDrawableView), iMax);
                        alignCenter(iMax, this.mIconDrawableView);
                    }
                    alignCenter(iMax, this.mContentView);
                    alignCenter(iMax, this.mActionView);
                }
                this.mLastLayoutType = 0;
                return;
            }
            this.mIsDefaultRadius = false;
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_child_margin_vertical_multi_lines);
            if (this.mIconDrawableView.getDrawable() != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mIconDrawableView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mContentView.getLayoutParams();
                int measuredHeight = this.mContentView.getMeasuredHeight();
                int measuredHeight2 = this.mIconDrawableView.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    layoutParams.topMargin = dimensionPixelSize;
                    marginLayoutParams.topMargin = ListPopupWindow$$ExternalSyntheticOutline0.m(measuredHeight2, measuredHeight, 2, dimensionPixelSize);
                } else {
                    marginLayoutParams.topMargin = dimensionPixelSize;
                    layoutParams.topMargin = ListPopupWindow$$ExternalSyntheticOutline0.m(measuredHeight, measuredHeight2, 2, dimensionPixelSize);
                }
                this.mContentView.setLayoutParams(marginLayoutParams);
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mContentView.getLayoutParams();
                marginLayoutParams2.topMargin = dimensionPixelSize;
                this.mContentView.setLayoutParams(marginLayoutParams2);
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mActionView.getLayoutParams();
            layoutParams2.topMargin = this.mContentView.getMeasuredHeight() + dimensionPixelSize + (this.mIsTiny ? this.DEFAULT_ACTION_MARGIN_TOP_HORIZONTAL_TINY : this.DEFAULT_ACTION_MARGIN_TOP_HORIZONTAL);
            if (this.mIsTiny) {
                resources = getResources();
                i5 = R.dimen.coui_snack_bar_action_margin_bottom_multi_lines_tiny;
            } else {
                resources = getResources();
                i5 = R.dimen.coui_snack_bar_action_margin_bottom_multi_lines;
            }
            layoutParams2.bottomMargin = resources.getDimensionPixelSize(i5);
            this.mActionView.setLayoutParams(layoutParams2);
            if (this.mIsTiny) {
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_padding_tiny);
                TextView textView = this.mActionView;
                textView.setPadding(textView.getPaddingLeft(), dimensionPixelSize2, this.mActionView.getPaddingRight(), dimensionPixelSize2);
            }
            this.mLastLayoutType = 1;
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        this.mContentTextWidth = ((int) this.mContentView.getPaint().measureText(this.mContentText)) + (this.DEFAULT_CONTENT_MARGIN_HORIZONTAL << 1);
        int paddingRight = this.mSnackBarLayout.getPaddingRight() + this.mSnackBarLayout.getPaddingLeft() + getMaxWidth();
        if (paddingRight > size) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mSnackBarLayout.getLayoutParams();
            layoutParams.setMarginStart(this.mCardMarginStart);
            layoutParams.setMarginEnd(this.mCardMarginEnd);
            this.mSnackBarLayout.setLayoutParams(layoutParams);
            i3 = (size - this.mCardMarginStart) - this.mCardMarginEnd;
        } else {
            i3 = (paddingRight <= 0 || mode == 0) ? size : paddingRight;
        }
        boolean z = getContainerWidth() > i3;
        if (this.mContentView.getLineCount() <= 1 && !z && this.mLastLayoutType == 1) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mIconDrawableView.getLayoutParams();
            layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_icon_margin_top_horizontal);
            layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_icon_margin_top_horizontal);
            this.mIconDrawableView.setLayoutParams(layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.mContentView.getLayoutParams();
            layoutParams3.topMargin = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_child_margin_vertical);
            layoutParams3.bottomMargin = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_child_margin_vertical);
            this.mContentView.setLayoutParams(layoutParams3);
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.mActionView.getLayoutParams();
            layoutParams4.topMargin = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_margin_vertical);
            layoutParams4.bottomMargin = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_margin_vertical);
            this.mActionView.setLayoutParams(layoutParams4);
        }
        if (paddingRight > 0 && mode != 0) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(paddingRight, size), mode);
        }
        if (this.mIsTiny) {
            RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.mSnackBarLayout.getLayoutParams();
            layoutParams5.setMarginStart(getResources().getDimensionPixelOffset(R.dimen.coui_snack_bar_layout_margin_tiny));
            layoutParams5.setMarginEnd(getResources().getDimensionPixelOffset(R.dimen.coui_snack_bar_layout_margin_tiny));
            this.mSnackBarLayout.setLayoutParams(layoutParams5);
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            int r4 = r4.getAction()
            r0 = 1
            if (r4 == 0) goto L2a
            if (r4 == r0) goto L10
            r1 = 2
            if (r4 == r1) goto L2a
            r1 = 3
            if (r4 == r1) goto L10
            goto L31
        L10:
            com.coui.appcompat.snackbar.COUISnackBar$AutoDismissRunnable r4 = r3.mAutoDismissRunnable
            if (r4 == 0) goto L31
            int r4 = r3.getDuration()
            if (r4 == 0) goto L31
            com.coui.appcompat.snackbar.COUISnackBar$AutoDismissRunnable r4 = r3.mAutoDismissRunnable
            r3.removeCallbacks(r4)
            com.coui.appcompat.snackbar.COUISnackBar$AutoDismissRunnable r4 = r3.mAutoDismissRunnable
            int r1 = r3.getDuration()
            long r1 = (long) r1
            r3.postDelayed(r4, r1)
            return r0
        L2a:
            com.coui.appcompat.snackbar.COUISnackBar$AutoDismissRunnable r4 = r3.mAutoDismissRunnable
            if (r4 == 0) goto L31
            r3.removeCallbacks(r4)
        L31:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.snackbar.COUISnackBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setContentText(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.mContentView;
        if (!zIsEmpty) {
            textView.setText(str);
            this.mContentText = str;
            return;
        }
        textView.setVisibility(8);
        AutoDismissRunnable autoDismissRunnable = this.mAutoDismissRunnable;
        if (autoDismissRunnable != null) {
            removeCallbacks(autoDismissRunnable);
        }
    }

    public void setDismissWithoutAnimate(boolean z) {
        this.mWithoutAnima = z;
    }

    public void setDuration(int i) {
        this.mDuration = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        AutoDismissRunnable autoDismissRunnable;
        super.setEnabled(z);
        this.mActionView.setEnabled(z);
        this.mContentView.setEnabled(z);
        this.mIconDrawableView.setEnabled(z);
        if (getDuration() == 0 || (autoDismissRunnable = this.mAutoDismissRunnable) == null) {
            return;
        }
        removeCallbacks(autoDismissRunnable);
        postDelayed(this.mAutoDismissRunnable, getDuration());
    }

    @Deprecated
    public void setIconDrawable(Drawable drawable) {
        ImageView imageView = this.mIconDrawableView;
        if (drawable == null) {
            imageView.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) this.mContentView.getLayoutParams()).setMarginStart(getContext().getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_child_margin_horizontal_no_icon_start));
        } else {
            imageView.setVisibility(0);
            this.mIconDrawableView.setImageDrawable(drawable);
            ((ViewGroup.MarginLayoutParams) this.mContentView.getLayoutParams()).setMarginStart(this.DEFAULT_CONTENT_MARGIN_HORIZONTAL);
        }
    }

    public final void setOnAction(String str, View.OnClickListener onClickListener) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.mActionView;
        if (zIsEmpty) {
            textView.setVisibility(8);
            this.mActionView.setOnClickListener(null);
            AutoDismissRunnable autoDismissRunnable = this.mAutoDismissRunnable;
            if (autoDismissRunnable != null) {
                removeCallbacks(autoDismissRunnable);
                return;
            }
            return;
        }
        textView.setVisibility(0);
        setActionText(str);
        if (onClickListener != null) {
            COUITextViewCompatUtil.setPressRippleDrawable(this.mActionView);
            TextView textView2 = this.mActionView;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = this;
            anonymousClass3.val$listener = onClickListener;
            VarHandle.storeStoreFence();
            textView2.setOnClickListener(anonymousClass3);
        }
    }

    public void setOnStatusChangeListener(OnStatusChangeListener onStatusChangeListener) {
        this.mOnStatusChangeListener = onStatusChangeListener;
    }

    public void setParent(ViewGroup viewGroup) {
        this.mCOUISnackBarParent = viewGroup;
    }

    public final void show() {
        AutoDismissRunnable autoDismissRunnable;
        if (getDuration() != 0 && (autoDismissRunnable = this.mAutoDismissRunnable) != null) {
            removeCallbacks(autoDismissRunnable);
            postDelayed(this.mAutoDismissRunnable, getDuration());
        }
        OnStatusChangeListener onStatusChangeListener = this.mOnStatusChangeListener;
        if (onStatusChangeListener != null) {
            onStatusChangeListener.onShown(this);
        }
        setVisibility(0);
        setTranslationY(0.0f);
        animateSpring(true);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    public void setContentText(int i) {
        setContentText(getResources().getString(i));
    }

    public final void dismiss() {
        COUISpringAnimation cOUISpringAnimation = this.mSpringAnimation;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning && !this.mIsEntering) {
            COUILog.d("COUISnackBar", "is in dismissing");
            return;
        }
        AutoDismissRunnable autoDismissRunnable = this.mAutoDismissRunnable;
        if (autoDismissRunnable != null) {
            removeCallbacks(autoDismissRunnable);
        }
        animateSpring(false);
    }

    @Deprecated
    public void setIconDrawable(int i) {
        setIconDrawable(getResources().getDrawable(i, getContext().getTheme()));
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [com.coui.appcompat.snackbar.COUISnackBar$2] */
    public COUISnackBar(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_max_width);
        getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_child_margin_vertical);
        this.DEFAULT_CONTENT_MARGIN_HORIZONTAL = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_child_margin_horizontal_start);
        getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_margin_vertical);
        this.DEFAULT_CONTEXT_MARGIN_START_WITH_ICON = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_context_margin_start_with_icon);
        this.DEFAULT_ICON_WIDTH = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_icon_width);
        this.DEFAULT_ACTION_MARGIN_TOP_HORIZONTAL = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_margin_top_horizontal);
        this.DEFAULT_ACTION_MARGIN_TOP_HORIZONTAL_TINY = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_margin_top_horizontal_tiny);
        getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_margin_horizontal_start);
        this.DEFAULT_ACTION_MARGIN_HORIZONTAL_END = getResources().getDimensionPixelSize(R.dimen.coui_snack_bar_action_margin_horizontal_end);
        this.mWithoutAnima = false;
        this.mRect = new Rect();
        this.mResponsiveUIModel = new ResponsiveUIModel(getContext(), 0, 0);
        this.mIsDefaultRadius = true;
        this.isAdjustLayout = true;
        this.mSnackBarAnimationProgress = 0.0f;
        this.mLastLayoutType = -1;
        this.mSnackBarProperty = new FloatPropertyCompat() { // from class: com.coui.appcompat.snackbar.COUISnackBar.2
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                return COUISnackBar.this.mSnackBarAnimationProgress;
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                COUISnackBar.this.setSnackBarProgress(f);
            }
        };
        initCOUISnackBar(context, attributeSet);
    }
}
