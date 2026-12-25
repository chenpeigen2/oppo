package com.coui.appcompat.dialog.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.Insets;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewStub;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.OnMaterialStateChangeListener;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.dialog.COUIAlertDialogOverlayHelper;
import com.coui.appcompat.dialog.olivelink.DialogShadowEdgeParams;
import com.coui.appcompat.dialog.olivelink.DialogShadowEdgeParamsExtKt;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.support.dialog.R$styleable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIAlertDialogMaxLinearLayout extends LinearLayout implements OnMaterialStateChangeListener {
    public int mAdjustDialogPaddingBottom;
    public boolean mAiPaymentTextStyleEnabled;
    public boolean mBlurBackgroundWindow;
    public COUIButtonBarLayout mButtonPanel;
    public ViewGroup.LayoutParams mButtonPanelOriginalParams;
    public COUIMaxHeightNestedScrollView mButtonPanelScrollView;
    public ViewGroup mContentPanelLayout;
    public final int mCouiBottomAlertDialogButtonbarMargintop;
    public int mCustomDialogPaddingBottom;
    public final int mCustomMarginExtra;
    public FrameLayout mCustomPanelLayout;
    public FrameLayout mCustomView;
    public int mCustomViewHeight;
    public int mCustomViewMarginStart;
    public int mCustomViewWidth;
    public final int mDialogCustomViewMinHeight;
    public final int mDialogLayoutMarginBottom;
    public final int mDialogLayoutMarginBottomWithNavigationBar;
    public final int mDialogLayoutMarginHorizontal;
    public final int mDialogLayoutMarginTopFreeForm;
    public int mDialogLayoutMarginVerticalTotal;
    public COUIAlertDialogMessageView mDialogMessage;
    public View mDialogOverlay;
    public COUIDialogTitle mDialogTitle;
    public boolean mForceSplitAfterConfigurationChange;
    public boolean mHasLoading;
    public boolean mHasMessageMerge;
    public boolean mIsMergedToTitle;
    public final boolean mIsSupportSmoothRoundCorner;
    public Boolean mIsThemeBitmapBackground;
    public boolean mIsTiny;
    public int mLastSetMarginBottomMaxHeightDelta;
    public LinearLayout mLinearLayoutTitle;
    public ViewGroup mListPanel;
    public int mListPanelMarginStart;
    public int mMaxHeight;
    public int mMaxWidth;
    public int mMergeAndSplitCriticalHeight;
    public final int mMessagePaddingBottomWhenDialogTallDialog;
    public final int mMessagePaddingStart;
    public final int mMessagePaddingTopWhenDialogIsTallDialog;
    public boolean mNeedResetButtomBarTopMargin;
    public boolean mNeedSetMarginTop;
    public int mNeedSetPaddingLayoutId;
    public boolean mNeedsRemeasureAfterSplit;
    public int mOriginalScrollViewTitleMaxHeight;
    public int mOriginalScrollViewTitleMinHeight;
    public int mOriginalTitleTemplateMarginBottom;
    public int mOriginalTitleTemplateMarginEnd;
    public int mOriginalTitleTemplateMarginStart;
    public int mOriginalTitleTemplateMarginTop;
    public int mOriginalTopPanelMarginBottom;
    public COUIAlertDialogOverlayHelper mOverlayHelper;
    public int mRadius;
    public View mRootView;
    public Drawable mSavedInsetInnerDrawable;
    public final int mScrollPaddingBottomMessageHasTitleInAssignment;
    public final int mScrollPaddingBottomMessageTallDialog;
    public COUIMaxHeightNestedScrollView mScrollViewMessage;
    public COUIMaxHeightScrollView mScrollViewTitle;
    public int mScrollViewTitleOriginalMaxHeight;
    public COUIShadowEdgeDrawable mShadowEdgeDrawable;
    public View mSpacingViewForCustomView;
    public View mSpacingViewForListPanel;
    public View mSpacingViewForMessage;
    public boolean mSupportDynamicMarginTop;
    public final Rect mTempRect;
    public View mTitleTemplate;
    public View mTopPanelLayout;
    public boolean mUseBackgroundBlurFeature;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnApplyWindowInsetsListener {
        public /* synthetic */ COUIAlertDialogMaxLinearLayout this$0;

        @Override // android.view.View.OnApplyWindowInsetsListener
        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout = this.this$0;
            cOUIAlertDialogMaxLinearLayout.updatePadding(cOUIAlertDialogMaxLinearLayout.mSupportDynamicMarginTop);
            return windowInsets;
        }
    }

    public COUIAlertDialogMaxLinearLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.mTempRect = new Rect();
        this.mNeedSetPaddingLayoutId = -1;
        this.mHasMessageMerge = true;
        this.mCustomMarginExtra = 5;
        this.mScrollViewTitleOriginalMaxHeight = -1;
        this.mIsMergedToTitle = false;
        this.mOriginalScrollViewTitleMaxHeight = -1;
        this.mOriginalScrollViewTitleMinHeight = -1;
        this.mOriginalTitleTemplateMarginTop = -1;
        this.mOriginalTitleTemplateMarginBottom = -1;
        this.mOriginalTitleTemplateMarginStart = -1;
        this.mOriginalTitleTemplateMarginEnd = -1;
        this.mOriginalTopPanelMarginBottom = -1;
        this.mBlurBackgroundWindow = false;
        this.mIsSupportSmoothRoundCorner = false;
        this.mHasLoading = false;
        this.mIsTiny = false;
        this.mSupportDynamicMarginTop = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIAlertDialogMaxLinearLayout);
        this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.mMessagePaddingTopWhenDialogIsTallDialog = getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_scroll_padding_top_message);
        this.mMessagePaddingBottomWhenDialogTallDialog = getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_scroll_padding_bottom_message);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.coui_dialog_layout_margin_vertical);
        this.mDialogLayoutMarginBottom = dimensionPixelSize;
        this.mDialogLayoutMarginTopFreeForm = getResources().getDimensionPixelSize(R.dimen.coui_dialog_layout_margin_top_freeform);
        this.mDialogLayoutMarginBottomWithNavigationBar = getResources().getDimensionPixelSize(R.dimen.coui_dialog_layout_margin_bottom_with_navigation_bar);
        this.mDialogLayoutMarginVerticalTotal = dimensionPixelSize;
        this.mDialogLayoutMarginHorizontal = getResources().getDimensionPixelSize(R.dimen.coui_dialog_layout_margin_horizontal);
        getResources().getDimensionPixelSize(R.dimen.coui_dialog_layout_content_panel_layout_min_height);
        this.mDialogCustomViewMinHeight = getResources().getDimensionPixelSize(R.dimen.coui_dialog_layout_customview_min_height);
        this.mMessagePaddingStart = getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_message_padding_left);
        getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_message_padding_left);
        this.mCouiBottomAlertDialogButtonbarMargintop = getResources().getDimensionPixelSize(R.dimen.coui_bottom_alert_dialog_buttonbar_margintop);
        this.mScrollPaddingBottomMessageHasTitleInAssignment = getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_scroll_padding_bottom_message_has_title_in_assignment);
        this.mScrollPaddingBottomMessageTallDialog = getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_scroll_padding_bottom_message_tallDialog);
        this.mIsSupportSmoothRoundCorner = RoundCornerUtil.isVersionSupport() && RoundCornerUtil.isSmoothRoundRectOn();
        this.mRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    private int getEffectiveBottomMargin() {
        if (this.mIsTiny) {
            return 0;
        }
        int i = this.mCustomDialogPaddingBottom;
        if (i > 0) {
            return i;
        }
        int i2 = this.mAdjustDialogPaddingBottom;
        return i2 > 0 ? i2 : this.mDialogLayoutMarginBottom;
    }

    private int getStatusBarHeightForTopMargin() {
        return this.mDialogLayoutMarginTopFreeForm;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (r0.getMeasuredHeight() <= 0) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int measureScrollViewDescendantContentHeight(int r6, android.view.View r7) {
        /*
            boolean r0 = r7 instanceof android.widget.ScrollView
            r1 = 0
            if (r0 != 0) goto L25
            boolean r0 = r7 instanceof androidx.core.widget.NestedScrollView
            if (r0 == 0) goto La
            goto L25
        La:
            boolean r0 = r7 instanceof android.view.ViewGroup
            if (r0 == 0) goto L67
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            r0 = r1
        L11:
            int r2 = r7.getChildCount()
            if (r0 >= r2) goto L67
            android.view.View r2 = r7.getChildAt(r0)
            int r2 = measureScrollViewDescendantContentHeight(r6, r2)
            if (r2 <= 0) goto L22
            return r2
        L22:
            int r0 = r0 + 1
            goto L11
        L25:
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            int r0 = r7.getChildCount()
            if (r0 > 0) goto L2e
            goto L67
        L2e:
            android.view.View r0 = r7.getChildAt(r1)
            int r2 = r7.getPaddingLeft()
            int r6 = r6 - r2
            int r2 = r7.getPaddingRight()
            int r6 = r6 - r2
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            boolean r3 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r3 == 0) goto L51
            r4 = r2
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            int r5 = r4.getMarginStart()
            int r4 = r4.getMarginEnd()
            int r4 = r4 + r5
            int r6 = r6 - r4
        L51:
            if (r6 <= 0) goto L61
            r4 = 1073741824(0x40000000, float:2.0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r4)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)
            r0.measure(r6, r1)
            goto L68
        L61:
            int r6 = r0.getMeasuredHeight()
            if (r6 > 0) goto L68
        L67:
            return r1
        L68:
            int r6 = r0.getMeasuredHeight()
            if (r3 == 0) goto L76
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r0 = r2.topMargin
            int r1 = r2.bottomMargin
            int r0 = r0 + r1
            int r6 = r6 + r0
        L76:
            int r0 = r7.getPaddingTop()
            int r0 = r0 + r6
            int r6 = r7.getPaddingBottom()
            int r6 = r6 + r0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout.measureScrollViewDescendantContentHeight(int, android.view.View):int");
    }

    private void setOnApplyWindowInsetsListener(boolean z) {
        Activity activityContextToActivity = UIUtil.contextToActivity(getContext());
        if (activityContextToActivity == null) {
            return;
        }
        ViewGroup viewGroup = (activityContextToActivity.getWindow() == null || !(activityContextToActivity.getWindow().getDecorView() instanceof ViewGroup)) ? null : (ViewGroup) activityContextToActivity.getWindow().getDecorView();
        if (viewGroup == null) {
            Log.e("DialogMaxLinearLayout", "setOnApplyWindowInsetsListener rootViewGroup == null");
            return;
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            Log.e("DialogMaxLinearLayout", "setOnApplyWindowInsetsListener decor == null");
            return;
        }
        if (!z) {
            childAt.setOnApplyWindowInsetsListener(null);
            return;
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        childAt.setOnApplyWindowInsetsListener(anonymousClass2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutLineProviderInternal(Outline outline) throws Resources.NotFoundException, ClassNotFoundException {
        int measuredWidth;
        int measuredHeight;
        int i;
        int effectiveBottomMargin = this.mDialogLayoutMarginVerticalTotal - getEffectiveBottomMargin();
        if (this.mHasLoading || this.mIsTiny) {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
            i = 0;
            if (this.mIsTiny) {
                measuredHeight += this.mRadius;
            } else if (this.mHasLoading) {
                measuredHeight = Math.max(0, getMeasuredHeight() - this.mDialogLayoutMarginVerticalTotal);
            }
        } else {
            int i2 = this.mDialogLayoutMarginHorizontal;
            measuredWidth = getMeasuredWidth() - (this.mDialogLayoutMarginHorizontal * 2);
            measuredHeight = getMeasuredHeight() - this.mDialogLayoutMarginVerticalTotal;
            i = i2;
        }
        if (RoundCornerUtil.supportSRCCompatibleBlur(this.mBlurBackgroundWindow)) {
            int i3 = measuredHeight;
            if (RoundCornerUtil.getSmoothStyleType() == 0 || (this.mBlurBackgroundWindow && COUIVersionUtil.getOSVersionCode() == 37)) {
                new OplusOutline(outline).setSmoothRoundRect(i, effectiveBottomMargin, i + measuredWidth, effectiveBottomMargin + i3, this.mRadius, COUIContextUtil.getFloat(R.dimen.coui_round_corner_xxxl_weight, getContext()));
            } else if (RoundCornerUtil.getSmoothStyleType() == 1 && this.mIsSupportSmoothRoundCorner) {
                OplusOutlineAdapter oplusOutlineAdapter = new OplusOutlineAdapter(outline, RoundCornerUtil.getSmoothStyleType());
                int oSVersionCode = COUIVersionUtil.getOSVersionCode();
                int i4 = this.mRadius;
                if (oSVersionCode > 37) {
                    oplusOutlineAdapter.setSmoothRoundRect(i, effectiveBottomMargin, i + measuredWidth, effectiveBottomMargin + i3, i4, getContext().getResources().getFloat(R.dimen.weight_16_1_large));
                } else {
                    oplusOutlineAdapter.setSmoothRoundRect(i, effectiveBottomMargin, i + measuredWidth, effectiveBottomMargin + i3, i4);
                }
            } else {
                outline.setRoundRect(i, effectiveBottomMargin, i + measuredWidth, effectiveBottomMargin + i3, this.mRadius);
            }
        } else {
            outline.setRoundRect(i, effectiveBottomMargin, i + measuredWidth, effectiveBottomMargin + measuredHeight, this.mRadius);
        }
        COUILog.i("DialogMaxLinearLayout", "getOutline: mBlurBackgroundWindow = " + this.mBlurBackgroundWindow + " isSupportRoundCornerWhenBlur=" + RoundCornerUtil.isSupportRoundCornerWhenBlur() + " mIsSupportSmoothRoundCorner=" + this.mIsSupportSmoothRoundCorner + " mRadius=" + this.mRadius);
    }

    private void setStrokeEffectEnable(boolean z) {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable != null) {
            cOUIShadowEdgeDrawable.setDrawableEnabled(z);
        }
    }

    public final void adjustMaxHeightOfScrollViewTitle(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        COUIMaxHeightScrollView cOUIMaxHeightScrollView = this.mScrollViewTitle;
        if (cOUIMaxHeightScrollView == null) {
            return;
        }
        if (z2 || z || z3 || z4) {
            if (this.mScrollViewTitleOriginalMaxHeight == -1) {
                this.mScrollViewTitleOriginalMaxHeight = cOUIMaxHeightScrollView.getMaxHeight();
            }
            int i2 = this.mMaxHeight;
            if (i2 > 0) {
                i = Math.min(i2, i + this.mDialogLayoutMarginVerticalTotal) - this.mDialogLayoutMarginVerticalTotal;
            }
            COUIButtonBarLayout cOUIButtonBarLayout = this.mButtonPanel;
            int measuredHeight = i - ((cOUIButtonBarLayout == null || z4) ? 0 : cOUIButtonBarLayout.getMeasuredHeight());
            if (this.mScrollViewTitle.getMaxHeight() == measuredHeight || measuredHeight <= 0) {
                return;
            }
            this.mScrollViewTitle.setMaxHeight(measuredHeight);
        }
    }

    public final void applyAiPaymentTextStyle() {
        if (this.mAiPaymentTextStyleEnabled) {
            if (this.mDialogTitle == null) {
                this.mDialogTitle = (COUIDialogTitle) findViewById(R.id.alertTitle);
            }
            if (this.mDialogMessage == null) {
                this.mDialogMessage = (COUIAlertDialogMessageView) findViewById(android.R.id.message);
            }
            COUIDialogTitle cOUIDialogTitle = this.mDialogTitle;
            if (cOUIDialogTitle != null) {
                cOUIDialogTitle.setTextAppearance(this.mIsTiny ? R.style.COUIDialogTextAppearance_Title_Tiny_AiPayment : R.style.COUIDialogTextAppearance_Title_AiPayment);
            }
            COUIAlertDialogMessageView cOUIAlertDialogMessageView = this.mDialogMessage;
            if (cOUIAlertDialogMessageView != null) {
                cOUIAlertDialogMessageView.setTextColor(getContext().getColor(R.color.coui_dialog_ai_payment_message_text_color));
            }
        }
    }

    public final void ensureDialogOverlayView() {
        if (this.mRootView == null) {
            this.mRootView = findViewById(R.id.rootView);
        }
        View view = this.mRootView;
        if (view == null || this.mDialogOverlay != null) {
            return;
        }
        View viewFindViewById = view.findViewById(R.id.dialogOverlay);
        this.mDialogOverlay = viewFindViewById;
        if (viewFindViewById instanceof ViewStub) {
            this.mDialogOverlay = ((ViewStub) viewFindViewById).inflate();
        }
        View view2 = this.mDialogOverlay;
        if (view2 != null) {
            view2.setClickable(false);
            this.mDialogOverlay.setFocusable(false);
            this.mDialogOverlay.setImportantForAccessibility(2);
        }
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public final void layoutDialogOverlay() {
        View view = this.mDialogOverlay;
        if (view == null || this.mRootView == null || view.getVisibility() != 0) {
            return;
        }
        int width = this.mRootView.getWidth();
        int height = this.mRootView.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.mDialogOverlay.layout(0, 0, width, height);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setOnApplyWindowInsetsListener(true);
        updatePadding(true);
        super.onAttachedToWindow();
        COUIMaterialStateManager.INSTANCE.addOnMaterialStateChangedListener(this);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mForceSplitAfterConfigurationChange = true;
        this.mScrollViewTitleOriginalMaxHeight = -1;
        this.mOriginalScrollViewTitleMaxHeight = -1;
        this.mOriginalScrollViewTitleMinHeight = -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        setOnApplyWindowInsetsListener(false);
        this.mIsMergedToTitle = false;
        this.mNeedsRemeasureAfterSplit = false;
        this.mOriginalScrollViewTitleMaxHeight = -1;
        this.mOriginalScrollViewTitleMinHeight = -1;
        this.mOriginalTitleTemplateMarginTop = -1;
        this.mOriginalTitleTemplateMarginBottom = -1;
        this.mOriginalTitleTemplateMarginStart = -1;
        this.mOriginalTitleTemplateMarginEnd = -1;
        super.onDetachedFromWindow();
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable != null) {
            cOUIShadowEdgeDrawable.setCallback(null);
        }
        restoreInsetInnerBackground();
        this.mUseBackgroundBlurFeature = false;
        this.mOverlayHelper = null;
        this.mDialogOverlay = null;
        COUIMaterialStateManager.INSTANCE.removeOnMaterialStateChangedListener(this);
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final CharSequence onDump() {
        return toString();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        layoutDialogOverlay();
        if (!this.mBlurBackgroundWindow || this.mShadowEdgeDrawable == null || (view = this.mRootView) == null || view.getWidth() <= 0 || this.mRootView.getHeight() <= 0) {
            return;
        }
        setupShadowEdgeOnRootView();
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final void onMaterialStateChange(int i, boolean z) {
        if (i == 1) {
            setStrokeEffectEnable(z && this.mBlurBackgroundWindow);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:306:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x07ed  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0167  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r19, int r20) {
        /*
            Method dump skipped, instructions count: 2183
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout.onMeasure(int, int):void");
    }

    public final void restoreInsetInnerBackground() {
        if (this.mSavedInsetInnerDrawable == null) {
            return;
        }
        if (!(getBackground() instanceof InsetDrawable)) {
            this.mSavedInsetInnerDrawable = null;
            return;
        }
        ((InsetDrawable) getBackground()).getPadding(this.mTempRect);
        Drawable drawable = this.mSavedInsetInnerDrawable;
        Rect rect = this.mTempRect;
        setBackground(new InsetDrawable(drawable, rect.left, rect.top, rect.right, rect.bottom));
        this.mSavedInsetInnerDrawable = null;
    }

    public void setAiPaymentTextStyleEnabled(boolean z) {
        if (this.mAiPaymentTextStyleEnabled == z) {
            return;
        }
        this.mAiPaymentTextStyleEnabled = z;
        applyAiPaymentTextStyle();
    }

    public void setBlurBackgroundWindow(boolean z) {
        this.mBlurBackgroundWindow = z;
        if (z && this.mShadowEdgeDrawable == null) {
            if (z) {
                boolean zIsCOUIDarkThemeOrNightMode = COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(getContext());
                COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = new COUIShadowEdgeDrawable();
                this.mShadowEdgeDrawable = cOUIShadowEdgeDrawable;
                cOUIShadowEdgeDrawable.setIsDarkMode(zIsCOUIDarkThemeOrNightMode);
                this.mShadowEdgeDrawable.setEdgeStyle(IShadowEdgeEffect.EdgeStyle.EDGE_STYLE_2);
                this.mShadowEdgeDrawable.setShadowStyle(IShadowEdgeEffect.ShadowStyle.SHADOW_STYLE_0);
                this.mShadowEdgeDrawable.setCornerType(2);
                DialogShadowEdgeParams dialogShadowEdgeParams = DialogShadowEdgeParamsExtKt.get(DialogShadowEdgeParams.Companion);
                this.mShadowEdgeDrawable.setWeight(getContext().getResources().getFloat(R.dimen.weight_16_1_large));
                COUIShadowEdgeDrawable cOUIShadowEdgeDrawable2 = this.mShadowEdgeDrawable;
                if (zIsCOUIDarkThemeOrNightMode) {
                    cOUIShadowEdgeDrawable2.setLineAlpha(dialogShadowEdgeParams.getDarklineAlpha());
                    this.mShadowEdgeDrawable.setLineAngle(dialogShadowEdgeParams.getDarklineAngle());
                    this.mShadowEdgeDrawable.setLineWidth(TypedValue.applyDimension(1, dialogShadowEdgeParams.getDarklineWidth(), getContext().getResources().getDisplayMetrics()));
                    this.mShadowEdgeDrawable.setFadeWidthScale(dialogShadowEdgeParams.getDarkfadeWidthScale());
                    this.mShadowEdgeDrawable.setFadeAlpha(dialogShadowEdgeParams.getDarkfadeAlphaX(), dialogShadowEdgeParams.getDarkfadeAlphaY());
                    this.mShadowEdgeDrawable.setPaintBlendMode(BlendMode.SRC_OVER);
                } else {
                    cOUIShadowEdgeDrawable2.setLineAlpha(dialogShadowEdgeParams.getLineAlpha());
                    this.mShadowEdgeDrawable.setLineAngle(dialogShadowEdgeParams.getLineAngle());
                    this.mShadowEdgeDrawable.setLineWidth(TypedValue.applyDimension(1, dialogShadowEdgeParams.getLineWidth(), getContext().getResources().getDisplayMetrics()));
                    this.mShadowEdgeDrawable.setFadeWidthScale(dialogShadowEdgeParams.getFadeWidthScale());
                    this.mShadowEdgeDrawable.setFadeAlpha(dialogShadowEdgeParams.getFadeAlphaX(), dialogShadowEdgeParams.getFadeAlphaY());
                    this.mShadowEdgeDrawable.setPaintBlendMode(BlendMode.SRC_OVER);
                }
                COUIMaterialStateManager.INSTANCE.getClass();
                this.mShadowEdgeDrawable.setDrawableEnabled((COUIMaterialStateManager.materialVersionCheck() ? COUIMaterialStateManager.MATERIAL_STROKE_ENABLE : false) && this.mBlurBackgroundWindow);
            } else {
                COUILog.i("DialogMaxLinearLayout", "mBlurBackgroundWindow is false return!");
            }
            if (this.mBlurBackgroundWindow && this.mShadowEdgeDrawable != null) {
                if (this.mRootView == null) {
                    this.mRootView = findViewById(R.id.rootView);
                }
                if (this.mRootView != null) {
                    setupShadowEdgeOnRootView();
                    if (isAttachedToWindow()) {
                        this.mShadowEdgeDrawable.setCallback(this);
                    }
                }
            }
        }
        COUIMaterialStateManager.INSTANCE.getClass();
        setStrokeEffectEnable(z && (COUIMaterialStateManager.materialVersionCheck() ? COUIMaterialStateManager.MATERIAL_STROKE_ENABLE : false));
    }

    public void setCustomDialogPaddingBottom(int i) {
        this.mCustomDialogPaddingBottom = i;
    }

    public void setHasLoading(boolean z) {
        this.mHasLoading = z;
    }

    public void setHasMessageMerge(boolean z) {
        this.mHasMessageMerge = z;
    }

    @Deprecated
    public void setIsSupportRoundCornerWhenBlur(boolean z) {
    }

    public void setIsTiny(boolean z) {
        if (this.mIsTiny == z) {
            return;
        }
        this.mIsTiny = z;
        if (isAttachedToWindow()) {
            updatePadding(this.mSupportDynamicMarginTop);
        }
    }

    public void setMaxHeight(int i) {
        this.mMaxHeight = i;
        this.mLastSetMarginBottomMaxHeightDelta = 0;
    }

    public void setMaxWidth(int i) {
        this.mMaxWidth = i;
    }

    public void setNeedSetPaddingLayoutId(int i) {
        this.mNeedSetPaddingLayoutId = i;
    }

    public void setSupportDynamicMarginTop(boolean z) {
        this.mSupportDynamicMarginTop = z;
    }

    public void setUseDialogOverlayFeature(boolean z) {
        if (this.mUseBackgroundBlurFeature == z) {
            return;
        }
        this.mUseBackgroundBlurFeature = z;
        if (!z) {
            restoreInsetInnerBackground();
        } else if (getBackground() instanceof InsetDrawable) {
            InsetDrawable insetDrawable = (InsetDrawable) getBackground();
            if (this.mSavedInsetInnerDrawable == null) {
                this.mSavedInsetInnerDrawable = insetDrawable.getDrawable();
            }
            insetDrawable.getPadding(this.mTempRect);
            ColorDrawable colorDrawable = new ColorDrawable(0);
            Rect rect = this.mTempRect;
            setBackground(new InsetDrawable((Drawable) colorDrawable, rect.left, rect.top, rect.right, rect.bottom));
        }
        if (!isAttachedToWindow() || this.mRadius <= 0) {
            return;
        }
        setClipToOutline(!shouldSkipOutlineClipForTheme());
        invalidateOutline();
    }

    public final void setupShadowEdgeOnRootView() {
        int i;
        View view = this.mRootView;
        if (view == null || this.mShadowEdgeDrawable == null || view.getWidth() <= 0 || this.mRootView.getHeight() <= 0) {
            return;
        }
        this.mShadowEdgeDrawable.setBounds(0, 0, this.mRootView.getWidth(), this.mRootView.getHeight());
        if (!this.mIsTiny || (i = this.mRadius) <= 0) {
            this.mShadowEdgeDrawable.setCornerRadius(this.mRadius);
        } else {
            this.mShadowEdgeDrawable.setCornerRadius(i, i, 0.0f, 0.0f);
        }
        if (this.mRootView.getForeground() == null) {
            this.mRootView.setForeground(this.mShadowEdgeDrawable);
        }
    }

    public final boolean shouldSkipOutlineClipForTheme() {
        if (this.mUseBackgroundBlurFeature) {
            return false;
        }
        if (this.mIsThemeBitmapBackground == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.coui_alert_dialog_background);
            this.mIsThemeBitmapBackground = Boolean.valueOf((drawable instanceof NinePatchDrawable) || (drawable instanceof BitmapDrawable));
        }
        return this.mIsThemeBitmapBackground.booleanValue() && !this.mIsTiny;
    }

    public final void updateDialogOverlay(COUIAlertDialogOverlayHelper.OverlayMode overlayMode) {
        View view;
        ensureDialogOverlayView();
        COUIAlertDialogOverlayHelper cOUIAlertDialogOverlayHelper = this.mOverlayHelper;
        if (cOUIAlertDialogOverlayHelper == null || (view = this.mDialogOverlay) == null) {
            return;
        }
        cOUIAlertDialogOverlayHelper.applyOverlayState(view, overlayMode);
        if (this.mDialogOverlay.getVisibility() == 0) {
            layoutDialogOverlay();
        }
    }

    public final void updatePadding(boolean z) {
        View decorView;
        WindowInsets rootWindowInsets;
        Insets insets;
        int i;
        boolean z2;
        int dimensionPixelSize;
        Insets insets2;
        if (this.mIsTiny) {
            this.mAdjustDialogPaddingBottom = 0;
        } else if (this.mCustomDialogPaddingBottom <= 0) {
            if (UIUtil.isInFreeFormModeWindowMode(getContext())) {
                this.mAdjustDialogPaddingBottom = this.mDialogLayoutMarginBottom;
            } else {
                Context context = getContext();
                if (context != null) {
                    try {
                        i = Settings.Secure.getInt(context.getContentResolver(), NavBarSettingsValueProxy.KEY_NAV_STATE, 0);
                    } catch (Exception e) {
                        COUILog.e("COUIBottomAlertDialogAdjustUtil", "Failed to check gesture navigation mode: " + e.getMessage());
                    }
                    boolean z3 = i == 2 || i == 3;
                    Activity activityContextToActivity = UIUtil.contextToActivity(getContext());
                    int i2 = (activityContextToActivity == null || (decorView = activityContextToActivity.getWindow().getDecorView()) == null || (rootWindowInsets = decorView.getRootWindowInsets()) == null || (insets = rootWindowInsets.getInsets(WindowInsets.Type.navigationBars())) == null) ? -1 : insets.bottom;
                    if (z3) {
                        if (i2 <= 0) {
                            this.mAdjustDialogPaddingBottom = 0;
                        } else {
                            this.mAdjustDialogPaddingBottom = Math.max(0, this.mDialogLayoutMarginBottom - i2);
                        }
                    } else if (i2 <= 0) {
                        this.mAdjustDialogPaddingBottom = this.mDialogLayoutMarginBottom;
                    } else {
                        this.mAdjustDialogPaddingBottom = this.mDialogLayoutMarginBottomWithNavigationBar - i2;
                    }
                }
            }
        }
        if (getBackground() instanceof InsetDrawable) {
            int effectiveBottomMargin = getEffectiveBottomMargin();
            if (this.mIsTiny || effectiveBottomMargin > 0) {
                InsetDrawable insetDrawable = (InsetDrawable) getBackground();
                insetDrawable.getPadding(this.mTempRect);
                this.mTempRect.bottom = effectiveBottomMargin;
                int i3 = effectiveBottomMargin - this.mDialogLayoutMarginBottom;
                this.mMaxHeight = (this.mMaxHeight - this.mLastSetMarginBottomMaxHeightDelta) + i3;
                this.mLastSetMarginBottomMaxHeightDelta = i3;
                COUILog.d("DialogMaxLinearLayout", "refresh paddingBottom:" + this.mTempRect.top);
                Drawable drawable = insetDrawable.getDrawable();
                Rect rect = this.mTempRect;
                setBackground(new InsetDrawable(drawable, rect.left, rect.top, rect.right, rect.bottom));
                Rect rect2 = this.mTempRect;
                this.mDialogLayoutMarginVerticalTotal = rect2.top + rect2.bottom;
            }
        }
        if (z) {
            boolean zIsInFreeFormModeWindowMode = UIUtil.isInFreeFormModeWindowMode(getContext());
            Activity activityContextToActivity2 = UIUtil.contextToActivity(getContext());
            if (activityContextToActivity2 != null) {
                z2 = (activityContextToActivity2.getWindow().getDecorView().getRootWindowInsets() == null || (insets2 = activityContextToActivity2.getWindow().getDecorView().getRootWindowInsets().getInsets(1)) == null || insets2.top != 0) ? zIsInFreeFormModeWindowMode : true;
                boolean z4 = (activityContextToActivity2.getWindow().getAttributes().flags & 1024) == 1024;
                boolean z5 = (activityContextToActivity2.getWindow().getDecorView().getSystemUiVisibility() & 4) == 4;
                if (z4 || z5) {
                    z2 = true;
                }
            } else {
                z2 = getRootView().getRootWindowInsets() != null ? !getRootView().getRootWindowInsets().isVisible(1) : zIsInFreeFormModeWindowMode;
            }
            if (this.mNeedSetMarginTop != z2 && (getBackground() instanceof InsetDrawable)) {
                InsetDrawable insetDrawable2 = (InsetDrawable) getBackground();
                insetDrawable2.getPadding(this.mTempRect);
                if (z2) {
                    if (zIsInFreeFormModeWindowMode) {
                        dimensionPixelSize = getStatusBarHeightForTopMargin();
                    } else {
                        Context context2 = getContext();
                        int identifier = context2.getApplicationContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
                        if (identifier > 0) {
                            try {
                                dimensionPixelSize = context2.getApplicationContext().getResources().getDimensionPixelSize(identifier);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        } else {
                            dimensionPixelSize = -1;
                        }
                    }
                    this.mMaxHeight += dimensionPixelSize;
                    this.mTempRect.top = dimensionPixelSize;
                } else {
                    int i4 = this.mMaxHeight;
                    Rect rect3 = this.mTempRect;
                    this.mMaxHeight = i4 - rect3.top;
                    rect3.top = 0;
                }
                COUILog.d("DialogMaxLinearLayout", "refresh paddingTop:" + this.mTempRect.top);
                Drawable drawable2 = insetDrawable2.getDrawable();
                Rect rect4 = this.mTempRect;
                setBackground(new InsetDrawable(drawable2, rect4.left, rect4.top, rect4.right, rect4.bottom));
                Rect rect5 = this.mTempRect;
                this.mDialogLayoutMarginVerticalTotal = rect5.top + rect5.bottom;
            }
            this.mNeedSetMarginTop = z2;
        }
        if (this.mRadius == -1) {
            if (!this.mIsSupportSmoothRoundCorner) {
                this.mRadius = COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerXXXXL, getContext());
            } else if (RoundCornerUtil.getSmoothStyleType() == 0 || (this.mBlurBackgroundWindow && COUIVersionUtil.getOSVersionCode() == 37)) {
                this.mRadius = COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerXXXXLRadius, getContext());
            } else if (RoundCornerUtil.getSmoothStyleType() != 1 || COUIVersionUtil.getOSVersionCode() <= 37) {
                this.mRadius = COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerXXXXL, getContext());
            } else {
                this.mRadius = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_round_corner_xxxxl_radius_large_16_1);
            }
        }
        if (this.mRadius > 0) {
            setClipToOutline(!shouldSkipOutlineClipForTheme());
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout.1
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) throws Resources.NotFoundException, ClassNotFoundException {
                    COUIAlertDialogMaxLinearLayout.this.setOutLineProviderInternal(outline);
                }
            });
        }
    }

    public COUIAlertDialogMaxLinearLayout(Context context) {
        super(context);
        this.mTempRect = new Rect();
        this.mNeedSetPaddingLayoutId = -1;
        this.mHasMessageMerge = true;
        this.mCustomMarginExtra = 5;
        this.mScrollViewTitleOriginalMaxHeight = -1;
        this.mIsMergedToTitle = false;
        this.mOriginalScrollViewTitleMaxHeight = -1;
        this.mOriginalScrollViewTitleMinHeight = -1;
        this.mOriginalTitleTemplateMarginTop = -1;
        this.mOriginalTitleTemplateMarginBottom = -1;
        this.mOriginalTitleTemplateMarginStart = -1;
        this.mOriginalTitleTemplateMarginEnd = -1;
        this.mOriginalTopPanelMarginBottom = -1;
        this.mBlurBackgroundWindow = false;
        this.mIsSupportSmoothRoundCorner = false;
        this.mHasLoading = false;
        this.mIsTiny = false;
        this.mSupportDynamicMarginTop = false;
    }
}
