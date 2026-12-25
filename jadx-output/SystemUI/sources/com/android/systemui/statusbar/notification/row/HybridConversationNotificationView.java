package com.android.systemui.statusbar.notification.row;

import android.R;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.statusbar.ViewTransformationHelper;
import com.android.systemui.statusbar.notification.NotificationFadeAware;
import com.android.systemui.statusbar.notification.row.HybridNotificationView;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.ConversationAvatar;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.FacePile;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleIcon;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class HybridConversationNotificationView extends HybridNotificationView {
    public View mConversationFacePile;
    public ViewStub mConversationFacePileStub;
    public ImageView mConversationIconView;
    public TextView mConversationSenderName;
    public int mFacePileAvatarSize;
    public int mFacePileProtectionWidth;
    public int mFacePileSize;
    public int mSingleAvatarSize;

    public HybridConversationNotificationView(Context context) {
        this(context, null);
    }

    public static void setSize(int i, View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    @VisibleForTesting
    public TextView getConversationSenderNameView() {
        return this.mConversationSenderName;
    }

    @Override // com.android.systemui.statusbar.notification.row.HybridNotificationView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mConversationIconView = (ImageView) requireViewById(R.id.fill_horizontal);
        this.mConversationFacePileStub = (ViewStub) requireViewById(R.id.feedbackSpoken);
        TextView textView = (TextView) requireViewById(com.android.systemui.R.id.conversation_notification_sender);
        this.mConversationSenderName = textView;
        HybridNotificationView.applyTextColor(textView, this.mTextColor);
        this.mFacePileSize = getResources().getDimensionPixelSize(com.android.systemui.R.dimen.notification_2025_single_line_face_pile_size);
        this.mFacePileAvatarSize = getResources().getDimensionPixelSize(com.android.systemui.R.dimen.notification_2025_single_line_face_pile_avatar_size);
        this.mSingleAvatarSize = getResources().getDimensionPixelSize(com.android.systemui.R.dimen.notification_2025_single_line_avatar_size);
        this.mFacePileProtectionWidth = getResources().getDimensionPixelSize(com.android.systemui.R.dimen.conversation_single_line_face_pile_protection_width);
        ViewTransformationHelper viewTransformationHelper = this.mTransformationHelper;
        TextView textView2 = this.mConversationSenderName;
        viewTransformationHelper.setCustomTransformation(new HybridNotificationView.FadeOutAndDownWithTitleTransformation(textView2), textView2.getId());
        this.mTransformationHelper.addViewTransformingToSimilar(this.mConversationIconView);
        this.mTransformationHelper.addTransformedView(this.mConversationSenderName);
    }

    public void setAvatar(@NonNull ConversationAvatar conversationAvatar) {
        if (conversationAvatar instanceof SingleIcon) {
            SingleIcon singleIcon = (SingleIcon) conversationAvatar;
            View view = this.mConversationFacePile;
            if (view != null) {
                view.setVisibility(8);
            }
            this.mConversationIconView.setVisibility(0);
            this.mConversationIconView.setImageDrawable(singleIcon.getIconDrawable());
            setSize(this.mSingleAvatarSize, this.mConversationIconView);
            return;
        }
        FacePile facePile = (FacePile) conversationAvatar;
        this.mConversationIconView.setVisibility(8);
        if (this.mConversationFacePile == null) {
            this.mConversationFacePile = this.mConversationFacePileStub.inflate();
        }
        this.mConversationFacePile.setVisibility(0);
        ImageView imageView = (ImageView) this.mConversationFacePile.requireViewById(R.id.ffwd);
        ImageView imageView2 = (ImageView) this.mConversationFacePile.requireViewById(R.id.feedbackVisual);
        ImageView imageView3 = (ImageView) this.mConversationFacePile.requireViewById(R.id.fill);
        imageView.setImageTintList(ColorStateList.valueOf(facePile.getBottomBackgroundColor()));
        imageView2.setImageDrawable(facePile.getBottomIconDrawable());
        imageView3.setImageDrawable(facePile.getTopIconDrawable());
        setSize(this.mFacePileSize, this.mConversationFacePile);
        setSize(this.mFacePileAvatarSize, imageView2);
        setSize(this.mFacePileAvatarSize, imageView3);
        setSize((this.mFacePileProtectionWidth * 2) + this.mFacePileAvatarSize, imageView);
        this.mTransformationHelper.addViewTransformingToSimilar(imageView3);
        this.mTransformationHelper.addViewTransformingToSimilar(imageView2);
        this.mTransformationHelper.addViewTransformingToSimilar(imageView);
    }

    @Override // com.android.systemui.statusbar.notification.row.HybridNotificationView, com.android.systemui.statusbar.notification.NotificationFadeAware
    public void setNotificationFaded(boolean z) {
        super.setNotificationFaded(z);
        NotificationFadeAware.setLayerTypeForFaded(this.mConversationFacePile, z);
    }

    public HybridConversationNotificationView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HybridConversationNotificationView(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public HybridConversationNotificationView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
