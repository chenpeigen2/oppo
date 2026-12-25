package com.android.systemui.statusbar.notification.collection.render;

import android.content.Context;
import android.content.pm.PackageManager;
import android.view.ViewGroup;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.ComposeView;
import androidx.room.BaseRoomConnectionManager$$ExternalSyntheticBUOutline0;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.NotificationPresenter;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.CleanRowComponentBuilderEx;
import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;
import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;
import com.android.systemui.statusbar.notification.icon.IconManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.row.RowInflaterTask;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.notification.row.RowInflaterTaskLogger;
import com.android.systemui.statusbar.notification.row.dagger.BundleRowComponent;
import com.android.systemui.statusbar.notification.row.dagger.ExpandableNotificationRowComponent;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$$ExternalSyntheticLambda4;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.util.time.SystemClock;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import javax.inject.Provider;
import kotlin.Unit;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BundleBarn implements PipelineDumpable {
    private final BundleRowComponent.Factory bundleRowComponentFactory;
    private final CleanRowComponentBuilderEx cleanRowComponentBuilderEx;
    private final Context context;
    private final IconManager iconManager;
    private final Map<String, NotifViewController> keyToControllerMap = new LinkedHashMap();
    private final NotificationListContainer listContainer;
    private final RowInflaterTaskLogger logger;
    private final Lazy presenterLazy;
    private final ExpandableNotificationRowComponent.Builder rowComponent;
    private final Provider rowInflaterTaskProvider;
    private final SystemClock systemClock;
    private final UserTracker userTracker;

    /* renamed from: $r8$lambda$C-vhUWULTsK4Vi_AX7XAYlmp6Ow, reason: not valid java name */
    public static Unit m6749$r8$lambda$CvhUWULTsK4Vi_AX7XAYlmp6Ow(BundleEntry bundleEntry, BundleBarn bundleBarn, ExpandableNotificationRow expandableNotificationRow) throws PackageManager.NameNotFoundException {
        BundleCoordinator.Companion companion = BundleCoordinator.Companion;
        BundleBarn$$ExternalSyntheticLambda1 bundleBarn$$ExternalSyntheticLambda1 = new BundleBarn$$ExternalSyntheticLambda1(3);
        bundleBarn$$ExternalSyntheticLambda1.f$0 = bundleEntry;
        VarHandle.storeStoreFence();
        companion.debugBundleLog("BundleBarn", bundleBarn$$ExternalSyntheticLambda1);
        bundleEntry.setRow(expandableNotificationRow);
        Lazy lazy = bundleBarn.presenterLazy;
        NotificationPresenter notificationPresenter = lazy != null ? (NotificationPresenter) lazy.get() : null;
        if (notificationPresenter == null) {
            companion.debugBundleLog("BundleBarn", new BundleBarn$$ExternalSyntheticLambda6());
        } else {
            StatusBarNotificationPresenter statusBarNotificationPresenter = (StatusBarNotificationPresenter) notificationPresenter;
            expandableNotificationRow.setAboveShelfChangedListener(statusBarNotificationPresenter.mAboveShelfObserver);
            KeyguardStateController keyguardStateController = statusBarNotificationPresenter.mKeyguardStateController;
            Objects.requireNonNull(keyguardStateController);
            StatusBarNotificationPresenter$$ExternalSyntheticLambda4 statusBarNotificationPresenter$$ExternalSyntheticLambda4 = new StatusBarNotificationPresenter$$ExternalSyntheticLambda4();
            statusBarNotificationPresenter$$ExternalSyntheticLambda4.f$0 = keyguardStateController;
            VarHandle.storeStoreFence();
            expandableNotificationRow.setSecureStateProvider(statusBarNotificationPresenter$$ExternalSyntheticLambda4);
        }
        ExpandableNotificationRowComponent.Builder builderPipelineEntry = bundleBarn.rowComponent.expandableNotificationRow(expandableNotificationRow).pipelineEntry(bundleEntry);
        Lazy lazy2 = bundleBarn.presenterLazy;
        ExpandableNotificationRowComponent expandableNotificationRowComponentBuild = builderPipelineEntry.onExpandClickListener(lazy2 != null ? (NotificationPresenter) lazy2.get() : null).build();
        bundleBarn.cleanRowComponentBuilderEx.releaseExpandableNotificationRowComponentBuilder(bundleBarn.rowComponent);
        ExpandableNotificationRowController expandableNotificationRowController = expandableNotificationRowComponentBuild.getExpandableNotificationRowController();
        expandableNotificationRowController.init(bundleEntry);
        bundleBarn.keyToControllerMap.put(bundleEntry.getKey(), expandableNotificationRowController);
        RepeatWhenAttachedKt.repeatWhenAttached$default(expandableNotificationRow, null, new BundleBarn$inflateBundleEntry$inflationFinishedListener$1$3(expandableNotificationRow, null), 3);
        BundleRowComponent bundleRowComponentCreate = bundleBarn.bundleRowComponentFactory.create(bundleEntry.getBundleRepository());
        ComposeView composeView = new ComposeView(bundleBarn.context, null, 0, 6, null);
        expandableNotificationRow.setBundleHeaderView(composeView);
        RepeatWhenAttachedKt.repeatWhenAttached$default(composeView, null, new BundleBarn$initBundleHeaderView$1(composeView, expandableNotificationRow, bundleRowComponentCreate.bundleViewModelFactory(), null), 3);
        return Unit.INSTANCE;
    }

    public static String $r8$lambda$aFRmql15ad8pKKPRQ9SmrzCzfjc(BundleEntry bundleEntry, BundleBarn bundleBarn) {
        return "requireNodeController: " + bundleEntry.getKey() + "controller: " + bundleBarn.keyToControllerMap.get(bundleEntry.getKey());
    }

    public BundleBarn(ExpandableNotificationRowComponent.Builder builder, BundleRowComponent.Factory factory, Provider provider, NotificationListContainer notificationListContainer, Context context, SystemClock systemClock, RowInflaterTaskLogger rowInflaterTaskLogger, UserTracker userTracker, CleanRowComponentBuilderEx cleanRowComponentBuilderEx, Lazy lazy, IconManager iconManager) {
        this.rowComponent = builder;
        this.bundleRowComponentFactory = factory;
        this.rowInflaterTaskProvider = provider;
        this.listContainer = notificationListContainer;
        this.context = context;
        this.systemClock = systemClock;
        this.logger = rowInflaterTaskLogger;
        this.userTracker = userTracker;
        this.cleanRowComponentBuilderEx = cleanRowComponentBuilderEx;
        this.presenterLazy = lazy;
        this.iconManager = iconManager;
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump("trackedBundleCount", Integer.valueOf(this.keyToControllerMap.size()));
        if (this.keyToControllerMap.isEmpty()) {
            pipelineDumper.println("No bundles tracked.");
            return;
        }
        pipelineDumper.println("Bundle Inflation States:");
        for (Map.Entry<String, NotifViewController> entry : this.keyToControllerMap.entrySet()) {
            String key = entry.getKey();
            NotifViewController value = entry.getValue();
            pipelineDumper.dump("Bundle key:" + key, value == null ? "INFLATING" : Bundler$$ExternalSyntheticOutline0.m("INFLATED (Controller: ", Reflection.getOrCreateKotlinClass(value.getClass()).getSimpleName(), ")"));
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final RowInflaterTaskLogger getLogger() {
        return this.logger;
    }

    public final SystemClock getSystemClock() {
        return this.systemClock;
    }

    public final UserTracker getUserTracker() {
        return this.userTracker;
    }

    public final void inflateBundleEntry(BundleEntry bundleEntry) {
        BundleCoordinator.Companion companion = BundleCoordinator.Companion;
        BundleBarn$$ExternalSyntheticLambda1 bundleBarn$$ExternalSyntheticLambda1 = new BundleBarn$$ExternalSyntheticLambda1(0);
        bundleBarn$$ExternalSyntheticLambda1.f$0 = bundleEntry;
        VarHandle.storeStoreFence();
        companion.debugBundleLog("BundleBarn", bundleBarn$$ExternalSyntheticLambda1);
        if (this.keyToControllerMap.containsKey(bundleEntry.getKey())) {
            BundleBarn$$ExternalSyntheticLambda1 bundleBarn$$ExternalSyntheticLambda12 = new BundleBarn$$ExternalSyntheticLambda1(1);
            bundleBarn$$ExternalSyntheticLambda12.f$0 = bundleEntry;
            VarHandle.storeStoreFence();
            companion.debugBundleLog("BundleBarn", bundleBarn$$ExternalSyntheticLambda12);
            return;
        }
        this.iconManager.createIcons(this.context, bundleEntry);
        ViewGroup viewParentForNotification = this.listContainer.getViewParentForNotification();
        BundleBarn$$ExternalSyntheticLambda3 bundleBarn$$ExternalSyntheticLambda3 = new BundleBarn$$ExternalSyntheticLambda3();
        bundleBarn$$ExternalSyntheticLambda3.f$0 = bundleEntry;
        bundleBarn$$ExternalSyntheticLambda3.f$1 = this;
        VarHandle.storeStoreFence();
        BundleBarn$$ExternalSyntheticLambda1 bundleBarn$$ExternalSyntheticLambda13 = new BundleBarn$$ExternalSyntheticLambda1(2);
        bundleBarn$$ExternalSyntheticLambda13.f$0 = bundleEntry;
        VarHandle.storeStoreFence();
        companion.debugBundleLog("BundleBarn", bundleBarn$$ExternalSyntheticLambda13);
        this.keyToControllerMap.put(bundleEntry.getKey(), null);
        RowInflaterTask rowInflaterTask = (RowInflaterTask) this.rowInflaterTaskProvider.get();
        Context context = this.context;
        BundleBarnKt$sam$com_android_systemui_statusbar_notification_row_RowInflaterTask_RowInflationFinishedListener$0 bundleBarnKt$sam$com_android_systemui_statusbar_notification_row_RowInflaterTask_RowInflationFinishedListener$0 = new BundleBarnKt$sam$com_android_systemui_statusbar_notification_row_RowInflaterTask_RowInflationFinishedListener$0();
        bundleBarnKt$sam$com_android_systemui_statusbar_notification_row_RowInflaterTask_RowInflationFinishedListener$0.function = bundleBarn$$ExternalSyntheticLambda3;
        VarHandle.storeStoreFence();
        rowInflaterTask.getClass();
        rowInflaterTask.mInflateOrigin = new Throwable("inflate requested here");
        rowInflaterTask.mBundleEntry = bundleEntry;
        rowInflaterTask.mListener = bundleBarnKt$sam$com_android_systemui_statusbar_notification_row_RowInflaterTask_RowInflationFinishedListener$0;
        RowInflaterTask.RowAsyncLayoutFactory rowAsyncLayoutFactory = new RowInflaterTask.RowAsyncLayoutFactory(rowInflaterTask.mSystemClock, rowInflaterTask.mLogger, rowInflaterTask.mUserTracker.getUserHandle());
        RowInflaterTask$$ExternalSyntheticLambda1 rowInflaterTask$$ExternalSyntheticLambda1 = new RowInflaterTask$$ExternalSyntheticLambda1(0);
        rowInflaterTask$$ExternalSyntheticLambda1.f$0 = bundleEntry;
        VarHandle.storeStoreFence();
        BundleCoordinator.debugBundleLog("RowInflaterTask", rowInflaterTask$$ExternalSyntheticLambda1);
        rowInflaterTask.mAsyncRowInflater.inflate(context, rowAsyncLayoutFactory, R.layout.status_bar_notification_row, viewParentForNotification, rowInflaterTask);
    }

    public final boolean isInflated(BundleEntry bundleEntry) {
        return this.keyToControllerMap.get(bundleEntry.getKey()) != null;
    }

    public final NodeController requireNodeController(BundleEntry bundleEntry) {
        BundleCoordinator.Companion companion = BundleCoordinator.Companion;
        BundleBarn$$ExternalSyntheticLambda0 bundleBarn$$ExternalSyntheticLambda0 = new BundleBarn$$ExternalSyntheticLambda0();
        bundleBarn$$ExternalSyntheticLambda0.f$0 = bundleEntry;
        bundleBarn$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        companion.debugBundleLog("BundleBarn", bundleBarn$$ExternalSyntheticLambda0);
        NotifViewController notifViewController = this.keyToControllerMap.get(bundleEntry.getKey());
        if (notifViewController != null) {
            return notifViewController;
        }
        BaseRoomConnectionManager$$ExternalSyntheticBUOutline0.m(bundleEntry.getKey(), "No view has been registered for bundle: ");
        return null;
    }
}
