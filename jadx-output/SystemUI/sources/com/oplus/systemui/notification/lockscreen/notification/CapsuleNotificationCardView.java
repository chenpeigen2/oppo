package com.oplus.systemui.notification.lockscreen.notification;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.internal.widget.CachingIconView;
import com.android.systemui.R;
import com.android.systemui.statusbar.TransformableView;
import com.android.systemui.statusbar.ViewTransformationHelper;
import com.android.systemui.statusbar.notification.TransformState;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController;
import com.oplus.systemui.notification.row.oplusgroup.GroupIconManager;
import com.oplus.systemui.statusbar.notification.util.RoundRectDrawableUtil;
import com.oplusos.systemui.common.util.ChangeTextSizeUtil;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleNotificationCardView extends LinearLayout implements TransformableView {
    public static final Companion Companion = new Companion();
    public static final String TAG = "CapsuleNotificationCardView";
    public CachingIconView bottomRightBadge;
    private CapsuleNotificationDataController.CardType cardType;
    public LinearLayout contentLayout;
    private CapsuleNotificationDataController controller;
    private CapsuleNotificationDataController.CapsuleNotificationInnerData currentData;
    private NotificationEntry firstEntry;
    public CachingIconView icon;
    public FrameLayout iconTouchArea;
    public boolean isMessageStyle;
    private final ViewTransformationHelper mTransformationHelper;
    private TextView numView;
    private FrameLayout numViewContainer;
    private FrameLayout textContainer;
    public TextView textView;
    public TextView titleView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public CapsuleNotificationCardView(Context context) {
        super(context);
        this.mTransformationHelper = new ViewTransformationHelper();
        this.cardType = CapsuleNotificationDataController.CardType.SINGLE;
        setFocusable(true);
        LayoutInflater.from(getContext()).inflate(R.layout.oplus_capsule_item_template_multi_notification, (ViewGroup) this, true);
        initViews();
    }

    public static void applyG3TextSize(TextView textView) {
        float dimensionPixelSize = textView.getResources().getDimensionPixelSize(R.dimen.capsule_text_size);
        float f = Resources.getSystem().getConfiguration().fontScale;
        float g3FontSize = ChangeTextSizeUtil.getG3FontSize(dimensionPixelSize, f);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, DpCornerSize$$ExternalSyntheticOutline0.m(g3FontSize, "px", MonoSpline$$ExternalSyntheticOutline0.m("noScaleSize=", dimensionPixelSize, "px, systemFontScale=", f, ", adaptedSize=")), null, 8);
        textView.setTextSize(0, g3FontSize);
    }

    private final void setupIconAndBadges(CapsuleNotificationDataController.CapsuleNotificationInnerData capsuleNotificationInnerData) throws Resources.NotFoundException {
        Integer badgeCount;
        getBottomRightBadge().setVisibility(8);
        FrameLayout frameLayout = this.numViewContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        TextView textView = this.numView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        getIcon().clearColorFilter();
        int iOrdinal = this.cardType.ordinal();
        if (iOrdinal == 0) {
            CapsuleNotificationDataController.NotificationIconData iconData = capsuleNotificationInnerData.getIconData();
            updateIconforLargeSize(iconData != null && iconData.isCloned);
            CachingIconView icon = getIcon();
            Drawable roundedIcon = getRoundedIcon(capsuleNotificationInnerData.getIconData());
            icon.setImageDrawable(roundedIcon);
            icon.setVisibility(roundedIcon != null ? 0 : 4);
            return;
        }
        if (iOrdinal == 1) {
            updateIconforLargeSize(true);
            CachingIconView icon2 = getIcon();
            Drawable avatarIcon = capsuleNotificationInnerData.getAvatarIcon();
            icon2.setImageDrawable(avatarIcon);
            icon2.setVisibility(avatarIcon != null ? 0 : 4);
            CachingIconView bottomRightBadge = getBottomRightBadge();
            CapsuleNotificationDataController.NotificationIconData iconData2 = capsuleNotificationInnerData.getIconData();
            bottomRightBadge.setImageDrawable(iconData2 != null ? iconData2.getIcon() : null);
            getBottomRightBadge().setVisibility(0);
            return;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            CachingIconView icon3 = getIcon();
            CapsuleNotificationDataController.NotificationIconData iconData3 = capsuleNotificationInnerData.getIconData();
            Drawable icon4 = iconData3 != null ? iconData3.getIcon() : null;
            icon3.setImageDrawable(icon4);
            icon3.setVisibility(icon4 != null ? 0 : 4);
            CachingIconView icon5 = getIcon();
            CapsuleNotificationDataController capsuleNotificationDataController = this.controller;
            icon5.setColorFilter(capsuleNotificationDataController != null ? capsuleNotificationDataController.getTextColor() : -1);
            return;
        }
        CapsuleNotificationDataController.NotificationIconData iconData4 = capsuleNotificationInnerData.getIconData();
        updateIconforLargeSize(iconData4 != null && iconData4.isCloned);
        CachingIconView icon6 = getIcon();
        Drawable roundedIcon2 = getRoundedIcon(capsuleNotificationInnerData.getIconData());
        icon6.setImageDrawable(roundedIcon2);
        icon6.setVisibility(roundedIcon2 != null ? 0 : 4);
        if (this.cardType == CapsuleNotificationDataController.CardType.GROUP) {
            CapsuleNotificationDataController.CapsuleNotificationInnerData capsuleNotificationInnerData2 = this.currentData;
            if (((capsuleNotificationInnerData2 == null || (badgeCount = capsuleNotificationInnerData2.getBadgeCount()) == null) ? 0 : badgeCount.intValue()) > 1) {
                FrameLayout frameLayout2 = this.numViewContainer;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
                TextView textView2 = this.numView;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                TextView textView3 = this.numView;
                if (textView3 != null) {
                    textView3.setText(String.valueOf(capsuleNotificationInnerData.getBadgeCount()));
                }
                updateGroupBadgeColor(this.firstEntry, this.numViewContainer, this.numView, getIcon());
            }
        }
    }

    private final void setupTitleAndContent(CapsuleNotificationDataController.CapsuleNotificationInnerData capsuleNotificationInnerData) {
        getTitleView().setText(capsuleNotificationInnerData.getTitle());
        getTextView().setText(capsuleNotificationInnerData.getContent());
        CapsuleNotificationDataController capsuleNotificationDataController = this.controller;
        if (capsuleNotificationDataController != null) {
            int textColor = capsuleNotificationDataController.getTextColor();
            getTitleView().setTextColor(textColor);
            getTextView().setTextColor(textColor);
        }
        applyG3TextSize(getTitleView());
        applyG3TextSize(getTextView());
        getTitleView().setAlpha(1.0f);
        getTextView().setAlpha(1.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getTitleView().getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getTextView().getLayoutParams();
        if (StringsKt__StringsKt.isBlank(capsuleNotificationInnerData.getContent())) {
            getTextView().setAlpha(0.0f);
            getTextView().setVisibility(0);
            layoutParams.gravity = 16;
            layoutParams2.gravity = 80;
        } else if (StringsKt__StringsKt.isBlank(capsuleNotificationInnerData.getTitle())) {
            getTitleView().setAlpha(0.0f);
            getTitleView().setVisibility(0);
            layoutParams2.gravity = 16;
            layoutParams.gravity = 48;
        } else {
            layoutParams.gravity = 48;
            layoutParams2.gravity = 80;
        }
        getTitleView().setLayoutParams(layoutParams);
        getTextView().setLayoutParams(layoutParams2);
    }

    public final void applyTextColor(int i) {
        getTitleView().setTextColor(i);
        getTextView().setTextColor(i);
        if (this.cardType == CapsuleNotificationDataController.CardType.AGGREGATE) {
            getIcon().setColorFilter(i);
        }
    }

    public final void bind(CapsuleNotificationDataController.CapsuleNotificationInnerData capsuleNotificationInnerData) throws Resources.NotFoundException {
        this.currentData = capsuleNotificationInnerData;
        CapsuleNotificationDataController.CardType cardType = capsuleNotificationInnerData.getCardType();
        this.cardType = cardType;
        this.isMessageStyle = cardType == CapsuleNotificationDataController.CardType.SINGLE_MESSAGE;
        CapsuleNotificationDataController.NotificationIconData iconData = capsuleNotificationInnerData.getIconData();
        this.firstEntry = iconData != null ? iconData.getEntry() : null;
        setupIconAndBadges(capsuleNotificationInnerData);
        setupTitleAndContent(capsuleNotificationInnerData);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.capsule_text_icon_spacing_margin_start);
        int dimensionPixelSize2 = (getResources().getDimensionPixelSize(R.dimen.capsule_icon_touch_area) - (this.isMessageStyle ? getResources().getDimensionPixelSize(R.dimen.capsule_icon_message_style_size) : getResources().getDimensionPixelSize(R.dimen.capsule_icon_size))) / 2;
        if (this.isMessageStyle) {
            getContentLayout().setPaddingRelative(getResources().getDimensionPixelSize(R.dimen.capsule_item_padding_start_message_style_single_icon), getContentLayout().getPaddingTop(), getContentLayout().getPaddingEnd(), getContentLayout().getPaddingBottom());
        }
        FrameLayout frameLayout = this.textContainer;
        Object layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.setMarginStart(dimensionPixelSize - dimensionPixelSize2);
        FrameLayout frameLayout2 = this.textContainer;
        if (frameLayout2 != null) {
            frameLayout2.setLayoutParams(layoutParams2);
        }
    }

    public final void bindDataController(CapsuleNotificationDataController capsuleNotificationDataController) {
        this.controller = capsuleNotificationDataController;
    }

    public final void clearAnimBlur() {
        getTitleView().setRenderEffect(null);
        getTextView().setRenderEffect(null);
        FrameLayout frameLayout = this.numViewContainer;
        if (frameLayout != null) {
            frameLayout.setRenderEffect(null);
        }
    }

    public final CachingIconView getBottomRightBadge() {
        CachingIconView cachingIconView = this.bottomRightBadge;
        if (cachingIconView != null) {
            return cachingIconView;
        }
        return null;
    }

    public final CapsuleNotificationDataController.CardType getCardType() {
        return this.cardType;
    }

    public final LinearLayout getContentLayout() {
        LinearLayout linearLayout = this.contentLayout;
        if (linearLayout != null) {
            return linearLayout;
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public TransformState getCurrentState(int i) {
        return this.mTransformationHelper.getCurrentState(i);
    }

    public final CachingIconView getIcon() {
        CachingIconView cachingIconView = this.icon;
        if (cachingIconView != null) {
            return cachingIconView;
        }
        return null;
    }

    public final FrameLayout getIconTouchArea() {
        FrameLayout frameLayout = this.iconTouchArea;
        if (frameLayout != null) {
            return frameLayout;
        }
        return null;
    }

    public final CapsuleNotificationDataController.CapsuleNotificationInnerData getInnerData() {
        return this.currentData;
    }

    public final ViewTransformationHelper getMTransformationHelper() {
        return this.mTransformationHelper;
    }

    public final TextView getNumView() {
        return this.numView;
    }

    public final FrameLayout getNumViewContainer() {
        return this.numViewContainer;
    }

    public final Drawable getRoundedIcon(CapsuleNotificationDataController.NotificationIconData notificationIconData) throws Resources.NotFoundException {
        Drawable icon;
        if (notificationIconData == null || (icon = notificationIconData.getIcon()) == null) {
            return null;
        }
        if (notificationIconData.isCloned) {
            return icon;
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.capsule_icon_size);
        return RoundRectDrawableUtil.getRoundRectDrawable(icon, getContext().getResources().getDimensionPixelSize(R.dimen.capsule_icon_radius) / dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, getContext(), false);
    }

    public final TextView getTextView() {
        TextView textView = this.textView;
        if (textView != null) {
            return textView;
        }
        return null;
    }

    public final TextView getTitleView() {
        TextView textView = this.titleView;
        if (textView != null) {
            return textView;
        }
        return null;
    }

    public final void initViews() {
        setContentLayout((LinearLayout) findViewById(R.id.capsule_content_layout));
        setIcon((CachingIconView) findViewById(R.id.iv_capsule_icon));
        setIconTouchArea((FrameLayout) findViewById(R.id.iv_capsule_icon_touch_area));
        setTitleView((TextView) findViewById(R.id.tv_capsule_title));
        setTextView((TextView) findViewById(R.id.tv_capsule_content));
        this.numView = (TextView) findViewById(R.id.oplus_top_right_badge_number);
        this.numViewContainer = (FrameLayout) findViewById(R.id.oplus_capsule_top_right_badge_pill);
        this.textContainer = (FrameLayout) findViewById(R.id.text_container);
        setBottomRightBadge((CachingIconView) findViewById(R.id.iv_bottom_badge));
        getTitleView().setImportantForAccessibility(2);
        getTextView().setImportantForAccessibility(2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(((Object) getTitleView().getText()) + "，" + ((Object) getTextView().getText()));
    }

    public final void reInflateViews() throws Resources.NotFoundException {
        removeAllViews();
        LayoutInflater.from(getContext()).inflate(R.layout.oplus_capsule_item_template_multi_notification, (ViewGroup) this, true);
        initViews();
        CapsuleNotificationDataController.CapsuleNotificationInnerData capsuleNotificationInnerData = this.currentData;
        if (capsuleNotificationInnerData != null) {
            bind(capsuleNotificationInnerData);
        }
    }

    public final void setBottomRightBadge(CachingIconView cachingIconView) {
        this.bottomRightBadge = cachingIconView;
    }

    public final void setContentLayout(LinearLayout linearLayout) {
        this.contentLayout = linearLayout;
    }

    public final void setIcon(CachingIconView cachingIconView) {
        this.icon = cachingIconView;
    }

    public final void setIconTouchArea(FrameLayout frameLayout) {
        this.iconTouchArea = frameLayout;
    }

    public final void setNumView(TextView textView) {
        this.numView = textView;
    }

    public final void setNumViewContainer(FrameLayout frameLayout) {
        this.numViewContainer = frameLayout;
    }

    public final void setTextView(TextView textView) {
        this.textView = textView;
    }

    public final void setTitleView(TextView textView) {
        this.titleView = textView;
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public void setVisible(boolean z) {
        animate().cancel();
        setVisibility(z ? 0 : 4);
        this.mTransformationHelper.setVisible(z);
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public void transformFrom(TransformableView transformableView) {
        this.mTransformationHelper.transformFrom(transformableView);
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public void transformTo(TransformableView transformableView, Runnable runnable) {
        this.mTransformationHelper.transformTo(transformableView, runnable);
    }

    public final void updateColor() {
        CapsuleNotificationDataController.NotificationIconData iconData;
        NotificationEntry entry = this.firstEntry;
        if (entry == null) {
            CapsuleNotificationDataController.CapsuleNotificationInnerData capsuleNotificationInnerData = this.currentData;
            entry = (capsuleNotificationInnerData == null || (iconData = capsuleNotificationInnerData.getIconData()) == null) ? null : iconData.getEntry();
        }
        updateGroupBadgeColor(entry, this.numViewContainer, this.numView, getIcon());
    }

    public final void updateGroupBadgeColor(NotificationEntry notificationEntry, FrameLayout frameLayout, TextView textView, CachingIconView cachingIconView) {
        GroupIconManager groupIconManager;
        Integer badgeCount;
        if (notificationEntry == null || this.cardType != CapsuleNotificationDataController.CardType.GROUP) {
            return;
        }
        CapsuleNotificationDataController.CapsuleNotificationInnerData capsuleNotificationInnerData = this.currentData;
        if (((capsuleNotificationInnerData == null || (badgeCount = capsuleNotificationInnerData.getBadgeCount()) == null) ? 0 : badgeCount.intValue()) > 1) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "updateGroupBadgeColor", null, 8);
            CapsuleNotificationDataController capsuleNotificationDataController = this.controller;
            if (capsuleNotificationDataController == null || (groupIconManager = capsuleNotificationDataController.getGroupIconManager()) == null) {
                return;
            }
            groupIconManager.initEntryIconDrawable(notificationEntry, cachingIconView, textView, frameLayout, true, null);
        }
    }

    public final void updateIconforLargeSize(boolean z) throws Resources.NotFoundException {
        if (z) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.capsule_icon_message_style_size);
            ViewGroup.LayoutParams layoutParams = getIcon().getLayoutParams();
            if (layoutParams.width == dimensionPixelSize && layoutParams.height == dimensionPixelSize) {
                return;
            }
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = dimensionPixelSize;
            getIcon().setLayoutParams(layoutParams);
        }
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public void transformFrom(TransformableView transformableView, float f) {
        this.mTransformationHelper.transformFrom(transformableView, f);
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public void transformTo(TransformableView transformableView, float f) {
        this.mTransformationHelper.transformTo(transformableView, f);
    }
}
