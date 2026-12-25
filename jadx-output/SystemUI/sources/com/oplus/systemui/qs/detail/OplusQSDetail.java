package com.oplus.systemui.qs.detail;

import android.annotation.Nullable;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.FontSizeUtils;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.systemui.common.dialog.OplusQSDetailDialogProvider;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.util.QsFontUtil;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.util.OplusContextUtil;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusQSDetail extends LinearLayout implements View.OnClickListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int mAdapterLandscapeHeight;
    public int mAdapterVerticalHeight;
    public ViewBlurProxy mBlurProxy;
    public boolean mChangeTypeAndWrapHeight;
    public DetailAdapter mDetailAdapter;
    public LinearLayout mDetailFrame;
    public LinearLayout mDetailHintContainer;
    public TextView mDetailHintTextView;
    public COUIButton mDetailSettingsButton;
    public final SparseArray mDetailViews;
    public OplusQSDetailDialogProvider mDialogProvider;
    public boolean mIsShowQsDetail;
    public boolean mIsWindowTranslucent;
    public LinearLayout mQsDetailBottom;
    public View mQsDetailHeader;
    public COUISwitch mQsDetailHeaderSwitch;
    public ViewStub mQsDetailHeaderSwitchStub;
    public TextView mQsDetailHeaderTitle;
    public OplusQSDetailDialogProvider.DialogHeight mTileType;
    public final AnonymousClass1 mUpdateAdapterHeightRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.detail.OplusQSDetail$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusQSDetail this$0;

        @Override // java.lang.Runnable
        public final void run() {
            int measuredHeight = this.this$0.mDetailFrame.getMeasuredHeight();
            if (measuredHeight != 0) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.this$0.mDetailFrame.getLayoutParams();
                boolean zIsLandscape = DeviceUtil.isLandscape(((LinearLayout) this.this$0).mContext);
                OplusQSDetail oplusQSDetail = this.this$0;
                int i = oplusQSDetail.mAdapterVerticalHeight;
                if (i == 0 || zIsLandscape) {
                    int i2 = oplusQSDetail.mAdapterLandscapeHeight;
                    if (i2 != 0 && zIsLandscape) {
                        layoutParams.height = i2;
                    } else if (i == 0 && !zIsLandscape) {
                        layoutParams.height = measuredHeight;
                        oplusQSDetail.mAdapterVerticalHeight = measuredHeight;
                    } else if (i2 == 0 && zIsLandscape) {
                        layoutParams.height = measuredHeight;
                        oplusQSDetail.mAdapterLandscapeHeight = measuredHeight;
                    }
                } else {
                    layoutParams.height = i;
                }
                oplusQSDetail.mDetailFrame.setLayoutParams(layoutParams);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.detail.OplusQSDetail$2, reason: invalid class name */
    public final class AnonymousClass2 implements COUISwitch.OnLoadingStateChangedListener {
        public /* synthetic */ OplusQSDetail this$0;
        public /* synthetic */ DetailAdapter val$adapter;

        @Override // com.coui.appcompat.couiswitch.COUISwitch.OnLoadingStateChangedListener
        public final void onStartLoading() {
            this.val$adapter.setToggleState(!this.this$0.mQsDetailHeaderSwitch.isChecked());
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.OnLoadingStateChangedListener
        public final void onStopLoading() {
        }
    }

    public static void $r8$lambda$z7rjplqbcx68LseTc9u7gUL0Rcc(OplusQSDetail oplusQSDetail, Intent intent) {
        if (!DeviceUtil.isLandscape(((LinearLayout) oplusQSDetail).mContext) || DeviceUtil.shouldUseLargeFoldConfig(oplusQSDetail.getResources())) {
            ((ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class)).startActivity(intent, true, true);
        } else {
            ((ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class)).postStartActivityDismissingKeyguard(intent, 80);
        }
        OplusQSDetailDialogProvider oplusQSDetailDialogProvider = oplusQSDetail.mDialogProvider;
        if (oplusQSDetailDialogProvider == null) {
            return;
        }
        oplusQSDetailDialogProvider.destroy(true);
        oplusQSDetail.mDialogProvider = null;
    }

    public OplusQSDetail(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDetailViews = new SparseArray();
        this.mIsShowQsDetail = false;
        this.mTileType = OplusQSDetailDialogProvider.DialogHeight.IMMUTABLE_ONE;
        this.mChangeTypeAndWrapHeight = false;
        this.mAdapterVerticalHeight = 0;
        this.mAdapterLandscapeHeight = 0;
        this.mIsWindowTranslucent = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateAdapterHeightRunnable = anonymousClass1;
        COUIThemeOverlay.getInstance().applyThemeOverlays(((LinearLayout) this).mContext);
    }

    public final void handleShowingDetail(DetailAdapter detailAdapter, OplusQSDetailDialogProvider.DialogHeight dialogHeight) throws Resources.NotFoundException {
        setClickable(detailAdapter != null);
        if (detailAdapter != null) {
            setupDetailHeader(detailAdapter);
            this.mDetailHintContainer.setVisibility(detailAdapter.hasHint() ? 0 : 8);
            this.mDetailHintTextView.setVisibility(detailAdapter.hasHint() ? 0 : 8);
            setupDetailFooter(detailAdapter);
            announceForAccessibility(((LinearLayout) this).mContext.getString(R.string.accessibility_quick_settings_detail, detailAdapter.getTitle()));
            this.mDetailAdapter = detailAdapter;
            new OplusQsDetailHeightProxy(this, detailAdapter, dialogHeight).collectQsDetailHeight();
            updateLayoutFrame(dialogHeight);
            setVisibility(0);
            this.mQsDetailHeader.setVisibility(this.mDetailAdapter.hasHeader() ? 0 : 8);
        } else if (this.mDetailAdapter != null) {
            this.mDetailAdapter = null;
        }
        sendAccessibilityEvent(32);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mAdapterVerticalHeight = 0;
        this.mAdapterLandscapeHeight = 0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OplusQSDetailDialogProvider oplusQSDetailDialogProvider = this.mDialogProvider;
        if (oplusQSDetailDialogProvider == null) {
            return;
        }
        oplusQSDetailDialogProvider.destroy(false);
        this.mDialogProvider = null;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        if (this.mTileType == OplusQSDetailDialogProvider.DialogHeight.CHANGE && LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(configuration.orientation, LogUtil.TAG, "OplusQSDetail", new StringBuilder("onConfigurationChanged, orientation = "));
        }
        DetailAdapter detailAdapter = this.mDetailAdapter;
        if (detailAdapter != null && detailAdapter.hasHeader()) {
            Context context = ((LinearLayout) this).mContext;
            this.mQsDetailHeaderTitle.setTextColor(OplusContextUtil.getAttrColor(QsColorUtil.createDarkColorContext(context, QsColorUtil.isNeedDarkThemeColor(context, false)), R.attr.couiColorLabelPrimary));
        }
        updateBackground();
        this.mDetailHintTextView.setText(R.string.qs_sim_card_net_data_usage_hint);
        QsFontUtil.setTextFontVariation(this.mDetailHintTextView);
        FontSizeUtils.updateFontSize(this.mDetailHintTextView, R.dimen.qs_detail_hint_text_size);
        for (int i = 0; i < this.mDetailViews.size(); i++) {
            ((View) this.mDetailViews.valueAt(i)).dispatchConfigurationChanged(configuration);
        }
        OplusQSDetailDialogProvider.DialogHeight dialogHeight = this.mTileType;
        if (dialogHeight == OplusQSDetailDialogProvider.DialogHeight.ADAPTIVE_IMMUTABLE) {
            OplusQSDetail$$ExternalSyntheticLambda0 oplusQSDetail$$ExternalSyntheticLambda0 = new OplusQSDetail$$ExternalSyntheticLambda0();
            oplusQSDetail$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            post(oplusQSDetail$$ExternalSyntheticLambda0);
        } else {
            updateLayoutFrame(dialogHeight);
        }
        DetailAdapter detailAdapter2 = this.mDetailAdapter;
        if (detailAdapter2 != null) {
            boolean zHasHint = detailAdapter2.hasHint();
            LinearLayout linearLayout = this.mDetailHintContainer;
            if (zHasHint) {
                linearLayout.setVisibility(0);
                this.mDetailHintTextView.setVisibility(0);
            } else {
                linearLayout.setVisibility(8);
                this.mDetailHintTextView.setVisibility(8);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mAdapterVerticalHeight = 0;
        this.mAdapterLandscapeHeight = 0;
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        this.mDetailFrame = (LinearLayout) findViewById(R.id.detail_container);
        Context context = ((LinearLayout) this).mContext;
        Context contextCreateDarkColorContext = QsColorUtil.createDarkColorContext(context, QsColorUtil.isNeedDarkThemeColor(context, false));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(contextCreateDarkColorContext).inflate(R.layout.qs_detail_buttons, (ViewGroup) this.mDetailFrame, false);
        this.mQsDetailBottom = linearLayout;
        this.mDetailFrame.addView(linearLayout, layoutParams);
        COUIButton cOUIButton = (COUIButton) this.mQsDetailBottom.findViewById(android.R.id.button2);
        this.mDetailSettingsButton = cOUIButton;
        cOUIButton.setUseMaterialEffectAttr(COUIButton.MaterialEffectState.FORCE_DISABLE);
        this.mDetailHintTextView = (TextView) findViewById(R.id.qs_hint_textview);
        this.mDetailHintContainer = (LinearLayout) findViewById(R.id.qs_hint_container);
        View viewInflate = LayoutInflater.from(contextCreateDarkColorContext).inflate(R.layout.qs_detail_header, (ViewGroup) this.mDetailFrame, false);
        this.mQsDetailHeader = viewInflate;
        this.mDetailFrame.addView(viewInflate, 0, layoutParams);
        this.mQsDetailHeaderTitle = (TextView) this.mQsDetailHeader.findViewById(android.R.id.title);
        this.mQsDetailHeaderSwitchStub = (ViewStub) this.mQsDetailHeader.findViewById(R.id.detail_switch_stub);
        this.mDetailHintTextView.setText(R.string.qs_sim_card_net_data_usage_hint);
        QsFontUtil.setTextFontVariation(this.mDetailHintTextView);
        setOnClickListener(this);
        updateBackground();
        if (QsColorUtil.isNeedDarkThemeColor(((LinearLayout) this).mContext, false)) {
            this.mQsDetailHeaderTitle.setTextColor(getResources().getColor(R.color.status_bar_qs_detail_title_text_color_night));
        }
        this.mDetailFrame.setOnTouchListener(new OplusQSDetail$$ExternalSyntheticLambda3());
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        DetailAdapter detailAdapter;
        if (!this.mChangeTypeAndWrapHeight) {
            super.onMeasure(i, i2);
            return;
        }
        int dimensionPixelSize = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_separate_height);
        int size = View.MeasureSpec.getSize(i2);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG, "OplusQSDetail", TextFieldBuffer$$ExternalSyntheticOutline0.m(size, dimensionPixelSize, "onMeasure, getMaxMeasureSpec, size = ", ", value = "));
        }
        if (dimensionPixelSize > 0 && size > dimensionPixelSize && ((detailAdapter = this.mDetailAdapter) == null || detailAdapter.customHeight() == 0)) {
            i2 = View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE ? View.MeasureSpec.makeMeasureSpec(dimensionPixelSize, Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(dimensionPixelSize, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        ViewBlurProxy viewBlurProxy = this.mBlurProxy;
        if (viewBlurProxy != null) {
            viewBlurProxy.onVisibilityAggregated(z);
        }
    }

    public void setParentDialog(OplusQSDetailDialogProvider oplusQSDetailDialogProvider) {
        this.mDialogProvider = oplusQSDetailDialogProvider;
    }

    public void setWindowTranslucent(boolean z) {
        this.mIsWindowTranslucent = z;
    }

    public void setupDetailFooter(DetailAdapter detailAdapter) {
        Integer numPaddingBottom = detailAdapter.paddingBottom();
        if (numPaddingBottom != null) {
            this.mQsDetailBottom.setMinimumHeight(numPaddingBottom.intValue());
        }
        Intent settingsIntent = detailAdapter.getSettingsIntent();
        this.mDetailSettingsButton.setVisibility(settingsIntent != null ? 0 : 8);
        COUIButton cOUIButton = this.mDetailSettingsButton;
        OplusQSDetail$$ExternalSyntheticLambda1 oplusQSDetail$$ExternalSyntheticLambda1 = new OplusQSDetail$$ExternalSyntheticLambda1(1);
        oplusQSDetail$$ExternalSyntheticLambda1.f$0 = this;
        oplusQSDetail$$ExternalSyntheticLambda1.f$1 = settingsIntent;
        VarHandle.storeStoreFence();
        cOUIButton.setOnClickListener(oplusQSDetail$$ExternalSyntheticLambda1);
        detailAdapter.setDetailSettingsButton(this.mDetailSettingsButton);
    }

    public void setupDetailHeader(DetailAdapter detailAdapter) {
        boolean zHasHeader = detailAdapter.hasHeader();
        View view = this.mQsDetailHeader;
        if (!zHasHeader) {
            view.setVisibility(8);
            return;
        }
        int i = 0;
        view.setVisibility(0);
        this.mQsDetailHeaderTitle.setText(detailAdapter.getTitle());
        Boolean toggleState = detailAdapter.getToggleState();
        COUISwitch cOUISwitch = this.mQsDetailHeaderSwitch;
        if (toggleState == null) {
            if (cOUISwitch != null) {
                cOUISwitch.setVisibility(8);
            }
            this.mQsDetailHeader.setClickable(false);
            return;
        }
        if (cOUISwitch == null) {
            this.mQsDetailHeaderSwitch = (COUISwitch) this.mQsDetailHeaderSwitchStub.inflate();
        }
        this.mQsDetailHeaderSwitch.setVisibility(0);
        boolean zBooleanValue = toggleState.booleanValue();
        COUISwitch cOUISwitch2 = this.mQsDetailHeaderSwitch;
        if (cOUISwitch2 != null) {
            cOUISwitch2.stopLoading$1();
            if (this.mQsDetailHeaderSwitch.isChecked() != zBooleanValue) {
                this.mQsDetailHeaderSwitch.setChecked(zBooleanValue);
            }
        }
        this.mQsDetailHeaderSwitch.setLoadingStyle(true);
        COUISwitch cOUISwitch3 = this.mQsDetailHeaderSwitch;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.val$adapter = detailAdapter;
        VarHandle.storeStoreFence();
        cOUISwitch3.setOnLoadingStateChangedListener(anonymousClass2);
        COUISwitch cOUISwitch4 = this.mQsDetailHeaderSwitch;
        OplusQSDetail$$ExternalSyntheticLambda1 oplusQSDetail$$ExternalSyntheticLambda1 = new OplusQSDetail$$ExternalSyntheticLambda1(i);
        oplusQSDetail$$ExternalSyntheticLambda1.f$0 = this;
        oplusQSDetail$$ExternalSyntheticLambda1.f$1 = detailAdapter;
        VarHandle.storeStoreFence();
        cOUISwitch4.setOnClickListener(oplusQSDetail$$ExternalSyntheticLambda1);
        this.mQsDetailHeaderSwitch.setClickable(true);
        if (!detailAdapter.turnOnSwitchWhenAttach() || toggleState.booleanValue()) {
            return;
        }
        this.mQsDetailHeaderSwitch.startLoading();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateBackground() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.detail.OplusQSDetail.updateBackground():void");
    }

    public final void updateLayoutFrame(OplusQSDetailDialogProvider.DialogHeight dialogHeight) throws Resources.NotFoundException {
        this.mTileType = dialogHeight;
        this.mChangeTypeAndWrapHeight = false;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mDetailFrame.getLayoutParams();
        FeatureOption.INSTANCE.getClass();
        boolean zIsTablet = FeatureOption.isTablet();
        Context context = ((LinearLayout) this).mContext;
        if (zIsTablet) {
            layoutParams.width = context.getResources().getDimensionPixelSize(R.dimen.qs_detail_lanscape_width);
            layoutParams.height = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_big_height);
            layoutParams.topMargin = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_background_top_margin);
            layoutParams.bottomMargin = 0;
            int dimensionPixelSize = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_background_side_margin);
            layoutParams.leftMargin = dimensionPixelSize;
            layoutParams.setMarginStart(dimensionPixelSize);
            layoutParams.rightMargin = 0;
            layoutParams.setMarginEnd(0);
            updateLayoutWidthAndHeight(layoutParams, dialogHeight);
        } else if (DeviceUtil.isLandscape(context)) {
            DetailAdapter detailAdapter = this.mDetailAdapter;
            if (detailAdapter == null || detailAdapter.customLandWidth() <= 0) {
                layoutParams.width = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_width);
            } else {
                layoutParams.width = this.mDetailAdapter.customLandWidth();
            }
            Context context2 = ((LinearLayout) this).mContext;
            Display defaultDisplay = ((WindowManager) context2.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "OplusQSDetail", "getRealDisplayMetrics widthPixels: " + displayMetrics.widthPixels + ", heightPixels: " + displayMetrics.heightPixels + ", contextDisplayId: " + context2.getDisplayId() + ", displayDisplayId: " + defaultDisplay.getDisplayId());
            }
            int iMin = Math.min(displayMetrics.heightPixels, displayMetrics.widthPixels);
            if (QSFragmentHelper.getInstance().getQsContainer() != null && QSFragmentHelper.getInstance().getQsContainer().getHeight() > 0 && !this.mIsShowQsDetail) {
                iMin = Math.min(QSFragmentHelper.getInstance().getQsContainer().getHeight(), iMin);
            } else if (DeviceUtil.shouldUseLargeFoldConfig(getResources())) {
                iMin = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_height);
            }
            layoutParams.height = iMin - (getResources().getDimensionPixelSize(R.dimen.qs_detail_margin_top) * 2);
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.qs_detail_margin_top);
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.qs_detail_margin_top);
            layoutParams.leftMargin = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_background_side_margin);
            if (dialogHeight == OplusQSDetailDialogProvider.DialogHeight.CHANGE) {
                layoutParams.height = -2;
                this.mChangeTypeAndWrapHeight = true;
            } else if (dialogHeight == OplusQSDetailDialogProvider.DialogHeight.ADAPTIVE_IMMUTABLE) {
                layoutParams.height = -2;
                this.mChangeTypeAndWrapHeight = true;
                this.mDetailFrame.post(this.mUpdateAdapterHeightRunnable);
            }
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        } else {
            layoutParams.bottomMargin = 0;
            layoutParams.topMargin = 0;
            layoutParams.width = -1;
            layoutParams.height = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_big_height);
            if (DeviceUtil.shouldUseLargeFoldConfig(getResources())) {
                layoutParams.width = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_width);
                layoutParams.height = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_height);
            }
            updateLayoutWidthAndHeight(layoutParams, dialogHeight);
            layoutParams.leftMargin = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_background_side_margin);
            layoutParams.rightMargin = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_background_side_margin);
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        }
        LogUtil.w(LogUtil.TAG, "OplusQSDetail", "jetta->dialog updateLayoutFrame,mDialogProvider=" + this.mDialogProvider + ",mTileType = " + dialogHeight + ",setLayoutParams, height = " + layoutParams.height + ",width = " + layoutParams.width + ",mChangeTypeAndWrapHeight = " + this.mChangeTypeAndWrapHeight + ",topMargin=" + layoutParams.topMargin + ",bottomMargin=" + layoutParams.bottomMargin + ",leftMargin=" + layoutParams.leftMargin + ",rightMargin=" + layoutParams.rightMargin);
        this.mDetailFrame.setLayoutParams(layoutParams);
    }

    public final void updateLayoutWidthAndHeight(LinearLayout.LayoutParams layoutParams, OplusQSDetailDialogProvider.DialogHeight dialogHeight) {
        DetailAdapter detailAdapter;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet() || DeviceUtil.shouldUseLargeFoldConfig(getResources())) {
            layoutParams.width = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_width);
        }
        if (dialogHeight == OplusQSDetailDialogProvider.DialogHeight.IMMUTABLE_ONE) {
            layoutParams.height = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_separate_height);
            return;
        }
        if (dialogHeight == OplusQSDetailDialogProvider.DialogHeight.CUSTOM && (detailAdapter = this.mDetailAdapter) != null && detailAdapter.customHeight() > 0) {
            layoutParams.height = this.mDetailAdapter.customHeight();
            return;
        }
        if (dialogHeight == OplusQSDetailDialogProvider.DialogHeight.CHANGE) {
            layoutParams.height = -2;
            this.mChangeTypeAndWrapHeight = true;
        } else if (dialogHeight == OplusQSDetailDialogProvider.DialogHeight.IMMUTABLE_TWO) {
            layoutParams.height = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_separate_second_height);
        } else if (dialogHeight == OplusQSDetailDialogProvider.DialogHeight.ADAPTIVE_IMMUTABLE) {
            layoutParams.height = -2;
            this.mChangeTypeAndWrapHeight = true;
            this.mDetailFrame.post(this.mUpdateAdapterHeightRunnable);
        }
    }
}
