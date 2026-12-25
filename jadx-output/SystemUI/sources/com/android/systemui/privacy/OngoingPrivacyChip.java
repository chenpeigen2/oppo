package com.android.systemui.privacy;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.android.systemui.util.DimensionKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OngoingPrivacyChip extends AbstractOngoingPrivacyChip {
    private GradientDrawable chipDrawable;
    private Configuration configuration;
    public int iconMargin;
    public int iconSize;
    private final LinearLayout iconsContainer;
    private List<PrivacyItem> privacyList;

    public OngoingPrivacyChip(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.privacyList = CollectionsKt__CollectionsKt.emptyList();
        FrameLayout.inflate(context, R.layout.ongoing_privacy_chip, this);
        this.iconsContainer = (LinearLayout) requireViewById(R.id.icons_container);
        this.configuration = new Configuration(context.getResources().getConfiguration());
        updateResources();
    }

    public static /* synthetic */ void getIconsContainer$annotations() {
    }

    private final boolean getLocationOnly() {
        return PrivacyConfig.Companion.privacyItemsAreLocationOnly(getPrivacyList());
    }

    @Override // com.android.systemui.privacy.AbstractOngoingPrivacyChip, com.android.systemui.statusbar.events.BackgroundAnimatableView
    public /* bridge */ /* synthetic */ int getChipWidth() {
        return super.getChipWidth();
    }

    @Override // com.android.systemui.privacy.AbstractOngoingPrivacyChip, com.android.systemui.statusbar.events.BackgroundAnimatableView
    public /* bridge */ /* synthetic */ View getContentView() {
        return super.getContentView();
    }

    public final LinearLayout getIconsContainer() {
        return this.iconsContainer;
    }

    @Override // com.android.systemui.privacy.AbstractOngoingPrivacyChip
    public List<PrivacyItem> getPrivacyList() {
        return this.privacyList;
    }

    @Override // com.android.systemui.privacy.AbstractOngoingPrivacyChip, com.android.systemui.statusbar.events.BackgroundAnimatableView
    public /* bridge */ /* synthetic */ View getView() {
        return super.getView();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration != null) {
            int iDiff = configuration.diff(this.configuration);
            this.configuration.setTo(configuration);
            if ((1073745920 & iDiff) != 0) {
                updateResources();
            }
        }
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public final void setBoundsForAnimation(int i, int i2, int i3, int i4) {
        this.iconsContainer.setLeftTopRightBottom(i - getLeft(), i2 - getTop(), i3 - getLeft(), i4 - getTop());
    }

    @Override // com.android.systemui.privacy.AbstractOngoingPrivacyChip
    public void setPrivacyList(List<PrivacyItem> list) {
        this.privacyList = list;
        PrivacyChipBuilder privacyChipBuilder = new PrivacyChipBuilder(getContext(), this.privacyList);
        if (getPrivacyList().isEmpty()) {
            this.iconsContainer.removeAllViews();
        } else {
            setContentDescriptions(privacyChipBuilder.joinTypes());
            LinearLayout linearLayout = this.iconsContainer;
            linearLayout.removeAllViews();
            int i = 0;
            for (Object obj : privacyChipBuilder.generateIcons()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                Drawable drawable = (Drawable) obj;
                drawable.mutate();
                ImageView imageView = new ImageView(getContext());
                imageView.setImageDrawable(drawable);
                imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                int iDpToPx = (int) DimensionKt.dpToPx((Number) 2, imageView.getContext());
                imageView.setPaddingRelative(iDpToPx, iDpToPx, iDpToPx, iDpToPx);
                int i3 = this.iconSize;
                linearLayout.addView(imageView, i3, i3);
                if (i != 0) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                    marginLayoutParams.setMarginStart(this.iconMargin);
                    imageView.setLayoutParams(marginLayoutParams);
                }
                i = i2;
            }
            int dimensionPixelSize = linearLayout.getChildCount() > 1 ? getContext().getResources().getDimensionPixelSize(R.dimen.ongoing_appops_chip_side_padding) : 0;
            linearLayout.setPaddingRelative(dimensionPixelSize, 0, dimensionPixelSize, 0);
        }
        requestLayout();
        updateResources();
    }

    public final void updateResources() {
        this.iconMargin = getContext().getResources().getDimensionPixelSize(R.dimen.ongoing_appops_chip_icon_margin);
        this.iconSize = getContext().getResources().getDimensionPixelSize(R.dimen.ongoing_appops_chip_icon_size);
        if (this.chipDrawable == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.statusbar_privacy_chip_bg);
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
            this.chipDrawable = gradientDrawable;
            this.iconsContainer.setBackground(gradientDrawable);
        }
        GradientDrawable gradientDrawable2 = this.chipDrawable;
        if (gradientDrawable2 != null) {
            gradientDrawable2.setColor(getContext().getColor(PrivacyConfig.Companion.getPrivacyColorRes(getPrivacyList())));
        }
    }

    @Override // com.android.systemui.privacy.AbstractOngoingPrivacyChip
    public LinearLayout getLaunchableContentView() {
        return this.iconsContainer;
    }

    public OngoingPrivacyChip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public OngoingPrivacyChip(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public /* synthetic */ OngoingPrivacyChip(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public OngoingPrivacyChip(Context context) {
        this(context, null, 0, 0, 14, null);
    }
}
