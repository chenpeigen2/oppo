package com.android.systemui.privacy;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.location.LocationManager;
import android.os.UserHandle;
import android.permission.PermissionManager;
import android.util.Log;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.appops.AppOpsControllerImpl;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.privacy.PrivacyDialogDelegate;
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
public final class PrivacyDialogController {
    private static final String TAG = "PrivacyDialogController";
    public static int privacyPermissionCount;
    private final ActivityStarter activityStarter;
    private final AppOpsController appOpsController;
    private final Executor backgroundExecutor;
    private Dialog dialog;
    private final KeyguardStateController keyguardStateController;
    private final LocationManager locationManager;
    private final PrivacyDialogController$onDialogDismissed$1 onDialogDismissed;
    private final PackageManager packageManager;
    private final PermissionManager permissionManager;
    private final PrivacyDialogDelegate.Factory privacyDialogDelegateFactory;
    private final PrivacyItemController privacyItemController;
    private final PrivacyLogger privacyLogger;
    private final UiEventLogger uiEventLogger;
    private final Executor uiExecutor;
    private final UserTracker userTracker;
    public static final Companion Companion = new Companion();
    private static List<String> mDotHidePkgs = CollectionsKt__CollectionsKt.emptyList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final List<String> getMDotHidePkgs() {
            return PrivacyDialogController.mDotHidePkgs;
        }

        public final int getPrivacyPermissionCount() {
            return PrivacyDialogController.privacyPermissionCount;
        }

        public final void setMDotHidePkgs(List<String> list) {
            PrivacyDialogController.mDotHidePkgs = list;
        }

        public final void setPrivacyPermissionCount(int i) {
            PrivacyDialogController.privacyPermissionCount = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.privacy.PrivacyDialogController$showDialog$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ PrivacyDialogController this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.privacy.PrivacyDialogController$showDialog$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC03291 implements Runnable {
            public /* synthetic */ Context $context;
            public /* synthetic */ List $items;
            public /* synthetic */ PrivacyDialogController this$0;

            @Override // java.lang.Runnable
            public final void run() {
                List<PrivacyDialogDelegate.PrivacyElement> listAccess$filterAndSelect = PrivacyDialogController.access$filterAndSelect(this.this$0, this.$items);
                if (listAccess$filterAndSelect.isEmpty()) {
                    Log.w(PrivacyDialogController.TAG, "Trying to show empty dialog");
                    return;
                }
                PrivacyDialogDelegate privacyDialogDelegateCreate = this.this$0.privacyDialogDelegateFactory.create(this.$context, listAccess$filterAndSelect, new PrivacyDialogController$showDialog$1$1$delegate$1(4, this.this$0, PrivacyDialogController.class, "startActivity", "startActivity(Ljava/lang/String;ILjava/lang/CharSequence;Landroid/content/Intent;)V", 0));
                SystemUIDialog systemUIDialogCreateDialog = privacyDialogDelegateCreate.createDialog();
                systemUIDialogCreateDialog.setShowForAllUsers(true);
                privacyDialogDelegateCreate.addOnDismissListener(this.this$0.onDialogDismissed);
                systemUIDialogCreateDialog.show();
                this.this$0.privacyLogger.logShowDialogContents(listAccess$filterAndSelect);
                this.this$0.dialog = systemUIDialogCreateDialog;
                PrivacyDialogController.Companion.setPrivacyPermissionCount(((ArrayList) listAccess$filterAndSelect).size());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 308
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.privacy.PrivacyDialogController.AnonymousClass1.run():void");
        }
    }

    public PrivacyDialogController(PermissionManager permissionManager, PackageManager packageManager, LocationManager locationManager, PrivacyItemController privacyItemController, UserTracker userTracker, ActivityStarter activityStarter, Executor executor, Executor executor2, PrivacyLogger privacyLogger, KeyguardStateController keyguardStateController, AppOpsController appOpsController, UiEventLogger uiEventLogger, PrivacyDialogDelegate.Factory factory) {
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
        this.privacyDialogDelegateFactory = factory;
        PrivacyDialogController$onDialogDismissed$1 privacyDialogController$onDialogDismissed$1 = new PrivacyDialogController$onDialogDismissed$1();
        privacyDialogController$onDialogDismissed$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onDialogDismissed = privacyDialogController$onDialogDismissed$1;
    }

    public static final List access$filterAndSelect(PrivacyDialogController privacyDialogController, List list) {
        Object obj;
        List listEmptyList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : list) {
            PrivacyType type = ((PrivacyDialogDelegate.PrivacyElement) obj2).getType();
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
            List list2 = (List) ((Map.Entry) it.next()).getValue();
            list2.getClass();
            List list3 = list2;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list3) {
                PrivacyDialogDelegate.PrivacyElement privacyElement = (PrivacyDialogDelegate.PrivacyElement) obj3;
                if (privacyElement.getActive() && !mDotHidePkgs.contains(privacyElement.getPackageName())) {
                    arrayList3.add(obj3);
                }
            }
            if (arrayList3.isEmpty()) {
                Iterator it2 = list3.iterator();
                if (it2.hasNext()) {
                    Object next = it2.next();
                    if (it2.hasNext()) {
                        long lastActiveTimestamp = ((PrivacyDialogDelegate.PrivacyElement) next).getLastActiveTimestamp();
                        do {
                            Object next2 = it2.next();
                            long lastActiveTimestamp2 = ((PrivacyDialogDelegate.PrivacyElement) next2).getLastActiveTimestamp();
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
                PrivacyDialogDelegate.PrivacyElement privacyElement2 = (PrivacyDialogDelegate.PrivacyElement) obj;
                if (privacyElement2 == null || (listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(privacyElement2)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            } else {
                listEmptyList = CollectionsKt___CollectionsKt.sortedWith(arrayList3, new PrivacyDialogController$filterAndSelect$lambda$6$$inlined$sortedByDescending$1());
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listEmptyList);
        }
        return arrayList2;
    }

    public static final PrivacyType access$filterType(PrivacyDialogController privacyDialogController, PrivacyType privacyType) {
        if (privacyType == null) {
            return null;
        }
        if (((privacyType == PrivacyType.TYPE_CAMERA || privacyType == PrivacyType.TYPE_MICROPHONE) && privacyDialogController.privacyItemController.getMicCameraAvailable()) || (privacyType == PrivacyType.TYPE_LOCATION && privacyDialogController.privacyItemController.getLocationAvailable())) {
            return privacyType;
        }
        return null;
    }

    public static final CharSequence access$getLabelForPackage(PrivacyDialogController privacyDialogController, String str, int i) {
        try {
            CharSequence charSequenceLoadLabel = privacyDialogController.packageManager.getApplicationInfoAsUser(str, 0, UserHandle.getUserId(i)).loadLabel(privacyDialogController.packageManager);
            charSequenceLoadLabel.getClass();
            return charSequenceLoadLabel;
        } catch (PackageManager.NameNotFoundException unused) {
            MotionLayout$$ExternalSyntheticOutline0.m("Label not found for: ", str, TAG);
            return str;
        }
    }

    public static final Intent access$getManagePermissionIntent(PrivacyDialogController privacyDialogController, String str, int i, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        ActivityInfo activityInfo;
        if (charSequence2 != null && z && privacyDialogController.locationManager.isProviderPackage(null, str, charSequence2.toString())) {
            Intent intentM = UtilsKt$$ExternalSyntheticOutline0.m("android.intent.action.MANAGE_PERMISSION_USAGE", str);
            intentM.putExtra("android.intent.extra.PERMISSION_GROUP_NAME", charSequence.toString());
            intentM.putExtra("android.intent.extra.ATTRIBUTION_TAGS", new String[]{charSequence2.toString()});
            intentM.putExtra("android.intent.extra.SHOWING_ATTRIBUTION", true);
            ResolveInfo resolveInfoResolveActivity = privacyDialogController.packageManager.resolveActivity(intentM, PackageManager.ResolveInfoFlags.of(0L));
            if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null && Intrinsics.areEqual(activityInfo.permission, "android.permission.START_VIEW_PERMISSION_USAGE")) {
                intentM.setComponent(new ComponentName(str, resolveInfoResolveActivity.activityInfo.name));
                return intentM;
            }
        }
        return privacyDialogController.getDefaultManageAppPermissionsIntent(str, i);
    }

    public static final List access$permGroupUsage(PrivacyDialogController privacyDialogController) {
        return privacyDialogController.permissionManager.getIndicatorAppOpUsageData(((AppOpsControllerImpl) privacyDialogController.appOpsController).mMicMuted);
    }

    public static final void access$startActivity(PrivacyDialogController privacyDialogController, String str, int i, Intent intent) {
        Dialog dialog;
        if (intent == null) {
            intent = privacyDialogController.getDefaultManageAppPermissionsIntent(str, i);
        }
        privacyDialogController.uiEventLogger.log(PrivacyDialogEvent.PRIVACY_DIALOG_ITEM_CLICKED_TO_APP_SETTINGS, i, str);
        privacyDialogController.privacyLogger.logStartSettingsActivityFromDialog(str, i);
        if (!privacyDialogController.keyguardStateController.isUnlocked() && (dialog = privacyDialogController.dialog) != null) {
            dialog.hide();
        }
        ActivityStarter activityStarter = privacyDialogController.activityStarter;
        PrivacyDialogController$startActivity$1 privacyDialogController$startActivity$1 = new PrivacyDialogController$startActivity$1();
        privacyDialogController$startActivity$1.this$0 = privacyDialogController;
        VarHandle.storeStoreFence();
        activityStarter.startActivity(intent, true, (ActivityStarter.Callback) privacyDialogController$startActivity$1);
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

    public final void showDialog(Context context) {
        dismissDialog();
        Executor executor = this.backgroundExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }
}
