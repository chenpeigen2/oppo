package com.oplus.systemui.qs;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.Space;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.privacy.OngoingPrivacyChip;
import com.android.systemui.qs.TouchAnimator;
import com.android.systemui.qs.deprecated.BaseQuickStatusBarHeader;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.systemui.util.LargeScreenUtils;
import com.android.systemui.util.ViewController;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.oplus.systemui.notification.utlils.NotificationColorUtil;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.qs.utils.SpringOverScroller;
import com.oplus.systemui.qs.widget.OplusSecondCarrierText;
import com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView;
import com.oplus.systemui.statusbar.util.OplusStatusBarUtils;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQuickStatusBarHeader extends BaseQuickStatusBarHeader {
    public static final Companion Companion = new Companion();
    private static final Interpolator ICON_INTERPOLATOR = new PathInterpolator(0.33f, 0.0f, 0.67f, 0.0f);
    private static final String TAG = "OplusQuickStatusBarHeader";
    private StatBatteryMeterView mBatteryView;
    private ConstraintLayout.LayoutParams mCenterHoleSpaceLp;
    private Space mCenterHoleView;
    private ViewController.OnConfigurationChangedListener mConfigurationListener;
    public boolean mCustomizing;
    public int mCutOutPaddingLeft;
    public int mCutOutPaddingRight;
    public int mDpPix18;
    public int mDpPix8;
    private StatusIconContainer mIconContainer;
    public boolean mIgnoreCenterHole;
    private StatusBarContentInsetsProvider mInsetsProvider;
    public boolean mIsCenterCutOut;
    public boolean mIsCenterHole;
    public boolean mIsDualSim;
    public float mKeyguardExpansionFraction;
    public int mLastLayoutDirection;
    private OngoingPrivacyChip mPrivacyContainer;
    private View mQSCarriers;
    private View mQsCarrierText;
    public int mQsCarrierTextMarginLeft;
    private ViewGroup mQsClockContainer;
    public int mRoundedCornerPadding;
    public int mStatusBarPaddingTop;
    private ConstraintLayout mStatusIconsView;
    public int mStatusIconsViewPaddingLeft;
    private TintedIconManager mTintedIconManager;
    private TouchAnimator mTranslationAnimator;
    public int mWaterfallTopInset;
    public int mZoneMinWidth;
    private Scroller scroller;
    private SpringOverScroller springOverScroller;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusQuickStatusBarHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLastLayoutDirection = -1;
        this.mQsCarrierTextMarginLeft = getResources().getDimensionPixelSize(R.dimen.qs_header_panel_side_padding);
        this.windowManager = WindowManagerUtils.getWindowManager(context);
        this.springOverScroller = new SpringOverScroller(context);
        this.scroller = new Scroller(context);
    }

    private final int getMinLeftWidth() {
        ViewGroup viewGroup = this.mQsClockContainer;
        int i = 0;
        if (viewGroup != null && viewGroup.getChildCount() > 0) {
            int childCount = viewGroup.getChildCount();
            int measuredWidth = 0;
            while (i < childCount) {
                View childAt = viewGroup.getChildAt(i);
                if (!(childAt instanceof OplusSecondCarrierText)) {
                    measuredWidth = childAt.getMeasuredWidth() + measuredWidth;
                }
                i++;
            }
            i = measuredWidth;
        }
        int i2 = this.mZoneMinWidth;
        int i3 = !QsColorUtil.getSeparateNotificationAndQSState() ? this.mQsCarrierTextMarginLeft + i2 : i2;
        int i4 = i + i3;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, TimerSpan$$ExternalSyntheticOutline0.m(i3, i2, " minCarrierWidth=", " ", FloatList$$ExternalSyntheticOutline0.m("getMinLeftWidth minWidth=", i4, i, " childWidth=", " carrierWidth=")), null, 8);
        return i4;
    }

    private final int getRightWidth() {
        int viewWidthWithMargin = getViewWidthWithMargin(0, this.mCenterHoleView);
        int viewWidthWithMargin2 = getViewWidthWithMargin(0, this.mPrivacyContainer);
        StatusIconContainer statusIconContainer = this.mIconContainer;
        int viewWidthWithMargin3 = getViewWidthWithMargin(statusIconContainer != null ? statusIconContainer.getRealNeedWidth() : 0, statusIconContainer);
        int viewWidthWithMargin4 = getViewWidthWithMargin(0, this.mBatteryView);
        int i = viewWidthWithMargin + viewWidthWithMargin2 + viewWidthWithMargin3 + viewWidthWithMargin4;
        StatusIconContainer statusIconContainer2 = this.mIconContainer;
        Integer numValueOf = statusIconContainer2 != null ? Integer.valueOf(statusIconContainer2.getMeasuredWidth()) : null;
        StatusIconContainer statusIconContainer3 = this.mIconContainer;
        Integer numValueOf2 = statusIconContainer3 != null ? Integer.valueOf(statusIconContainer3.getRealNeedWidth()) : null;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("getRightWidth holeViewWidth=", viewWidthWithMargin, viewWidthWithMargin2, " privacyWidth=", " iconContainerWidth=");
        sbM.append(numValueOf);
        sbM.append(" iconContainerNeedWidth=");
        sbM.append(numValueOf2);
        sbM.append(" batteryWidth=");
        LogUtil.i$default(LogUtil.TAG_QS, TAG, Fragment$5$$ExternalSyntheticOutline0.m(sbM, viewWidthWithMargin4, i, " rightWidth="), null, 8);
        return i;
    }

    public static int getViewWidthWithMargin(int i, View view) {
        if (view.getVisibility() != 0) {
            return 0;
        }
        if (i == 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int measuredWidth = view.getMeasuredWidth() + (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() : 0);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            return measuredWidth + (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginEnd() : 0);
        }
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        int marginStart = (layoutParams3 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams3).getMarginStart() : 0) + i;
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        return marginStart + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).getMarginEnd() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void measureChild(android.view.ViewGroup r3, int r4, int r5) {
        /*
            r0 = 0
            if (r3 == 0) goto L12
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            boolean r2 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r2 == 0) goto L12
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            int r1 = r1.getMarginStart()
            goto L13
        L12:
            r1 = r0
        L13:
            int r4 = r4 - r1
            if (r3 == 0) goto L24
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            boolean r2 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r2 == 0) goto L24
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            int r0 = r1.getMarginEnd()
        L24:
            int r4 = r4 - r0
            r0 = 1073741824(0x40000000, float:2.0)
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r0)
            if (r3 == 0) goto L30
            r3.measure(r4, r5)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQuickStatusBarHeader.measureChild(android.view.ViewGroup, int, int):void");
    }

    public static void setMarginEnd(int i, ViewGroup viewGroup) {
        Integer numValueOf;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            numValueOf = Integer.valueOf(layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd() : 0);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == i) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "setMarginEnd margin=" + i + " oldMargin=" + numValueOf, null, 8);
        ViewGroup.LayoutParams layoutParams2 = viewGroup != null ? viewGroup.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginEnd(i);
        }
        if (viewGroup != null) {
            viewGroup.setLayoutParams(marginLayoutParams);
        }
    }

    public static void setMarginStart(int i, ViewGroup viewGroup) {
        Integer numValueOf;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            numValueOf = Integer.valueOf(layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() : 0);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == i) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "setMarginStart margin=" + i + " oldMargin=" + numValueOf, null, 8);
        ViewGroup.LayoutParams layoutParams2 = viewGroup != null ? viewGroup.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(i);
        }
        if (viewGroup != null) {
            viewGroup.setLayoutParams(marginLayoutParams);
        }
    }

    public final void applyIconDarkness(TintedIconManager tintedIconManager) {
        int qSDateTimeColor = NotificationColorUtil.getQSDateTimeColor(((LinearLayout) this).mContext);
        float f = Color.luminance(qSDateTimeColor) >= 0.4f ? 1.0f : 0.0f;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, Protection$$ExternalSyntheticOutline0.m(f, "applyIconDarkness intensity="), null, 8);
        if (tintedIconManager != null) {
            tintedIconManager.setTint(qSDateTimeColor, Utils.getColorAttrDefaultColor(android.R.attr.textColorPrimaryInverse, 0, getContext()));
            ArrayList<Rect> arrayList = new ArrayList<>();
            StatBatteryMeterView statBatteryMeterView = this.mBatteryView;
            if (statBatteryMeterView != null) {
                statBatteryMeterView.onDarkChanged(arrayList, f, qSDateTimeColor);
            }
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        QSFragmentHelper.getInstance().computeScroll(this, this.springOverScroller);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doMeasureChild(int r6, int r7, int r8, int r9, boolean r10) {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.mQsClockContainer
            r1 = 0
            setMarginEnd(r1, r0)
            android.view.ViewGroup r0 = r5.mQsClockContainer
            setMarginStart(r1, r0)
            if (r6 >= 0) goto Le
            r6 = r1
        Le:
            if (r10 != 0) goto L13
            r0 = 1073741824(0x40000000, float:2.0)
            goto L15
        L13:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
        L15:
            int r2 = android.view.View.MeasureSpec.getSize(r9)
            android.view.ViewGroup r3 = r5.mQsClockContainer
            if (r3 == 0) goto L28
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r3.measure(r6, r0)
        L28:
            int r6 = r5.mDpPix8
            boolean r0 = com.oplus.systemui.qs.base.util.QsColorUtil.getSeparateNotificationAndQSState()
            if (r0 != 0) goto L38
            if (r10 == 0) goto L39
            boolean r0 = com.oplus.systemui.qs.base.util.QsColorUtil.getSeparateNotificationAndQSState()
            if (r0 != 0) goto L39
        L38:
            r6 = r1
        L39:
            androidx.constraintlayout.widget.ConstraintLayout r0 = r5.mStatusIconsView
            if (r0 == 0) goto L4c
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            boolean r2 = r0 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r2 == 0) goto L4c
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r0 = r0.getMarginEnd()
            goto L4d
        L4c:
            r0 = r1
        L4d:
            androidx.constraintlayout.widget.ConstraintLayout r2 = r5.mStatusIconsView
            setMarginStart(r6, r2)
            if (r10 == 0) goto L60
            boolean r10 = com.oplus.systemui.qs.base.util.QsColorUtil.getSeparateNotificationAndQSState()
            if (r10 != 0) goto L60
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.mStatusIconsView
            measureChild(r5, r7, r9)
            return
        L60:
            int r8 = android.view.View.MeasureSpec.getSize(r8)
            int r10 = r5.getPaddingLeft()
            int r2 = r5.getPaddingRight()
            int r2 = r2 + r10
            int r8 = r8 - r2
            if (r8 >= 0) goto L71
            r8 = r1
        L71:
            android.view.ViewGroup r10 = r5.mQsClockContainer
            if (r10 == 0) goto L84
            android.view.ViewGroup$LayoutParams r2 = r10.getLayoutParams()
            boolean r3 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r3 == 0) goto L84
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r2 = r2.getMarginStart()
            goto L85
        L84:
            r2 = r1
        L85:
            if (r10 == 0) goto L8c
            int r3 = r10.getMeasuredWidth()
            goto L8d
        L8c:
            r3 = r1
        L8d:
            if (r3 != 0) goto L97
            if (r10 == 0) goto L96
            int r3 = r10.getWidth()
            goto L97
        L96:
            r3 = r1
        L97:
            if (r10 == 0) goto La7
            android.view.ViewGroup$LayoutParams r10 = r10.getLayoutParams()
            boolean r4 = r10 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto La7
            android.view.ViewGroup$MarginLayoutParams r10 = (android.view.ViewGroup.MarginLayoutParams) r10
            int r1 = r10.getMarginEnd()
        La7:
            int r2 = r2 + r3
            int r2 = r2 + r1
            int r8 = r8 - r2
            int r6 = r6 + r0
            if (r8 >= r6) goto Lae
            r8 = r6
        Lae:
            int r6 = java.lang.Math.max(r8, r7)
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.mStatusIconsView
            measureChild(r5, r6, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQuickStatusBarHeader.doMeasureChild(int, int, int, int, boolean):void");
    }

    @Override // com.android.systemui.qs.deprecated.BaseQuickStatusBarHeader
    public void dump(PrintWriter printWriter) {
        StatBatteryMeterView statBatteryMeterView = this.mBatteryView;
        if (statBatteryMeterView != null) {
            statBatteryMeterView.dump(printWriter);
        }
    }

    public final SpringOverScroller getSpringOverScroller() {
        return this.springOverScroller;
    }

    public final void initZoneMinWidth() {
        int dimensionPixelSize = !this.mIsDualSim ? getResources().getDimensionPixelSize(R.dimen.qs_clock_container_max_width_single) : getResources().getDimensionPixelSize(R.dimen.qs_clock_container_max_width);
        this.mZoneMinWidth = dimensionPixelSize;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("initZoneMinWidth mIsDualSim=", this.mIsDualSim, " mZoneMinWidth=", dimensionPixelSize), null, 8);
    }

    public final boolean isCenterCutOutDisplay() {
        StatusBarContentInsetsProvider statusBarContentInsetsProvider;
        WindowInsets rootWindowInsets = getRootWindowInsets();
        DisplayCutout displayCutout = rootWindowInsets != null ? rootWindowInsets.getDisplayCutout() : null;
        return (displayCutout == null || this.mInsetsProvider == null || displayCutout.getBoundingRectTop().isEmpty() || ((statusBarContentInsetsProvider = this.mInsetsProvider) != null && ((StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider).currentRotationHasCornerCutout())) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void measureExpand(int r14, int r15) {
        /*
            r13 = this;
            int r0 = r13.getRightWidth()
            int r1 = r13.mDpPix8
            boolean r2 = com.oplus.systemui.qs.base.util.QsColorUtil.getSeparateNotificationAndQSState()
            r3 = 0
            if (r2 != 0) goto Le
            goto Lf
        Le:
            r1 = r3
        Lf:
            androidx.constraintlayout.widget.ConstraintLayout r2 = r13.mStatusIconsView
            if (r2 == 0) goto L22
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r4 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L22
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r2 = r2.getMarginEnd()
            goto L23
        L22:
            r2 = r3
        L23:
            int r0 = r0 + r1
            int r0 = r0 + r2
            if (r0 >= 0) goto L29
            r6 = r3
            goto L2a
        L29:
            r6 = r0
        L2a:
            int r0 = android.view.View.MeasureSpec.getSize(r14)
            int r5 = r0 - r6
            int r8 = r13.getMinLeftWidth()
            java.lang.String r1 = " totalWidth="
            java.lang.String r2 = " remainWidth="
            java.lang.String r4 = "measureExpand rightWidth(outer)="
            java.lang.StringBuilder r1 = androidx.collection.FloatList$$ExternalSyntheticOutline0.m(r4, r6, r0, r1, r2)
            java.lang.String r2 = " minLeftWidth="
            java.lang.String r1 = androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0.m(r1, r5, r8, r2)
            r2 = 0
            r4 = 8
            java.lang.String r7 = "QuickSettings"
            java.lang.String r9 = "OplusQuickStatusBarHeader"
            com.oplusos.systemui.common.util.LogUtil.i$default(r7, r9, r1, r2, r4)
            android.view.ViewGroup r1 = r13.mQsClockContainer
            if (r5 >= r8) goto L61
            int r9 = r0 - r8
            if (r1 == 0) goto L59
            r1.setMinimumWidth(r8)
        L59:
            r12 = 1
            r7 = r13
            r10 = r14
            r11 = r15
            r7.doMeasureChild(r8, r9, r10, r11, r12)
            return
        L61:
            r4 = r13
            r7 = r14
            r8 = r15
            if (r1 == 0) goto L69
            r1.setMinimumWidth(r3)
        L69:
            r9 = 0
            r4.doMeasureChild(r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQuickStatusBarHeader.measureExpand(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.WindowInsets onApplyWindowInsets(android.view.WindowInsets r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQuickStatusBarHeader.onApplyWindowInsets(android.view.WindowInsets):android.view.WindowInsets");
    }

    @Override // com.android.systemui.qs.deprecated.BaseQuickStatusBarHeader
    public void onAttach(TintedIconManager tintedIconManager, List<String> list, StatusBarContentInsetsProvider statusBarContentInsetsProvider, boolean z, boolean z2) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("onAttach mIgnoreCenterHole: ", z2), null, 8);
        this.mTintedIconManager = tintedIconManager;
        this.mInsetsProvider = statusBarContentInsetsProvider;
        this.mIgnoreCenterHole = z2;
        updateStatusIconExpandAnimator();
        applyIconDarkness(tintedIconManager);
        Space space = this.mCenterHoleView;
        this.mCenterHoleSpaceLp = (ConstraintLayout.LayoutParams) (space != null ? space.getLayoutParams() : null);
        if (this.mIgnoreCenterHole) {
            updateCenterHoleView(8, -1, 0);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        Trace.traceBegin(8L, "OplusQuickStatusBarHeader-onConfigurationChanged");
        super.onConfigurationChanged(configuration);
        this.mLastLayoutDirection = -1;
        updateResources();
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "[onConfigurationChanged] updateResources end, start call listener", null, 8);
        ViewController.OnConfigurationChangedListener onConfigurationChangedListener = this.mConfigurationListener;
        if (onConfigurationChangedListener != null) {
            onConfigurationChangedListener.onConfigurationChange(configuration);
        }
        Trace.traceEnd(8L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        this.mIsCenterHole = OplusStatusBarUtils.isCenterHole();
        this.mStatusIconsView = (ConstraintLayout) findViewById(R.id.quick_qs_status_icons);
        this.mQSCarriers = findViewById(R.id.carrier_group);
        this.mQsCarrierText = findViewById(R.id.qs_carrier_text);
        this.mIconContainer = (StatusIconContainer) findViewById(R.id.statusIcons);
        this.mCenterHoleView = (Space) findViewById(R.id.cutout_space_view);
        this.mBatteryView = (StatBatteryMeterView) findViewById(R.id.batteryRemainingIcon);
        this.mQsClockContainer = (ViewGroup) findViewById(R.id.qs_clock_container);
        this.mPrivacyContainer = (OngoingPrivacyChip) findViewById(R.id.privacy_chip);
        updateResources();
        initZoneMinWidth();
        this.mDpPix8 = getResources().getDimensionPixelSize(R.dimen.qs_media_progress_seekbar_padding);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.quick_qs_status_icons_margin_start);
        this.mDpPix18 = dimensionPixelSize;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(this.mDpPix8, dimensionPixelSize, "initMarginDpPix mDpPix8=", " mDpPix18="), null, 8);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Space space;
        super.onMeasure(i, i2);
        if (DeviceUtil.isLandscape(((LinearLayout) this).mContext)) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "measureChild isLandscape", null, 8);
            measureExpand(i, i2);
        } else if (QsColorUtil.getSeparateNotificationAndQSState() || (space = this.mCenterHoleView) == null || space.getVisibility() != 0) {
            measureExpand(i, i2);
        } else {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "measureChild first expand", null, 8);
            int size = View.MeasureSpec.getSize(i);
            int i3 = this.mDpPix18;
            setMarginEnd(i3, this.mQsClockContainer);
            int i4 = size / 2;
            measureChild(this.mQsClockContainer, i4, i2);
            setMarginStart(i3, this.mStatusIconsView);
            measureChild((ViewGroup) this.mStatusIconsView, i4, i2);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) throws Resources.NotFoundException {
        if (this.mLastLayoutDirection != i) {
            this.mLastLayoutDirection = i;
            updateResources();
        }
    }

    public final void setConfigurationChangeListener(ViewController.OnConfigurationChangedListener onConfigurationChangedListener) {
        this.mConfigurationListener = onConfigurationChangedListener;
    }

    public final void setCustomizing(boolean z) {
        this.mCustomizing = z;
        updateVisibility(getResources());
    }

    public final void setDualSim(boolean z) {
        if (this.mIsDualSim == z) {
            return;
        }
        this.mIsDualSim = z;
        int i = this.mZoneMinWidth;
        initZoneMinWidth();
        if (i == this.mZoneMinWidth || !isAttachedToWindow()) {
            return;
        }
        requestLayout();
    }

    public final void setExpansion(float f) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        Rect boundingRectTop;
        OngoingPrivacyChip ongoingPrivacyChip;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator interpolator2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate4;
        Integer numValueOf = null;
        if (this.mCenterHoleSpaceLp == null) {
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, "mCenterHoldeSpaceLp=null", null, 8);
            Space space = this.mCenterHoleView;
            if (space != null) {
                this.mCenterHoleSpaceLp = (ConstraintLayout.LayoutParams) space.getLayoutParams();
            }
        }
        this.mIsCenterCutOut = isCenterCutOutDisplay();
        FeatureOption.INSTANCE.getClass();
        boolean z = FeatureOption.isTablet() && !this.mIsCenterCutOut;
        if (this.mCenterHoleSpaceLp != null && this.mIsCenterCutOut && !DeviceUtil.isLandscape(((LinearLayout) this).mContext) && !this.mIgnoreCenterHole) {
            OngoingPrivacyChip ongoingPrivacyChip2 = this.mPrivacyContainer;
            if (f < 1.0f) {
                if (ongoingPrivacyChip2 != null && ongoingPrivacyChip2.getVisibility() == 0) {
                    OngoingPrivacyChip ongoingPrivacyChip3 = this.mPrivacyContainer;
                    if (f == 0.0f) {
                        if (ongoingPrivacyChip3 != null && (viewPropertyAnimatorAnimate4 = ongoingPrivacyChip3.animate()) != null) {
                            viewPropertyAnimatorAnimate4.cancel();
                        }
                        OngoingPrivacyChip ongoingPrivacyChip4 = this.mPrivacyContainer;
                        if (ongoingPrivacyChip4 != null && (viewPropertyAnimatorAnimate3 = ongoingPrivacyChip4.animate()) != null && (interpolator2 = viewPropertyAnimatorAnimate3.setInterpolator(ICON_INTERPOLATOR)) != null && (duration2 = interpolator2.setDuration(200L)) != null && (viewPropertyAnimatorAlpha2 = duration2.alpha(1.0f)) != null) {
                            viewPropertyAnimatorAlpha2.start();
                        }
                    } else {
                        if (!Intrinsics.areEqual(ongoingPrivacyChip3 != null ? Float.valueOf(ongoingPrivacyChip3.getAlpha()) : null, 0.0f) && (ongoingPrivacyChip = this.mPrivacyContainer) != null) {
                            ongoingPrivacyChip.setAlpha(0.0f);
                        }
                    }
                }
                DisplayCutout displayCutout = getRootWindowInsets().getDisplayCutout();
                if (displayCutout != null && (boundingRectTop = displayCutout.getBoundingRectTop()) != null) {
                    numValueOf = Integer.valueOf(boundingRectTop.width());
                }
                updateCenterHoleView(0, 0, numValueOf);
            } else {
                if (ongoingPrivacyChip2 != null && ongoingPrivacyChip2.getVisibility() == 0) {
                    OngoingPrivacyChip ongoingPrivacyChip5 = this.mPrivacyContainer;
                    if (ongoingPrivacyChip5 != null && (viewPropertyAnimatorAnimate2 = ongoingPrivacyChip5.animate()) != null) {
                        viewPropertyAnimatorAnimate2.cancel();
                    }
                    OngoingPrivacyChip ongoingPrivacyChip6 = this.mPrivacyContainer;
                    if (ongoingPrivacyChip6 != null && (viewPropertyAnimatorAnimate = ongoingPrivacyChip6.animate()) != null && (interpolator = viewPropertyAnimatorAnimate.setInterpolator(ICON_INTERPOLATOR)) != null && (duration = interpolator.setDuration(200L)) != null && (viewPropertyAnimatorAlpha = duration.alpha(1.0f)) != null) {
                        viewPropertyAnimatorAlpha.start();
                    }
                }
                updateCenterHoleView(8, -1, null);
            }
        } else if (z && f == 1.0f && this.mCenterHoleSpaceLp != null && !this.mIgnoreCenterHole) {
            updateCenterHoleView(8, -1, null);
        }
        TouchAnimator touchAnimator = this.mTranslationAnimator;
        if (touchAnimator != null && (!DeviceUtil.isLandscape(((LinearLayout) this).mContext) || DeviceUtil.shouldUseLargeFoldConfig(getResources()))) {
            touchAnimator.setPosition(f);
        }
        this.mKeyguardExpansionFraction = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateCenterHoleView(int r5, int r6, java.lang.Integer r7) {
        /*
            r4 = this;
            r0 = 0
            r1 = 1
            if (r7 == 0) goto L1f
            int r2 = r7.intValue()
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r3 = r4.mCenterHoleSpaceLp
            if (r3 == 0) goto L11
            int r3 = r3.width
            if (r3 != r2) goto L11
            r7 = r0
        L11:
            if (r7 == 0) goto L1f
            int r7 = r7.intValue()
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r2 = r4.mCenterHoleSpaceLp
            if (r2 == 0) goto L1d
            r2.width = r7
        L1d:
            r7 = r1
            goto L20
        L1f:
            r7 = 0
        L20:
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r2 = r4.mCenterHoleSpaceLp
            if (r2 == 0) goto L2a
            int r3 = r2.endToEnd
            if (r3 != r6) goto L2a
            r1 = r7
            goto L2e
        L2a:
            if (r2 == 0) goto L2e
            r2.endToEnd = r6
        L2e:
            if (r1 == 0) goto L37
            android.widget.Space r6 = r4.mCenterHoleView
            if (r6 == 0) goto L37
            r6.setLayoutParams(r2)
        L37:
            android.widget.Space r6 = r4.mCenterHoleView
            if (r6 == 0) goto L42
            int r6 = r6.getVisibility()
            if (r6 != r5) goto L42
            goto L49
        L42:
            android.widget.Space r4 = r4.mCenterHoleView
            if (r4 == 0) goto L49
            r4.setVisibility(r5)
        L49:
            java.lang.String r4 = "updateCenterHoleView visibility: "
            java.lang.String r6 = " isLpChanged: "
            java.lang.String r4 = com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r4, r5, r6, r1)
            r5 = 8
            java.lang.String r6 = "QuickSettings"
            java.lang.String r7 = "OplusQuickStatusBarHeader"
            com.oplusos.systemui.common.util.LogUtil.i$default(r6, r7, r4, r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQuickStatusBarHeader.updateCenterHoleView(int, int, java.lang.Integer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateHeadersPadding() throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            int r0 = r7.mCutOutPaddingLeft
            if (r0 == 0) goto L8
            int r0 = r7.mCutOutPaddingRight
            if (r0 != 0) goto L22
        L8:
            android.util.Pair r0 = com.oplus.systemui.qs.utils.QsUtil.getQsStatusBarCutoutPadding()
            if (r0 == 0) goto L22
            java.lang.Object r1 = r0.first
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r7.mCutOutPaddingLeft = r1
            java.lang.Object r0 = r0.second
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r7.mCutOutPaddingRight = r0
        L22:
            android.content.res.Resources r0 = r7.getResources()
            boolean r0 = com.oplusos.systemui.common.utils.DeviceUtil.shouldUseLargeFoldConfig(r0)
            boolean r1 = com.oplus.systemui.qs.base.util.QsColorUtil.getSeparateNotificationAndQSState()
            r2 = 0
            if (r1 != 0) goto Lbf
            int r1 = r7.mCutOutPaddingLeft
            if (r1 <= 0) goto L46
            com.oplusos.systemui.common.feature.FeatureOption r1 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r1.getClass()
            boolean r1 = com.oplusos.systemui.common.feature.FeatureOption.isEarScreen()
            if (r1 == 0) goto L46
            boolean r1 = r7.mIsCenterHole
            if (r1 != 0) goto L46
            r1 = 1
            goto L47
        L46:
            r1 = r2
        L47:
            r3 = 0
            if (r1 == 0) goto L73
            boolean r4 = r7.isLayoutRtl()
            if (r4 == 0) goto L73
            if (r0 != 0) goto L73
            int r4 = r7.mCutOutPaddingLeft
            int r5 = r7.mRoundedCornerPadding
            if (r4 >= r5) goto L59
            r4 = r5
        L59:
            androidx.constraintlayout.widget.ConstraintLayout r5 = r7.mStatusIconsView
            if (r5 == 0) goto L62
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            goto L63
        L62:
            r5 = r3
        L63:
            boolean r6 = r5 instanceof android.widget.LinearLayout.LayoutParams
            if (r6 == 0) goto L6a
            android.widget.LinearLayout$LayoutParams r5 = (android.widget.LinearLayout.LayoutParams) r5
            goto L6b
        L6a:
            r5 = r3
        L6b:
            if (r5 == 0) goto L70
            int r5 = r5.leftMargin
            goto L71
        L70:
            r5 = r2
        L71:
            int r4 = r4 - r5
            goto L74
        L73:
            r4 = r2
        L74:
            r7.mStatusIconsViewPaddingLeft = r4
            if (r1 == 0) goto L88
            boolean r1 = r7.isLayoutRtl()
            if (r1 != 0) goto L88
            if (r0 != 0) goto L88
            int r0 = r7.mCutOutPaddingLeft
            int r1 = r7.mRoundedCornerPadding
            if (r0 >= r1) goto L93
            r0 = r1
            goto L93
        L88:
            android.content.res.Resources r0 = r7.getResources()
            r1 = 2131171955(0x7f071a73, float:1.7958311E38)
            int r0 = r0.getDimensionPixelSize(r1)
        L93:
            r7.mQsCarrierTextMarginLeft = r0
            android.view.View r0 = r7.mQsCarrierText
            if (r0 == 0) goto L9e
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            goto L9f
        L9e:
            r0 = r3
        L9f:
            boolean r1 = r0 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r1 == 0) goto La6
            r3 = r0
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
        La6:
            if (r3 == 0) goto Lb1
            int r0 = r7.mQsCarrierTextMarginLeft
            int r1 = r3.getMarginStart()
            if (r0 != r1) goto Lb1
            goto Lbf
        Lb1:
            if (r3 == 0) goto Lb8
            int r0 = r7.mQsCarrierTextMarginLeft
            r3.setMarginStart(r0)
        Lb8:
            android.view.View r0 = r7.mQsCarrierText
            if (r0 == 0) goto Lbf
            r0.setLayoutParams(r3)
        Lbf:
            androidx.constraintlayout.widget.ConstraintLayout r0 = r7.mStatusIconsView
            if (r0 == 0) goto Lcd
            int r1 = r7.mStatusIconsViewPaddingLeft
            int r3 = r7.mWaterfallTopInset
            int r7 = r7.mStatusBarPaddingTop
            int r3 = r3 + r7
            r0.setPadding(r1, r3, r2, r2)
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQuickStatusBarHeader.updateHeadersPadding():void");
    }

    public final void updateResources() throws Resources.NotFoundException {
        Resources resources = ((LinearLayout) this).mContext.getResources();
        resources.getClass();
        updateVisibility(resources);
        this.mRoundedCornerPadding = resources.getDimensionPixelSize(R.dimen.rounded_corner_content_padding);
        this.mStatusBarPaddingTop = resources.getDimensionPixelSize(R.dimen.status_bar_padding_top);
        updateHeadersPadding();
        updateStatusIconExpandAnimator();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateStatusIconExpandAnimator() {
        /*
            r9 = this;
            boolean r0 = com.oplus.systemui.qs.base.util.QsColorUtil.getSeparateNotificationAndQSState()
            r1 = 0
            if (r0 == 0) goto La
            r9.mTranslationAnimator = r1
            return
        La:
            android.content.res.Resources r0 = r9.getResources()
            boolean r0 = com.oplusos.systemui.common.utils.DeviceUtil.shouldUseLargeFoldConfig(r0)
            int r2 = r9.mCutOutPaddingLeft
            r3 = 0
            r4 = 1
            if (r2 <= 0) goto L29
            com.oplusos.systemui.common.feature.FeatureOption r2 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r2.getClass()
            boolean r2 = com.oplusos.systemui.common.feature.FeatureOption.isEarScreen()
            if (r2 == 0) goto L29
            boolean r2 = r9.mIsCenterHole
            if (r2 != 0) goto L29
            r2 = r4
            goto L2a
        L29:
            r2 = r3
        L2a:
            r5 = 2
            r6 = 0
            java.lang.String r7 = "translationX"
            if (r2 == 0) goto L54
            boolean r8 = r9.isLayoutRtl()
            if (r8 == 0) goto L54
            if (r0 != 0) goto L54
            com.android.systemui.qs.TouchAnimator$Builder r0 = new com.android.systemui.qs.TouchAnimator$Builder
            r0.<init>()
            androidx.constraintlayout.widget.ConstraintLayout r1 = r9.mStatusIconsView
            int r2 = r9.mStatusIconsViewPaddingLeft
            float r2 = (float) r2
            float r2 = -r2
            float[] r5 = new float[r5]
            r5[r3] = r6
            r5[r4] = r2
            r0.addFloat(r1, r7, r5)
            com.android.systemui.qs.TouchAnimator r0 = r0.build()
            r9.mTranslationAnimator = r0
            return
        L54:
            if (r2 == 0) goto L84
            boolean r2 = r9.isLayoutRtl()
            if (r2 != 0) goto L84
            if (r0 != 0) goto L84
            com.android.systemui.qs.TouchAnimator$Builder r0 = new com.android.systemui.qs.TouchAnimator$Builder
            r0.<init>()
            android.view.View r1 = r9.mQsCarrierText
            android.content.res.Resources r2 = r9.getResources()
            r8 = 2131171955(0x7f071a73, float:1.7958311E38)
            int r2 = r2.getDimensionPixelSize(r8)
            int r8 = r9.mQsCarrierTextMarginLeft
            int r2 = r2 - r8
            float r2 = (float) r2
            float[] r5 = new float[r5]
            r5[r3] = r6
            r5[r4] = r2
            r0.addFloat(r1, r7, r5)
            com.android.systemui.qs.TouchAnimator r0 = r0.build()
            r9.mTranslationAnimator = r0
            return
        L84:
            r9.mTranslationAnimator = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQuickStatusBarHeader.updateStatusIconExpandAnimator():void");
    }

    public final void updateVisibility(Resources resources) {
        boolean z = this.mCustomizing || LargeScreenUtils.shouldUseSplitNotificationShade(resources);
        if (z != (getVisibility() != 0)) {
            setVisibility(z ? 4 : 0);
        }
    }
}
