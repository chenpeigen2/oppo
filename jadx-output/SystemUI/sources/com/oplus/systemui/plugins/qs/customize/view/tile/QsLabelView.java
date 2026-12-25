package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.OneShotPreDrawListener;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QsLabelView extends FrameLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "QsLabelView";
    public boolean enableExpandIndicator;
    private final Lazy expandIndicatorDrawable$delegate;
    public final int indicatorPadding;
    private final ImageView indicatorView;
    private final Lazy indicatorViewWidth$delegate;
    public int labelPadding;
    public int lastLineHeight;
    private final View textAndIndicatorView;
    private TextChangeListener textChangeListener;
    private final TextView textView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public QsLabelView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.labelPadding = getResources().getDimensionPixelSize(R.dimen.qs_label_view_padding);
        this.indicatorPadding = getResources().getDimensionPixelSize(R.dimen.qs_label_indicator_padding);
        QsLabelView$$ExternalSyntheticLambda0 qsLabelView$$ExternalSyntheticLambda0 = new QsLabelView$$ExternalSyntheticLambda0(0);
        qsLabelView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.expandIndicatorDrawable$delegate = LazyKt__LazyJVMKt.lazy(qsLabelView$$ExternalSyntheticLambda0);
        QsLabelView$$ExternalSyntheticLambda0 qsLabelView$$ExternalSyntheticLambda02 = new QsLabelView$$ExternalSyntheticLambda0(1);
        qsLabelView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.indicatorViewWidth$delegate = LazyKt__LazyJVMKt.lazy(qsLabelView$$ExternalSyntheticLambda02);
        FrameLayout.inflate(context, R.layout.oplus_separate_qs_tile_label, this);
        setClipChildren(false);
        setClipToPadding(false);
        this.textAndIndicatorView = findViewById(R.id.label_and_indicator);
        this.textView = (TextView) findViewById(R.id.tile_label_text);
        this.indicatorView = (ImageView) findViewById(R.id.expand_indicator);
        int i3 = this.labelPadding;
        setPaddingRelative(i3, 0, i3, 0);
    }

    public static final void access$updateLabelPadding(QsLabelView qsLabelView) {
        if (qsLabelView.enableExpandIndicator && Intrinsics.areEqual(Locale.getDefault().getLanguage(), "en") && qsLabelView.textView.getLineCount() > 1) {
            qsLabelView.labelPadding = qsLabelView.getResources().getDimensionPixelSize(R.dimen.qs_label_view_en_padding);
        } else {
            qsLabelView.labelPadding = qsLabelView.getResources().getDimensionPixelSize(R.dimen.qs_label_view_padding);
        }
        qsLabelView.setPaddingRelative(qsLabelView.labelPadding, qsLabelView.getPaddingTop(), qsLabelView.labelPadding, qsLabelView.getPaddingBottom());
    }

    private final Drawable getExpandIndicatorDrawable() {
        return (Drawable) this.expandIndicatorDrawable$delegate.getValue();
    }

    private final int getIndicatorViewWidth() {
        return ((Number) this.indicatorViewWidth$delegate.getValue()).intValue();
    }

    public final boolean getEnableExpandIndicator() {
        return this.enableExpandIndicator;
    }

    public final ImageView getIndicatorView() {
        return this.indicatorView;
    }

    public final View getTextAndIndicatorView() {
        return this.textAndIndicatorView;
    }

    public final TextChangeListener getTextChangeListener() {
        return null;
    }

    public final TextView getTextView() {
        return this.textView;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = ((View.MeasureSpec.getSize(i) - getIndicatorViewWidth()) - this.indicatorPadding) - (this.labelPadding * 2);
        if (this.indicatorView.getVisibility() == 0 && this.textView.getMaxWidth() != size) {
            this.textView.setMaxWidth(size);
        }
        super.onMeasure(i, i2);
    }

    public final void setEnableExpandIndicator(boolean z) {
        if (this.enableExpandIndicator != z) {
            this.enableExpandIndicator = z;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("[enableExpandIndicator] ", "QsLabelView-->", "SystemUi--QuickSettings", z);
            }
            this.indicatorView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.view.View
    public void setLayerType(int i, Paint paint) {
        this.textView.setLayerType(i, paint);
        this.indicatorView.setLayerType(i, paint);
    }

    public final void setTextChangeListener(TextChangeListener textChangeListener) {
    }

    public final void setTextLineHeightAndSpacing(int i) {
        if (this.lastLineHeight != i) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("[setTextLineHeight] lastLineHeight=", this.lastLineHeight, i, ", lineHeight=", "QsLabelView-->"));
            }
            this.lastLineHeight = i;
            this.textView.setLineHeight(i);
            this.textView.setLineSpacing(0.0f, 1.0f);
        }
    }

    public final void updateColor(int i, boolean z, boolean z2) {
        ColorStateList colorStateList;
        boolean zIsWallpaperBlurDisable = ScrimUtil.isWallpaperBlurDisable();
        int i2 = R.color.status_bar_qs_tile_label_color_default;
        int i3 = R.color.status_bar_qs_tile_label_color_unavailable_default;
        if (zIsWallpaperBlurDisable) {
            if (z) {
                i2 = R.color.status_bar_qs_tile_label_color_unavailable_default;
            }
            colorStateList = getContext().getColorStateList(i2);
        } else if (QsColorUtil.isTextNeedUseLightColorWhenLight(getContext(), i)) {
            colorStateList = z ? ColorStateList.valueOf(QsColorUtil.QS_TILE_LABEL_UNAVAILABLE_COLOR) : getContext().getColorStateList(android.R.color.white);
        } else if (z) {
            if (QsColorUtil.isNeedUseDarkThemeColor(getContext(), z2)) {
                colorStateList = (ScrimUtil.isBAnimLevel(false) && z2) ? getContext().getColorStateList(R.color.status_bar_qs_tile_label_color_unavailable_default) : getContext().getColorStateList(R.color.qs_sep_view_disable_color);
            } else {
                Context context = getContext();
                if (!z2) {
                    i3 = R.color.status_bar_qs_tile_label_color_unavailable;
                }
                colorStateList = context.getColorStateList(i3);
            }
        } else if (QsColorUtil.isNeedUseDarkThemeColor(getContext(), z2)) {
            colorStateList = (ScrimUtil.isBAnimLevel(false) && z2) ? getContext().getColorStateList(R.color.status_bar_qs_tile_label_color_default) : getContext().getColorStateList(R.color.qs_sep_view_active_color_default);
        } else {
            Context context2 = getContext();
            if (!z2) {
                i2 = R.color.status_bar_qs_tile_label_color;
            }
            colorStateList = context2.getColorStateList(i2);
        }
        colorStateList.getClass();
        this.textView.setTextColor(colorStateList);
        getExpandIndicatorDrawable().setTintList(colorStateList);
        this.indicatorView.setImageDrawable(getExpandIndicatorDrawable());
    }

    public final void updateText(CharSequence charSequence) {
        if (Intrinsics.areEqual(charSequence, this.textView.getText())) {
            return;
        }
        this.textView.setText(charSequence);
        QsLabelView$updateText$$inlined$doOnPreDraw$1 qsLabelView$updateText$$inlined$doOnPreDraw$1 = new QsLabelView$updateText$$inlined$doOnPreDraw$1();
        qsLabelView$updateText$$inlined$doOnPreDraw$1.$this_doOnPreDraw = this;
        qsLabelView$updateText$$inlined$doOnPreDraw$1.this$0 = this;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(this, qsLabelView$updateText$$inlined$doOnPreDraw$1);
    }

    public QsLabelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public QsLabelView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public /* synthetic */ QsLabelView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public QsLabelView(Context context) {
        this(context, null, 0, 0, 14, null);
    }
}
