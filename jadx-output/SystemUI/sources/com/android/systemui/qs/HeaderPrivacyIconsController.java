package com.android.systemui.qs;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.os.Parcelable;
import android.os.UserHandle;
import android.permission.PermissionGroupUsage;
import android.permission.PermissionManager;
import android.safetycenter.SafetyCenterManager;
import android.view.View;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.appops.AppOpsControllerImpl;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.privacy.AbstractOngoingPrivacyChip;
import com.android.systemui.privacy.OplusPrivacyDialogEx;
import com.android.systemui.privacy.PrivacyChipEvent;
import com.android.systemui.privacy.PrivacyDialogController;
import com.android.systemui.privacy.PrivacyDialogControllerV2;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HeaderPrivacyIconsController {
    private final ActivityStarter activityStarter;
    private final AppOpsController appOpsController;
    private final View.OnAttachStateChangeListener attachStateChangeListener;
    private final Executor backgroundExecutor;
    private final BroadcastDispatcher broadcastDispatcher;
    private final String cameraSlot;
    private ChipVisibilityListener chipVisibilityListener;
    private final DeviceProvisionedController deviceProvisionedController;
    private final FeatureFlags featureFlags;
    private final StatusIconContainer iconContainer;
    public boolean listening;
    public boolean locationIndicatorsEnabled;
    private final String locationSlot;
    public boolean micCameraIndicatorsEnabled;
    private final String micSlot;
    private final Lazy oplusPrivacyDialogEx;
    private final PermissionManager permissionManager;
    private final PrivacyItemController.Callback picCallback;
    private final AbstractOngoingPrivacyChip privacyChip;
    public boolean privacyChipLogged;
    private final PrivacyDialogController privacyDialogController;
    private final PrivacyDialogControllerV2 privacyDialogControllerV2;
    private final PrivacyItemController privacyItemController;
    private final PrivacyLogger privacyLogger;
    public boolean safetyCenterEnabled;
    private final SafetyCenterManager safetyCenterManager;
    private final HeaderPrivacyIconsController$safetyCenterReceiver$1 safetyCenterReceiver;
    private final ShadeDialogContextInteractor shadeDialogContextInteractor;
    private final UiEventLogger uiEventLogger;
    private final Executor uiExecutor;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.HeaderPrivacyIconsController$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ HeaderPrivacyIconsController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    HeaderPrivacyIconsController headerPrivacyIconsController = this.this$0;
                    headerPrivacyIconsController.safetyCenterEnabled = headerPrivacyIconsController.safetyCenterManager.isSafetyCenterEnabled();
                    break;
                default:
                    ArrayList<? extends Parcelable> arrayListPermGroupUsage = this.this$0.permGroupUsage();
                    this.this$0.privacyLogger.logUnfilteredPermGroupUsage(arrayListPermGroupUsage);
                    Intent intent = new Intent("android.intent.action.VIEW_SAFETY_CENTER_QS");
                    intent.putParcelableArrayListExtra("android.permission.extra.PERMISSION_USAGES", arrayListPermGroupUsage);
                    intent.setFlags(268435456);
                    Executor executor = this.this$0.uiExecutor;
                    HeaderPrivacyIconsController headerPrivacyIconsController2 = this.this$0;
                    HeaderPrivacyIconsController$showSafetyCenter$1$1 headerPrivacyIconsController$showSafetyCenter$1$1 = new HeaderPrivacyIconsController$showSafetyCenter$1$1();
                    headerPrivacyIconsController$showSafetyCenter$1$1.this$0 = headerPrivacyIconsController2;
                    headerPrivacyIconsController$showSafetyCenter$1$1.$startSafetyCenter = intent;
                    VarHandle.storeStoreFence();
                    executor.execute(headerPrivacyIconsController$showSafetyCenter$1$1);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.HeaderPrivacyIconsController$onParentVisible$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class ViewOnClickListenerC14881 implements View.OnClickListener {
        public /* synthetic */ HeaderPrivacyIconsController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (((DeviceProvisionedControllerImpl) this.this$0.deviceProvisionedController).isDeviceProvisioned()) {
                this.this$0.uiEventLogger.log(PrivacyChipEvent.ONGOING_INDICATORS_CHIP_CLICK);
                QsStatisticUtil.collectQsRivacyIconEvent(this.this$0.privacyChip.getContext(), "qs_privacy_icon_click", PrivacyDialogController.Companion.getPrivacyPermissionCount(), false);
                HeaderPrivacyIconsController headerPrivacyIconsController = this.this$0;
                if (!headerPrivacyIconsController.safetyCenterEnabled) {
                    ((OplusPrivacyDialogEx) headerPrivacyIconsController.oplusPrivacyDialogEx.get()).showDialog(this.this$0.privacyChip.getLaunchableContentView());
                    return;
                }
                boolean zIsEnabled = headerPrivacyIconsController.featureFlags.isEnabled(Flags.ENABLE_NEW_PRIVACY_DIALOG);
                HeaderPrivacyIconsController headerPrivacyIconsController2 = this.this$0;
                if (zIsEnabled) {
                    ((OplusPrivacyDialogEx) headerPrivacyIconsController2.oplusPrivacyDialogEx.get()).showDialog(this.this$0.privacyChip.getLaunchableContentView());
                } else {
                    HeaderPrivacyIconsController.access$showSafetyCenter(headerPrivacyIconsController2);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.BroadcastReceiver, com.android.systemui.qs.HeaderPrivacyIconsController$safetyCenterReceiver$1] */
    public HeaderPrivacyIconsController(PrivacyItemController privacyItemController, UiEventLogger uiEventLogger, AbstractOngoingPrivacyChip abstractOngoingPrivacyChip, PrivacyDialogController privacyDialogController, PrivacyDialogControllerV2 privacyDialogControllerV2, PrivacyLogger privacyLogger, StatusIconContainer statusIconContainer, PermissionManager permissionManager, Executor executor, Executor executor2, ActivityStarter activityStarter, AppOpsController appOpsController, BroadcastDispatcher broadcastDispatcher, SafetyCenterManager safetyCenterManager, DeviceProvisionedController deviceProvisionedController, FeatureFlags featureFlags, ShadeDialogContextInteractor shadeDialogContextInteractor, UserTracker userTracker, Lazy lazy) {
        this.privacyItemController = privacyItemController;
        this.uiEventLogger = uiEventLogger;
        this.privacyChip = abstractOngoingPrivacyChip;
        this.privacyDialogController = privacyDialogController;
        this.privacyDialogControllerV2 = privacyDialogControllerV2;
        this.privacyLogger = privacyLogger;
        this.iconContainer = statusIconContainer;
        this.permissionManager = permissionManager;
        this.backgroundExecutor = executor;
        this.uiExecutor = executor2;
        this.activityStarter = activityStarter;
        this.appOpsController = appOpsController;
        this.broadcastDispatcher = broadcastDispatcher;
        this.safetyCenterManager = safetyCenterManager;
        this.deviceProvisionedController = deviceProvisionedController;
        this.featureFlags = featureFlags;
        this.shadeDialogContextInteractor = shadeDialogContextInteractor;
        this.userTracker = userTracker;
        this.oplusPrivacyDialogEx = lazy;
        this.cameraSlot = abstractOngoingPrivacyChip.getResources().getString(17042138);
        this.micSlot = abstractOngoingPrivacyChip.getResources().getString(17042151);
        this.locationSlot = abstractOngoingPrivacyChip.getResources().getString(17042149);
        ?? r1 = new BroadcastReceiver() { // from class: com.android.systemui.qs.HeaderPrivacyIconsController$safetyCenterReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                HeaderPrivacyIconsController headerPrivacyIconsController = this.this$0;
                headerPrivacyIconsController.safetyCenterEnabled = headerPrivacyIconsController.safetyCenterManager.isSafetyCenterEnabled();
            }
        };
        this.safetyCenterReceiver = r1;
        HeaderPrivacyIconsController$attachStateChangeListener$1 headerPrivacyIconsController$attachStateChangeListener$1 = new HeaderPrivacyIconsController$attachStateChangeListener$1();
        headerPrivacyIconsController$attachStateChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.attachStateChangeListener = headerPrivacyIconsController$attachStateChangeListener$1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
        if (abstractOngoingPrivacyChip.isAttachedToWindow()) {
            BroadcastDispatcher.registerReceiver$default(broadcastDispatcher, r1, new IntentFilter("android.safetycenter.action.SAFETY_CENTER_ENABLED_CHANGED"), executor, null, 0, 56);
        }
        abstractOngoingPrivacyChip.addOnAttachStateChangeListener(headerPrivacyIconsController$attachStateChangeListener$1);
        HeaderPrivacyIconsController$picCallback$1 headerPrivacyIconsController$picCallback$1 = new HeaderPrivacyIconsController$picCallback$1();
        headerPrivacyIconsController$picCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.picCallback = headerPrivacyIconsController$picCallback$1;
    }

    public static final void access$showSafetyCenter(HeaderPrivacyIconsController headerPrivacyIconsController) {
        Executor executor = headerPrivacyIconsController.backgroundExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = headerPrivacyIconsController;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    private final boolean getChipEnabled() {
        return this.micCameraIndicatorsEnabled || this.locationIndicatorsEnabled;
    }

    private final Context getDialogContext() {
        return this.shadeDialogContextInteractor.getContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setChipVisibility(boolean z) {
        if (z && getChipEnabled()) {
            this.privacyLogger.logChipVisible(true);
            if (!this.privacyChipLogged && this.listening) {
                this.privacyChipLogged = true;
                this.uiEventLogger.log(PrivacyChipEvent.ONGOING_INDICATORS_CHIP_VIEW);
            }
        } else {
            this.privacyLogger.logChipVisible(false);
        }
        this.privacyChip.setVisibility(z ? 0 : 8);
        ChipVisibilityListener chipVisibilityListener = this.chipVisibilityListener;
        if (chipVisibilityListener != null) {
            chipVisibilityListener.onChipVisibilityRefreshed(z);
        }
    }

    public final View.OnAttachStateChangeListener getAttachStateChangeListener() {
        return this.attachStateChangeListener;
    }

    public final ChipVisibilityListener getChipVisibilityListener() {
        return this.chipVisibilityListener;
    }

    public final void onParentInvisible() {
        this.chipVisibilityListener = null;
        this.iconContainer.setIsMeasureSlotVisibleWidth(false);
        this.privacyChip.setOnClickListener(null);
    }

    public final void onParentVisible() {
        AbstractOngoingPrivacyChip abstractOngoingPrivacyChip = this.privacyChip;
        ViewOnClickListenerC14881 viewOnClickListenerC14881 = new ViewOnClickListenerC14881();
        viewOnClickListenerC14881.this$0 = this;
        VarHandle.storeStoreFence();
        abstractOngoingPrivacyChip.setOnClickListener(viewOnClickListenerC14881);
        setChipVisibility(this.privacyChip.getVisibility() == 0);
        this.iconContainer.setIsMeasureSlotVisibleWidth(true);
        this.micCameraIndicatorsEnabled = this.privacyItemController.getMicCameraAvailable();
        this.locationIndicatorsEnabled = this.privacyItemController.getLocationAvailable();
        updatePrivacyIconSlots();
    }

    public final ArrayList<PermissionGroupUsage> permGroupUsage() {
        ArrayList<PermissionGroupUsage> arrayList = new ArrayList<>(this.permissionManager.getIndicatorAppOpUsageData(((AppOpsControllerImpl) this.appOpsController).mMicMuted));
        ArrayList arrayList2 = new ArrayList();
        List<UserInfo> userProfiles = this.userTracker.getUserProfiles();
        Iterator<PermissionGroupUsage> it = arrayList.iterator();
        while (it.hasNext()) {
            PermissionGroupUsage next = it.next();
            int userId = UserHandle.getUserId(next.getUid());
            if (!next.isPhoneCall()) {
                List<UserInfo> list = userProfiles;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((UserInfo) it2.next()).id == userId) {
                            break;
                        }
                    }
                }
                arrayList2.add(next);
            }
        }
        arrayList.removeAll(arrayList2);
        return arrayList;
    }

    public final void setChipVisibilityListener(ChipVisibilityListener chipVisibilityListener) {
        this.chipVisibilityListener = chipVisibilityListener;
    }

    public final void startListening() {
        this.listening = true;
        this.micCameraIndicatorsEnabled = this.privacyItemController.getMicCameraAvailable();
        this.locationIndicatorsEnabled = this.privacyItemController.getLocationAvailable();
        this.privacyItemController.addCallback(this.picCallback);
    }

    public final void stopListening() {
        this.listening = false;
        this.privacyItemController.removeCallback(this.picCallback);
        this.privacyChipLogged = false;
    }

    public final void updatePrivacyIconSlots() {
        if (!getChipEnabled()) {
            this.iconContainer.removeIgnoredSlot(this.cameraSlot);
            this.iconContainer.removeIgnoredSlot(this.micSlot);
            this.iconContainer.removeIgnoredSlot(this.locationSlot);
            return;
        }
        boolean z = this.micCameraIndicatorsEnabled;
        StatusIconContainer statusIconContainer = this.iconContainer;
        if (z) {
            statusIconContainer.addIgnoredSlot(this.cameraSlot);
            this.iconContainer.addIgnoredSlot(this.micSlot);
        } else {
            statusIconContainer.removeIgnoredSlot(this.cameraSlot);
            this.iconContainer.removeIgnoredSlot(this.micSlot);
        }
        boolean z2 = this.locationIndicatorsEnabled;
        StatusIconContainer statusIconContainer2 = this.iconContainer;
        if (z2) {
            statusIconContainer2.addIgnoredSlot(this.locationSlot);
        } else {
            statusIconContainer2.removeIgnoredSlot(this.locationSlot);
        }
    }
}
