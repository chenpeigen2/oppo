package com.android.systemui.statusbar.notification.emptyshade.ui.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import com.android.systemui.statusbar.EmptyShadeViewEx;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class EmptyShadeView extends StackScrollerDecorView implements LaunchableView {
    public TextView mEmptyFooterText;
    public TextView mEmptyText;
    public final EmptyShadeViewEx mExt;
    public int mFooterIcon;
    public int mFooterText;
    public int mFooterVisibility;
    public final LaunchableViewDelegate mLaunchableViewDelegate;
    public int mSize;
    public String mTextString;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EmptyShadeViewState extends ExpandableViewState {
        public EmptyShadeViewState() {
        }

        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public final void applyToView(View view) {
            super.applyToView(view);
            if (view instanceof EmptyShadeView) {
                EmptyShadeView emptyShadeView = (EmptyShadeView) view;
                emptyShadeView.setContentVisibleAnimated(((float) this.clipTopAmount) <= ((float) EmptyShadeView.this.mEmptyText.getPaddingTop()) * 0.6f && emptyShadeView.mIsVisible);
            }
        }
    }

    public static /* synthetic */ Unit $r8$lambda$f6a1cyY_134d03mX3sLFgRPDHuk(EmptyShadeView emptyShadeView, Integer num) {
        super.setVisibility(num.intValue());
        return Unit.INSTANCE;
    }

    public EmptyShadeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mFooterVisibility = 8;
        EmptyShadeView$$ExternalSyntheticLambda0 emptyShadeView$$ExternalSyntheticLambda0 = new EmptyShadeView$$ExternalSyntheticLambda0();
        emptyShadeView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLaunchableViewDelegate = new LaunchableViewDelegate(this, emptyShadeView$$ExternalSyntheticLambda0);
        this.mSize = getResources().getDimensionPixelSize(R.dimen.notifications_unseen_footer_icon_size);
        this.mTextString = getContext().getString(R.string.empty_shade_text);
        if (this.mExt == null) {
            this.mExt = (EmptyShadeViewEx) DependencyEx.sDependency.createNewInstance(EmptyShadeViewEx.class);
        }
        this.mExt.bindEmptyShadeView(this);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final ExpandableViewState createExpandableViewState() {
        return new EmptyShadeViewState();
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView
    public final View findContentView() {
        return findViewById(R.id.no_notifications);
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView
    public final View findSecondaryView() {
        return findViewById(R.id.no_notifications_footer);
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

    @Override // com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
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

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mExt.onAttachedToWindow();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mSize = getResources().getDimensionPixelSize(R.dimen.notifications_unseen_footer_icon_size);
        this.mEmptyText.setText(this.mTextString);
        this.mEmptyFooterText.setVisibility(this.mFooterVisibility);
        setFooterText(this.mFooterText);
        setFooterIcon(this.mFooterIcon);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mExt.onDetachedFromWindow();
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        TextView textView = (TextView) findViewById(R.id.no_notifications);
        this.mEmptyText = textView;
        this.mExt.setEmptyTextColor(textView);
        TextView textView2 = (TextView) findViewById(R.id.no_notifications_footer);
        this.mEmptyFooterText = textView2;
        textView2.setCompoundDrawableTintList(textView2.getTextColors());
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

    public void setFooterIcon(int i) {
        Drawable drawable;
        if (this.mFooterIcon == i) {
            return;
        }
        this.mFooterIcon = i;
        if (i == 0) {
            drawable = null;
        } else {
            drawable = getContext().getDrawable(i);
            if (drawable != null) {
                int i2 = this.mSize;
                drawable.setBounds(0, 0, i2, i2);
            } else {
                Log.w("EmptyShadeView", "Invalid footer icon resource ID");
            }
        }
        this.mEmptyFooterText.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setFooterText(int i) {
        if (this.mFooterText == i) {
            return;
        }
        this.mFooterText = i;
        TextView textView = this.mEmptyFooterText;
        if (i != 0) {
            textView.setText(i);
        } else {
            textView.setText((CharSequence) null);
        }
    }

    public void setFooterVisibility(int i) {
        if (this.mFooterVisibility == i) {
            return;
        }
        this.mFooterVisibility = i;
        setSecondaryVisible(i == 0, false, null);
    }

    @Override // com.android.systemui.animation.LaunchableView
    public void setShouldBlockVisibilityChanges(boolean z) {
        this.mLaunchableViewDelegate.setShouldBlockVisibilityChanges(z);
    }

    public void setText(String str) {
        if (Objects.equals(this.mTextString, str)) {
            return;
        }
        this.mTextString = str;
        this.mEmptyText.setText(str);
    }

    public final void setTextColors(int i, int i2) {
        this.mEmptyText.setTextColor(i2);
        this.mExt.setEmptyTextColor(this.mEmptyText);
        this.mEmptyFooterText.setTextColor(i);
        this.mEmptyFooterText.setCompoundDrawableTintList(ColorStateList.valueOf(i));
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.mLaunchableViewDelegate.setVisibility(i);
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
