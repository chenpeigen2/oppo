package com.coui.appcompat.dialog;

import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.OplusBaseLayoutParams;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.COUIDarkModeUtil;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.dialog.COUIAlertDialogOverlayHelper;
import com.coui.appcompat.dialog.adapter.SummaryAdapter;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxScrollView;
import com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.COUIBackgroundBlurBuilder;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.transition.OplusAnimationController;
import com.support.dialog.R$styleable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIAlertDialogBuilder extends AlertDialog.Builder {
    public boolean hasAdapter;
    public boolean hasMessage;
    public boolean hasSetButton;
    public boolean hasSetView;
    public boolean hasTitle;
    public final boolean isAssignMentLayout;
    public boolean mAccessibilityListenerAttached;
    public AccessibilityManager mAccessibilityManager;
    public COUIAlertDialogBuilder$1$$ExternalSyntheticLambda0 mAccessibilityStateChangeListener;
    public boolean mAlwaysFollowHand;
    public View mAnchorView;
    public Point mAnchorViewTouchPoint;
    public final COUIBackgroundBlurBuilder mBackgroundBlurBuilder;
    public boolean mBlurListenerAttached;
    public COUIBackgroundBlurBuilder.OnBlurryStateChangeListener mBlurryStateChangeListener;
    public boolean mButtonLayoutDynamicLayout;
    public final AnonymousClass5 mComponentCallbacks;
    public Configuration mConfiguration;
    public final int mContentMaxHeight;
    public final int mContentMaxWidth;
    public View mContentView;
    public final int mCustomContentLayoutRes;
    public int mCustomDialogPaddingBottom;
    public Drawable mCustomDrawable;
    public CharSequence mCustomMessage;
    public String mCustomTitle;
    public AlertDialog mDialog;
    public int mDialogWindowType;
    public Point mExtraOffsetPoint;
    public boolean mForcePhysicalDimensions;
    public int mGravity;
    public final boolean mHasLoading;
    public boolean mHasMessageMerge;
    public final boolean mIsCustomStyle;
    public boolean mIsForceCenterInLargeScreen;
    public boolean mIsForceCenterStyleStatus;
    public boolean mIsNeedToAdaptMessageAndList;
    public final boolean mIsTinyStyle;
    public DialogInterface.OnClickListener mItemClickListener;
    public CharSequence[] mItems;
    public int mOldConfigurationHeightDP;
    public int mOldConfigurationWidthDP;
    public final COUIAlertDialogOverlayHelper mOverlayHelper;
    public int mRecommendButtonId;
    public COUIButton.ButtonType mRecommendButtonType;
    public boolean mRegisterConfigurationChangeCallBack;
    public SummaryAdapter mSummaryAdapter;
    public CharSequence[] mSummaryItems;
    public boolean mSupportDynamicMarginTop;
    public COUIAlertDialogBuilder$1$$ExternalSyntheticLambda1 mTouchExplorationStateChangeListener;
    public int mWindowAnimStyleRes;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.COUIAlertDialogBuilder$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUIAlertDialogBuilder this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            switch (this.$r8$classId) {
                case 0:
                    COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.this$0;
                    if (cOUIAlertDialogBuilder.mAccessibilityManager == null) {
                        cOUIAlertDialogBuilder.mAccessibilityManager = (AccessibilityManager) cOUIAlertDialogBuilder.mDialog.getContext().getSystemService("accessibility");
                    }
                    COUIAlertDialogBuilder cOUIAlertDialogBuilder2 = this.this$0;
                    COUIAlertDialogBuilder.access$200(cOUIAlertDialogBuilder2.mDialog, cOUIAlertDialogBuilder2);
                    COUIAlertDialogBuilder cOUIAlertDialogBuilder3 = this.this$0;
                    COUIAlertDialogBuilder$1$$ExternalSyntheticLambda0 cOUIAlertDialogBuilder$1$$ExternalSyntheticLambda0 = new COUIAlertDialogBuilder$1$$ExternalSyntheticLambda0();
                    cOUIAlertDialogBuilder$1$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    cOUIAlertDialogBuilder3.mAccessibilityStateChangeListener = cOUIAlertDialogBuilder$1$$ExternalSyntheticLambda0;
                    cOUIAlertDialogBuilder3.mAccessibilityManager.addAccessibilityStateChangeListener(cOUIAlertDialogBuilder$1$$ExternalSyntheticLambda0);
                    COUIAlertDialogBuilder cOUIAlertDialogBuilder4 = this.this$0;
                    COUIAlertDialogBuilder$1$$ExternalSyntheticLambda1 cOUIAlertDialogBuilder$1$$ExternalSyntheticLambda1 = new COUIAlertDialogBuilder$1$$ExternalSyntheticLambda1();
                    cOUIAlertDialogBuilder$1$$ExternalSyntheticLambda1.f$0 = this;
                    VarHandle.storeStoreFence();
                    cOUIAlertDialogBuilder4.mTouchExplorationStateChangeListener = cOUIAlertDialogBuilder$1$$ExternalSyntheticLambda1;
                    cOUIAlertDialogBuilder4.mAccessibilityManager.addTouchExplorationStateChangeListener(cOUIAlertDialogBuilder$1$$ExternalSyntheticLambda1);
                    break;
                default:
                    COUIAlertDialogBuilder cOUIAlertDialogBuilder5 = this.this$0;
                    cOUIAlertDialogBuilder5.getContext().registerComponentCallbacks(cOUIAlertDialogBuilder5.mComponentCallbacks);
                    try {
                        COUIAlertDialogBuilder.access$800(this.this$0, view);
                        break;
                    } catch (Exception e) {
                        IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("operateBlur error message:"), "COUIAlertDialogBuilder");
                    }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            switch (this.$r8$classId) {
                case 0:
                    COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.this$0;
                    cOUIAlertDialogBuilder.mAccessibilityListenerAttached = false;
                    AccessibilityManager accessibilityManager = cOUIAlertDialogBuilder.mAccessibilityManager;
                    if (accessibilityManager != null) {
                        COUIAlertDialogBuilder$1$$ExternalSyntheticLambda0 cOUIAlertDialogBuilder$1$$ExternalSyntheticLambda0 = cOUIAlertDialogBuilder.mAccessibilityStateChangeListener;
                        if (cOUIAlertDialogBuilder$1$$ExternalSyntheticLambda0 != null) {
                            accessibilityManager.removeAccessibilityStateChangeListener(cOUIAlertDialogBuilder$1$$ExternalSyntheticLambda0);
                            cOUIAlertDialogBuilder.mAccessibilityStateChangeListener = null;
                        }
                        COUIAlertDialogBuilder$1$$ExternalSyntheticLambda1 cOUIAlertDialogBuilder$1$$ExternalSyntheticLambda1 = cOUIAlertDialogBuilder.mTouchExplorationStateChangeListener;
                        if (cOUIAlertDialogBuilder$1$$ExternalSyntheticLambda1 != null) {
                            cOUIAlertDialogBuilder.mAccessibilityManager.removeTouchExplorationStateChangeListener(cOUIAlertDialogBuilder$1$$ExternalSyntheticLambda1);
                            cOUIAlertDialogBuilder.mTouchExplorationStateChangeListener = null;
                        }
                        cOUIAlertDialogBuilder.mAccessibilityManager = null;
                    }
                    view.removeOnAttachStateChangeListener(this);
                    break;
                default:
                    COUIAlertDialogBuilder cOUIAlertDialogBuilder2 = this.this$0;
                    cOUIAlertDialogBuilder2.mBlurListenerAttached = false;
                    AnonymousClass5 anonymousClass5 = cOUIAlertDialogBuilder2.mComponentCallbacks;
                    if (anonymousClass5 != null) {
                        cOUIAlertDialogBuilder2.getContext().unregisterComponentCallbacks(anonymousClass5);
                    }
                    this.this$0.mBackgroundBlurBuilder.release();
                    view.removeOnAttachStateChangeListener(this);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.COUIAlertDialogBuilder$3, reason: invalid class name */
    public final class AnonymousClass3 implements COUIMaxHeightNestedScrollView.ConfigChangeListener {
        public /* synthetic */ COUIAlertDialogBuilder this$0;
        public /* synthetic */ ViewGroup val$scrollView;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.COUIAlertDialogBuilder$4, reason: invalid class name */
    public final class AnonymousClass4 implements View.OnTouchListener {
        public final /* synthetic */ int $r8$classId;
        public Object val$titleMaxHeightScrollView;

        public /* synthetic */ AnonymousClass4(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            switch (this.$r8$classId) {
                case 0:
                    return ((COUIMaxHeightScrollView) this.val$titleMaxHeightScrollView).getHeight() < ((COUIMaxHeightScrollView) this.val$titleMaxHeightScrollView).getMaxHeight();
                default:
                    if (view.findViewById(R.id.parentPanel) == null) {
                        COUILog.e("COUIAlertDialogBuilder", "parentPanel is null; Need to check whether the application has a layout that covers the coui's");
                        return ((Dialog) this.val$titleMaxHeightScrollView).onTouchEvent(motionEvent);
                    }
                    if (new RectF(r0.getPaddingLeft() + r0.getLeft(), r0.getPaddingTop() + r0.getTop(), r0.getRight() - r0.getPaddingRight(), r0.getBottom() - r0.getPaddingBottom()).contains(motionEvent.getX(), motionEvent.getY())) {
                        return false;
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    if (motionEvent.getAction() == 1) {
                        motionEventObtain.setAction(4);
                    }
                    view.performClick();
                    boolean zOnTouchEvent = ((Dialog) this.val$titleMaxHeightScrollView).onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    return zOnTouchEvent;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.COUIAlertDialogBuilder$5, reason: invalid class name */
    public final class AnonymousClass5 implements ComponentCallbacks {
        public /* synthetic */ COUIAlertDialogBuilder this$0;

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.this$0;
            if (cOUIAlertDialogBuilder.mRegisterConfigurationChangeCallBack) {
                cOUIAlertDialogBuilder.mConfiguration = configuration;
                cOUIAlertDialogBuilder.updateGravityWhileConfigChange(configuration);
            }
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }
    }

    public COUIAlertDialogBuilder(Context context, int i) {
        super(new ContextThemeWrapper(context, i));
        this.mAccessibilityListenerAttached = false;
        this.mBlurListenerAttached = false;
        this.hasTitle = false;
        this.hasMessage = false;
        this.hasAdapter = false;
        this.mHasLoading = false;
        this.isAssignMentLayout = false;
        this.hasSetView = false;
        this.mDialogWindowType = 0;
        this.mSummaryAdapter = null;
        this.hasSetButton = false;
        this.mAnchorView = null;
        this.mAnchorViewTouchPoint = null;
        this.mExtraOffsetPoint = null;
        this.mButtonLayoutDynamicLayout = true;
        this.mIsTinyStyle = false;
        this.mRegisterConfigurationChangeCallBack = true;
        this.mIsForceCenterInLargeScreen = false;
        this.mForcePhysicalDimensions = false;
        this.mRecommendButtonId = -1;
        this.mRecommendButtonType = COUIButton.ButtonType.PRIMARY;
        this.mIsCustomStyle = false;
        this.mHasMessageMerge = true;
        this.mSupportDynamicMarginTop = true;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mComponentCallbacks = anonymousClass5;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.COUIAlertDialogBuilder, R.attr.alertDialogStyle, R.style.AlertDialogBuildStyle);
        this.mGravity = typedArrayObtainStyledAttributes.getInt(0, 17);
        this.mWindowAnimStyleRes = typedArrayObtainStyledAttributes.getResourceId(10, R.style.Animation_COUI_Dialog_Alpha);
        this.mContentMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
        this.mContentMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.mCustomContentLayoutRes = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.mIsNeedToAdaptMessageAndList = typedArrayObtainStyledAttributes.getBoolean(8, false);
        this.mIsTinyStyle = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.mHasLoading = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.isAssignMentLayout = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.mIsForceCenterInLargeScreen = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.mIsCustomStyle = typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
        this.mBackgroundBlurBuilder = new COUIBackgroundBlurBuilder(context);
        this.mOverlayHelper = new COUIAlertDialogOverlayHelper(context);
        this.mAccessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public static void access$200(AlertDialog alertDialog, COUIAlertDialogBuilder cOUIAlertDialogBuilder) {
        AccessibilityManager accessibilityManager;
        if (alertDialog == null || !alertDialog.isShowing() || (accessibilityManager = cOUIAlertDialogBuilder.mAccessibilityManager) == null) {
            return;
        }
        if (accessibilityManager.isEnabled() && cOUIAlertDialogBuilder.mAccessibilityManager.isTouchExplorationEnabled()) {
            alertDialog.setCanceledOnTouchOutside(false);
        }
    }

    public static void access$800(COUIAlertDialogBuilder cOUIAlertDialogBuilder, View view) {
        COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout;
        float attrDimens;
        boolean z = cOUIAlertDialogBuilder.mBackgroundBlurBuilder.mUseBackgroundBlur;
        COUIAlertDialogOverlayHelper cOUIAlertDialogOverlayHelper = cOUIAlertDialogBuilder.mOverlayHelper;
        boolean z2 = true;
        boolean z3 = (cOUIAlertDialogOverlayHelper.mOverlay == null && cOUIAlertDialogOverlayHelper.mFallbackOverlay == null) ? false : true;
        if (z || z3) {
            View viewFindViewById = cOUIAlertDialogBuilder.mDialog.getWindow().findViewById(R.id.rootView);
            View viewFindViewById2 = cOUIAlertDialogBuilder.mDialog.getWindow().findViewById(R.id.parentPanel);
            View viewFindViewById3 = cOUIAlertDialogBuilder.mDialog.getWindow().findViewById(R.id.buttonPanel);
            if (viewFindViewById2 instanceof COUIAlertDialogMaxLinearLayout) {
                cOUIAlertDialogMaxLinearLayout = (COUIAlertDialogMaxLinearLayout) viewFindViewById2;
                if (z3) {
                    cOUIAlertDialogMaxLinearLayout.setUseDialogOverlayFeature(true);
                    cOUIAlertDialogMaxLinearLayout.mOverlayHelper = cOUIAlertDialogBuilder.mOverlayHelper;
                    cOUIAlertDialogMaxLinearLayout.ensureDialogOverlayView();
                }
                if (cOUIAlertDialogBuilder.mRecommendButtonType == COUIButton.ButtonType.AI_PAYMENT) {
                    cOUIAlertDialogMaxLinearLayout.setAiPaymentTextStyleEnabled(true);
                }
            } else {
                cOUIAlertDialogMaxLinearLayout = null;
            }
            if (!z) {
                if (cOUIAlertDialogMaxLinearLayout != null) {
                    cOUIAlertDialogMaxLinearLayout.setBlurBackgroundWindow(false);
                    cOUIAlertDialogMaxLinearLayout.updateDialogOverlay(COUIAlertDialogOverlayHelper.OverlayMode.OVERLAY_ONLY);
                }
                if (viewFindViewById3 instanceof COUIButtonBarLayout) {
                    ((COUIButtonBarLayout) viewFindViewById3).setBlurBackgroundWindow(false);
                }
                SummaryAdapter summaryAdapter = cOUIAlertDialogBuilder.mSummaryAdapter;
                if (summaryAdapter != null) {
                    summaryAdapter.setBlurState(false);
                    return;
                }
                return;
            }
            boolean zIsHardwareAccelerated = view.isHardwareAccelerated();
            COUIAlertDialogOverlayHelper.OverlayMode overlayMode = COUIAlertDialogOverlayHelper.OverlayMode.BLUR_DEGRADED;
            if (!zIsHardwareAccelerated) {
                COUILog.e("COUIAlertDialogBuilder", "Hardware accelerate is disabled! Set background blur failed.");
                if (!z3 || cOUIAlertDialogMaxLinearLayout == null) {
                    return;
                }
                cOUIAlertDialogMaxLinearLayout.setBlurBackgroundWindow(false);
                cOUIAlertDialogMaxLinearLayout.updateDialogOverlay(overlayMode);
                if (viewFindViewById3 instanceof COUIButtonBarLayout) {
                    ((COUIButtonBarLayout) viewFindViewById3).setBlurBackgroundWindow(false);
                }
                SummaryAdapter summaryAdapter2 = cOUIAlertDialogBuilder.mSummaryAdapter;
                if (summaryAdapter2 != null) {
                    summaryAdapter2.setBlurState(false);
                    return;
                }
                return;
            }
            if (z3) {
                cOUIAlertDialogBuilder.mBackgroundBlurBuilder.setManageColorViaOverlay(true);
            }
            cOUIAlertDialogBuilder.mBackgroundBlurBuilder.setTargetView(viewFindViewById);
            cOUIAlertDialogBuilder.mBackgroundBlurBuilder.setRootView(view);
            boolean z4 = cOUIAlertDialogBuilder.mBackgroundBlurBuilder.mIsBlurryState;
            boolean z5 = cOUIAlertDialogBuilder.mOverlayHelper.mOverlay != null;
            if (!z5 && !z4) {
                z2 = false;
            }
            if (cOUIAlertDialogMaxLinearLayout != null) {
                cOUIAlertDialogMaxLinearLayout.setBlurBackgroundWindow(z2);
                if (z5) {
                    cOUIAlertDialogMaxLinearLayout.updateDialogOverlay(overlayMode);
                }
            } else {
                COUILog.e("COUIAlertDialogBuilder", "operateBlur: parentPanel is not COUIAlertDialogMaxLinearLayout");
            }
            if (viewFindViewById3 instanceof COUIButtonBarLayout) {
                ((COUIButtonBarLayout) viewFindViewById3).setBlurBackgroundWindow(z2);
            } else {
                COUILog.e("COUIAlertDialogBuilder", "operateBlur: buttonPanel is not COUIButtonBarLayout");
            }
            SummaryAdapter summaryAdapter3 = cOUIAlertDialogBuilder.mSummaryAdapter;
            if (summaryAdapter3 != null) {
                summaryAdapter3.setBlurState(z2);
            }
            COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder = cOUIAlertDialogBuilder.mBackgroundBlurBuilder;
            COUIAlertDialogBuilder$$ExternalSyntheticLambda0 cOUIAlertDialogBuilder$$ExternalSyntheticLambda0 = new COUIAlertDialogBuilder$$ExternalSyntheticLambda0();
            cOUIAlertDialogBuilder$$ExternalSyntheticLambda0.f$0 = cOUIAlertDialogBuilder;
            cOUIAlertDialogBuilder$$ExternalSyntheticLambda0.f$1 = cOUIAlertDialogMaxLinearLayout;
            cOUIAlertDialogBuilder$$ExternalSyntheticLambda0.f$2 = viewFindViewById3;
            VarHandle.storeStoreFence();
            cOUIBackgroundBlurBuilder.setOnBlurryStateChangeListener(cOUIAlertDialogBuilder$$ExternalSyntheticLambda0);
            if (COUIVersionUtil.getOSVersionCode() > 37) {
                attrDimens = cOUIAlertDialogBuilder.getContext().getResources().getDimensionPixelOffset(R.dimen.coui_round_corner_xxxxl_radius_large_16_1);
                cOUIAlertDialogBuilder.mBackgroundBlurBuilder.setSmoothWeight(cOUIAlertDialogBuilder.getContext().getResources().getFloat(R.dimen.weight_16_1_large));
            } else {
                attrDimens = COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerXXXXLRadius, cOUIAlertDialogBuilder.getContext());
                cOUIAlertDialogBuilder.mBackgroundBlurBuilder.setSmoothWeight(COUIContextUtil.getAttrFloat(R.attr.couiRoundCornerXXXXLWeight, cOUIAlertDialogBuilder.getContext()));
            }
            boolean z6 = cOUIAlertDialogBuilder.mIsTinyStyle;
            COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder2 = cOUIAlertDialogBuilder.mBackgroundBlurBuilder;
            if (z6) {
                cOUIBackgroundBlurBuilder2.mCornerRadiusTopLeft = attrDimens;
                cOUIBackgroundBlurBuilder2.mCornerRadiusTopRight = attrDimens;
                cOUIBackgroundBlurBuilder2.mCornerRadiusBottomLeft = 0.0f;
                cOUIBackgroundBlurBuilder2.mCornerRadiusBottomRight = 0.0f;
            } else {
                cOUIBackgroundBlurBuilder2.setCornerRadius(attrDimens);
            }
            cOUIAlertDialogBuilder.mBackgroundBlurBuilder.setBlurRadius(z5 ? 0 : cOUIAlertDialogBuilder.getContext().getResources().getInteger(R.integer.coui_dialog_blur_radius));
            cOUIAlertDialogBuilder.mBackgroundBlurBuilder.setMode(COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(cOUIAlertDialogBuilder.getContext()) ? 2 : 3);
            cOUIAlertDialogBuilder.mBackgroundBlurBuilder.setMixColorLight(UIUtil.colorToFloats(cOUIAlertDialogBuilder.getContext().getColor(R.color.coui_dialog_list_mix_blur_light)));
            cOUIAlertDialogBuilder.mBackgroundBlurBuilder.setMixColorDark(UIUtil.colorToFloats(cOUIAlertDialogBuilder.getContext().getColor(R.color.coui_dialog_list_mix_blur_dark)));
            cOUIAlertDialogBuilder.mBackgroundBlurBuilder.setBlendColorLight(UIUtil.colorToFloats(cOUIAlertDialogBuilder.getContext().getColor(R.color.coui_dialog_list_blend_blur_light)));
            cOUIAlertDialogBuilder.mBackgroundBlurBuilder.setBlendColorDark(UIUtil.colorToFloats(cOUIAlertDialogBuilder.getContext().getColor(R.color.coui_dialog_list_blend_blur_dark)));
            cOUIAlertDialogBuilder.mBackgroundBlurBuilder.applyBlurBackground();
        }
    }

    private void setHasContentMerge(Window window) {
        View viewFindViewById = window.findViewById(R.id.parentPanel);
        if (viewFindViewById instanceof COUIAlertDialogMaxLinearLayout) {
            ((COUIAlertDialogMaxLinearLayout) viewFindViewById).setHasMessageMerge(this.mHasMessageMerge);
        }
    }

    private void setWindowType(Window window) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        int i = this.mDialogWindowType;
        if (i > 0) {
            attributes.type = i;
        }
        window.setAttributes(attributes);
    }

    private void setWindowWidth(Window window) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        Configuration configuration = this.mConfiguration;
        if (configuration == null) {
            configuration = window.getContext().getResources().getConfiguration();
        }
        int i = configuration.screenLayout;
        int iMin = ((i & 48) == 32 || (i & 15) == 1) ? -1 : Math.min(UIUtil.getScreenWidthMetrics(getContext()), this.mContentMaxWidth);
        if (this.mAnchorView != null || this.mAnchorViewTouchPoint != null) {
            iMin = -2;
        }
        attributes.width = iMin;
        window.setAttributes(attributes);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public AlertDialog create() {
        WindowManager.LayoutParams attributes;
        CharSequence[] charSequenceArr;
        int i;
        if (!this.hasSetView && (i = this.mCustomContentLayoutRes) != 0) {
            setView(i);
        }
        int i2 = 1;
        if (!this.hasAdapter && (charSequenceArr = this.mItems) != null && charSequenceArr.length > 0) {
            Context context = getContext();
            boolean z = (this.hasTitle || this.hasMessage) ? false : true;
            boolean z2 = (this.hasSetView || this.hasSetButton) ? false : true;
            CharSequence[] charSequenceArr2 = this.mItems;
            CharSequence[] charSequenceArr3 = this.mSummaryItems;
            DialogInterface.OnClickListener onClickListener = this.mItemClickListener;
            SummaryAdapter summaryAdapter = new SummaryAdapter();
            summaryAdapter.mIsBlurState = false;
            summaryAdapter.mIsTop = z;
            summaryAdapter.mIsBottom = z2;
            summaryAdapter.mContext = context;
            summaryAdapter.mItems = charSequenceArr2;
            summaryAdapter.mSummaries = charSequenceArr3;
            summaryAdapter.mItemClickListener = onClickListener;
            VarHandle.storeStoreFence();
            this.mSummaryAdapter = summaryAdapter;
            m8896setAdapter((ListAdapter) summaryAdapter, this.mItemClickListener);
        }
        AlertDialog alertDialogCreate = super.create();
        this.mDialog = alertDialogCreate;
        SummaryAdapter summaryAdapter2 = this.mSummaryAdapter;
        if (summaryAdapter2 != null) {
            summaryAdapter2.setHostDialog(alertDialogCreate);
        }
        if (COUIVersionUtil.checkOPlusViewSubSDK(30, 16) && (attributes = this.mDialog.getWindow().getAttributes()) != null) {
            ((OplusBaseLayoutParams) attributes).oplusFlags |= OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        Window window = this.mDialog.getWindow();
        View view = this.mAnchorView;
        if (view == null && this.mAnchorViewTouchPoint == null) {
            Configuration configuration = this.mConfiguration;
            if (configuration == null) {
                configuration = window.getContext().getResources().getConfiguration();
            }
            updateGravityAndAnimation(configuration);
        } else {
            Point point = this.mAnchorViewTouchPoint;
            Point point2 = this.mExtraOffsetPoint;
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            attributes2.width = -2;
            window.setAttributes(attributes2);
            window.clearFlags(2);
            window.setGravity(51);
            window.setWindowAnimations(R.style.Animation_COUI_DialogListWindow);
            COUIBottomAlertDialogAdjustUtil$1 cOUIBottomAlertDialogAdjustUtil$1 = new COUIBottomAlertDialogAdjustUtil$1();
            cOUIBottomAlertDialogAdjustUtil$1.val$window = window;
            cOUIBottomAlertDialogAdjustUtil$1.val$touchPositionPoint = point;
            cOUIBottomAlertDialogAdjustUtil$1.val$anchorView = view;
            cOUIBottomAlertDialogAdjustUtil$1.val$extraOffsetPoint = point2;
            VarHandle.storeStoreFence();
            COUIBottomAlertDialogAdjustUtil$2 cOUIBottomAlertDialogAdjustUtil$2 = new COUIBottomAlertDialogAdjustUtil$2();
            cOUIBottomAlertDialogAdjustUtil$2.val$window = window;
            cOUIBottomAlertDialogAdjustUtil$2.val$onFirstLayoutListener = cOUIBottomAlertDialogAdjustUtil$1;
            VarHandle.storeStoreFence();
            window.getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(cOUIBottomAlertDialogAdjustUtil$2);
            window.getDecorView().setVisibility(4);
        }
        View decorView = window.getDecorView();
        AlertDialog alertDialog = this.mDialog;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(i2);
        anonymousClass4.val$titleMaxHeightScrollView = alertDialog;
        ViewConfiguration.get(alertDialog.getContext()).getScaledWindowTouchSlop();
        VarHandle.storeStoreFence();
        decorView.setOnTouchListener(anonymousClass4);
        setWindowType(window);
        setWindowWidth(window);
        return this.mDialog;
    }

    public View getAnchorView() {
        return this.mAnchorView;
    }

    public COUIBackgroundBlurBuilder getBackgroundBlurBuilder() {
        return this.mBackgroundBlurBuilder;
    }

    public final boolean isForceCenterStyleInLargeScreen(Configuration configuration) {
        int iPx2dip = configuration.screenWidthDp;
        int iPx2dip2 = configuration.screenHeightDp;
        if (this.mForcePhysicalDimensions) {
            iPx2dip = UIUtil.px2dip(UIUtil.getScreenSize(getContext()).x, getContext());
            iPx2dip2 = UIUtil.px2dip(UIUtil.getScreenSize(getContext()).y, getContext());
        }
        return COUIResponsiveUtils.isLargePadWindow(getContext(), iPx2dip, iPx2dip2) && this.mIsForceCenterInLargeScreen;
    }

    /* renamed from: setAdapter, reason: collision with other method in class */
    public final void m8896setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        this.hasAdapter = listAdapter != null;
        super.setAdapter(listAdapter, onClickListener);
    }

    public COUIAlertDialogBuilder setAlwaysFollowHand(boolean z) {
        this.mAlwaysFollowHand = z;
        return this;
    }

    public COUIAlertDialogBuilder setAnchorView(View view) {
        this.mAnchorView = view;
        return this;
    }

    public COUIAlertDialogBuilder setAnchorViewTouchPoint(Point point) {
        this.mAnchorViewTouchPoint = point;
        return this;
    }

    public COUIAlertDialogBuilder setBlurBackgroundDrawable(boolean z) {
        this.mBackgroundBlurBuilder.setUseBackgroundBlur(z, AnimLevel.MID_END);
        return this;
    }

    public void setBlurryStateChangeListener(COUIBackgroundBlurBuilder.OnBlurryStateChangeListener onBlurryStateChangeListener) {
        this.mBlurryStateChangeListener = onBlurryStateChangeListener;
        onBlurryStateChangeListener.onBlurryStateChanged(this.mBackgroundBlurBuilder.mIsBlurryState);
    }

    public COUIAlertDialogBuilder setButtonLayoutDynamicLayout(boolean z) {
        this.mButtonLayoutDynamicLayout = z;
        return this;
    }

    public COUIAlertDialogBuilder setCustomDialogPaddingBottom(int i) {
        this.mCustomDialogPaddingBottom = i;
        return this;
    }

    public COUIAlertDialogBuilder setCustomDrawable(Drawable drawable) {
        this.mCustomDrawable = drawable;
        return this;
    }

    public COUIAlertDialogBuilder setCustomMessage(CharSequence charSequence) {
        this.mCustomMessage = charSequence;
        return this;
    }

    public COUIAlertDialogBuilder setCustomTitle(String str) {
        this.mCustomTitle = str;
        return this;
    }

    public COUIAlertDialogBuilder setDialogOverlay(Drawable drawable) {
        this.mOverlayHelper.setDialogOverlay(drawable);
        return this;
    }

    public COUIAlertDialogBuilder setExtraOffsetPoint(Point point) {
        this.mExtraOffsetPoint = point;
        return this;
    }

    public COUIAlertDialogBuilder setForcePhysicalDimensions(boolean z) {
        this.mForcePhysicalDimensions = z;
        return this;
    }

    public COUIAlertDialogBuilder setHasMessageMerge(boolean z) {
        this.mHasMessageMerge = z;
        return this;
    }

    public void setHasSetButton(boolean z) {
        this.hasSetButton = z;
    }

    public COUIAlertDialogBuilder setIsForceCenterInLargeScreen(boolean z) {
        this.mIsForceCenterInLargeScreen = z;
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog.Builder setItems(int i, DialogInterface.OnClickListener onClickListener) {
        this.mItems = getContext().getResources().getTextArray(i);
        this.mItemClickListener = onClickListener;
        super.setItems(i, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setMessage(int i) {
        this.hasMessage = !TextUtils.isEmpty(getContext().getString(i));
        super.setMessage(i);
        return this;
    }

    public COUIAlertDialogBuilder setNeedToAdaptMessageAndList(boolean z) {
        this.mIsNeedToAdaptMessageAndList = z;
        return this;
    }

    /* renamed from: setNegativeButton, reason: collision with other method in class */
    public final void m8897setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        super.setNegativeButton(i, onClickListener);
        setHasSetButton(true);
    }

    public final void setNegativeButton$1(int i, DialogInterface.OnClickListener onClickListener) {
        super.setNegativeButton(i, onClickListener);
        setHasSetButton(true);
    }

    /* renamed from: setNeutralButton, reason: collision with other method in class */
    public final void m8899setNeutralButton(int i, DialogInterface.OnClickListener onClickListener) {
        super.setNeutralButton(i, onClickListener);
        setHasSetButton(true);
    }

    /* renamed from: setPositiveButton, reason: collision with other method in class */
    public final void m8901setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        super.setPositiveButton(i, onClickListener);
        setHasSetButton(true);
    }

    public final void setPositiveButton$1(int i, DialogInterface.OnClickListener onClickListener) {
        super.setPositiveButton(i, onClickListener);
        setHasSetButton(true);
        this.mRecommendButtonId = android.R.id.button1;
    }

    public COUIAlertDialogBuilder setRecommendButtonType(COUIButton.ButtonType buttonType) {
        this.mRecommendButtonType = buttonType;
        return this;
    }

    public COUIAlertDialogBuilder setRegisterConfigurationChangeCallBack(boolean z) {
        this.mRegisterConfigurationChangeCallBack = z;
        return this;
    }

    /* renamed from: setSingleChoiceItems, reason: collision with other method in class */
    public final void m8903setSingleChoiceItems(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
        this.hasAdapter = listAdapter != null;
        super.setSingleChoiceItems(listAdapter, i, onClickListener);
    }

    public COUIAlertDialogBuilder setSummaryItems(int i) {
        this.mSummaryItems = getContext().getResources().getTextArray(i);
        return this;
    }

    public void setSupportDynamicMarginTop(boolean z) {
        this.mSupportDynamicMarginTop = z;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setTitle(int i) {
        this.hasTitle = !TextUtils.isEmpty(getContext().getString(i));
        super.setTitle(i);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public AlertDialog.Builder setView(View view) {
        this.hasSetView = true;
        this.mContentView = view;
        return super.setView(view);
    }

    public COUIAlertDialogBuilder setWindowAnimStyle(int i) {
        this.mWindowAnimStyleRes = i;
        return this;
    }

    public COUIAlertDialogBuilder setWindowGravity(int i) {
        this.mGravity = i;
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public AlertDialog show() {
        AlertDialog alertDialogShow = super.show();
        View viewFindViewById = alertDialogShow.findViewById(R.id.alert_title_scroll_view);
        if (viewFindViewById instanceof COUIMaxHeightScrollView) {
            COUIMaxHeightScrollView cOUIMaxHeightScrollView = (COUIMaxHeightScrollView) viewFindViewById;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(0);
            anonymousClass4.val$titleMaxHeightScrollView = cOUIMaxHeightScrollView;
            VarHandle.storeStoreFence();
            cOUIMaxHeightScrollView.setOnTouchListener(anonymousClass4);
        } else {
            COUILog.e("COUIAlertDialogBuilder", "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
        }
        updateViewAfterShown();
        return alertDialogShow;
    }

    public final void updateGravityAndAnimation(Configuration configuration) {
        if (isForceCenterStyleInLargeScreen(configuration)) {
            this.mIsForceCenterStyleStatus = true;
            this.mDialog.getWindow().setGravity(17);
            this.mDialog.getWindow().setWindowAnimations(R.style.Animation_COUI_Dialog_Alpha);
        } else {
            this.mIsForceCenterStyleStatus = false;
            this.mDialog.getWindow().setGravity(this.mGravity);
            this.mDialog.getWindow().setWindowAnimations(this.mWindowAnimStyleRes);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateGravityWhileConfigChange(android.content.res.Configuration r5) {
        /*
            r4 = this;
            androidx.appcompat.app.AlertDialog r0 = r4.mDialog
            if (r0 == 0) goto Ldf
            int r1 = r4.mOldConfigurationWidthDP
            int r2 = r5.screenWidthDp
            java.lang.String r3 = "COUIAlertDialogBuilder"
            if (r1 == r2) goto L1c
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.screenWidthDp
            if (r2 == r0) goto L34
        L1c:
            int r0 = r4.mOldConfigurationHeightDP
            int r1 = r5.screenHeightDp
            if (r0 == r1) goto L8a
            androidx.appcompat.app.AlertDialog r0 = r4.mDialog
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.screenHeightDp
            if (r1 != r0) goto L8a
        L34:
            boolean r0 = r4.hasTitle
            if (r0 == 0) goto L5f
            androidx.appcompat.app.AlertDialog r0 = r4.mDialog
            r1 = 2131362009(0x7f0a00d9, float:1.8343786E38)
            android.view.View r0 = r0.findViewById(r1)
            boolean r1 = r0 instanceof com.coui.appcompat.statement.COUIMaxHeightScrollView
            if (r1 == 0) goto L5a
            com.coui.appcompat.statement.COUIMaxHeightScrollView r0 = (com.coui.appcompat.statement.COUIMaxHeightScrollView) r0
            android.content.Context r1 = r4.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166248(0x7f070428, float:1.7946736E38)
            int r1 = r1.getDimensionPixelSize(r2)
            r0.setMaxHeight(r1)
            goto L5f
        L5a:
            java.lang.String r0 = "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's"
            com.coui.appcompat.log.COUILog.e(r3, r0)
        L5f:
            boolean r0 = r4.hasMessage
            if (r0 == 0) goto L8a
            androidx.appcompat.app.AlertDialog r0 = r4.mDialog
            r1 = 2131365080(0x7f0a0cd8, float:1.8350015E38)
            android.view.View r0 = r0.findViewById(r1)
            boolean r1 = r0 instanceof com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView
            if (r1 == 0) goto L85
            com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView r0 = (com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView) r0
            android.content.Context r1 = r4.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166239(0x7f07041f, float:1.7946718E38)
            int r1 = r1.getDimensionPixelSize(r2)
            r0.setMaxHeight(r1)
            goto L8a
        L85:
            java.lang.String r0 = "scrollView is error; Need to check whether the application has a layout that covers the coui's"
            com.coui.appcompat.log.COUILog.e(r3, r0)
        L8a:
            int r0 = r5.screenWidthDp
            r4.mOldConfigurationWidthDP = r0
            int r0 = r5.screenHeightDp
            r4.mOldConfigurationHeightDP = r0
            android.view.View r0 = r4.mAnchorView
            if (r0 != 0) goto Lb0
            android.graphics.Point r0 = r4.mAnchorViewTouchPoint
            if (r0 == 0) goto L9b
            goto Lb0
        L9b:
            boolean r0 = r4.mIsForceCenterStyleStatus
            boolean r1 = r4.isForceCenterStyleInLargeScreen(r5)
            if (r0 == r1) goto La6
            r4.updateGravityAndAnimation(r5)
        La6:
            androidx.appcompat.app.AlertDialog r5 = r4.mDialog
            android.view.Window r5 = r5.getWindow()
            r4.setWindowWidth(r5)
            return
        Lb0:
            r5 = 0
            r4.mAnchorViewTouchPoint = r5
            r4.mAnchorView = r5
            android.view.View r5 = r4.mContentView
            if (r5 == 0) goto Ld7
            androidx.appcompat.app.AlertDialog r5 = r4.mDialog
            android.view.Window r5 = r5.getWindow()
            r0 = 2131362760(0x7f0a03c8, float:1.834531E38)
            android.view.View r5 = r5.findViewById(r0)
            boolean r0 = r5 instanceof android.widget.FrameLayout
            if (r0 == 0) goto Ld2
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            android.view.View r0 = r4.mContentView
            r5.removeView(r0)
            goto Ld7
        Ld2:
            java.lang.String r5 = "custom is error; Need to check whether the application has a layout that covers the coui's"
            com.coui.appcompat.log.COUILog.e(r3, r5)
        Ld7:
            androidx.appcompat.app.AlertDialog r5 = r4.mDialog
            r5.dismiss()
            r4.show()
        Ldf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.dialog.COUIAlertDialogBuilder.updateGravityWhileConfigChange(android.content.res.Configuration):void");
    }

    public void updateViewAfterShown() {
        boolean z;
        AlertDialog alertDialog;
        AlertDialog alertDialog2 = this.mDialog;
        if (alertDialog2 == null) {
            return;
        }
        Window window = alertDialog2.getWindow();
        boolean z2 = this.mHasLoading;
        boolean z3 = this.mIsTinyStyle;
        if (!z3 && !z2) {
            View viewFindViewById = window.findViewById(R.id.title_template);
            if (viewFindViewById == null || !(viewFindViewById instanceof LinearLayout)) {
                COUILog.e("COUIAlertDialogBuilder", "title_template is error; Need to check whether the application has a layout that covers the coui's");
            } else {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams.topMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_no_message_alert_dialog_title_margin_top);
                layoutParams.bottomMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_no_message_alert_dialog_title_margin_bottom);
                viewFindViewById.setLayoutParams(layoutParams);
                View viewFindViewById2 = window.findViewById(R.id.alert_title_scroll_view);
                if (viewFindViewById2 == null || !(viewFindViewById2 instanceof COUIMaxHeightScrollView)) {
                    COUILog.e("COUIAlertDialogBuilder", "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
                } else {
                    ((COUIMaxHeightScrollView) viewFindViewById2).setFillViewport(true);
                }
                View viewFindViewById3 = window.findViewById(R.id.alertTitle);
                if (viewFindViewById3 != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById3.getLayoutParams();
                    layoutParams2.height = -1;
                    viewFindViewById3.setLayoutParams(layoutParams2);
                }
            }
        }
        AlertDialog alertDialog3 = this.mDialog;
        int i = 0;
        if (alertDialog3 != null) {
            View viewFindViewById4 = alertDialog3.findViewById(R.id.scrollView);
            View viewFindViewById5 = this.mDialog.getWindow().findViewById(R.id.parentPanel);
            if (viewFindViewById5 instanceof COUIAlertDialogMaxLinearLayout) {
                COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout = (COUIAlertDialogMaxLinearLayout) viewFindViewById5;
                cOUIAlertDialogMaxLinearLayout.setHasLoading(z2);
                cOUIAlertDialogMaxLinearLayout.setIsTiny(z3);
                cOUIAlertDialogMaxLinearLayout.setSupportDynamicMarginTop(this.mSupportDynamicMarginTop);
                if (this.mAnchorView != null) {
                    this.mCustomDialogPaddingBottom = 0;
                }
                cOUIAlertDialogMaxLinearLayout.setCustomDialogPaddingBottom(this.mCustomDialogPaddingBottom);
                if (!z3 && !z2 && this.hasMessage && viewFindViewById4 != null) {
                    boolean z4 = this.hasTitle;
                    boolean z5 = this.isAssignMentLayout;
                    if (z4 && z5) {
                        viewFindViewById4.setPadding(viewFindViewById4.getPaddingLeft(), 0, viewFindViewById4.getPaddingRight(), getContext().getResources().getDimensionPixelOffset(R.dimen.coui_alert_dialog_scroll_padding_bottom_message_has_title_in_assignment));
                    }
                    if (!z3 && !z5) {
                        cOUIAlertDialogMaxLinearLayout.setNeedSetPaddingLayoutId(R.id.scrollView);
                    }
                }
                cOUIAlertDialogMaxLinearLayout.setHasMessageMerge(this.mHasMessageMerge);
            } else {
                COUILog.e("COUIAlertDialogBuilder", "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
            }
        }
        Window window2 = this.mDialog.getWindow();
        if (this.hasSetView) {
            View viewFindViewById6 = window2.findViewById(R.id.customPanel);
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(0);
            }
            View viewFindViewById7 = window2.findViewById(R.id.custom);
            if (viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(0);
            }
        }
        Window window3 = this.mDialog.getWindow();
        View viewFindViewById8 = window3.findViewById(R.id.listPanel);
        if (viewFindViewById8 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) viewFindViewById8;
            AlertDialog alertDialog4 = this.mDialog;
            View listView = alertDialog4 != null ? alertDialog4.getListView() : null;
            if (listView != null) {
                listView.setScrollIndicators(0);
            }
            boolean z6 = listView != null;
            if (z6) {
                if (listView.getParent() != null && (listView.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) listView.getParent()).removeView(listView);
                }
                viewGroup.addView(listView, new ViewGroup.LayoutParams(-1, -1));
            }
            ViewGroup viewGroup2 = (ViewGroup) window3.findViewById(R.id.scrollView);
            if (viewGroup2 != null) {
                viewGroup2.setScrollIndicators(0);
                if (this.mIsNeedToAdaptMessageAndList && z6) {
                    ViewGroup.LayoutParams layoutParams3 = viewGroup2.getLayoutParams();
                    if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                        layoutParams3.height = 0;
                        ((LinearLayout.LayoutParams) layoutParams3).weight = 1.0f;
                        viewGroup2.setLayoutParams(layoutParams3);
                    }
                    ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
                    if (layoutParams4 instanceof LinearLayout.LayoutParams) {
                        layoutParams4.height = 0;
                        ((LinearLayout.LayoutParams) layoutParams4).weight = 1.0f;
                        viewGroup.setLayoutParams(layoutParams4);
                    }
                }
                if (viewGroup2 instanceof COUIMaxHeightNestedScrollView) {
                    Context context = getContext();
                    boolean z7 = AppFeatureUtil.isFoldDisplayFeature(context) && Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", 0) == 0;
                    if (this.hasAdapter && !z7) {
                        ((COUIMaxHeightNestedScrollView) viewGroup2).setMaxHeight(getContext().getResources().getDimensionPixelOffset(R.dimen.coui_alert_dialog_builder_content_max_height_with_adapter));
                    }
                    if (window3.getAttributes().gravity == 80 && this.hasMessage && (z2 || z3)) {
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                        anonymousClass3.this$0 = this;
                        anonymousClass3.val$scrollView = viewGroup2;
                        VarHandle.storeStoreFence();
                        ((COUIMaxHeightNestedScrollView) viewGroup2).setConfigChangeListener(anonymousClass3);
                    }
                } else {
                    COUILog.e("COUIAlertDialogBuilder", "scrollView isn't instanceof COUIMaxHeightNestedScrollView; Need to check whether the application has a layout that covers the coui's");
                }
                if (this.mItems == null && this.hasAdapter) {
                    viewGroup.setPaddingRelative(viewGroup.getPaddingStart(), viewGroup.getPaddingTop(), viewGroup.getPaddingEnd(), getContext().getResources().getDimensionPixelSize(R.dimen.alert_dialog_list_item_padding_bottom));
                }
            } else if (this.mItems == null) {
                viewGroup.setPaddingRelative(viewGroup.getPaddingStart(), viewGroup.getPaddingTop(), viewGroup.getPaddingEnd(), getContext().getResources().getDimensionPixelSize(R.dimen.alert_dialog_list_item_padding_bottom));
            }
        } else {
            COUILog.e("COUIAlertDialogBuilder", "listPanel is error; Need to check whether the application has a layout that covers the coui's");
        }
        Window window4 = this.mDialog.getWindow();
        if (!z3 && !z2) {
            View viewFindViewById9 = window4.findViewById(R.id.scrollView);
            View viewFindViewById10 = window4.findViewById(R.id.listPanel);
            View viewFindViewById11 = window4.findViewById(R.id.topPanel);
            boolean z8 = (viewFindViewById10 instanceof ViewGroup) && ((ViewGroup) viewFindViewById10).getChildCount() > 0;
            Resources resources = getContext().getResources();
            int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.coui_alert_dialog_scroll_padding_bottom_message);
            int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen.coui_alert_dialog_scroll_padding_bottom_message_has_title_in_assignment);
            boolean z9 = this.hasMessage;
            if (!z9 || z8 || this.hasSetView) {
                if (z9 && (z8 || this.hasSetView)) {
                    if (viewFindViewById9 != null) {
                        viewFindViewById9.setPadding(viewFindViewById9.getPaddingLeft(), 0, viewFindViewById9.getPaddingRight(), dimensionPixelOffset2);
                    }
                    if (z8) {
                        viewFindViewById10.setPadding(0, 0, 0, dimensionPixelOffset);
                    }
                }
            } else if (viewFindViewById9 != null) {
                viewFindViewById9.setPadding(viewFindViewById9.getPaddingLeft(), 0, viewFindViewById9.getPaddingRight(), dimensionPixelOffset);
            }
            if (!this.hasMessage && !this.hasSetView && this.mItems == null && !this.hasAdapter && viewFindViewById11 != null) {
                ViewGroup.LayoutParams layoutParams5 = viewFindViewById11.getLayoutParams();
                if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = dimensionPixelOffset;
                }
            }
        }
        Window window5 = this.mDialog.getWindow();
        int i2 = this.mContentMaxWidth;
        if (i2 > 0) {
            View viewFindViewById12 = window5.findViewById(R.id.parentPanel);
            if (viewFindViewById12 instanceof COUIAlertDialogMaxLinearLayout) {
                ((COUIAlertDialogMaxLinearLayout) viewFindViewById12).setMaxWidth(i2);
            } else if (viewFindViewById12 instanceof COUIAlertDialogMaxScrollView) {
                ((COUIAlertDialogMaxScrollView) viewFindViewById12).setMaxWidth(i2);
            } else {
                COUILog.e("COUIAlertDialogBuilder", "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
            }
        }
        Window window6 = this.mDialog.getWindow();
        int i3 = this.mContentMaxHeight;
        if (i3 > 0) {
            View viewFindViewById13 = window6.findViewById(R.id.parentPanel);
            if (viewFindViewById13 instanceof COUIAlertDialogMaxLinearLayout) {
                ((COUIAlertDialogMaxLinearLayout) viewFindViewById13).setMaxHeight(i3);
            } else if (viewFindViewById13 instanceof COUIAlertDialogMaxScrollView) {
                ((COUIAlertDialogMaxScrollView) viewFindViewById13).setMaxHeight(i3);
            } else {
                COUILog.e("COUIAlertDialogBuilder", "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
            }
        }
        View viewFindViewById14 = this.mDialog.getWindow().findViewById(R.id.buttonPanel);
        CharSequence[] charSequenceArr = this.mItems;
        boolean z10 = this.hasTitle || this.hasMessage || this.hasSetView || this.hasAdapter || (charSequenceArr != null && charSequenceArr.length > 0);
        if (z3) {
            if (viewFindViewById14 != null && !z10) {
                viewFindViewById14.setPadding(viewFindViewById14.getPaddingLeft(), getContext().getResources().getDimensionPixelOffset(R.dimen.coui_tiny_dialog_btn_bar_padding_vertical), viewFindViewById14.getPaddingRight(), viewFindViewById14.getPaddingBottom());
            }
        } else if (viewFindViewById14 instanceof COUIButtonBarLayout) {
            COUIButtonBarLayout cOUIButtonBarLayout = (COUIButtonBarLayout) viewFindViewById14;
            cOUIButtonBarLayout.setRecommendButtonId(this.mRecommendButtonId);
            cOUIButtonBarLayout.setRecommendButtonType(this.mRecommendButtonType);
            cOUIButtonBarLayout.setDynamicLayout(this.mButtonLayoutDynamicLayout);
            cOUIButtonBarLayout.setShowDividerWhenHasItems(this.mItems != null);
        } else {
            COUILog.e("COUIAlertDialogBuilder", "buttonPanel is error; Need to check whether the application has a layout that covers the coui's");
        }
        if (this.mIsCustomStyle) {
            if (this.mCustomDrawable != null) {
                View viewFindViewById15 = this.mDialog.findViewById(R.id.customImageview);
                if (viewFindViewById15 instanceof COUIRoundImageView) {
                    COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) viewFindViewById15;
                    cOUIRoundImageView.setImageDrawable(this.mCustomDrawable);
                    cOUIRoundImageView.setVisibility(0);
                } else {
                    COUILog.e("COUIAlertDialogBuilder", "customImageview is error; Need to check whether the application has a layout that covers the coui's");
                }
            }
            if (this.mCustomTitle != null) {
                View viewFindViewById16 = this.mDialog.findViewById(R.id.customTitle);
                if (viewFindViewById16 instanceof TextView) {
                    TextView textView = (TextView) viewFindViewById16;
                    textView.setText(this.mCustomTitle);
                    textView.setVisibility(0);
                } else {
                    COUILog.e("COUIAlertDialogBuilder", "customTitle is error; Need to check whether the application has a layout that covers the coui's");
                }
            }
            if (this.mCustomMessage != null) {
                View viewFindViewById17 = this.mDialog.findViewById(R.id.customMessage);
                if (viewFindViewById17 instanceof TextView) {
                    TextView textView2 = (TextView) viewFindViewById17;
                    textView2.setText(this.mCustomMessage);
                    textView2.setVisibility(0);
                } else {
                    COUILog.e("COUIAlertDialogBuilder", "customMessage is error; Need to check whether the application has a layout that covers the coui's");
                }
            }
        }
        setHasContentMerge(this.mDialog.getWindow());
        if (this.mBlurListenerAttached) {
            z = true;
        } else {
            z = true;
            this.mBlurListenerAttached = true;
            View decorView = this.mDialog.getWindow().getDecorView();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1 == true ? 1 : 0);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            decorView.addOnAttachStateChangeListener(anonymousClass1);
        }
        setWindowWidth(this.mDialog.getWindow());
        if (!this.mAccessibilityListenerAttached) {
            this.mAccessibilityListenerAttached = z;
            View decorView2 = this.mDialog.getWindow().getDecorView();
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(i);
            anonymousClass12.this$0 = this;
            VarHandle.storeStoreFence();
            decorView2.addOnAttachStateChangeListener(anonymousClass12);
        }
        if (this.mRecommendButtonType != COUIButton.ButtonType.AI_PAYMENT || (alertDialog = this.mDialog) == null) {
            return;
        }
        View viewFindViewById18 = alertDialog.getWindow().findViewById(R.id.parentPanel);
        if (viewFindViewById18 instanceof COUIAlertDialogMaxLinearLayout) {
            ((COUIAlertDialogMaxLinearLayout) viewFindViewById18).setAiPaymentTextStyleEnabled(true);
        }
        View viewFindViewById19 = this.mDialog.getWindow().findViewById(R.id.buttonPanel);
        if (viewFindViewById19 instanceof COUIButtonBarLayout) {
            viewFindViewById19.requestLayout();
        }
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final /* bridge */ /* synthetic */ AlertDialog.Builder setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        m8898setNegativeButton(charSequence, onClickListener);
        return this;
    }

    public final void setNegativeButton$1(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setNegativeButton(charSequence, onClickListener);
        setHasSetButton(true);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final /* bridge */ /* synthetic */ AlertDialog.Builder setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        m8900setNeutralButton(charSequence, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final /* bridge */ /* synthetic */ AlertDialog.Builder setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        m8902setPositiveButton(charSequence, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final /* bridge */ /* synthetic */ AlertDialog.Builder setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        m8897setNegativeButton(i, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final /* bridge */ /* synthetic */ AlertDialog.Builder setNeutralButton(int i, DialogInterface.OnClickListener onClickListener) {
        m8899setNeutralButton(i, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final /* bridge */ /* synthetic */ AlertDialog.Builder setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        m8901setPositiveButton(i, onClickListener);
        return this;
    }

    /* renamed from: setNegativeButton, reason: collision with other method in class */
    public final void m8898setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setNegativeButton(charSequence, onClickListener);
        setHasSetButton(true);
    }

    /* renamed from: setNeutralButton, reason: collision with other method in class */
    public final void m8900setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setNeutralButton(charSequence, onClickListener);
        setHasSetButton(true);
    }

    /* renamed from: setPositiveButton, reason: collision with other method in class */
    public final void m8902setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setPositiveButton(charSequence, onClickListener);
        setHasSetButton(true);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public AlertDialog.Builder setView(int i) {
        this.hasSetView = true;
        return super.setView(i);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final /* bridge */ /* synthetic */ AlertDialog.Builder setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        m8896setAdapter(listAdapter, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final /* bridge */ /* synthetic */ AlertDialog.Builder setSingleChoiceItems(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
        m8903setSingleChoiceItems(listAdapter, i, onClickListener);
        return this;
    }

    public COUIAlertDialogBuilder setWindowType(int i) {
        this.mDialogWindowType = i;
        return this;
    }

    public COUIAlertDialogBuilder setSummaryItems(CharSequence[] charSequenceArr) {
        this.mSummaryItems = charSequenceArr;
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog.Builder setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        this.mItems = charSequenceArr;
        this.mItemClickListener = onClickListener;
        super.setItems(charSequenceArr, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setMessage(CharSequence charSequence) {
        this.hasMessage = !TextUtils.isEmpty(charSequence);
        super.setMessage(charSequence);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setTitle(CharSequence charSequence) {
        this.hasTitle = !TextUtils.isEmpty(charSequence);
        super.setTitle(charSequence);
        return this;
    }

    public COUIAlertDialogBuilder(Context context) {
        this(context, R.style.COUIAlertDialog_BottomWarning);
    }

    public final AlertDialog create(View view, Point point) {
        int i = point.x;
        int i2 = point.y;
        if (this.mAlwaysFollowHand ? true : true ^ COUIResponsiveUtils.isSmallScreenDp(getContext().getResources().getConfiguration().screenWidthDp)) {
            this.mAnchorView = view;
            if (i != 0 || i2 != 0) {
                Point point2 = new Point();
                this.mAnchorViewTouchPoint = point2;
                point2.set(i, i2);
            }
        }
        return create();
    }
}
