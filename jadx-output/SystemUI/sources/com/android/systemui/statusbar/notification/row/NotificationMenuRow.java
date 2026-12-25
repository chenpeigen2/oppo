package com.android.systemui.statusbar.notification.row;

import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.statusbar.AlphaOptimizedImageView;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.oplus.systemui.notification.row.NotificationMenuRowExtImpl;
import com.oplus.systemui.notification.row.OplusGutsContent;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationMenuRow implements NotificationMenuRowPlugin, View.OnClickListener, ExpandableNotificationRow.LayoutListener {
    public boolean mAnimating;
    public final Context mContext;
    public boolean mDismissing;
    public boolean mIconsPlaced;
    public NotificationMenuItem mInfoItem;
    public boolean mIsUserTouching;
    public FrameLayout mMenuContainer;
    public boolean mMenuFadedIn;
    public NotificationMenuRowPlugin.OnMenuEventListener mMenuListener;
    public boolean mMenuSnapped;
    public boolean mMenuSnappedOnLeft;
    public final NotificationActivityStarter mNotificationActivityStarter;
    public boolean mOnLeft;
    public ExpandableNotificationRow mParent;
    public final boolean mShouldShowMenu;
    public boolean mSnapping;
    public boolean mSnappingToDismiss;
    public NotificationMenuRowPlugin.MenuItem mSnoozeItem;
    public float mTranslation;
    public final Map mMenuItemsByView = new ArrayMap();
    public final int[] mIconLocation = new int[2];
    public final int[] mParentLocation = new int[2];
    public int mHorizSpaceForIcon = -1;
    public final int mIconPadding = -1;
    public float mAlpha = 0.0f;
    public final Handler mHandler = new Handler(Looper.getMainLooper());
    public final ArrayList mLeftMenuItems = new ArrayList();
    public final ArrayList mRightMenuItems = new ArrayList();
    public final NotificationMenuRowExt mNotificationMenuRowExt = (NotificationMenuRowExt) DependencyEx.sDependency.createNewInstance(NotificationMenuRowExt.class);

    public NotificationMenuRow(Context context, NotificationActivityStarter notificationActivityStarter) {
        this.mContext = context;
        this.mShouldShowMenu = context.getResources().getBoolean(R.bool.config_showNotificationGear);
        this.mNotificationActivityStarter = notificationActivityStarter;
    }

    public static NotificationMenuItem createConversationItem(Context context) {
        NotificationMenuItem notificationMenuItemCreateConversationItemExt = ((NotificationMenuRowExt) DependencyEx.sDependency.getDependency(NotificationMenuRowExt.class)).createConversationItemExt(context);
        return notificationMenuItemCreateConversationItemExt != null ? notificationMenuItemCreateConversationItemExt : new NotificationMenuItem(context, context.getResources().getString(R.string.notification_menu_gear_description), (NotificationConversationInfo) LayoutInflater.from(context).inflate(R.layout.notification_2025_conversation_info, (ViewGroup) null, false), -1);
    }

    public static NotificationMenuItem createInfoItem(Context context) {
        NotificationMenuItem notificationMenuItemCreateInfoItem = ((NotificationMenuRowExt) DependencyEx.sDependency.getDependency(NotificationMenuRowExt.class)).createInfoItem(context);
        return notificationMenuItemCreateInfoItem != null ? notificationMenuItemCreateInfoItem : new NotificationMenuItem(context, context.getResources().getString(R.string.notification_menu_gear_description), (NotificationInfo) LayoutInflater.from(context).inflate(R.layout.notification_2025_info, (ViewGroup) null, false), -1);
    }

    public static NotificationMenuItem createPartialConversationItem(Context context) {
        NotificationMenuItem notificationMenuItemCreateConversationItemExt = ((NotificationMenuRowExt) DependencyEx.sDependency.getDependency(NotificationMenuRowExt.class)).createConversationItemExt(context);
        return notificationMenuItemCreateConversationItemExt != null ? notificationMenuItemCreateConversationItemExt : new NotificationMenuItem(context, context.getResources().getString(R.string.notification_menu_gear_description), (PartialConversationInfo) LayoutInflater.from(context).inflate(R.layout.notification_2025_partial_conversation_info, (ViewGroup) null, false), -1);
    }

    @VisibleForTesting
    public static NotificationMenuRowPlugin.MenuItem createSnoozeItem(Context context) {
        Resources resources = context.getResources();
        return new NotificationMenuItem(context, resources.getString(R.string.notification_menu_snooze_description), ((NotificationMenuRowExt) DependencyEx.sDependency.getDependency(NotificationMenuRowExt.class)).inflaterNotificationSnooze(context), R.drawable.ic_snooze);
    }

    @VisibleForTesting
    public void beginDrag() {
        this.mSnapping = false;
        this.mHandler.removeCallbacks(null);
        this.mIsUserTouching = true;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean canBeDismissed() {
        return getParent().canViewBeDismissed();
    }

    @VisibleForTesting
    public void cancelDrag() {
        this.mHandler.removeCallbacks(null);
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void createMenu(ViewGroup viewGroup) throws Resources.NotFoundException {
        this.mParent = (ExpandableNotificationRow) viewGroup;
        createMenuViews(true);
    }

    public final void createMenuViews(boolean z) throws Resources.NotFoundException {
        Resources resources = this.mContext.getResources();
        this.mHorizSpaceForIcon = resources.getDimensionPixelSize(R.dimen.notification_menu_icon_size);
        resources.getDimensionPixelSize(R.dimen.notification_min_height);
        this.mLeftMenuItems.clear();
        this.mRightMenuItems.clear();
        if (this.mNotificationMenuRowExt.isSysUIHighPriority(z, this, getParent().getEntry())) {
            return;
        }
        boolean zIsShowNotificationSnooze = this.mNotificationMenuRowExt.isShowNotificationSnooze(this);
        if (zIsShowNotificationSnooze) {
            this.mSnoozeItem = createSnoozeItem(this.mContext);
        }
        int peopleNotificationType = this.mParent.getEntryAdapter().getPeopleNotificationType();
        StatusBarNotification sbn = this.mParent.getEntryAdapter().getSbn();
        boolean zIsBundled = this.mParent.getEntryAdapter().isBundled();
        if (sbn != null && sbn.getNotification().getBridgedNotificationMetadata() != null) {
            Context context = this.mContext;
            this.mInfoItem = new NotificationMenuItem(context, context.getResources().getString(R.string.notification_menu_gear_description), (BridgedNotificationInfo) LayoutInflater.from(context).inflate(R.layout.notification_bridged_info, (ViewGroup) null, false), -1);
        } else if (peopleNotificationType == 1) {
            this.mInfoItem = createPartialConversationItem(this.mContext);
        } else if (peopleNotificationType >= 2) {
            this.mInfoItem = createConversationItem(this.mContext);
        } else if (sbn != null && sbn.getNotification().isPromotedOngoing()) {
            Context context2 = this.mContext;
            this.mInfoItem = new NotificationMenuItem(context2, context2.getResources().getString(R.string.notification_menu_gear_description), (PromotedNotificationInfo) LayoutInflater.from(context2).inflate(R.layout.promoted_notification_info, (ViewGroup) null, false), -1);
        } else if (zIsBundled) {
            Context context3 = this.mContext;
            this.mInfoItem = new NotificationMenuItem(context3, context3.getResources().getString(R.string.notification_menu_gear_description), (BundledNotificationInfo) LayoutInflater.from(context3).inflate(R.layout.bundled_notification_info, (ViewGroup) null, false), -1);
        } else {
            boolean z2 = this.mParent.mIsBundle;
            Context context4 = this.mContext;
            if (z2) {
                BundleHeaderGutsContent bundleHeaderGutsContent = new BundleHeaderGutsContent(context4);
                initializeBundleHeaderGutsContent(bundleHeaderGutsContent);
                this.mInfoItem = new NotificationMenuItem(this.mContext, this.mContext.getResources().getString(R.string.notification_menu_gear_description), bundleHeaderGutsContent, -1);
            } else {
                this.mInfoItem = createInfoItem(context4);
            }
        }
        if (zIsShowNotificationSnooze) {
            this.mRightMenuItems.add(this.mSnoozeItem);
        }
        this.mRightMenuItems.add(this.mInfoItem);
        this.mParent.getEntryAdapter().isPromotedOngoing();
        this.mNotificationMenuRowExt.createMenuViewsExt(z, this, this.mRightMenuItems, this.mContext, !this.mContext.getPackageName().equals(getParent().getEntry().getSbn().getPackageName()) || OsBinderCacheUtils.getCurrentUserId() == 0, canBeDismissed());
        this.mLeftMenuItems.addAll(this.mRightMenuItems);
        populateMenuViews();
        if (z) {
            resetState(false);
            return;
        }
        this.mIconsPlaced = false;
        setMenuLocation();
        if (this.mIsUserTouching) {
            return;
        }
        onSnapOpen();
    }

    @VisibleForTesting
    public float getDismissThreshold() {
        return this.mNotificationMenuRowExt.getDismissThreshold(this.mParent, this.mMenuContainer, this.mHorizSpaceForIcon);
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final NotificationMenuRowPlugin.MenuItem getLongpressMenuItem(Context context) {
        return this.mInfoItem;
    }

    @VisibleForTesting
    public float getMaximumSwipeDistance() {
        return this.mHorizSpaceForIcon * 0.2f;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final ArrayList getMenuItems(Context context) {
        return this.mOnLeft ? this.mLeftMenuItems : this.mRightMenuItems;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public int getMenuSnapTarget() {
        boolean zIsMenuOnLeft = isMenuOnLeft();
        int spaceForMenu = getSpaceForMenu();
        return zIsMenuOnLeft ? spaceForMenu : -spaceForMenu;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public View getMenuView() {
        return this.mMenuContainer;
    }

    @VisibleForTesting
    public float getMinimumSwipeDistance() {
        return this.mHorizSpaceForIcon * (getParent().canViewBeDismissed() ? 0.25f : 0.15f);
    }

    @VisibleForTesting
    public ExpandableNotificationRow getParent() {
        return this.mParent;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public Point getRevealAnimationOrigin() {
        View menuView = this.mInfoItem.getMenuView();
        int width = (menuView.getWidth() / 2) + menuView.getPaddingLeft() + menuView.getLeft();
        int height = (menuView.getHeight() / 2) + menuView.getPaddingTop() + menuView.getTop();
        return isMenuOnLeft() ? new Point(width, height) : new Point(this.mParent.getRight() - width, height);
    }

    @VisibleForTesting
    public float getSnapBackThreshold() {
        return getSpaceForMenu() - getMaximumSwipeDistance();
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final NotificationMenuRowPlugin.MenuItem getSnoozeMenuItem(Context context) {
        return this.mSnoozeItem;
    }

    @VisibleForTesting
    public int getSpaceForMenu() {
        return this.mNotificationMenuRowExt.getSpaceForMenu(this.mMenuContainer, this.mHorizSpaceForIcon);
    }

    @VisibleForTesting
    public float getTranslation() {
        return this.mTranslation;
    }

    @VisibleForTesting
    public void initializeBundleHeaderGutsContent(BundleHeaderGutsContent bundleHeaderGutsContent) {
        NotificationMenuRow$$ExternalSyntheticLambda0 notificationMenuRow$$ExternalSyntheticLambda0 = new NotificationMenuRow$$ExternalSyntheticLambda0();
        notificationMenuRow$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        NotificationMenuRow$$ExternalSyntheticLambda1 notificationMenuRow$$ExternalSyntheticLambda1 = new NotificationMenuRow$$ExternalSyntheticLambda1();
        notificationMenuRow$$ExternalSyntheticLambda1.f$0 = this;
        notificationMenuRow$$ExternalSyntheticLambda1.f$1 = bundleHeaderGutsContent;
        VarHandle.storeStoreFence();
        NotificationMenuRow$$ExternalSyntheticLambda2 notificationMenuRow$$ExternalSyntheticLambda2 = new NotificationMenuRow$$ExternalSyntheticLambda2();
        notificationMenuRow$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        bundleHeaderGutsContent.bindNotification(this.mParent, notificationMenuRow$$ExternalSyntheticLambda0, notificationMenuRow$$ExternalSyntheticLambda1, notificationMenuRow$$ExternalSyntheticLambda2);
    }

    @VisibleForTesting
    public boolean isDismissing() {
        return this.mDismissing;
    }

    @VisibleForTesting
    public boolean isMenuOnLeft() {
        return this.mOnLeft;
    }

    @VisibleForTesting
    public boolean isMenuSnapped() {
        return this.mMenuSnapped;
    }

    @VisibleForTesting
    public boolean isMenuSnappedOnLeft() {
        return this.mMenuSnappedOnLeft;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean isMenuVisible() {
        return this.mAlpha > 0.0f;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean isSnappedAndOnSameSide() {
        return isMenuSnapped() && isMenuVisible() && isMenuSnappedOnLeft() == isMenuOnLeft();
    }

    @VisibleForTesting
    public boolean isSnapping() {
        return this.mSnapping;
    }

    @VisibleForTesting
    public boolean isSnappingToDismiss() {
        return this.mSnappingToDismiss;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean isSwipedEnoughToShowMenu() {
        float minimumSwipeDistance = getMinimumSwipeDistance();
        float translation = getTranslation();
        if (isMenuVisible()) {
            return isMenuOnLeft() ? translation > minimumSwipeDistance : translation < (-minimumSwipeDistance);
        }
        return false;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean isTowardsMenu(float f) {
        if (!isMenuVisible()) {
            return false;
        }
        if (!isMenuOnLeft() || f > 0.0f) {
            return !isMenuOnLeft() && f >= 0.0f;
        }
        return true;
    }

    @VisibleForTesting
    public boolean isUserTouching() {
        return this.mIsUserTouching;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean isWithinSnapMenuThreshold() {
        if (getSpaceForMenu() == 0) {
            return false;
        }
        float translation = getTranslation();
        float snapBackThreshold = getSnapBackThreshold();
        float dismissThreshold = getDismissThreshold();
        return isMenuOnLeft() ? translation > snapBackThreshold && translation < dismissThreshold : translation < (-snapBackThreshold) && translation > (-dismissThreshold);
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final NotificationMenuRowPlugin.MenuItem menuItemToExposeOnSnap() {
        return null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.mMenuListener == null) {
            return;
        }
        view.getLocationOnScreen(this.mIconLocation);
        this.mParent.getLocationOnScreen(this.mParentLocation);
        int i = this.mHorizSpaceForIcon / 2;
        int height = view.getHeight() / 2;
        int[] iArr = this.mIconLocation;
        int i2 = iArr[0];
        int[] iArr2 = this.mParentLocation;
        int i3 = (i2 - iArr2[0]) + i;
        int i4 = (iArr[1] - iArr2[1]) + height;
        if (((ArrayMap) this.mMenuItemsByView).containsKey(view)) {
            this.mMenuListener.onMenuClicked(this.mParent, i3, i4, (NotificationMenuRowPlugin.MenuItem) ((ArrayMap) this.mMenuItemsByView).get(view));
        }
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onConfigurationChanged() {
        this.mParent.setLayoutListener(this);
        ((NotificationMenuRowExtImpl) this.mNotificationMenuRowExt).onConfigChange();
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onDismiss() {
        cancelDrag();
        this.mMenuSnapped = false;
        this.mDismissing = true;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onNotificationUpdated() {
        if (this.mMenuContainer == null) {
            return;
        }
        if (!isMenuVisible() || this.mMenuContainer.getChildCount() == 0) {
            createMenuViews(!isMenuVisible());
        }
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onParentHeightUpdate() {
        FrameLayout frameLayout;
        if (this.mParent != null) {
            if ((this.mLeftMenuItems.isEmpty() && this.mRightMenuItems.isEmpty()) || (frameLayout = this.mMenuContainer) == null) {
                return;
            }
            this.mNotificationMenuRowExt.onParentHeightUpdate(this.mParent, frameLayout);
        }
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onParentTranslationUpdate(float f) throws Resources.NotFoundException {
        this.mTranslation = f;
        boolean zIsPinnedHeadsUp = NotificationStackScrollLayout.isPinnedHeadsUp(getParent());
        boolean zIsHeadsUpAnimatingAway = this.mNotificationMenuRowExt.isHeadsUpAnimatingAway(getParent());
        float width = 1.0f;
        if (!zIsPinnedHeadsUp && !zIsHeadsUpAnimatingAway && !this.mParent.areGutsExposed() && !this.mParent.showingPulsing()) {
            setMenuLocation();
            this.mNotificationMenuRowExt.setMenuChildrenTranslation(f, getDismissThreshold(), this.mMenuContainer, getParent(), this.mMenuItemsByView, this.mHorizSpaceForIcon);
            if (f == 0.0f) {
                setMenuAlpha(0.0f);
                return;
            } else {
                if (this.mNotificationMenuRowExt.isSwipeToEnd(f, this) || isMenuVisible() || f == 0.0f) {
                    return;
                }
                setMenuAlpha(1.0f);
                return;
            }
        }
        if (this.mAnimating || !this.mMenuFadedIn) {
            if (f == 0.0f) {
                setMenuAlpha(0.0f);
                return;
            }
            return;
        }
        float width2 = this.mParent.getWidth() * 0.3f;
        float fAbs = Math.abs(f);
        if (fAbs == 0.0f) {
            width = 0.0f;
        } else if (fAbs > width2) {
            width = 1.0f - ((fAbs - width2) / (this.mParent.getWidth() - width2));
        }
        setMenuAlpha(width);
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onSnapClosed() {
        cancelDrag();
        this.mMenuSnapped = false;
        this.mSnapping = true;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onSnapOpen() {
        ExpandableNotificationRow expandableNotificationRow;
        this.mMenuSnapped = true;
        this.mMenuSnappedOnLeft = isMenuOnLeft();
        if (this.mAlpha == 0.0f && (expandableNotificationRow = this.mParent) != null) {
            expandableNotificationRow.getWidth();
            this.mNotificationMenuRowExt.getClass();
        }
        NotificationMenuRowPlugin.OnMenuEventListener onMenuEventListener = this.mMenuListener;
        if (onMenuEventListener != null) {
            onMenuEventListener.onMenuShown(getParent());
        }
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onTouchEnd() {
        this.mIsUserTouching = false;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onTouchMove(float f) throws Resources.NotFoundException {
        this.mSnapping = false;
        if (!isTowardsMenu(f)) {
            float f2 = this.mTranslation;
            int i = this.mIconPadding;
            boolean z = f2 > ((float) i);
            boolean z2 = f2 < ((float) (-i));
            if ((isMenuOnLeft() && z2) || (!isMenuOnLeft() && z)) {
                this.mMenuSnapped = false;
                if (this.mHandler.hasCallbacks(null)) {
                    setMenuAlpha(0.0f);
                    setMenuLocation();
                }
            }
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion() || !this.mNotificationMenuRowExt.isSwipeToEnd(f, this)) {
            if (this.mShouldShowMenu && !NotificationStackScrollLayout.isPinnedHeadsUp(getParent()) && !this.mNotificationMenuRowExt.isHeadsUpAnimatingAway(getParent())) {
                this.mNotificationMenuRowExt.getClass();
            }
            if (canBeDismissed()) {
                float dismissThreshold = getDismissThreshold();
                boolean z3 = f < (-dismissThreshold) || f > dismissThreshold;
                if (this.mSnappingToDismiss != z3) {
                    getMenuView().performHapticFeedback(4);
                }
                this.mSnappingToDismiss = z3;
            }
        }
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onTouchStart() {
        beginDrag();
        this.mSnappingToDismiss = false;
    }

    public final void populateMenuViews() {
        FrameLayout frameLayout = this.mMenuContainer;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            ((ArrayMap) this.mMenuItemsByView).clear();
        } else {
            FrameLayout frameLayout2 = new FrameLayout(this.mContext);
            this.mMenuContainer = frameLayout2;
            frameLayout2.setClipChildren(false);
        }
        if (((NotificationMenuRowExtImpl) this.mNotificationMenuRowExt).getNewFlowHideShelf(Settings.Global.getInt(this.mContext.getContentResolver(), "show_new_notif_dismiss", 1))) {
            return;
        }
        ArrayList arrayList = this.mOnLeft ? this.mLeftMenuItems : this.mRightMenuItems;
        for (int i = 0; i < arrayList.size(); i++) {
            NotificationMenuRowPlugin.MenuItem menuItem = (NotificationMenuRowPlugin.MenuItem) arrayList.get(i);
            FrameLayout frameLayout3 = this.mMenuContainer;
            View menuView = menuItem.getMenuView();
            if (menuView != null) {
                menuView.setAlpha(this.mAlpha);
                frameLayout3.addView(menuView);
                menuView.setOnClickListener(this);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) menuView.getLayoutParams();
                Size iconSize = this.mNotificationMenuRowExt.getIconSize(this.mHorizSpaceForIcon);
                layoutParams.width = iconSize.getWidth();
                layoutParams.height = iconSize.getHeight();
                menuView.setLayoutParams(layoutParams);
                this.mNotificationMenuRowExt.setMenuViewBackground(menuItem);
            }
            ((ArrayMap) this.mMenuItemsByView).put(menuView, menuItem);
        }
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void resetMenu() {
        resetState(true);
    }

    public final void resetState(boolean z) {
        setMenuAlpha(0.0f);
        this.mIconsPlaced = false;
        this.mMenuFadedIn = false;
        this.mAnimating = false;
        this.mSnapping = false;
        this.mDismissing = false;
        this.mMenuSnapped = false;
        setMenuLocation();
        FrameLayout frameLayout = this.mMenuContainer;
        if (frameLayout != null) {
            this.mNotificationMenuRowExt.resetState(frameLayout, this.mMenuItemsByView);
        }
        NotificationMenuRowPlugin.OnMenuEventListener onMenuEventListener = this.mMenuListener;
        if (onMenuEventListener == null || !z) {
            return;
        }
        onMenuEventListener.onMenuReset(this.mParent);
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public void setAppName(String str) {
        if (str == null) {
            return;
        }
        ArrayList arrayList = this.mLeftMenuItems;
        this.mContext.getResources();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((NotificationMenuRowPlugin.MenuItem) arrayList.get(i)).setAppName(str);
        }
        ArrayList arrayList2 = this.mRightMenuItems;
        this.mContext.getResources();
        int size2 = arrayList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((NotificationMenuRowPlugin.MenuItem) arrayList2.get(i2)).setAppName(str);
        }
    }

    @VisibleForTesting
    public void setMenuAlpha(float f) throws Resources.NotFoundException {
        this.mAlpha = f;
        FrameLayout frameLayout = this.mMenuContainer;
        if (frameLayout == null) {
            return;
        }
        if (f == 0.0f) {
            this.mMenuFadedIn = false;
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        int childCount = this.mMenuContainer.getChildCount();
        for (int i = 0; i < childCount; i++) {
            this.mMenuContainer.getChildAt(i).setAlpha(this.mAlpha);
        }
        ((NotificationMenuRowExtImpl) this.mNotificationMenuRowExt).updateMenuBlur();
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public void setMenuClickListener(NotificationMenuRowPlugin.OnMenuEventListener onMenuEventListener) {
        this.mMenuListener = onMenuEventListener;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public void setMenuItems(ArrayList<NotificationMenuRowPlugin.MenuItem> arrayList) {
    }

    public final void setMenuLocation() {
        FrameLayout frameLayout;
        boolean showOnLeft = this.mNotificationMenuRowExt.getShowOnLeft(this.mParent, this.mTranslation);
        if ((this.mIconsPlaced && showOnLeft == isMenuOnLeft()) || isSnapping() || (frameLayout = this.mMenuContainer) == null || !frameLayout.isAttachedToWindow()) {
            return;
        }
        boolean z = this.mOnLeft;
        this.mOnLeft = showOnLeft;
        if (z != showOnLeft) {
            populateMenuViews();
        }
        int childCount = this.mMenuContainer.getChildCount();
        if (childCount > 1) {
            View childAt = this.mMenuContainer.getChildAt(0);
            childAt.setElevation(childAt.getElevation() + 1.0f);
            childAt.setOutlineSpotShadowColor(0);
            childAt.setOutlineAmbientShadowColor(0);
        }
        for (int i = 0; i < childCount; i++) {
            View childAt2 = this.mMenuContainer.getChildAt(i);
            NotificationMenuRowExt notificationMenuRowExt = this.mNotificationMenuRowExt;
            this.mParent.getWidth();
            float fCalLeftOffset = ((NotificationMenuRowExtImpl) notificationMenuRowExt).calLeftOffset(i);
            float fCalRightOffset = ((NotificationMenuRowExtImpl) this.mNotificationMenuRowExt).calRightOffset(this.mParent.getWidth(), i);
            if (!showOnLeft) {
                fCalLeftOffset = fCalRightOffset;
            }
            childAt2.setX(fCalLeftOffset);
        }
        this.mIconsPlaced = true;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean shouldShowGutsOnSnapOpen() {
        return false;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean shouldShowMenu() {
        return this.mShouldShowMenu;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean shouldSnapBack() {
        float translation = getTranslation();
        float snapBackThreshold = getSnapBackThreshold();
        return isMenuOnLeft() ? translation < snapBackThreshold : translation > (-snapBackThreshold);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotificationMenuItem implements NotificationMenuRowPlugin.MenuItem {
        public final String mContentDescription;
        public final NotificationGuts.GutsContent mGutsContent;
        public final View mMenuView;
        public final Resources mResources;

        public NotificationMenuItem(Context context, String str, NotificationGuts.GutsContent gutsContent, int i) throws Resources.NotFoundException {
            Resources resources = context.getResources();
            this.mResources = resources;
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_menu_icon_padding);
            int color = resources.getColor(R.color.notification_gear_color);
            if (i >= 0) {
                AlphaOptimizedImageView alphaOptimizedImageView = new AlphaOptimizedImageView(context);
                alphaOptimizedImageView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                alphaOptimizedImageView.setImageDrawable(context.getResources().getDrawable(i));
                alphaOptimizedImageView.setColorFilter(color);
                alphaOptimizedImageView.setAlpha(1.0f);
                this.mMenuView = alphaOptimizedImageView;
            }
            this.mContentDescription = str;
            this.mGutsContent = gutsContent;
        }

        @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.MenuItem
        public String getContentDescription() {
            return this.mContentDescription;
        }

        @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.MenuItem
        @Nullable
        public View getMenuView() {
            return this.mMenuView;
        }

        @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.MenuItem
        public void setAppName(String str) {
            String str2 = String.format(this.mResources.getString(R.string.notification_menu_accessibility), str, getContentDescription());
            View menuView = getMenuView();
            if (menuView != null) {
                menuView.setContentDescription(str2);
            }
        }

        @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.MenuItem
        public NotificationGuts.GutsContent getGutsContent() {
            return this.mGutsContent;
        }

        public NotificationMenuItem(Context context, String str, OplusGutsContent oplusGutsContent, View view) {
            this.mResources = context.getResources();
            this.mMenuView = view;
            this.mContentDescription = str;
            this.mGutsContent = oplusGutsContent;
        }
    }
}
