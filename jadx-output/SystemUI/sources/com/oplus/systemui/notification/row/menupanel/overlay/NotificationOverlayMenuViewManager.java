package com.oplus.systemui.notification.row.menupanel.overlay;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.DependencyEx;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.QuickSettingsController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.statusbar.notification.row.menupanel.NotificationViewCloner;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationOverlayMenuViewManager extends OverlayMenuViewManagerBase {
    public static final Companion Companion = new Companion();
    private static final String WINDOW_NAME = "NotificationMenuPanelWindow";
    private final Lazy bannerAdapter$delegate;
    private final CommonNotifCollection commonNotifCollection;
    private final Lazy shadeAdapter$delegate;
    private final ViewBlurManager viewBlurManager;
    private final Lazy viewCloner$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static BannerPlacementAdapter $r8$lambda$7Ejj6gw_Y0OlAtROMEetlnYWs6k(Context context, NotificationOverlayMenuViewManager notificationOverlayMenuViewManager) {
        return new BannerPlacementAdapter(context, notificationOverlayMenuViewManager.getViewCloner());
    }

    public static ShadePlacementAdapter $r8$lambda$MaNIpNFZ274JMkgxsj3wuQMq1DQ(Context context, NotificationOverlayMenuViewManager notificationOverlayMenuViewManager) {
        return new ShadePlacementAdapter(context, notificationOverlayMenuViewManager.getViewCloner());
    }

    public NotificationOverlayMenuViewManager(Context context, ViewBlurManager viewBlurManager, ConfigurationController configurationController, CommonNotifCollection commonNotifCollection) {
        super(context, configurationController);
        this.viewBlurManager = viewBlurManager;
        this.commonNotifCollection = commonNotifCollection;
        NotificationOverlayMenuViewManager$$ExternalSyntheticLambda0 notificationOverlayMenuViewManager$$ExternalSyntheticLambda0 = new NotificationOverlayMenuViewManager$$ExternalSyntheticLambda0(0);
        notificationOverlayMenuViewManager$$ExternalSyntheticLambda0.f$0 = context;
        notificationOverlayMenuViewManager$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.viewCloner$delegate = LazyKt__LazyJVMKt.lazy(notificationOverlayMenuViewManager$$ExternalSyntheticLambda0);
        NotificationOverlayMenuViewManager$$ExternalSyntheticLambda0 notificationOverlayMenuViewManager$$ExternalSyntheticLambda02 = new NotificationOverlayMenuViewManager$$ExternalSyntheticLambda0(1);
        notificationOverlayMenuViewManager$$ExternalSyntheticLambda02.f$0 = context;
        notificationOverlayMenuViewManager$$ExternalSyntheticLambda02.f$1 = this;
        VarHandle.storeStoreFence();
        this.bannerAdapter$delegate = LazyKt__LazyJVMKt.lazy(notificationOverlayMenuViewManager$$ExternalSyntheticLambda02);
        NotificationOverlayMenuViewManager$$ExternalSyntheticLambda0 notificationOverlayMenuViewManager$$ExternalSyntheticLambda03 = new NotificationOverlayMenuViewManager$$ExternalSyntheticLambda0(2);
        notificationOverlayMenuViewManager$$ExternalSyntheticLambda03.f$0 = context;
        notificationOverlayMenuViewManager$$ExternalSyntheticLambda03.f$1 = this;
        VarHandle.storeStoreFence();
        this.shadeAdapter$delegate = LazyKt__LazyJVMKt.lazy(notificationOverlayMenuViewManager$$ExternalSyntheticLambda03);
    }

    private final BannerPlacementAdapter getBannerAdapter() {
        return (BannerPlacementAdapter) this.bannerAdapter$delegate.getValue();
    }

    private final ShadePlacementAdapter getShadeAdapter() {
        return (ShadePlacementAdapter) this.shadeAdapter$delegate.getValue();
    }

    private final NotificationViewCloner getViewCloner() {
        return (NotificationViewCloner) this.viewCloner$delegate.getValue();
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public final void applyScrollLock(boolean z) {
        NotificationPanelViewController notificationPanelController;
        QuickSettingsController qsController;
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt = (NotificationStackScrollLayoutExt) DependencyEx.sDependency.getDependency(NotificationStackScrollLayoutExt.class);
        if (notificationStackScrollLayoutExt == null) {
            return;
        }
        if (z) {
            notificationStackScrollLayoutExt.setScrollingEnabled(false);
            return;
        }
        NotificationStackScrollLayoutExtImpl notificationStackScrollLayoutExtImpl = (NotificationStackScrollLayoutExtImpl) notificationStackScrollLayoutExt;
        notificationStackScrollLayoutExtImpl.setScrollingEnabled(notificationStackScrollLayoutExtImpl.statusBarStateController.getState() != 1);
        NotificationStackScrollLayout view = notificationStackScrollLayoutExtImpl.getView();
        if (view == null || (notificationPanelController = view.getNotificationPanelController()) == null || (qsController = notificationPanelController.getQsController()) == null) {
            return;
        }
        qsController.updateQsState();
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public ViewBlurProxy blurProxyFor(View view) {
        NotificationBackgroundView notificationBackgroundView;
        ExpandableNotificationRow expandableNotificationRow = view instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) view : null;
        if (expandableNotificationRow == null || (notificationBackgroundView = expandableNotificationRow.mBackgroundNormal) == null) {
            return null;
        }
        return this.viewBlurManager.getBlurProxyForView(notificationBackgroundView);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public ViewGroup createPanel() {
        return new OverlayMenuPanelView(getContext(), false);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public void onOverlayResourcesChanged(Configuration configuration) {
        getViewCloner().onConfigChanged(configuration);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public void onShown(View view, OverlayMenuPlacement overlayMenuPlacement, boolean z) {
        view.performHapticFeedback(0, 1);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public OverlayMenuPlacementAdapter placementAdapter(OverlayMenuPlacement overlayMenuPlacement) {
        int iOrdinal = overlayMenuPlacement.ordinal();
        if (iOrdinal == 0) {
            return getBannerAdapter();
        }
        if (iOrdinal == 1) {
            return getShadeAdapter();
        }
        if (iOrdinal != 2) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        JobSupport$$ExternalSyntheticBUOutline0.m(overlayMenuPlacement, "NotificationOverlayMenuViewManager does not support ");
        return null;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public void resolveDismissTarget(View view, Function1 function1) {
        ExpandableNotificationRow expandableNotificationRow = view instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) view : null;
        if (expandableNotificationRow == null) {
            function1.invoke(view);
            return;
        }
        if (expandableNotificationRow.isAttachedToWindow()) {
            function1.invoke(expandableNotificationRow);
            return;
        }
        NotificationEntry entry = this.commonNotifCollection.getEntry(expandableNotificationRow.getEntry().getKey());
        ExpandableNotificationRow row = entry != null ? entry.getRow() : null;
        if (row == null) {
            function1.invoke(expandableNotificationRow);
            return;
        }
        if (row.isAttachedToWindow()) {
            function1.invoke(row);
            return;
        }
        if (row.isAttachedToWindow()) {
            function1.invoke(row);
            return;
        }
        NotificationOverlayMenuViewManager$resolveDismissTarget$$inlined$doOnAttach$1 notificationOverlayMenuViewManager$resolveDismissTarget$$inlined$doOnAttach$1 = new NotificationOverlayMenuViewManager$resolveDismissTarget$$inlined$doOnAttach$1();
        notificationOverlayMenuViewManager$resolveDismissTarget$$inlined$doOnAttach$1.$this_doOnAttach = row;
        notificationOverlayMenuViewManager$resolveDismissTarget$$inlined$doOnAttach$1.$action$inlined = function1;
        notificationOverlayMenuViewManager$resolveDismissTarget$$inlined$doOnAttach$1.$replacementRow$inlined = row;
        VarHandle.storeStoreFence();
        row.addOnAttachStateChangeListener(notificationOverlayMenuViewManager$resolveDismissTarget$$inlined$doOnAttach$1);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public String windowTitle() {
        return WINDOW_NAME;
    }
}
