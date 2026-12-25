package com.android.systemui.statusbar.notification.footer.ui.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.IndentingPrintWriter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.R;
import com.android.systemui.common.shared.colors.SurfaceEffectColors;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.row.FooterViewButton;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.util.ColorUtilKt;
import com.android.systemui.util.DrawableDumpKt;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class FooterView extends StackScrollerDecorView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public FooterViewButton mClearAllButton;
    public View.OnClickListener mClearAllButtonClickListener;
    public int mClearAllButtonDescriptionId;
    public int mClearAllButtonTextId;
    public FooterViewButton mHistoryButton;
    public boolean mIsBlurSupported;
    public int mMessageIconId;
    public int mMessageStringId;
    public TextView mSeenNotifsFooterTextView;
    public FooterViewButton mSettingsButton;
    public boolean mShouldBeHidden;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class FooterViewState extends ExpandableViewState {
        public boolean hideContent;
        public boolean resetY;

        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public final void animateTo(View view, AnimationProperties animationProperties) {
            if ((view instanceof FooterView) && this.resetY) {
                animationProperties.getAnimationFilter().animateY = false;
                this.resetY = false;
            }
            super.animateTo(view, animationProperties);
        }

        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public final void applyToView(View view) {
            super.applyToView(view);
            if (view instanceof FooterView) {
                ((FooterView) view).setContentVisibleAnimated(!this.hideContent);
            }
        }

        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public final void copyFrom(ViewState viewState) {
            super.copyFrom(viewState);
            if (viewState instanceof FooterViewState) {
                this.hideContent = ((FooterViewState) viewState).hideContent;
            }
        }
    }

    public FooterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final ExpandableViewState createExpandableViewState() {
        FooterViewState footerViewState = new FooterViewState();
        footerViewState.resetY = false;
        return footerViewState;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        super.dump(indentingPrintWriterAsIndenting, strArr);
        FooterView$$ExternalSyntheticLambda0 footerView$$ExternalSyntheticLambda0 = new FooterView$$ExternalSyntheticLambda0();
        footerView$$ExternalSyntheticLambda0.f$0 = this;
        footerView$$ExternalSyntheticLambda0.f$1 = indentingPrintWriterAsIndenting;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, footerView$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView
    public final View findContentView() {
        return findViewById(R.id.content);
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView
    public final View findSecondaryView() {
        return findViewById(R.id.dismiss_text);
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomCornerRadius() {
        return super.getBottomCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomRoundness() {
        return super.getBottomRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getBottomRoundnessSources() {
        return super.getBottomRoundnessSources();
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getMaxRadius() {
        return super.getMaxRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopCornerRadius() {
        return super.getTopCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopRoundness() {
        return super.getTopRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getTopRoundnessSources() {
        return super.getTopRoundnessSources();
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float[] getUpdatedRadii() {
        return super.getUpdatedRadii();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        ColorUpdateLogger colorUpdateLogger = ColorUpdateLogger.getInstance();
        if (colorUpdateLogger != null) {
            colorUpdateLogger.logTriggerEvent("Footer.onConfigurationChanged()");
        }
        super.onConfigurationChanged(configuration);
        updateColors$1();
        if (this.mClearAllButtonTextId != 0) {
            this.mClearAllButton.setText(getContext().getString(this.mClearAllButtonTextId));
        }
        if (this.mClearAllButtonDescriptionId != 0) {
            this.mClearAllButton.setContentDescription(getContext().getString(this.mClearAllButtonDescriptionId));
        }
        if (this.mMessageStringId != 0) {
            this.mSeenNotifsFooterTextView.setText(getContext().getString(this.mMessageStringId));
        }
        updateMessageIcon();
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        ColorUpdateLogger colorUpdateLogger = ColorUpdateLogger.getInstance();
        if (colorUpdateLogger != null) {
            colorUpdateLogger.logTriggerEvent("Footer.onFinishInflate()");
        }
        super.onFinishInflate();
        this.mClearAllButton = (FooterViewButton) findViewById(R.id.dismiss_text);
        this.mSettingsButton = (FooterViewButton) findViewById(R.id.settings_button);
        this.mHistoryButton = (FooterViewButton) findViewById(R.id.history_button);
        this.mSeenNotifsFooterTextView = (TextView) findViewById(R.id.unlock_prompt_footer);
        if (this.mClearAllButtonTextId != 0) {
            this.mClearAllButton.setText(getContext().getString(this.mClearAllButtonTextId));
        }
        if (this.mClearAllButtonDescriptionId != 0) {
            this.mClearAllButton.setContentDescription(getContext().getString(this.mClearAllButtonDescriptionId));
        }
        if (this.mMessageStringId != 0) {
            this.mSeenNotifsFooterTextView.setText(getContext().getString(this.mMessageStringId));
        }
        updateMessageIcon();
        updateColors$1();
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType) {
        return super.requestBottomRoundness(f, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType) {
        return super.requestRoundness(f, f2, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType) {
        super.requestRoundnessReset(sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType) {
        return super.requestTopRoundness(f, sourceType);
    }

    public void setClearAllButtonClickListener(View.OnClickListener onClickListener) {
        if (this.mClearAllButtonClickListener == onClickListener) {
            return;
        }
        this.mClearAllButtonClickListener = onClickListener;
        this.mClearAllButton.setOnClickListener(onClickListener);
    }

    public void setClearAllButtonDescription(int i) {
        if (this.mClearAllButtonDescriptionId == i) {
            return;
        }
        this.mClearAllButtonDescriptionId = i;
        if (i == 0) {
            return;
        }
        this.mClearAllButton.setContentDescription(getContext().getString(this.mClearAllButtonDescriptionId));
    }

    public void setClearAllButtonText(int i) {
        if (this.mClearAllButtonTextId == i) {
            return;
        }
        this.mClearAllButtonTextId = i;
        if (i == 0) {
            return;
        }
        this.mClearAllButton.setText(getContext().getString(this.mClearAllButtonTextId));
    }

    public void setFooterLabelVisible(boolean z) {
        TextView textView = this.mSeenNotifsFooterTextView;
        if (z) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    public void setHistoryButtonClickListener(View.OnClickListener onClickListener) {
        this.mHistoryButton.setOnClickListener(onClickListener);
    }

    public void setHistoryButtonVisible(boolean z) {
        this.mHistoryButton.setVisibility(z ? 0 : 8);
    }

    public void setIsBlurSupported(boolean z) throws Resources.NotFoundException {
        if (this.mIsBlurSupported == z) {
            return;
        }
        this.mIsBlurSupported = z;
        updateColors$1();
    }

    public void setMessageIcon(int i) throws Resources.NotFoundException {
        if (this.mMessageIconId == i) {
            return;
        }
        this.mMessageIconId = i;
        updateMessageIcon();
    }

    public void setMessageString(int i) {
        if (this.mMessageStringId == i) {
            return;
        }
        this.mMessageStringId = i;
        if (i == 0) {
            return;
        }
        this.mSeenNotifsFooterTextView.setText(getContext().getString(this.mMessageStringId));
    }

    public void setSettingsButtonClickListener(View.OnClickListener onClickListener) {
        this.mSettingsButton.setOnClickListener(onClickListener);
    }

    public void setSettingsButtonVisible(boolean z) {
        this.mSettingsButton.setVisibility(z ? 0 : 8);
    }

    public void setShouldBeHidden(boolean z) {
        this.mShouldBeHidden = z;
    }

    public final void updateColors$1() throws Resources.NotFoundException {
        int color;
        Resources.Theme theme = ((FrameLayout) this).mContext.getTheme();
        int color2 = ((FrameLayout) this).mContext.getColor(android.R.color.primary_text_holo_light);
        Drawable drawable = theme.getDrawable(R.drawable.notif_footer_btn_background);
        Drawable drawable2 = theme.getDrawable(R.drawable.notif_footer_btn_background);
        Drawable drawable3 = theme.getDrawable(R.drawable.notif_footer_btn_background);
        if (this.mIsBlurSupported) {
            Color colorValueOf = Color.valueOf(SurfaceEffectColors.surfaceEffect1(getContext()));
            color = ColorUtils.setAlphaComponent(colorValueOf.toArgb(), 255);
            int iAlpha = (int) (colorValueOf.alpha() * 255.0f);
            drawable.setAlpha(iAlpha);
            drawable2.setAlpha(iAlpha);
            if (drawable3 != null) {
                drawable3.setAlpha(iAlpha);
            }
        } else {
            color = ((FrameLayout) this).mContext.getColor(android.R.color.ripple_material_light);
        }
        if (color != 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_ATOP);
            drawable.setColorFilter(porterDuffColorFilter);
            drawable2.setColorFilter(porterDuffColorFilter);
            drawable3.setColorFilter(porterDuffColorFilter);
        }
        this.mClearAllButton.setBackground(drawable);
        this.mClearAllButton.setTextColor(color2);
        this.mSettingsButton.setBackground(drawable2);
        this.mSettingsButton.setCompoundDrawableTintList(ColorStateList.valueOf(color2));
        this.mHistoryButton.setBackground(drawable3);
        this.mHistoryButton.setCompoundDrawableTintList(ColorStateList.valueOf(color2));
        this.mSeenNotifsFooterTextView.setTextColor(color2);
        this.mSeenNotifsFooterTextView.setCompoundDrawableTintList(ColorStateList.valueOf(color2));
        ColorUpdateLogger colorUpdateLogger = ColorUpdateLogger.getInstance();
        if (colorUpdateLogger != null) {
            colorUpdateLogger.logEvent("Footer.updateColors()", "textColor(onSurface)=" + ColorUtilKt.hexColorString(Integer.valueOf(color2)) + " backgroundTint(surfaceContainerHigh)=" + ColorUtilKt.hexColorString(Integer.valueOf(color)) + " background=" + DrawableDumpKt.dumpToString(drawable2));
        }
    }

    public final void updateMessageIcon() throws Resources.NotFoundException {
        if (this.mMessageIconId == 0) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.notifications_unseen_footer_icon_size);
        Drawable drawable = getContext().getDrawable(this.mMessageIconId);
        if (drawable != null) {
            drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            this.mSeenNotifsFooterTextView.setCompoundDrawablesRelative(drawable, null, null, null);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void updateRadii(float f, float f2, float[] fArr) {
        super.updateRadii(f, f2, fArr);
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType, boolean z) {
        super.requestRoundnessReset(sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestBottomRoundness(f, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType, boolean z) {
        return super.requestRoundness(f, f2, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestTopRoundness(f, sourceType, z);
    }
}
