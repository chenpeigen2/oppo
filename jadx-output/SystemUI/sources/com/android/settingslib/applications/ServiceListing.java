package com.android.settingslib.applications;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.util.Slog;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.android.systemui.controls.management.ControlsListingControllerImpl$serviceListingCallback$1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ServiceListing {
    public boolean isGetMultiService;
    public boolean mAddDeviceLockedFlags;
    public List mCallbacks;
    public ContentResolver mContentResolver;
    public Context mContext;
    public HashSet mEnabledServices;
    public String mIntentAction;
    public boolean mListening;
    public String mNoun;
    public AnonymousClass2 mPackageReceiver;
    public String mPermission;
    public String mSetting;
    public AnonymousClass1 mSettingsObserver;
    public String mTag;
    public ArrayList mUserInfoIds;
    public Predicate mValidator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Builder {
        public boolean mAddDeviceLockedFlags = false;
        public final Context mContext;
        public String mIntentAction;
        public String mNoun;
        public String mPermission;
        public String mSetting;
        public String mTag;
        public Predicate mValidator;

        public Builder(Context context) {
            this.mContext = context;
        }

        public Builder setAddDeviceLockedFlags(boolean z) {
            this.mAddDeviceLockedFlags = z;
            return this;
        }

        public Builder setIntentAction(String str) {
            this.mIntentAction = str;
            return this;
        }

        public Builder setNoun(String str) {
            this.mNoun = str;
            return this;
        }

        public Builder setPermission(String str) {
            this.mPermission = str;
            return this;
        }

        public Builder setSetting(String str) {
            this.mSetting = str;
            return this;
        }

        public Builder setTag(String str) {
            this.mTag = str;
            return this;
        }

        public Builder setValidator(Predicate<ServiceInfo> predicate) {
            this.mValidator = predicate;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.settingslib.applications.ServiceListing$1] */
    private ContentObserver getSettingsObserver() {
        if (this.mSettingsObserver == null) {
            this.mSettingsObserver = new ContentObserver(new Handler()) { // from class: com.android.settingslib.applications.ServiceListing.1
                @Override // android.database.ContentObserver
                public final void onChange(boolean z, Uri uri) {
                    ServiceListing.this.reload();
                }
            };
        }
        return this.mSettingsObserver;
    }

    public final void addMultiInstallServices(PackageManager packageManager, int i, int i2, List list) {
        String str = this.mPermission;
        Iterator it = packageManager.queryIntentServicesAsUser(new Intent(this.mIntentAction), i, i2).iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = ((ResolveInfo) it.next()).serviceInfo;
            if (str.equals(serviceInfo.permission)) {
                Predicate predicate = this.mValidator;
                if (predicate == null || predicate.test(serviceInfo)) {
                    list.add(serviceInfo);
                }
            } else {
                Slog.w(this.mTag, "Multi services Skipping " + this.mNoun + " service " + serviceInfo.packageName + "/" + serviceInfo.name + ": it does not require the permission " + str);
            }
        }
    }

    public final void reload() {
        String str = this.mPermission;
        this.mEnabledServices.clear();
        String string = Settings.Secure.getString(this.mContentResolver, this.mSetting);
        if (string != null && !"".equals(string)) {
            for (String str2 : string.split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR)) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str2);
                if (componentNameUnflattenFromString != null) {
                    this.mEnabledServices.add(componentNameUnflattenFromString);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        int currentUser = ActivityManager.getCurrentUser();
        int i = this.mAddDeviceLockedFlags ? 786564 : 132;
        PackageManager packageManager = this.mContext.getPackageManager();
        Iterator it = packageManager.queryIntentServicesAsUser(new Intent(this.mIntentAction), i, currentUser).iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = ((ResolveInfo) it.next()).serviceInfo;
            if (!this.mEnabledServices.contains(serviceInfo.getComponentName())) {
                if (str.equals(serviceInfo.permission)) {
                    Predicate predicate = this.mValidator;
                    if (predicate == null || predicate.test(serviceInfo)) {
                        arrayList.add(serviceInfo);
                    }
                } else {
                    Slog.w(this.mTag, "Skipping " + this.mNoun + " service " + serviceInfo.packageName + "/" + serviceInfo.name + ": it does not require the permission " + str);
                }
            }
        }
        Iterator it2 = this.mEnabledServices.iterator();
        while (it2.hasNext()) {
            Iterator it3 = packageManager.queryIntentServicesAsUser(new Intent().setComponent((ComponentName) it2.next()), i, currentUser).iterator();
            while (it3.hasNext()) {
                arrayList.add(((ResolveInfo) it3.next()).serviceInfo);
            }
        }
        if (this.isGetMultiService) {
            if (this.mUserInfoIds.isEmpty()) {
                addMultiInstallServices(packageManager, i, 999, arrayList);
            } else {
                ArrayList arrayList2 = this.mUserInfoIds;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    addMultiInstallServices(packageManager, i, ((Integer) obj).intValue(), arrayList);
                }
            }
        }
        Iterator it4 = this.mCallbacks.iterator();
        while (it4.hasNext()) {
            ControlsListingControllerImpl$serviceListingCallback$1 controlsListingControllerImpl$serviceListingCallback$1 = (ControlsListingControllerImpl$serviceListingCallback$1) ((Callback) it4.next());
            controlsListingControllerImpl$serviceListingCallback$1.getClass();
            ExifInterface$$ExternalSyntheticOutline1.m(arrayList.size(), "ServiceConfig reloaded, count: ", "ControlsListingControllerImpl");
            ControlsListingControllerImpl controlsListingControllerImpl = controlsListingControllerImpl$serviceListingCallback$1.this$0;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                ServiceInfo serviceInfo2 = (ServiceInfo) obj2;
                Context userContext = controlsListingControllerImpl.userTracker.getUserContext();
                serviceInfo2.getClass();
                arrayList3.add(new ControlsServiceInfo(userContext, serviceInfo2));
            }
            Executor executor = controlsListingControllerImpl.backgroundExecutor;
            ControlsListingControllerImpl.RunnableC13061 runnableC13061 = new ControlsListingControllerImpl.RunnableC13061(1);
            runnableC13061.this$0 = controlsListingControllerImpl;
            runnableC13061.$newUser = arrayList3;
            VarHandle.storeStoreFence();
            executor.execute(runnableC13061);
        }
    }

    public void setGetMultiService(boolean z) {
        this.isGetMultiService = z;
    }

    public void setListening(boolean z) {
        AnonymousClass2 anonymousClass2 = this.mPackageReceiver;
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        if (!z) {
            this.mContext.unregisterReceiver(anonymousClass2);
            this.mContentResolver.unregisterContentObserver(getSettingsObserver());
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        this.mContext.registerReceiver(anonymousClass2, intentFilter);
        this.mContentResolver.registerContentObserver(Settings.Secure.getUriFor(this.mSetting), false, getSettingsObserver());
    }

    public void setUserInfoList(ArrayList<Integer> arrayList) {
        this.mUserInfoIds = arrayList;
    }
}
