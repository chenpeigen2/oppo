package com.android.systemui.privacy;

import android.app.ActivityManager;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.UserInfo;
import android.location.LocationManager;
import android.os.UserHandle;
import android.permission.PermissionGroupUsage;
import android.permission.PermissionManager;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.appops.AppOpsControllerImpl;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.privacy.PrivacyDialogDelegateV2;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyDialogControllerV2 {
    public static final Companion Companion = new Companion();
    private static List<String> mDotHidePkgs = CollectionsKt__CollectionsKt.emptyList();
    private final ActivityStarter activityStarter;
    private final AppOpsController appOpsController;
    private final Executor backgroundExecutor;
    private Dialog dialog;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final KeyguardStateController keyguardStateController;
    private final LocationManager locationManager;
    private final PrivacyDialogControllerV2$onDialogDismissed$1 onDialogDismissed;
    private final PackageManager packageManager;
    private final PermissionManager permissionManager;
    private final PrivacyDialogDelegateV2.Factory privacyDialogDelegateV2Factory;
    private final PrivacyItemController privacyItemController;
    private final PrivacyLogger privacyLogger;
    private final UiEventLogger uiEventLogger;
    private final Executor uiExecutor;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final List<String> getMDotHidePkgs() {
            return PrivacyDialogControllerV2.mDotHidePkgs;
        }

        public final void setMDotHidePkgs(List<String> list) {
            PrivacyDialogControllerV2.mDotHidePkgs = list;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.privacy.PrivacyDialogControllerV2$showDialog$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ AbstractOngoingPrivacyChip $privacyChip;
        public /* synthetic */ PrivacyDialogControllerV2 this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.privacy.PrivacyDialogControllerV2$showDialog$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC03301 implements Runnable {
            public /* synthetic */ Context $context;
            public /* synthetic */ List $items;
            public /* synthetic */ AbstractOngoingPrivacyChip $privacyChip;
            public /* synthetic */ PrivacyDialogControllerV2 this$0;

            @Override // java.lang.Runnable
            public final void run() {
                List<PrivacyDialogDelegateV2.PrivacyElement> listAccess$filterAndSelect = PrivacyDialogControllerV2.access$filterAndSelect(this.this$0, this.$items);
                boolean zIsEmpty = listAccess$filterAndSelect.isEmpty();
                PrivacyDialogControllerV2 privacyDialogControllerV2 = this.this$0;
                if (zIsEmpty) {
                    privacyDialogControllerV2.privacyLogger.logEmptyDialog();
                    return;
                }
                PrivacyDialogDelegateV2 privacyDialogDelegateV2Create = privacyDialogControllerV2.privacyDialogDelegateV2Factory.create(this.$context, listAccess$filterAndSelect, new PrivacyDialogControllerV2$showDialog$1$1$delegate$1(3, this.this$0, PrivacyDialogControllerV2.class, "manageApp", "manageApp(Ljava/lang/String;ILandroid/content/Intent;)V", 0), new PrivacyDialogControllerV2$showDialog$1$1$delegate$2(2, this.this$0, PrivacyDialogControllerV2.class, "closeApp", "closeApp(Ljava/lang/String;I)V", 0), new PrivacyDialogControllerV2$showDialog$1$1$delegate$3(0, this.this$0, PrivacyDialogControllerV2.class, "openPrivacyDashboard", "openPrivacyDashboard()V", 0));
                SystemUIDialog systemUIDialogCreateDialog = privacyDialogDelegateV2Create.createDialog();
                systemUIDialogCreateDialog.setShowForAllUsers(true);
                privacyDialogDelegateV2Create.addOnDismissListener(this.this$0.onDialogDismissed);
                AbstractOngoingPrivacyChip abstractOngoingPrivacyChip = this.$privacyChip;
                if (abstractOngoingPrivacyChip != null) {
                    PrivacyDialogControllerV2$getPrivacyDialogController$1 privacyDialogControllerV2$getPrivacyDialogController$1 = null;
                    DialogTransitionAnimator.Controller controllerDialogTransitionController = abstractOngoingPrivacyChip.getExpandable().dialogTransitionController(null);
                    if (controllerDialogTransitionController != null) {
                        privacyDialogControllerV2$getPrivacyDialogController$1 = new PrivacyDialogControllerV2$getPrivacyDialogController$1();
                        privacyDialogControllerV2$getPrivacyDialogController$1.$source = abstractOngoingPrivacyChip;
                        privacyDialogControllerV2$getPrivacyDialogController$1.$$delegate_0 = controllerDialogTransitionController;
                        VarHandle.storeStoreFence();
                    }
                    if (privacyDialogControllerV2$getPrivacyDialogController$1 == null) {
                        systemUIDialogCreateDialog.show();
                    } else {
                        TransitionAnimator.Companion.getClass();
                        DialogTransitionAnimator dialogTransitionAnimator = this.this$0.dialogTransitionAnimator;
                        DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
                        dialogTransitionAnimator.show((Dialog) systemUIDialogCreateDialog, (DialogTransitionAnimator.Controller) privacyDialogControllerV2$getPrivacyDialogController$1, false);
                    }
                } else {
                    systemUIDialogCreateDialog.show();
                }
                this.this$0.privacyLogger.logShowDialogV2Contents(listAccess$filterAndSelect);
                this.this$0.dialog = systemUIDialogCreateDialog;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v1, types: [com.android.systemui.privacy.PrivacyDialogDelegateV2$PrivacyElement] */
        @Override // java.lang.Runnable
        public final void run() {
            PrivacyType privacyElement;
            Object next;
            List<PermissionGroupUsage> listAccess$permGroupUsage = PrivacyDialogControllerV2.access$permGroupUsage(this.this$0);
            List<UserInfo> userProfiles = this.this$0.userTracker.getUserProfiles();
            this.this$0.privacyLogger.logUnfilteredPermGroupUsage(listAccess$permGroupUsage);
            PrivacyDialogControllerV2 privacyDialogControllerV2 = this.this$0;
            ArrayList arrayList = new ArrayList();
            for (PermissionGroupUsage permissionGroupUsage : listAccess$permGroupUsage) {
                Iterator it = userProfiles.iterator();
                while (true) {
                    privacyElement = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (((UserInfo) next).id == UserHandle.getUserId(permissionGroupUsage.getUid())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                UserInfo userInfo = (UserInfo) next;
                if (PrivacyDialogControllerV2.access$isAvailable(privacyDialogControllerV2, permissionGroupUsage.getPermissionGroupName()) && (userInfo != null || permissionGroupUsage.isPhoneCall())) {
                    CharSequence charSequenceAccess$getLabelForPackage = permissionGroupUsage.isPhoneCall() ? "" : PrivacyDialogControllerV2.access$getLabelForPackage(privacyDialogControllerV2, permissionGroupUsage.getPackageName(), permissionGroupUsage.getUid());
                    int userId = UserHandle.getUserId(permissionGroupUsage.getUid());
                    Intent intentAccess$getStartViewPermissionUsageIntent = PrivacyDialogControllerV2.access$getStartViewPermissionUsageIntent(privacyDialogControllerV2, permissionGroupUsage.getPackageName(), permissionGroupUsage.getPermissionGroupName(), permissionGroupUsage.getAttributionTag(), permissionGroupUsage.getAttributionLabel() != null);
                    String permissionGroupName = permissionGroupUsage.getPermissionGroupName();
                    int iHashCode = permissionGroupName.hashCode();
                    if (iHashCode != -1140935117) {
                        if (iHashCode != 828638019) {
                            if (iHashCode == 1581272376 && permissionGroupName.equals("android.permission-group.MICROPHONE")) {
                                privacyElement = PrivacyType.TYPE_MICROPHONE;
                            }
                        } else if (permissionGroupName.equals("android.permission-group.LOCATION")) {
                            privacyElement = PrivacyType.TYPE_LOCATION;
                        }
                    } else if (permissionGroupName.equals("android.permission-group.CAMERA")) {
                        privacyElement = PrivacyType.TYPE_CAMERA;
                    }
                    PrivacyType privacyType = privacyElement;
                    privacyType.getClass();
                    String packageName = permissionGroupUsage.getPackageName();
                    CharSequence attributionTag = permissionGroupUsage.getAttributionTag();
                    CharSequence attributionLabel = permissionGroupUsage.getAttributionLabel();
                    CharSequence proxyLabel = permissionGroupUsage.getProxyLabel();
                    long lastAccessTimeMillis = permissionGroupUsage.getLastAccessTimeMillis();
                    boolean zIsActive = permissionGroupUsage.isActive();
                    boolean zIsPhoneCall = permissionGroupUsage.isPhoneCall();
                    boolean z = intentAccess$getStartViewPermissionUsageIntent != null;
                    String permissionGroupName2 = permissionGroupUsage.getPermissionGroupName();
                    if (intentAccess$getStartViewPermissionUsageIntent == null) {
                        intentAccess$getStartViewPermissionUsageIntent = privacyDialogControllerV2.getDefaultManageAppPermissionsIntent(permissionGroupUsage.getPackageName(), userId);
                    }
                    privacyElement = new PrivacyDialogDelegateV2.PrivacyElement(privacyType, packageName, userId, charSequenceAccess$getLabelForPackage, attributionTag, attributionLabel, proxyLabel, lastAccessTimeMillis, zIsActive, zIsPhoneCall, z, permissionGroupName2, intentAccess$getStartViewPermissionUsageIntent);
                }
                if (privacyElement != null) {
                    arrayList.add(privacyElement);
                }
            }
            Executor executor = this.this$0.uiExecutor;
            PrivacyDialogControllerV2 privacyDialogControllerV22 = this.this$0;
            Context context = this.$context;
            AbstractOngoingPrivacyChip abstractOngoingPrivacyChip = this.$privacyChip;
            RunnableC03301 runnableC03301 = new RunnableC03301();
            runnableC03301.this$0 = privacyDialogControllerV22;
            runnableC03301.$items = arrayList;
            runnableC03301.$context = context;
            runnableC03301.$privacyChip = abstractOngoingPrivacyChip;
            VarHandle.storeStoreFence();
            executor.execute(runnableC03301);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.privacy.PrivacyDialogControllerV2$startActivity$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class C14871 implements ActivityStarter.Callback {
        public /* synthetic */ PrivacyDialogControllerV2 this$0;

        @Override // com.android.systemui.plugins.ActivityStarter.Callback
        public final void onActivityStarted(int i) {
            boolean zIsStartResultSuccessful = ActivityManager.isStartResultSuccessful(i);
            PrivacyDialogControllerV2 privacyDialogControllerV2 = this.this$0;
            if (zIsStartResultSuccessful) {
                privacyDialogControllerV2.dismissDialog();
                return;
            }
            Dialog dialog = privacyDialogControllerV2.dialog;
            if (dialog != null) {
                dialog.show();
            }
        }
    }

    public PrivacyDialogControllerV2(PermissionManager permissionManager, PackageManager packageManager, LocationManager locationManager, PrivacyItemController privacyItemController, UserTracker userTracker, ActivityStarter activityStarter, Executor executor, Executor executor2, PrivacyLogger privacyLogger, KeyguardStateController keyguardStateController, AppOpsController appOpsController, UiEventLogger uiEventLogger, DialogTransitionAnimator dialogTransitionAnimator, PrivacyDialogDelegateV2.Factory factory) {
        this.permissionManager = permissionManager;
        this.packageManager = packageManager;
        this.locationManager = locationManager;
        this.privacyItemController = privacyItemController;
        this.userTracker = userTracker;
        this.activityStarter = activityStarter;
        this.backgroundExecutor = executor;
        this.uiExecutor = executor2;
        this.privacyLogger = privacyLogger;
        this.keyguardStateController = keyguardStateController;
        this.appOpsController = appOpsController;
        this.uiEventLogger = uiEventLogger;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.privacyDialogDelegateV2Factory = factory;
        PrivacyDialogControllerV2$onDialogDismissed$1 privacyDialogControllerV2$onDialogDismissed$1 = new PrivacyDialogControllerV2$onDialogDismissed$1();
        privacyDialogControllerV2$onDialogDismissed$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onDialogDismissed = privacyDialogControllerV2$onDialogDismissed$1;
    }

    public static final void access$closeApp(PrivacyDialogControllerV2 privacyDialogControllerV2, String str, int i) {
        privacyDialogControllerV2.uiEventLogger.log(PrivacyDialogEvent.PRIVACY_DIALOG_ITEM_CLICKED_TO_CLOSE_APP, i, str);
        privacyDialogControllerV2.privacyLogger.logCloseAppFromDialog(str, i);
        ActivityManager.getService().stopAppForUser(str, i);
    }

    public static final List access$filterAndSelect(PrivacyDialogControllerV2 privacyDialogControllerV2, List list) {
        Object obj;
        List listEmptyList;
        List<String> list2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : list) {
            PrivacyType type = ((PrivacyDialogDelegateV2.PrivacyElement) obj2).getType();
            Object arrayList = linkedHashMap.get(type);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(type, arrayList);
            }
            ((List) arrayList).add(obj2);
        }
        SortedMap sortedMap = MapsKt__MapsJVMKt.toSortedMap(linkedHashMap);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = sortedMap.entrySet().iterator();
        while (it.hasNext()) {
            List list3 = (List) ((Map.Entry) it.next()).getValue();
            list3.getClass();
            List list4 = list3;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list4) {
                PrivacyDialogDelegateV2.PrivacyElement privacyElement = (PrivacyDialogDelegateV2.PrivacyElement) obj3;
                if (privacyElement.isActive && ((list2 = mDotHidePkgs) == null || !list2.contains(privacyElement.getPackageName()))) {
                    arrayList3.add(obj3);
                }
            }
            if (arrayList3.isEmpty()) {
                Iterator it2 = list4.iterator();
                if (it2.hasNext()) {
                    Object next = it2.next();
                    if (it2.hasNext()) {
                        long lastActiveTimestamp = ((PrivacyDialogDelegateV2.PrivacyElement) next).getLastActiveTimestamp();
                        do {
                            Object next2 = it2.next();
                            long lastActiveTimestamp2 = ((PrivacyDialogDelegateV2.PrivacyElement) next2).getLastActiveTimestamp();
                            if (lastActiveTimestamp < lastActiveTimestamp2) {
                                next = next2;
                                lastActiveTimestamp = lastActiveTimestamp2;
                            }
                        } while (it2.hasNext());
                    }
                    obj = next;
                } else {
                    obj = null;
                }
                PrivacyDialogDelegateV2.PrivacyElement privacyElement2 = (PrivacyDialogDelegateV2.PrivacyElement) obj;
                if (privacyElement2 == null || (listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(privacyElement2)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            } else {
                listEmptyList = CollectionsKt___CollectionsKt.sortedWith(arrayList3, new PrivacyDialogControllerV2$filterAndSelect$lambda$5$$inlined$sortedByDescending$1());
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listEmptyList);
        }
        return arrayList2;
    }

    public static final CharSequence access$getLabelForPackage(PrivacyDialogControllerV2 privacyDialogControllerV2, String str, int i) {
        try {
            CharSequence charSequenceLoadLabel = privacyDialogControllerV2.packageManager.getApplicationInfoAsUser(str, 0, UserHandle.getUserId(i)).loadLabel(privacyDialogControllerV2.packageManager);
            charSequenceLoadLabel.getClass();
            return charSequenceLoadLabel;
        } catch (PackageManager.NameNotFoundException unused) {
            privacyDialogControllerV2.privacyLogger.logLabelNotFound(str);
            return str;
        }
    }

    public static final Intent access$getStartViewPermissionUsageIntent(PrivacyDialogControllerV2 privacyDialogControllerV2, String str, String str2, CharSequence charSequence, boolean z) {
        ActivityInfo activityInfo;
        if (charSequence != null && z && privacyDialogControllerV2.locationManager.isProviderPackage(null, str, charSequence.toString())) {
            Intent intent = new Intent("android.intent.action.MANAGE_PERMISSION_USAGE");
            intent.setPackage(str);
            intent.putExtra("android.intent.extra.PERMISSION_GROUP_NAME", str2);
            intent.putExtra("android.intent.extra.ATTRIBUTION_TAGS", new String[]{charSequence.toString()});
            intent.putExtra("android.intent.extra.SHOWING_ATTRIBUTION", true);
            ResolveInfo resolveInfoResolveActivity = privacyDialogControllerV2.packageManager.resolveActivity(intent, PackageManager.ResolveInfoFlags.of(0L));
            if (Intrinsics.areEqual((resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? null : activityInfo.permission, "android.permission.START_VIEW_PERMISSION_USAGE")) {
                intent.setComponent(new ComponentName(str, resolveInfoResolveActivity.activityInfo.name));
                return intent;
            }
        }
        return null;
    }

    public static final boolean access$isAvailable(PrivacyDialogControllerV2 privacyDialogControllerV2, String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1140935117) {
            if (str.equals("android.permission-group.CAMERA")) {
                return privacyDialogControllerV2.privacyItemController.getMicCameraAvailable();
            }
            return false;
        }
        if (iHashCode == 828638019) {
            if (str.equals("android.permission-group.LOCATION")) {
                return privacyDialogControllerV2.privacyItemController.getLocationAvailable();
            }
            return false;
        }
        if (iHashCode == 1581272376 && str.equals("android.permission-group.MICROPHONE")) {
            return privacyDialogControllerV2.privacyItemController.getMicCameraAvailable();
        }
        return false;
    }

    public static final void access$manageApp(PrivacyDialogControllerV2 privacyDialogControllerV2, String str, int i, Intent intent) {
        privacyDialogControllerV2.uiEventLogger.log(PrivacyDialogEvent.PRIVACY_DIALOG_ITEM_CLICKED_TO_APP_SETTINGS, i, str);
        privacyDialogControllerV2.privacyLogger.logStartSettingsActivityFromDialog(str, i);
        privacyDialogControllerV2.startActivity(intent);
    }

    public static final void access$openPrivacyDashboard(PrivacyDialogControllerV2 privacyDialogControllerV2) {
        privacyDialogControllerV2.uiEventLogger.log(PrivacyDialogEvent.PRIVACY_DIALOG_CLICK_TO_PRIVACY_DASHBOARD);
        privacyDialogControllerV2.privacyLogger.logStartPrivacyDashboardFromDialog();
        privacyDialogControllerV2.startActivity(new Intent("android.intent.action.REVIEW_PERMISSION_USAGE"));
    }

    public static final List access$permGroupUsage(PrivacyDialogControllerV2 privacyDialogControllerV2) {
        return privacyDialogControllerV2.permissionManager.getIndicatorAppOpUsageData(((AppOpsControllerImpl) privacyDialogControllerV2.appOpsController).mMicMuted);
    }

    public final void dismissDialog() {
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final Intent getDefaultManageAppPermissionsIntent(String str, int i) {
        Intent intent = new Intent("android.intent.action.MANAGE_APP_PERMISSIONS");
        intent.putExtra("android.intent.extra.PACKAGE_NAME", str);
        intent.putExtra("android.intent.extra.USER", UserHandle.of(i));
        return intent;
    }

    public final void showDialog(Context context, AbstractOngoingPrivacyChip abstractOngoingPrivacyChip) {
        dismissDialog();
        Executor executor = this.backgroundExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$context = context;
        anonymousClass1.$privacyChip = abstractOngoingPrivacyChip;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public final void startActivity(Intent intent) {
        Dialog dialog;
        if (!this.keyguardStateController.isUnlocked() && (dialog = this.dialog) != null) {
            dialog.hide();
        }
        ActivityStarter activityStarter = this.activityStarter;
        C14871 c14871 = new C14871();
        c14871.this$0 = this;
        VarHandle.storeStoreFence();
        activityStarter.startActivity(intent, true, (ActivityStarter.Callback) c14871);
    }
}
