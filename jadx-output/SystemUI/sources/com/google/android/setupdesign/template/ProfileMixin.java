package com.google.android.setupdesign.template;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.template.Mixin;
import com.google.android.setupdesign.GlifLayout;
import com.google.android.setupdesign.util.LayoutStyler;
import com.google.android.setupdesign.util.PartnerStyleHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ProfileMixin implements Mixin {
    public GlifLayout templateLayout;

    private ImageView getAccountAvatarView() {
        return (ImageView) this.templateLayout.findManagedViewById(R.id.sud_account_avatar);
    }

    private TextView getAccountNameView() {
        return (TextView) this.templateLayout.findManagedViewById(R.id.sud_account_name);
    }

    private LinearLayout getContainerView() {
        return (LinearLayout) this.templateLayout.findManagedViewById(R.id.sud_layout_profile);
    }

    public Drawable getAccountAvatar() {
        return getAccountAvatarView().getDrawable();
    }

    public CharSequence getAccountName() {
        return getAccountNameView().getText();
    }

    public int getVisibility() {
        return getContainerView().getVisibility();
    }

    public void setAccountAlignment(int i) {
        LinearLayout containerView = getContainerView();
        if (i == 5 || i == 17 || i == 3) {
            containerView.setGravity(i);
        } else {
            Log.w("ProfileMixin", "Unsupported alignment");
        }
    }

    public void setAccountAvatar(Drawable drawable) {
        ImageView accountAvatarView = getAccountAvatarView();
        LinearLayout containerView = getContainerView();
        if (accountAvatarView != null && drawable != null) {
            accountAvatarView.setImageDrawable(drawable);
            containerView.setVisibility(0);
            accountAvatarView.setVisibility(0);
        } else if (accountAvatarView != null) {
            accountAvatarView.setVisibility(8);
            Log.w("ProfileMixin", "Didn't get the account avatar");
        }
    }

    public void setAccountName(CharSequence charSequence) {
        TextView accountNameView = getAccountNameView();
        ImageView accountAvatarView = getAccountAvatarView();
        LinearLayout containerView = getContainerView();
        if (accountNameView == null || charSequence == null) {
            Log.w("ProfileMixin", "Didn't get the account name");
            return;
        }
        accountNameView.setText(charSequence);
        containerView.setVisibility(0);
        if (accountAvatarView == null || getAccountAvatar() != null) {
            return;
        }
        accountAvatarView.setVisibility(8);
    }

    public void setVisibility(int i) {
        getContainerView().setVisibility(i);
    }

    public final void tryApplyPartnerCustomizationStyle() {
        GlifLayout glifLayout = this.templateLayout;
        if (PartnerStyleHelper.shouldApplyPartnerResource(glifLayout)) {
            ImageView accountAvatarView = getAccountAvatarView();
            TextView accountNameView = getAccountNameView();
            LinearLayout containerView = getContainerView();
            LayoutStyler.applyPartnerCustomizationExtraPaddingStyle(glifLayout.findManagedViewById(R.id.sud_layout_header));
            if (accountAvatarView == null || accountNameView == null) {
                return;
            }
            Context context = accountAvatarView.getContext();
            ViewGroup.LayoutParams layoutParams = accountAvatarView.getLayoutParams();
            boolean z = layoutParams instanceof ViewGroup.MarginLayoutParams;
            if (z) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(context);
                PartnerConfig partnerConfig = PartnerConfig.CONFIG_ACCOUNT_AVATAR_MARGIN_END;
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, partnerConfigHelper.isPartnerConfigAvailable(partnerConfig) ? (int) PartnerConfigHelper.get(context).getDimension(context, partnerConfig, 0.0f) : marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            }
            ViewGroup.LayoutParams layoutParams2 = containerView.getLayoutParams();
            if (z) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                PartnerConfigHelper partnerConfigHelper2 = PartnerConfigHelper.get(context);
                PartnerConfig partnerConfig2 = PartnerConfig.CONFIG_ACCOUNT_CONTAINER_MARGIN_TOP;
                int dimension = partnerConfigHelper2.isPartnerConfigAvailable(partnerConfig2) ? (int) PartnerConfigHelper.get(context).getDimension(context, partnerConfig2, 0.0f) : marginLayoutParams2.topMargin;
                PartnerConfigHelper partnerConfigHelper3 = PartnerConfigHelper.get(context);
                PartnerConfig partnerConfig3 = PartnerConfig.CONFIG_ACCOUNT_CONTAINER_MARGIN_BOTTOM;
                marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, dimension, marginLayoutParams2.rightMargin, partnerConfigHelper3.isPartnerConfigAvailable(partnerConfig3) ? (int) PartnerConfigHelper.get(context).getDimension(context, partnerConfig3, 0.0f) : marginLayoutParams2.bottomMargin);
            }
            accountAvatarView.setMaxHeight((int) PartnerConfigHelper.get(context).getDimension(context, PartnerConfig.CONFIG_ACCOUNT_AVATAR_SIZE, context.getResources().getDimension(R.dimen.sud_account_avatar_max_height)));
            accountNameView.setTextSize(0, (int) PartnerConfigHelper.get(context).getDimension(context, PartnerConfig.CONFIG_ACCOUNT_NAME_TEXT_SIZE, context.getResources().getDimension(R.dimen.sud_account_name_text_size)));
            Typeface typefaceCreate = Typeface.create(PartnerConfigHelper.get(context).getString(context, PartnerConfig.CONFIG_ACCOUNT_NAME_FONT_FAMILY), 0);
            if (typefaceCreate != null) {
                accountNameView.setTypeface(typefaceCreate);
            }
            containerView.setGravity(PartnerStyleHelper.getLayoutGravity(containerView.getContext()));
        }
    }

    public void setAccountAvatar(int i) {
        ImageView accountAvatarView = getAccountAvatarView();
        LinearLayout containerView = getContainerView();
        if (accountAvatarView != null && i != 0) {
            accountAvatarView.setImageResource(i);
            containerView.setVisibility(0);
            accountAvatarView.setVisibility(0);
        } else if (accountAvatarView != null) {
            accountAvatarView.setVisibility(8);
            Log.w("ProfileMixin", "Didn't get the account avatar");
        }
    }
}
