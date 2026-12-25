package com.oplus.systemui.qs.base.temporarilyinfo;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoManager;
import com.oplus.systemui.qs.base.util.DeviceUtil;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.util.SpecialLanguageTextScaleHelper;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.view.ViewExtKt;
import java.lang.invoke.VarHandle;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TemporarilyInfoView extends LinearLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TemporarilyInfoView";
    private Float autoMainTextSize;
    private Float autoSubTextSize;
    private final Function0 getLandSplitMode;
    public boolean isLandSplitLayout;
    public int lastOrientation;
    private final TextView mainLabelView;
    private ViewGroup parent;
    private ViewGroup qsQuickEntranceContainerView;
    public int separateExtraSpace;
    private ViewGroup statusBarContainerView;
    private TemporarilyInfoManager.InfoShowStyle style;
    private final TextView subLabelView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoView$onConfigurationChanged$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Configuration $newConfig;
        public /* synthetic */ TemporarilyInfoView this$0;

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            TemporarilyInfoView temporarilyInfoView = this.this$0;
            boolean z = this.$newConfig.orientation == 2;
            Companion companion = TemporarilyInfoView.Companion;
            temporarilyInfoView.updateLayoutForOrientation(z);
        }
    }

    public TemporarilyInfoView(Context context, ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3, TemporarilyInfoManager.InfoShowStyle infoShowStyle, Function0 function0) throws NoSuchFieldException, Resources.NotFoundException {
        super(context);
        this.parent = viewGroup;
        this.statusBarContainerView = viewGroup2;
        this.qsQuickEntranceContainerView = viewGroup3;
        this.style = infoShowStyle;
        this.getLandSplitMode = function0;
        this.lastOrientation = getResources().getConfiguration().orientation;
        Triple layoutParams = getLayoutParams(this, this.parent, this.statusBarContainerView, this.qsQuickEntranceContainerView, null);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams.component1();
        float fFloatValue = ((Number) layoutParams.component2()).floatValue();
        float fFloatValue2 = ((Number) layoutParams.component3()).floatValue();
        setOrientation(1);
        setGravity(17);
        setId(R.id.temporarily_info_view);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
        TextView textViewCreateTextView = createTextView(layoutParams2);
        updateMaxLines(textViewCreateTextView);
        setAutoSizeMainText(textViewCreateTextView, this.style);
        this.mainLabelView = textViewCreateTextView;
        TextView textViewCreateTextView2 = createTextView(layoutParams2);
        textViewCreateTextView2.setMaxLines(2);
        setAutoSizeSubText(textViewCreateTextView2, this.style);
        textViewCreateTextView2.setVisibility(8);
        this.subLabelView = textViewCreateTextView2;
        addView(textViewCreateTextView);
        addView(textViewCreateTextView2);
        textViewCreateTextView2.setTextColor(this.style.getTextColor());
        textViewCreateTextView.setTextColor(this.style.getTextColor());
        updateMaxLines(textViewCreateTextView);
        setAutoSizeMainText(textViewCreateTextView, this.style);
        setAutoSizeSubText(textViewCreateTextView2, this.style);
        setAlpha(0.0f);
        this.parent.addView(this, marginLayoutParams);
        setTranslationY(fFloatValue);
        setTranslationX(fFloatValue2);
        if (this.style.getAlongWithReplacedView()) {
            ViewExtKt.startAlongWithPosition(this, getAlongWithView());
        }
    }

    public static void updateMaxLines(TextView textView) {
        QsColorUtil.INSTANCE.getClass();
        if (QsColorUtil.isSuperPowerSaveState) {
            textView.setMaxLines(1);
            return;
        }
        int i = textView.getResources().getConfiguration().orientation;
        FeatureOption featureOption = FeatureOption.INSTANCE;
        featureOption.getClass();
        if (!FeatureOption.isTablet()) {
            Resources resources = textView.getResources();
            featureOption.getClass();
            if ((!FeatureOption.isFoldDevice() || !DeviceUtil.shouldUseLargeFoldConfig(resources)) && i == 2) {
                textView.setMaxLines(1);
                return;
            }
        }
        textView.setMaxLines(2);
    }

    public final TextView createTextView(ViewGroup.LayoutParams layoutParams) {
        TextView textView = new TextView(getContext());
        textView.setTextColor(this.style.getTextColor());
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    public final View getAlongWithView() {
        return (((Boolean) this.getLandSplitMode.invoke()).booleanValue() || (this.parent instanceof FrameLayout)) ? this.statusBarContainerView : this.qsQuickEntranceContainerView;
    }

    public final Function0 getGetLandSplitMode() {
        return this.getLandSplitMode;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Triple getLayoutParams(com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoView r9, android.view.ViewGroup r10, android.view.ViewGroup r11, android.view.ViewGroup r12, android.view.ViewGroup.MarginLayoutParams r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoView.getLayoutParams(com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoView, android.view.ViewGroup, android.view.ViewGroup, android.view.ViewGroup, android.view.ViewGroup$MarginLayoutParams):kotlin.Triple");
    }

    public final CharSequence getMainViewText() {
        return this.mainLabelView.getText();
    }

    public final int getSeparateExtraSpace() {
        return this.separateExtraSpace;
    }

    public final TemporarilyInfoManager.InfoShowStyle getStyle() {
        return this.style;
    }

    public final CharSequence getSubViewText() {
        return this.subLabelView.getText();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.lastOrientation = getResources().getConfiguration().orientation;
        this.mainLabelView.setAutoSizeTextTypeWithDefaults(0);
        this.mainLabelView.setTypeface(null);
        this.subLabelView.setTypeface(null);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws NoSuchFieldException {
        super.onConfigurationChanged(configuration);
        if (configuration == null || configuration.orientation == this.lastOrientation) {
            return;
        }
        if (this.style.getAlongWithReplacedView()) {
            ViewExtKt.stopAlongWithPosition(this, this.statusBarContainerView);
            ViewExtKt.stopAlongWithPosition(this, this.qsQuickEntranceContainerView);
            ViewExtKt.startAlongWithPosition(this, getAlongWithView());
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$newConfig = configuration;
        VarHandle.storeStoreFence();
        post(anonymousClass1);
        this.lastOrientation = configuration.orientation;
    }

    public final void resetText() {
        this.mainLabelView.setText("");
        this.subLabelView.setText("");
    }

    public final void setAutoSizeMainText(TextView textView, TemporarilyInfoManager.InfoShowStyle infoShowStyle) {
        QsColorUtil qsColorUtil = QsColorUtil.INSTANCE;
        qsColorUtil.getClass();
        if (QsColorUtil.isSuperPowerSaveState) {
            textView.setAutoSizeTextTypeWithDefaults(0);
            textView.setTextSize(infoShowStyle.getSizeUnit(), infoShowStyle.getTextSize());
            return;
        }
        if (qsColorUtil.getEnableSeparateNotificationAndQS() && this.autoMainTextSize != null) {
            textView.setAutoSizeTextTypeWithDefaults(0);
            Float f = this.autoMainTextSize;
            if (f != null) {
                textView.setTextSize(0, f.floatValue());
                return;
            }
            return;
        }
        if (textView.getMaxLines() > 1) {
            textView.setAutoSizeTextTypeWithDefaults(1);
            textView.setAutoSizeTextTypeUniformWithConfiguration(4, 14, 1, 2);
        } else {
            textView.setAutoSizeTextTypeWithDefaults(0);
            textView.setTextSize(infoShowStyle.getSizeUnit(), infoShowStyle.getTextSize());
        }
    }

    public final void setAutoSizeSubText(TextView textView, TemporarilyInfoManager.InfoShowStyle infoShowStyle) {
        if (!QsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS() || this.autoSubTextSize == null) {
            textView.setAutoSizeTextTypeWithDefaults(0);
            textView.setTextSize(infoShowStyle.getSizeUnit(), 12.0f);
            return;
        }
        textView.setAutoSizeTextTypeWithDefaults(0);
        Float f = this.autoSubTextSize;
        if (f != null) {
            textView.setTextSize(0, f.floatValue());
        }
    }

    public final void setLandSplitLayout(boolean z) {
        this.isLandSplitLayout = z;
    }

    public final void setSeparateExtraSpace(int i) {
        this.separateExtraSpace = i;
    }

    public final void setStyle(TemporarilyInfoManager.InfoShowStyle infoShowStyle) {
        this.style = infoShowStyle;
    }

    public final void setTemporarilyInfoViewContainer(ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3) {
        if (viewGroup != null) {
            this.parent = viewGroup;
        }
        if (viewGroup2 != null) {
            this.statusBarContainerView = viewGroup2;
        }
        if (viewGroup3 != null) {
            this.qsQuickEntranceContainerView = viewGroup3;
        }
    }

    public final void setTemporarilyInfoViewStyle(TemporarilyInfoManager.InfoShowStyle infoShowStyle) {
        this.style = infoShowStyle;
    }

    public final void setText(CharSequence charSequence, CharSequence charSequence2) {
        this.mainLabelView.setText(charSequence);
        this.subLabelView.setText(charSequence2);
        this.subLabelView.setTextColor(this.style.getTextColor());
        this.mainLabelView.setTextColor(this.style.getTextColor());
        updateLayoutForOrientation(this.lastOrientation == 2);
        if (this.style.getAlongWithReplacedView()) {
            ViewExtKt.stopAlongWithPosition(this, this.statusBarContainerView);
            ViewExtKt.stopAlongWithPosition(this, this.qsQuickEntranceContainerView);
            ViewExtKt.startAlongWithPosition(this, getAlongWithView());
        }
    }

    public final void updateLayoutForOrientation(boolean z) throws Resources.NotFoundException {
        Triple layoutParams = getLayoutParams(this, this.parent, this.statusBarContainerView, this.qsQuickEntranceContainerView, (ViewGroup.MarginLayoutParams) getLayoutParams());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams.component1();
        float fFloatValue = ((Number) layoutParams.component2()).floatValue();
        float fFloatValue2 = ((Number) layoutParams.component3()).floatValue();
        setTranslationY(fFloatValue);
        setTranslationX(fFloatValue2);
        setLayoutParams(marginLayoutParams);
        String string = this.mainLabelView.getText().toString();
        String string2 = this.subLabelView.getText().toString();
        if (string2 == null || string2.length() == 0) {
            this.subLabelView.setVisibility(8);
        } else if (z) {
            boolean zContains = StringsKt__StringsKt.contains((CharSequence) string, (CharSequence) string2, false);
            TextView textView = this.mainLabelView;
            if (zContains) {
                textView.setText(String.valueOf(string));
            } else {
                textView.setText(string + " " + string2);
            }
            this.subLabelView.setVisibility(8);
        } else {
            if (StringsKt__StringsKt.contains((CharSequence) string, (CharSequence) string2, false)) {
                this.mainLabelView.setText(StringsKt__StringsKt.trim(StringsKt__StringsJVMKt.replace(string, string2.toString(), "", true)).toString());
            }
            this.subLabelView.setVisibility(0);
        }
        updateMaxLines(this.mainLabelView);
        setAutoSizeMainText(this.mainLabelView, this.style);
        setAutoSizeSubText(this.subLabelView, this.style);
    }

    public final void updateTemporarilyViewTextSize(float f, SpecialLanguageTextScaleHelper specialLanguageTextScaleHelper, float f2) {
        specialLanguageTextScaleHelper.getClass();
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, SpecialLanguageTextScaleHelper.getMinScale(f2 / 160.0f), 1.15f);
        int i = specialLanguageTextScaleHelper.isSpecialHeightLanguage() ? R.dimen.qs_temporarily_info_label_special_text_size : specialLanguageTextScaleHelper.isSecondSpecialHeightLanguage() ? R.dimen.qs_temporarily_info_second_label_text_size : R.dimen.qs_temporarily_info_label_text_size;
        Context context = getContext();
        this.autoMainTextSize = Float.valueOf(((int) ((context.getResources().getDimensionPixelSize(i) * f2) / context.getResources().getDisplayMetrics().density)) * fCoerceIn);
        Context context2 = getContext();
        this.autoSubTextSize = Float.valueOf(((int) ((context2.getResources().getDimensionPixelSize(R.dimen.qs_temporarily_info_label_sub_text_size) * f2) / context2.getResources().getDisplayMetrics().density)) * fCoerceIn);
    }
}
