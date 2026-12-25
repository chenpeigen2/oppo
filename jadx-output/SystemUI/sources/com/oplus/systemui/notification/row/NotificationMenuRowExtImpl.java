package com.oplus.systemui.notification.row;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.Size;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.math.MathUtils;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.NotificationMenuRow;
import com.android.systemui.statusbar.notification.row.NotificationMenuRowExt;
import com.android.systemui.statusbar.notification.row.NotificationSnooze;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.oplus.posteffect.drawable.MetaBallBlurDrawable;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.navigationbar.gesture.VibrationHelper;
import com.oplus.systemui.notification.blur.NotificationPlatFormBlurParamsManager;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.color.MaterialColorManager;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.notification.row.swipe.OplusSwipeHelperExImpl;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomMenuRow;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.MaskBlurDrawable;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.feature.FlavorZeroFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationMenuRowExtImpl implements NotificationMenuRowExt {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationMenuRowExtImpl";
    private final Lazy animatorDismiss$delegate;
    private final Context context;
    private NotificationMenuRowPlugin.MenuItem deleteItem;
    private final Lazy materialColorManager$delegate;
    private final Lazy menuItemAnimator$delegate;
    private NotificationMenuRowPlugin menuRow;
    private final NotificationMenuRowItemViewParam menuRowItemViewParam;
    private NotificationMenuRowMetaBallController metaBallController;
    private final Lazy notificationMaterialColorEx$delegate;
    private ArrayList<NotificationMenuRowPlugin.MenuItem> rightMenuItems;
    private NotificationMenuRowPlugin.MenuItem settingsItem;
    public boolean showingDelete;
    private final Lazy statusBarStateController$delegate;
    private final Lazy viewBlurManager$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$I3D9B6-zCD7LTQHUjUZGE8MFE78, reason: not valid java name */
    public static NotificationMenuRowItemAnimator m10329$r8$lambda$I3D9B6zCD7LTQHUjUZGE8MFE78(NotificationMenuRowExtImpl notificationMenuRowExtImpl) {
        NotificationMenuRowExtImpl$menuItemAnimator$2$1 notificationMenuRowExtImpl$menuItemAnimator$2$1 = new NotificationMenuRowExtImpl$menuItemAnimator$2$1();
        notificationMenuRowExtImpl$menuItemAnimator$2$1.this$0 = notificationMenuRowExtImpl;
        VarHandle.storeStoreFence();
        return new NotificationMenuRowItemAnimator(notificationMenuRowExtImpl$menuItemAnimator$2$1, notificationMenuRowExtImpl.context);
    }

    public static Integer $r8$lambda$KqCT7kLcfL0yEcvFRG2yvWgMtas(NotificationMenuRowExtImpl notificationMenuRowExtImpl) {
        ExpandableView menuRowParent = notificationMenuRowExtImpl.getMenuRowParent();
        if (menuRowParent == null) {
            return null;
        }
        int actualHeight = (menuRowParent.getActualHeight() - menuRowParent.getClipBottomAmount()) - menuRowParent.getClipTopAmount();
        if (actualHeight < 0) {
            actualHeight = 0;
        }
        return Integer.valueOf(actualHeight);
    }

    public NotificationMenuRowExtImpl(Context context) {
        this.context = context;
        final int i = 0;
        NotificationMenuRowExtImpl$$ExternalSyntheticLambda1 notificationMenuRowExtImpl$$ExternalSyntheticLambda1 = new NotificationMenuRowExtImpl$$ExternalSyntheticLambda1(i);
        notificationMenuRowExtImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.menuRowItemViewParam = new NotificationMenuRowItemViewParam(context, notificationMenuRowExtImpl$$ExternalSyntheticLambda1);
        this.statusBarStateController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.notification.row.NotificationMenuRowExtImpl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return (StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class);
                    case 1:
                        return (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
                    case 2:
                        return (MaterialColorManager) DependencyEx.sDependency.getDependency(MaterialColorManager.class);
                    case 3:
                        return (NotificationMaterialColorEx) DependencyEx.sDependency.getDependency(NotificationMaterialColorEx.class);
                    default:
                        return new NotificationMenuRowItemAnimatorDismiss();
                }
            }
        });
        final int i2 = 1;
        this.viewBlurManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.notification.row.NotificationMenuRowExtImpl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return (StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class);
                    case 1:
                        return (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
                    case 2:
                        return (MaterialColorManager) DependencyEx.sDependency.getDependency(MaterialColorManager.class);
                    case 3:
                        return (NotificationMaterialColorEx) DependencyEx.sDependency.getDependency(NotificationMaterialColorEx.class);
                    default:
                        return new NotificationMenuRowItemAnimatorDismiss();
                }
            }
        });
        final int i3 = 2;
        this.materialColorManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.notification.row.NotificationMenuRowExtImpl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return (StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class);
                    case 1:
                        return (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
                    case 2:
                        return (MaterialColorManager) DependencyEx.sDependency.getDependency(MaterialColorManager.class);
                    case 3:
                        return (NotificationMaterialColorEx) DependencyEx.sDependency.getDependency(NotificationMaterialColorEx.class);
                    default:
                        return new NotificationMenuRowItemAnimatorDismiss();
                }
            }
        });
        final int i4 = 3;
        this.notificationMaterialColorEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.notification.row.NotificationMenuRowExtImpl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return (StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class);
                    case 1:
                        return (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
                    case 2:
                        return (MaterialColorManager) DependencyEx.sDependency.getDependency(MaterialColorManager.class);
                    case 3:
                        return (NotificationMaterialColorEx) DependencyEx.sDependency.getDependency(NotificationMaterialColorEx.class);
                    default:
                        return new NotificationMenuRowItemAnimatorDismiss();
                }
            }
        });
        NotificationMenuRowExtImpl$$ExternalSyntheticLambda1 notificationMenuRowExtImpl$$ExternalSyntheticLambda12 = new NotificationMenuRowExtImpl$$ExternalSyntheticLambda1(i2);
        notificationMenuRowExtImpl$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.menuItemAnimator$delegate = LazyKt__LazyJVMKt.lazy(notificationMenuRowExtImpl$$ExternalSyntheticLambda12);
        final int i5 = 4;
        this.animatorDismiss$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.notification.row.NotificationMenuRowExtImpl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        return (StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class);
                    case 1:
                        return (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
                    case 2:
                        return (MaterialColorManager) DependencyEx.sDependency.getDependency(MaterialColorManager.class);
                    case 3:
                        return (NotificationMaterialColorEx) DependencyEx.sDependency.getDependency(NotificationMaterialColorEx.class);
                    default:
                        return new NotificationMenuRowItemAnimatorDismiss();
                }
            }
        });
    }

    private final NotificationMenuRowItemAnimatorDismiss getAnimatorDismiss() {
        return (NotificationMenuRowItemAnimatorDismiss) this.animatorDismiss$delegate.getValue();
    }

    private final MaterialColorManager getMaterialColorManager() {
        return (MaterialColorManager) this.materialColorManager$delegate.getValue();
    }

    private final NotificationMenuRowItemAnimator getMenuItemAnimator() {
        return (NotificationMenuRowItemAnimator) this.menuItemAnimator$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExpandableView getMenuRowParent() {
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.menuRow;
        if (notificationMenuRowPlugin instanceof NotificationMenuRow) {
            return ((NotificationMenuRow) notificationMenuRowPlugin).getParent();
        }
        if (notificationMenuRowPlugin instanceof OplusCustomMenuRow) {
            return ((OplusCustomMenuRow) notificationMenuRowPlugin).getParent();
        }
        return null;
    }

    private final NotificationMenuRow getMenuRowParentAsNotificationMenuRow() {
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.menuRow;
        if (notificationMenuRowPlugin instanceof NotificationMenuRow) {
            return (NotificationMenuRow) notificationMenuRowPlugin;
        }
        return null;
    }

    private final NotificationMaterialColorEx getNotificationMaterialColorEx() {
        return (NotificationMaterialColorEx) this.notificationMaterialColorEx$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSHorizMarginForIcon() {
        return this.menuRowItemViewParam.getIconMargin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSHorizMarginForIconExtra() {
        return this.menuRowItemViewParam.getIconMarginExtra();
    }

    private final Size getSIconSize() {
        return this.menuRowItemViewParam.getIconSize(false);
    }

    private final StatusBarStateController getStatusBarStateController() {
        return (StatusBarStateController) this.statusBarStateController$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewBlurManager getViewBlurManager() {
        return (ViewBlurManager) this.viewBlurManager$delegate.getValue();
    }

    public final int calLeftOffset(int i) {
        return ((getSIconSize().getWidth() + getSHorizMarginForIcon()) * i) + getSHorizMarginForIconExtra();
    }

    public final int calRightOffset(int i, int i2) {
        return ((i - ((i2 + 1) * getSIconSize().getWidth())) - (getSHorizMarginForIcon() * i2)) - getSHorizMarginForIconExtra();
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public NotificationMenuRow.NotificationMenuItem createConversationItemExt(Context context) {
        if (!FlavorZeroFeatureOption.isFlavorZeroDevice()) {
            FlavorTwoFeatureOption.INSTANCE.getClass();
            if (!FlavorTwoFeatureOption.isFlavorTwoDeviceCN()) {
                FlavorOneFeatureOption.INSTANCE.getClass();
                if (!FlavorOneFeatureOption.isFlavorOneDevice() && !FlavorZeroFeatureOption.isFlavorZeroLightOsDevice() && !FlavorTwoFeatureOption.isFlavorTwoDeviceExp()) {
                    return null;
                }
            }
        }
        return NotificationMenuRowItemCreator.createOplusItem(context, R.string.notification_menu_gear_description, -1, -1, 2);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public NotificationMenuRow.NotificationMenuItem createInfoItem(Context context) {
        if (!FlavorZeroFeatureOption.isFlavorZeroDevice()) {
            FlavorTwoFeatureOption.INSTANCE.getClass();
            if (!FlavorTwoFeatureOption.isFlavorTwoDeviceCN()) {
                FlavorOneFeatureOption.INSTANCE.getClass();
                if (!FlavorOneFeatureOption.isFlavorOneDevice() && !FlavorZeroFeatureOption.isFlavorZeroLightOsDevice() && !FlavorTwoFeatureOption.isFlavorTwoDeviceExp()) {
                    return null;
                }
            }
        }
        return NotificationMenuRowItemCreator.createOplusItem(context, R.string.notification_menu_gear_description, -1, -1, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f9  */
    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void createMenuViewsExt(boolean r2, com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin r3, java.util.ArrayList<com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.MenuItem> r4, android.content.Context r5, boolean r6, boolean r7) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.NotificationMenuRowExtImpl.createMenuViewsExt(boolean, com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin, java.util.ArrayList, android.content.Context, boolean, boolean):void");
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public float getDismissThreshold(View view, ViewGroup viewGroup, int i) {
        if (view == null) {
            return 0.0f;
        }
        float width = view.getWidth();
        return MathUtils.clamp(((OplusSwipeHelperExImpl) ((OplusSwipeHelperEx) DependencyEx.sDependency.getDependency(OplusSwipeHelperEx.class))).getSwipeFarEnoughFraction(width) * width, (0.1f * width) + getSpaceForMenu(viewGroup, i), width);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public Size getIconSize(int i) {
        return getSIconSize();
    }

    public final Drawable getMenuItemBackground(Resources resources, View view) throws Resources.NotFoundException {
        Drawable drawable = resources.getDrawable(R.drawable.notif_menu_icon_background, this.context.getTheme());
        if (!SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
            ScrimControllerEx.Companion.getClass();
            if (!ScrimControllerEx.isThirdTheme) {
                if (ScrimUtil.isBAnimLevel(false) || (ScrimUtil.isBPAnimLevel(false) && getViewBlurManager().isKeyguardMaterialColorState())) {
                    int currentButtonMaterialColor = getMaterialColorManager().getCurrentButtonMaterialColor();
                    if (currentButtonMaterialColor != 0) {
                        drawable.setTint(currentButtonMaterialColor);
                    }
                    drawable.getClass();
                    return drawable;
                }
                drawable.getClass();
                ViewBlurProxy viewBlurProxyRequireBlurProxyForView = getViewBlurManager().requireBlurProxyForView(view, ViewBlurManager.CardType.MENU);
                viewBlurProxyRequireBlurProxyForView.setBlurType(ScrimUtil.isBPAnimLevel(false) ? ViewBlurProxy.BlurType.BlurTypeBlendWallpaper.INSTANCE : GaussBlurUtils.isGaussBlurDisabled() ? ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE : ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE);
                if (Intrinsics.areEqual(viewBlurProxyRequireBlurProxyForView.getBlurType(), ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE)) {
                    NotificationPlatFormBlurParamsManager notificationPlatFormBlurParamsManager = NotificationPlatFormBlurParamsManager.INSTANCE;
                    notificationPlatFormBlurParamsManager.updateGradientStrokeLineParamsForNotificationSize(this.context, viewBlurProxyRequireBlurProxyForView.getBlurConfig().getGradientStrokeLineParam(), view.getWidth(), view.getHeight(), (NotificationBlurMode) getNotificationMaterialColorEx().getBlurMode().getValue());
                    notificationPlatFormBlurParamsManager.updateInnerShadowParamsForNotificationSize(this.context, viewBlurProxyRequireBlurProxyForView.getBlurConfig().getInnerShadowParams(), view.getWidth(), view.getHeight(), (NotificationBlurMode) getNotificationMaterialColorEx().getBlurMode().getValue());
                }
                viewBlurProxyRequireBlurProxyForView.applyBlurConfig();
                return new MaskBlurDrawable(viewBlurProxyRequireBlurProxyForView, drawable, 0);
            }
        }
        drawable.setTintList(null);
        return drawable;
    }

    public final boolean getNewFlowHideShelf(int i) {
        return i == 1 ? this.context.getResources().getBoolean(R.bool.flag_notif_updates) : i == -1;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public boolean getShowOnLeft(View view, float f) {
        return view != null && view.getLayoutDirection() == 1;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public int getSpaceForMenu(ViewGroup viewGroup, int i) {
        if (viewGroup == null || viewGroup.getChildCount() == 0) {
            return 0;
        }
        return (viewGroup.getChildCount() * (getSIconSize().getWidth() + getSHorizMarginForIcon())) + getSHorizMarginForIconExtra();
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public NotificationSnooze inflaterNotificationSnooze(Context context) {
        return (NotificationSnooze) LayoutInflater.from(context).inflate(R.layout.notification_snooze, (ViewGroup) null, false);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public boolean isHeadsUpAnimatingAway(ExpandableNotificationRow expandableNotificationRow) {
        if (expandableNotificationRow != null) {
            return expandableNotificationRow.mHeadsupDisappearRunning;
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public boolean isParentSnapped(ExpandableNotificationRow expandableNotificationRow) {
        return (expandableNotificationRow != null ? expandableNotificationRow.getTranslation() : 0.0f) < 0.0f;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public /* bridge */ /* synthetic */ boolean isShowNotificationSnooze(NotificationMenuRow notificationMenuRow) {
        return super.isShowNotificationSnooze(notificationMenuRow);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public boolean isSingleLineType(ExpandableNotificationRow expandableNotificationRow) {
        NotificationContentView privateLayout = expandableNotificationRow.getPrivateLayout();
        return privateLayout != null && privateLayout.getVisibleType() == 3;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public boolean isSwipeToEnd(float f, NotificationMenuRowPlugin notificationMenuRowPlugin) {
        View menuView = notificationMenuRowPlugin.getMenuView();
        if (menuView != null) {
            return NotificationMenuRowItemCreator.isSwipeToEnd(f, menuView);
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public boolean isSysUIHighPriority(boolean z, NotificationMenuRow notificationMenuRow, NotificationEntry notificationEntry) {
        OplusNotificationEntryEx ex;
        if (notificationEntry == null || (ex = notificationEntry.getEx()) == null || !((OplusNotificationEntryExImpl) ex).isSysUIHighPriority) {
            return false;
        }
        notificationMenuRow.populateMenuViews();
        if (z) {
            notificationMenuRow.resetState(false);
            return true;
        }
        notificationMenuRow.mIconsPlaced = false;
        notificationMenuRow.setMenuLocation();
        if (!notificationMenuRow.mIsUserTouching) {
            notificationMenuRow.onSnapOpen();
        }
        return true;
    }

    public final void onConfigChange() {
        ExpandableView menuRowParent = getMenuRowParent();
        if (menuRowParent != null) {
            if (!menuRowParent.isLaidOut() || menuRowParent.isLayoutRequested()) {
                NotificationMenuRowExtImpl$onConfigChange$$inlined$doOnLayout$1 notificationMenuRowExtImpl$onConfigChange$$inlined$doOnLayout$1 = new NotificationMenuRowExtImpl$onConfigChange$$inlined$doOnLayout$1();
                notificationMenuRowExtImpl$onConfigChange$$inlined$doOnLayout$1.this$0 = this;
                VarHandle.storeStoreFence();
                menuRowParent.addOnLayoutChangeListener(notificationMenuRowExtImpl$onConfigChange$$inlined$doOnLayout$1);
            } else {
                NotificationMenuRowMetaBallController notificationMenuRowMetaBallController = this.metaBallController;
                if (notificationMenuRowMetaBallController != null) {
                    notificationMenuRowMetaBallController.updateMetaBallPosition(notificationMenuRowMetaBallController.getLastTranslationX());
                }
            }
        }
        NotificationMenuRowItemAnimator menuItemAnimator = getMenuItemAnimator();
        if (menuItemAnimator != null) {
            menuItemAnimator.onConfigChange();
        }
    }

    public final void onDismissRow() {
        View menuView;
        NotificationMenuRowPlugin.MenuItem menuItem;
        View menuView2;
        NotificationMenuRowPlugin.MenuItem menuItem2 = this.deleteItem;
        if (menuItem2 == null || (menuView = menuItem2.getMenuView()) == null || (menuItem = this.settingsItem) == null || (menuView2 = menuItem.getMenuView()) == null) {
            return;
        }
        NotificationMenuRowItemAnimator menuItemAnimator = getMenuItemAnimator();
        if (menuItemAnimator != null) {
            menuItemAnimator.setDismiss();
        }
        getAnimatorDismiss().startDismissRowAnimator(menuView, menuView2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public void onParentHeightUpdate(ExpandableView expandableView, ViewGroup viewGroup) throws Resources.NotFoundException {
        super.onParentHeightUpdate(expandableView, viewGroup);
        int actualHeight = (expandableView.getActualHeight() - expandableView.getClipBottomAmount()) - expandableView.getClipTopAmount();
        if (actualHeight < 0) {
            actualHeight = 0;
        }
        Size iconSize = this.menuRowItemViewParam.getIconSize(true);
        float iconScale = this.menuRowItemViewParam.getIconScale();
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.menuRow;
        if (notificationMenuRowPlugin != null && notificationMenuRowPlugin.isMenuVisible()) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams.width != iconSize.getWidth() || layoutParams.height != iconSize.getHeight()) {
                    layoutParams.width = iconSize.getWidth();
                    layoutParams.height = iconSize.getHeight();
                    childAt.setLayoutParams(layoutParams);
                }
                IOplusMenuRowItemView iOplusMenuRowItemView = childAt instanceof IOplusMenuRowItemView ? (IOplusMenuRowItemView) childAt : null;
                if (iOplusMenuRowItemView != null) {
                    iOplusMenuRowItemView.updateScale(iconScale);
                }
            }
        }
        viewGroup.setTranslationY(actualHeight < expandableView.getResources().getDimensionPixelSize(R.dimen.notification_menu_icon_with_background_parent_standard_height) ? (actualHeight - iconSize.getHeight()) / 2.0f : expandableView.getResources().getDimensionPixelSize(R.dimen.notification_menu_icon_with_background_standard_height_diff));
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public void performHapticFeedback(View view) {
        VibrationHelper.getInstance(this.context).onPerformHapticFeedback();
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public void resetState(FrameLayout frameLayout, Map<View, ? extends NotificationMenuRowPlugin.MenuItem> map) {
        getMenuItemAnimator().reset();
        float iconScale = this.menuRowItemViewParam.getIconScale();
        NotificationMenuRowPlugin.MenuItem menuItem = this.settingsItem;
        KeyEvent.Callback menuView = menuItem != null ? menuItem.getMenuView() : null;
        IOplusMenuRowItemView iOplusMenuRowItemView = menuView instanceof IOplusMenuRowItemView ? (IOplusMenuRowItemView) menuView : null;
        if (iOplusMenuRowItemView != null) {
            iOplusMenuRowItemView.resetState();
            iOplusMenuRowItemView.updateScale(iconScale);
        }
        NotificationMenuRowPlugin.MenuItem menuItem2 = this.deleteItem;
        Object menuView2 = menuItem2 != null ? menuItem2.getMenuView() : null;
        IOplusMenuRowItemView iOplusMenuRowItemView2 = menuView2 instanceof IOplusMenuRowItemView ? (IOplusMenuRowItemView) menuView2 : null;
        if (iOplusMenuRowItemView2 != null) {
            iOplusMenuRowItemView2.resetState();
            iOplusMenuRowItemView2.updateScale(iconScale);
        }
        ExpandableView menuRowParent = getMenuRowParent();
        float translationX = menuRowParent != null ? menuRowParent.getTranslationX() : 0.0f;
        NotificationMenuRowMetaBallController notificationMenuRowMetaBallController = this.metaBallController;
        if (notificationMenuRowMetaBallController != null) {
            notificationMenuRowMetaBallController.updateMetaBallPosition(translationX);
        }
        NotificationMenuRowMetaBallController notificationMenuRowMetaBallController2 = this.metaBallController;
        if (notificationMenuRowMetaBallController2 != null) {
            notificationMenuRowMetaBallController2.clearAllMetaBalls();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public void setMenuChildrenTranslation(float f, float f2, ViewGroup viewGroup, View view, Map<View, ? extends NotificationMenuRowPlugin.MenuItem> map, int i) {
        float f3;
        Drawable blurDrawable;
        NotificationBackgroundViewExt ext;
        ViewBlurProxy viewBlurProxy;
        MetaBallBlurDrawable metaBallBlurDrawableTryGetMetaBallBlurDrawable;
        Drawable blurDrawable2;
        NotificationBackgroundViewExt ext2;
        ViewBlurProxy viewBlurProxy2;
        long j;
        OplusExpandableViewStateEx oplusExpandableViewStateEx;
        float childCount = (viewGroup.getChildCount() * (getSIconSize().getWidth() + getSHorizMarginForIcon())) + getSHorizMarginForIconExtra();
        getMenuItemAnimator().onParentTranslationUpdated(view, f, viewGroup, f2);
        ExpandableView expandableView = (ExpandableView) view;
        ExpandableViewState viewState = expandableView.getViewState();
        float notificationStackedProgress = (viewState == null || (oplusExpandableViewStateEx = viewState.mExpandableViewStateEx) == null) ? 0.0f : oplusExpandableViewStateEx.getNotificationStackedProgress();
        if (Math.abs(f) >= childCount || notificationStackedProgress != 0.0f) {
            f3 = 0.0f;
            long jCurrentTimeMillis = System.currentTimeMillis();
            NotificationMenuRowMetaBallController notificationMenuRowMetaBallController = this.metaBallController;
            if (notificationMenuRowMetaBallController != null) {
                notificationMenuRowMetaBallController.updateMetaBallPositionNoMeta(f);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > 70 && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationMenuRowMetaBall-->".concat("NotificationMenuRowExtImpl metaBall cost(noMeta) translation=" + f + " positionMs=" + jCurrentTimeMillis2));
            }
        } else {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            ArrayList<NotificationMenuRowPlugin.MenuItem> arrayList = this.rightMenuItems;
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList();
                f3 = 0.0f;
                int size = arrayList.size();
                int i2 = 0;
                j = 70;
                while (i2 < size) {
                    NotificationMenuRowPlugin.MenuItem menuItem = arrayList.get(i2);
                    i2++;
                    View menuView = menuItem.getMenuView();
                    if (menuView != null) {
                        arrayList2.add(menuView);
                    }
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size2) {
                    Object obj = arrayList2.get(i4);
                    i4++;
                    int i5 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                        throw null;
                    }
                    View view2 = (View) obj;
                    NotificationMenuRowMetaBallController notificationMenuRowMetaBallController2 = this.metaBallController;
                    if (notificationMenuRowMetaBallController2 != null) {
                        notificationMenuRowMetaBallController2.addMetaBallData(i3, view2);
                    }
                    i3 = i5;
                }
            } else {
                f3 = 0.0f;
                j = 70;
            }
            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            NotificationMenuRowMetaBallController notificationMenuRowMetaBallController3 = this.metaBallController;
            if (notificationMenuRowMetaBallController3 != null) {
                notificationMenuRowMetaBallController3.updateMetaBallPosition(f);
            }
            long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
            if ((jCurrentTimeMillis4 > j || jCurrentTimeMillis6 > j) && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationMenuRowMetaBall-->".concat("NotificationMenuRowExtImpl metaBall cost translation=" + f + " bindMs=" + jCurrentTimeMillis4 + " positionMs=" + jCurrentTimeMillis6));
            }
        }
        if (f == f3) {
            resetState((FrameLayout) viewGroup, map);
            NotificationMenuRowPlugin notificationMenuRowPlugin = this.menuRow;
            if (notificationMenuRowPlugin == null || !notificationMenuRowPlugin.isMenuVisible()) {
                return;
            }
            if (expandableView instanceof ExpandableNotificationRow) {
                NotificationBackgroundView notificationBackgroundView = ((ExpandableNotificationRow) view).mBackgroundNormal;
                if (notificationBackgroundView == null || (ext2 = notificationBackgroundView.getExt()) == null || (viewBlurProxy2 = ext2.getViewBlurProxy()) == null) {
                    blurDrawable2 = null;
                } else {
                    ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
                    blurDrawable2 = viewBlurProxy2.getBlurDrawable(null);
                }
                MetaBallBlurDrawable metaBallBlurDrawableTryGetMetaBallBlurDrawable2 = NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable(blurDrawable2);
                if (metaBallBlurDrawableTryGetMetaBallBlurDrawable2 != null) {
                    NotificationMenuRowProviderKt.setBlendRange(metaBallBlurDrawableTryGetMetaBallBlurDrawable2, 0, "ExpandableNotificationRow setMenuChildrenTranslation0", 1);
                }
            } else if (expandableView instanceof OplusCustomRow) {
                NotificationBackgroundView mBackgroundNormal = ((OplusCustomRow) view).getMBackgroundNormal();
                if (mBackgroundNormal == null || (ext = mBackgroundNormal.getExt()) == null || (viewBlurProxy = ext.getViewBlurProxy()) == null) {
                    blurDrawable = null;
                } else {
                    ViewBlurProxy.Companion companion2 = ViewBlurProxy.Companion;
                    blurDrawable = viewBlurProxy.getBlurDrawable(null);
                }
                MetaBallBlurDrawable metaBallBlurDrawableTryGetMetaBallBlurDrawable3 = NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable(blurDrawable);
                if (metaBallBlurDrawableTryGetMetaBallBlurDrawable3 != null) {
                    NotificationMenuRowProviderKt.setBlendRange(metaBallBlurDrawableTryGetMetaBallBlurDrawable3, 0, "OplusCustomRow setMenuChildrenTranslation0", 1);
                }
            }
            ArrayList<NotificationMenuRowPlugin.MenuItem> arrayList3 = this.rightMenuItems;
            if (arrayList3 != null) {
                ArrayList arrayList4 = new ArrayList();
                int size3 = arrayList3.size();
                int i6 = 0;
                while (i6 < size3) {
                    NotificationMenuRowPlugin.MenuItem menuItem2 = arrayList3.get(i6);
                    i6++;
                    View menuView2 = menuItem2.getMenuView();
                    if (menuView2 != null) {
                        arrayList4.add(menuView2);
                    }
                }
                int size4 = arrayList4.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    ViewBlurProxy blurProxyForView = getViewBlurManager().getBlurProxyForView((View) obj2);
                    if (blurProxyForView != null) {
                        ViewBlurProxy.Companion companion3 = ViewBlurProxy.Companion;
                        Drawable blurDrawable3 = blurProxyForView.getBlurDrawable(null);
                        if (blurDrawable3 != null && (metaBallBlurDrawableTryGetMetaBallBlurDrawable = NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable(blurDrawable3)) != null) {
                            NotificationMenuRowProviderKt.setBlendRange(metaBallBlurDrawableTryGetMetaBallBlurDrawable, 0, "menuView setMenuChildrenTranslation0", 1);
                        }
                    }
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public void setMenuViewBackground(NotificationMenuRowPlugin.MenuItem menuItem) throws Resources.NotFoundException {
        View menuView = menuItem.getMenuView();
        menuView.setTag(NotificationMenuRowLog.TAG);
        if (!menuView.isAttachedToWindow()) {
            NotificationMenuRowExtImpl$setMenuViewBackground$lambda$16$$inlined$doOnAttach$1 notificationMenuRowExtImpl$setMenuViewBackground$lambda$16$$inlined$doOnAttach$1 = new NotificationMenuRowExtImpl$setMenuViewBackground$lambda$16$$inlined$doOnAttach$1();
            notificationMenuRowExtImpl$setMenuViewBackground$lambda$16$$inlined$doOnAttach$1.$this_doOnAttach = menuView;
            notificationMenuRowExtImpl$setMenuViewBackground$lambda$16$$inlined$doOnAttach$1.this$0 = this;
            notificationMenuRowExtImpl$setMenuViewBackground$lambda$16$$inlined$doOnAttach$1.$this_apply$inlined = menuView;
            VarHandle.storeStoreFence();
            menuView.addOnAttachStateChangeListener(notificationMenuRowExtImpl$setMenuViewBackground$lambda$16$$inlined$doOnAttach$1);
            return;
        }
        Drawable menuItemBackground = getMenuItemBackground(menuView.getResources(), menuView);
        menuView.setBackground(menuItemBackground);
        ShareTransitionProperty.Companion companion = ShareTransitionProperty.Companion;
        NotificationMenuRowLog.e(companion.simpleNameAndHash(menuView) + " doOnAttach, setBackground = " + companion.simpleNameAndHash(menuItemBackground));
        if (menuView.isAttachedToWindow()) {
            menuView.addOnAttachStateChangeListener(new NotificationMenuRowExtImpl$setMenuViewBackground$lambda$16$$inlined$doOnAttach$1(menuView, menuView, this));
            return;
        }
        NotificationMenuRowLog.e(companion.simpleNameAndHash(menuView) + " doOnDetach, post viewBlurManager.releaseBlurProxyForView");
        getViewBlurManager().releaseBlurProxyForView(menuView, true, "menu detach");
    }

    public final void updateMenuBlur() throws Resources.NotFoundException {
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.menuRow;
        if (notificationMenuRowPlugin != null && notificationMenuRowPlugin.isMenuVisible()) {
            ExpandableView menuRowParent = getMenuRowParent();
            NotificationMenuRowPlugin notificationMenuRowPlugin2 = this.menuRow;
            KeyEvent.Callback menuView = notificationMenuRowPlugin2 != null ? notificationMenuRowPlugin2.getMenuView() : null;
            ViewGroup viewGroup = menuView instanceof ViewGroup ? (ViewGroup) menuView : null;
            if (menuRowParent != null && viewGroup != null) {
                onParentHeightUpdate(menuRowParent, viewGroup);
            }
        }
        ArrayList<NotificationMenuRowPlugin.MenuItem> arrayList = this.rightMenuItems;
        int i = 0;
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                NotificationMenuRowPlugin.MenuItem menuItem = arrayList.get(i2);
                i2++;
                View menuView2 = menuItem.getMenuView();
                if (menuView2 != null && menuView2.isVisibleToUser()) {
                    menuView2.setBackground(getMenuItemBackground(menuView2.getResources(), menuView2));
                }
            }
        }
        MaterialColorMode materialColorMode = (MaterialColorMode) getNotificationMaterialColorEx().getCurrentMaterialColor().getValue();
        ArrayList<NotificationMenuRowPlugin.MenuItem> arrayList2 = this.rightMenuItems;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            while (i < size2) {
                NotificationMenuRowPlugin.MenuItem menuItem2 = arrayList2.get(i);
                i++;
                View menuView3 = menuItem2.getMenuView();
                if (menuView3 != null && menuView3.isVisibleToUser()) {
                    if (menuView3 instanceof NotificationMenuRowItemImageView) {
                        OplusCustomMenuRow.Companion.setSettingImageDrawableTint(this.context, ((NotificationMenuRowItemImageView) menuView3).getImageView(), materialColorMode);
                    } else if (menuView3 instanceof NotificationMenuRowItemLottieView) {
                        ((NotificationMenuRowItemLottieView) menuView3).getLottieView().setAnimation(NotificationMenuRowItemResourceHelperKt.getDeleteItemLottieRes(this.context, materialColorMode));
                    } else if (menuView3 instanceof ImageView) {
                        OplusCustomMenuRow.Companion.setSettingImageDrawableTint(this.context, (ImageView) menuView3, materialColorMode);
                    }
                }
            }
        }
    }

    public final void updateResources() {
        getMenuItemAnimator().reset();
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationMenuRowExt
    public /* bridge */ /* synthetic */ void updateSizeIfNeeded(Resources resources, boolean z) {
        super.updateSizeIfNeeded(resources, z);
    }
}
