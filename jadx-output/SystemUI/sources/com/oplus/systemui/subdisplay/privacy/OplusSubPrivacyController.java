package com.oplus.systemui.subdisplay.privacy;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.appops.AppOpsControllerImpl;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import com.oplus.systemui.privacy.OplusPrivacyItem;
import com.oplus.systemui.privacy.OplusPrivacyType;
import com.oplus.systemui.privacy.SubPrivacyUsageItem;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubPrivacyController implements PrivacyItemController.Callback, LocationController.LocationChangeCallback, DeviceStateController.StateChangedListener, ConfigurationController.ConfigurationListener {
    private static final String EXTRA_PRIVACY_USAGE_ITEMS = "privacyUsageItems";
    private static final String METHOD_PRIVACY_LOCATION_UPDATE = "privacy_location_update";
    private static final String METHOD_PRIVACY_RESET = "privacy_reset";
    private static final String METHOD_PRIVACY_STATE_UPDATE = "privacy_state_update";
    private static final String TAG = "OplusSubPrivacyController";
    public AppOpsController appOpsController;
    private Handler bgHandler;
    public ConfigurationController configurationController;
    public Context context;
    private final List<Integer> iconIds;
    public boolean isLocationShow;
    public LocationController locationController;
    public PrivacyItemController privacyController;
    private RemoteViews privacyIconsView;
    private RemoteViews privacyTipIcon;
    public static final Companion Companion = new Companion();
    private static final OplusSubPrivacyController instance = new OplusSubPrivacyController();
    public static final Uri PRIVACY_PROVIDER_URI = Uri.parse("content://com.oplus.secondaryhome.systemui.SubSysUiProvider");
    private List<PrivacyItem> currentPrivacyItems = CollectionsKt__CollectionsKt.emptyList();
    private List<PrivacyItem> previousPrivacyItems = CollectionsKt__CollectionsKt.emptyList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusSubPrivacyController getInstance() {
            return OplusSubPrivacyController.instance;
        }
    }

    public OplusSubPrivacyController() {
        SystemClock.elapsedRealtime();
        this.iconIds = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.sub_icon_one), Integer.valueOf(R.id.sub_icon_two), Integer.valueOf(R.id.sub_icon_three)});
    }

    public static final void access$call(OplusSubPrivacyController oplusSubPrivacyController) {
        oplusSubPrivacyController.getClass();
        Bundle bundle = new Bundle();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            StringBuilder sb = new StringBuilder("OplusSubPrivacyController-->");
            RemoteViews remoteViews = oplusSubPrivacyController.privacyIconsView;
            RemoteViews remoteViews2 = oplusSubPrivacyController.privacyTipIcon;
            PrivacyItemController privacyItemController = oplusSubPrivacyController.privacyController;
            if (privacyItemController == null) {
                privacyItemController = null;
            }
            boolean micCameraAvailable = privacyItemController.getMicCameraAvailable();
            PrivacyItemController privacyItemController2 = oplusSubPrivacyController.privacyController;
            if (privacyItemController2 == null) {
                privacyItemController2 = null;
            }
            boolean locationAvailable = privacyItemController2.getLocationAvailable();
            AppOpsController appOpsController = oplusSubPrivacyController.appOpsController;
            if (appOpsController == null) {
                appOpsController = null;
            }
            boolean z = ((AppOpsControllerImpl) appOpsController).mMicMuted;
            StringBuilder sb2 = new StringBuilder("call privacyIconsView:");
            sb2.append(remoteViews);
            sb2.append(" privacyTipIcon:");
            sb2.append(remoteViews2);
            sb2.append("micCameraAvailable:");
            KeyguardLogger$$ExternalSyntheticOutline0.m(" locationAvailable:", " isMicMuted:", sb2, micCameraAvailable, locationAvailable);
            sb2.append(z);
            sb.append(sb2.toString());
            Log.d("SystemUi--Statusbar", sb.toString());
        }
        RemoteViews remoteViews3 = oplusSubPrivacyController.privacyIconsView;
        if (remoteViews3 != null) {
            bundle.putParcelable("iconsContent", remoteViews3);
        }
        List<PrivacyItem> list = oplusSubPrivacyController.currentPrivacyItems;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(((PrivacyItem) obj).getPrivacyType())) {
                arrayList.add(obj);
            }
        }
        bundle.putInt("iconsCount", arrayList.size());
        RemoteViews remoteViews4 = oplusSubPrivacyController.privacyTipIcon;
        if (remoteViews4 != null) {
            bundle.putParcelable("tipContent", remoteViews4);
        }
        PrivacyItemController privacyItemController3 = oplusSubPrivacyController.privacyController;
        if (privacyItemController3 == null) {
            privacyItemController3 = null;
        }
        bundle.putBoolean("micCameraAvailable", privacyItemController3.getMicCameraAvailable());
        PrivacyItemController privacyItemController4 = oplusSubPrivacyController.privacyController;
        if (privacyItemController4 == null) {
            privacyItemController4 = null;
        }
        bundle.putBoolean("locationAvailable", privacyItemController4.getLocationAvailable());
        AppOpsController appOpsController2 = oplusSubPrivacyController.appOpsController;
        if (appOpsController2 == null) {
            appOpsController2 = null;
        }
        bundle.putBoolean("isMicMuted", ((AppOpsControllerImpl) appOpsController2).mMicMuted);
        SubPrivacyUsageBuilder subPrivacyUsageBuilder = SubPrivacyUsageBuilder.INSTANCE;
        Context context = oplusSubPrivacyController.context;
        if (context == null) {
            context = null;
        }
        PrivacyItemController privacyItemController5 = oplusSubPrivacyController.privacyController;
        if (privacyItemController5 == null) {
            privacyItemController5 = null;
        }
        AppOpsController appOpsController3 = oplusSubPrivacyController.appOpsController;
        if (appOpsController3 == null) {
            appOpsController3 = null;
        }
        ArrayList<SubPrivacyUsageItem> arrayListBuild = subPrivacyUsageBuilder.build(context, privacyItemController5, appOpsController3);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListBuild, 10));
        int size = arrayListBuild.size();
        int i = 0;
        while (i < size) {
            SubPrivacyUsageItem subPrivacyUsageItem = arrayListBuild.get(i);
            i++;
            arrayList2.add(subPrivacyUsageItem.toBundle());
        }
        bundle.putParcelableArrayList(EXTRA_PRIVACY_USAGE_ITEMS, new ArrayList<>(arrayList2));
        try {
            Context context2 = oplusSubPrivacyController.context;
            if (context2 == null) {
                context2 = null;
            }
            context2.createContextAsUser(new UserHandle(OsBinderCacheUtils.getCurrentUserId()), 0).getContentResolver().call(PRIVACY_PROVIDER_URI, METHOD_PRIVACY_STATE_UPDATE, (String) null, bundle);
        } catch (RemoteException e) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, TAG, FileProvider$$ExternalSyntheticOutline0.m("call RemoteException: ", e.getMessage()), null, 8);
        } catch (IllegalArgumentException e2) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, TAG, FileProvider$$ExternalSyntheticOutline0.m("call IllegalArgumentException: ", e2.getMessage()), null, 8);
        }
    }

    public static final void access$callLocationUpdate(OplusSubPrivacyController oplusSubPrivacyController) {
        Object objM10817constructorimpl;
        oplusSubPrivacyController.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isLocationShow", oplusSubPrivacyController.isLocationShow);
        try {
            Context context = oplusSubPrivacyController.context;
            if (context == null) {
                context = null;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(context.createContextAsUser(new UserHandle(OsBinderCacheUtils.getCurrentUserId()), 0).getContentResolver().call(PRIVACY_PROVIDER_URI, METHOD_PRIVACY_LOCATION_UPDATE, (String) null, bundle));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, TAG, FileProvider$$ExternalSyntheticOutline0.m("callLocationUpdate: exception=", thM10818exceptionOrNullimpl.getMessage()), null, 8);
        }
    }

    public static final void access$callReset(OplusSubPrivacyController oplusSubPrivacyController) {
        oplusSubPrivacyController.getClass();
        Bundle bundle = new Bundle();
        try {
            Context context = oplusSubPrivacyController.context;
            if (context == null) {
                context = null;
            }
            context.createContextAsUser(new UserHandle(OsBinderCacheUtils.getCurrentUserId()), 0).getContentResolver().call(PRIVACY_PROVIDER_URI, METHOD_PRIVACY_RESET, (String) null, bundle);
        } catch (RemoteException e) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, TAG, FileProvider$$ExternalSyntheticOutline0.m("callReset RemoteException: ", e.getMessage()), null, 8);
        } catch (IllegalArgumentException e2) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, TAG, FileProvider$$ExternalSyntheticOutline0.m("callReset IllegalArgumentException: ", e2.getMessage()), null, 8);
        }
        oplusSubPrivacyController.privacyIconsView = null;
        oplusSubPrivacyController.privacyTipIcon = null;
    }

    public final void createOrUpdateIconViews() {
        List<PrivacyItem> list;
        OplusPrivacyType privacyType;
        RemoteViews remoteViews;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "OplusSubPrivacyController-->createOrUpdateIconViews");
        }
        Context context = this.context;
        if (context == null) {
            context = null;
        }
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.oplus_sub_privacy_icons);
        this.privacyIconsView = remoteViews2;
        remoteViews2.setViewVisibility(R.id.sub_icon_bg, 0);
        int size = this.currentPrivacyItems.size();
        long timeStampElapsed = 0;
        int i = 0;
        while (true) {
            list = this.currentPrivacyItems;
            if (i >= size) {
                break;
            }
            if (list.get(i).getTimeStampElapsed() > timeStampElapsed) {
                timeStampElapsed = this.currentPrivacyItems.get(i).getTimeStampElapsed();
                this.currentPrivacyItems.get(i);
            }
            i++;
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "OplusSubPrivacyController-->".concat("filterDuplicateType before index:" + i2 + " type:" + list.get(i2).getPrivacyType() + " app:" + list.get(i2).getApplication()));
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(((PrivacyItem) obj).getPrivacyType())) {
                arrayList.add(obj);
            }
        }
        int size3 = arrayList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "OplusSubPrivacyController-->".concat("filterDuplicateType after index:" + i3 + " type:" + list.get(i3).getPrivacyType() + " app:" + list.get(i3).getApplication()));
            }
        }
        int size4 = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size4) {
            Object obj2 = arrayList.get(i5);
            i5++;
            int i6 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            PrivacyItem privacyItem = (PrivacyItem) obj2;
            if (i4 < this.iconIds.size()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    KeyguardService$$ExternalSyntheticOutline0.m(i4, "createOrUpdateIconViews setViewVisibility i:", "OplusSubPrivacyController-->", "SystemUi--Statusbar");
                }
                RemoteViews remoteViews3 = this.privacyIconsView;
                if (remoteViews3 != null) {
                    remoteViews3.setViewVisibility(R.id.privacy_chip, 0);
                }
                RemoteViews remoteViews4 = this.privacyIconsView;
                if (remoteViews4 != null) {
                    remoteViews4.setViewVisibility(R.id.sub_icon_bg, 0);
                }
                RemoteViews remoteViews5 = this.privacyIconsView;
                if (remoteViews5 != null) {
                    remoteViews5.setViewVisibility(R.id.icons_container, 0);
                }
                OplusPrivacyItem oplusPrivacyItemCopy = OplusPrivacyItem.Companion.copy(privacyItem);
                if (oplusPrivacyItemCopy != null && (privacyType = oplusPrivacyItemCopy.getPrivacyType()) != null && (remoteViews = this.privacyIconsView) != null) {
                    remoteViews.setImageViewResource(this.iconIds.get(i4).intValue(), privacyType.getIconId());
                }
                RemoteViews remoteViews6 = this.privacyIconsView;
                if (remoteViews6 != null) {
                    remoteViews6.setViewVisibility(this.iconIds.get(i4).intValue(), 0);
                }
            }
            i4 = i6;
        }
        int i7 = 0;
        for (Object obj3 : this.iconIds) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            int iIntValue = ((Number) obj3).intValue();
            if (i7 >= arrayList.size()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(i7, "createOrUpdateIconViews index:", " GONE", "OplusSubPrivacyController-->", "SystemUi--Statusbar");
                }
                RemoteViews remoteViews7 = this.privacyIconsView;
                if (remoteViews7 != null) {
                    remoteViews7.setViewVisibility(iIntValue, 8);
                }
            }
            i7 = i8;
        }
        int size5 = arrayList.size();
        RemoteViews remoteViews8 = this.privacyIconsView;
        if (size5 > 1) {
            if (remoteViews8 != null) {
                remoteViews8.setViewVisibility(R.id.multi_icon_space, 0);
            }
        } else if (remoteViews8 != null) {
            remoteViews8.setViewVisibility(R.id.multi_icon_space, 8);
        }
    }

    public final void createOrUpdateTipIcon() {
        RemoteViews remoteViews;
        Context context = this.context;
        if (context == null) {
            context = null;
        }
        this.privacyTipIcon = new RemoteViews(context.getPackageName(), R.layout.oplus_privacy_tip_icon);
        if (this.currentPrivacyItems.isEmpty() || (remoteViews = this.privacyTipIcon) == null) {
            return;
        }
        remoteViews.setViewVisibility(R.id.privacy_dot, 0);
    }

    public final void ensureHandler() {
        if (this.bgHandler == null) {
            this.bgHandler = new Handler((Looper) Dependency.sDependency.getDependencyInner(Dependency.BG_LOOPER));
        }
    }

    public final void init(Context context, PrivacyItemController privacyItemController, AppOpsController appOpsController, LocationController locationController, ConfigurationController configurationController) {
        this.context = context;
        this.privacyController = privacyItemController;
        this.locationController = locationController;
        this.configurationController = configurationController;
        this.appOpsController = appOpsController;
        ((LocationControllerImpl) locationController).addCallback(this);
        ensureHandler();
        Handler handler = this.bgHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.oplus.systemui.subdisplay.privacy.OplusSubPrivacyController.init.1
                @Override // java.lang.Runnable
                public final void run() {
                    OplusSubPrivacyController.access$callReset(OplusSubPrivacyController.this);
                }
            });
        }
    }

    public final void notifySubdisplay() {
        if (DeviceStateController.getInstance().mFoldState == 3) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "OplusSubPrivacyController-->ignore update sub display for location");
                return;
            }
            return;
        }
        ensureHandler();
        if (this.currentPrivacyItems.isEmpty()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "OplusSubPrivacyController-->notifyListeners is empty");
            }
            Handler handler = this.bgHandler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.oplus.systemui.subdisplay.privacy.OplusSubPrivacyController.notifySubdisplay.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        OplusSubPrivacyController.access$callReset(OplusSubPrivacyController.this);
                    }
                });
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "OplusSubPrivacyController-->notifyListeners is not empty");
        }
        createOrUpdateIconViews();
        createOrUpdateTipIcon();
        Handler handler2 = this.bgHandler;
        if (handler2 != null) {
            handler2.post(new Runnable() { // from class: com.oplus.systemui.subdisplay.privacy.OplusSubPrivacyController.notifySubdisplay.5
                @Override // java.lang.Runnable
                public final void run() {
                    OplusSubPrivacyController.access$call(OplusSubPrivacyController.this);
                }
            });
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) {
        notifySubdisplay();
    }

    @Override // com.android.systemui.privacy.PrivacyConfig.Callback
    public final void onFlagLocationChanged(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onFlagLocationChanged: flag:", " isLocationShow:", "OplusSubPrivacyController-->", z, this.isLocationShow));
        }
        this.isLocationShow = this.isLocationShow && !z;
    }

    @Override // com.android.systemui.statusbar.policy.LocationController.LocationChangeCallback
    public final void onLocationActiveChanged(boolean z) {
        boolean z2;
        PrivacyItemController privacyItemController = this.privacyController;
        if (privacyItemController == null) {
            privacyItemController = null;
        }
        if (privacyItemController.getLocationAvailable()) {
            z2 = false;
        } else {
            LocationController locationController = this.locationController;
            if (locationController == null) {
                locationController = null;
            }
            z2 = ((LocationControllerImpl) locationController).mAreActiveLocationRequests;
        }
        this.isLocationShow = z2;
        if (DeviceStateController.getInstance().mFoldState != 3) {
            ensureHandler();
            Handler handler = this.bgHandler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.oplus.systemui.subdisplay.privacy.OplusSubPrivacyController$updateLocation$2
                    @Override // java.lang.Runnable
                    public final void run() {
                        OplusSubPrivacyController.access$callLocationUpdate(this.this$0);
                    }
                });
            }
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "OplusSubPrivacyController-->ignore update sub display for location");
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            boolean z3 = this.isLocationShow;
            PrivacyItemController privacyItemController2 = this.privacyController;
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusSubPrivacyController-->", "SystemUi--Statusbar", TextFieldImplKt$$ExternalSyntheticOutline0.m("onLocationActiveChanged: end active:", " isLocationShow:", " available:", z, z3), (privacyItemController2 != null ? privacyItemController2 : null).getLocationAvailable());
        }
    }

    @Override // com.android.systemui.privacy.PrivacyItemController.Callback
    public void onPrivacyItemsChanged(List<PrivacyItem> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "OplusSubPrivacyController-->".concat("onPrivacyItemsChanged index:" + i + " type:" + list.get(i).getPrivacyType() + " app:" + list.get(i).getApplication()));
            }
        }
        List<PrivacyItem> list2 = this.currentPrivacyItems;
        List<PrivacyItem> list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (PrivacyItem privacyItem : list3) {
            arrayList.add(TuplesKt.to(Integer.valueOf(privacyItem.getApplication().getUid()), privacyItem.getPrivacyType().getPermGroupName()));
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        List<PrivacyItem> list4 = list2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        for (PrivacyItem privacyItem2 : list4) {
            arrayList2.add(TuplesKt.to(Integer.valueOf(privacyItem2.getApplication().getUid()), privacyItem2.getPrivacyType().getPermGroupName()));
        }
        if (Intrinsics.areEqual(set, CollectionsKt___CollectionsKt.toSet(arrayList2))) {
            return;
        }
        if (list.isEmpty()) {
            this.previousPrivacyItems = this.currentPrivacyItems;
            SystemClock.elapsedRealtime();
        }
        this.currentPrivacyItems = list;
        notifySubdisplay();
    }

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        DeviceStateController.getInstance().getClass();
        if (i == 0 || i == 101) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "OplusSubPrivacyController-->onStateChanged to Folding notifySubdisplay");
            }
            ensureHandler();
            if (this.currentPrivacyItems.isEmpty()) {
                Handler handler = this.bgHandler;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.oplus.systemui.subdisplay.privacy.OplusSubPrivacyController$notifySubdisplayAll$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            OplusSubPrivacyController.access$callReset(this.this$0);
                            OplusSubPrivacyController.access$callLocationUpdate(this.this$0);
                        }
                    });
                    return;
                }
                return;
            }
            createOrUpdateIconViews();
            createOrUpdateTipIcon();
            Handler handler2 = this.bgHandler;
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: com.oplus.systemui.subdisplay.privacy.OplusSubPrivacyController$notifySubdisplayAll$2
                    @Override // java.lang.Runnable
                    public final void run() {
                        OplusSubPrivacyController.access$call(this.this$0);
                        OplusSubPrivacyController.access$callLocationUpdate(this.this$0);
                    }
                });
            }
        }
    }
}
