package com.android.settingslib.dream;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.provider.Settings;
import android.service.dreams.DreamService;
import android.service.dreams.IDreamManager;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.util.FrameworkStatsLog;
import com.android.settingslib.internal.resource.InternalResLoader;
import com.android.settingslib.internal.resource.InternalResourceLoadImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DreamBackend {
    public static DreamBackend sInstance;
    public final DreamInfoComparator mComparator;
    public final Context mContext;
    public final Set mDisabledDreams;
    public final IDreamManager mDreamManager;
    public final boolean mDreamOnlyOnWirelssChargingDefault;
    public final boolean mDreamsActivatedOnDockByDefault;
    public final boolean mDreamsActivatedOnPosturedByDefault;
    public final boolean mDreamsActivatedOnSleepByDefault;
    public final boolean mDreamsEnabledByDefault;
    public final List mLoggableDreamPrefixes;
    public final int mLowLightDisplayBehaviorDefault;
    public final boolean mLowLightDisplayBehaviorEnabledDefault;
    public Set mSupportedComplications;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class DreamInfo {
        public CharSequence caption;
        public ComponentName componentName;
        public boolean isActive;
        public ComponentName settingsComponentName;

        public final String toString() {
            StringBuilder sb = new StringBuilder(DreamInfo.class.getSimpleName());
            sb.append('[');
            sb.append(this.caption);
            if (this.isActive) {
                sb.append(",active");
            }
            sb.append(',');
            sb.append(this.componentName);
            if (this.settingsComponentName != null) {
                sb.append("settings=");
                sb.append(this.settingsComponentName);
            }
            sb.append(']');
            return sb.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DreamInfoComparator implements Comparator {
        public ComponentName mDefaultDream;

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return sortKey((DreamInfo) obj).compareTo(sortKey((DreamInfo) obj2));
        }

        public final String sortKey(DreamInfo dreamInfo) {
            StringBuilder sb = new StringBuilder();
            sb.append(dreamInfo.componentName.equals(this.mDefaultDream) ? '0' : '1');
            sb.append(dreamInfo.caption);
            return sb.toString();
        }
    }

    public DreamBackend(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        Resources resources = applicationContext.getResources();
        this.mDreamManager = IDreamManager.Stub.asInterface(ServiceManager.getService("dreams"));
        ComponentName defaultDream = getDefaultDream();
        DreamInfoComparator dreamInfoComparator = new DreamInfoComparator();
        dreamInfoComparator.mDefaultDream = defaultDream;
        VarHandle.storeStoreFence();
        this.mComparator = dreamInfoComparator;
        this.mDreamsEnabledByDefault = resources.getBoolean(InternalResourceLoadImpl.getIdentifier(applicationContext, "config_dreamsEnabledByDefault", "bool"));
        this.mDreamsActivatedOnSleepByDefault = resources.getBoolean(InternalResourceLoadImpl.getIdentifier(applicationContext, "config_dreamsActivatedOnSleepByDefault", "bool"));
        this.mDreamsActivatedOnDockByDefault = resources.getBoolean(InternalResourceLoadImpl.getIdentifier(applicationContext, "config_dreamsActivatedOnDockByDefault", "bool"));
        this.mDreamsActivatedOnPosturedByDefault = resources.getBoolean(InternalResourceLoadImpl.getIdentifier(applicationContext, "config_dreamsActivatedOnPosturedByDefault", "bool"));
        this.mDreamOnlyOnWirelssChargingDefault = resources.getBoolean(InternalResourceLoadImpl.getIdentifier(applicationContext, "config_onlyDreamWhenWirelessChargingDefault", "bool"));
        this.mLowLightDisplayBehaviorEnabledDefault = resources.getBoolean(InternalResourceLoadImpl.getIdentifier(applicationContext, "config_lowLightDisplayBehaviorEnabledDefault", "bool"));
        this.mLowLightDisplayBehaviorDefault = resources.getInteger(InternalResourceLoadImpl.getIdentifier(applicationContext, "config_lowLightDisplayBehaviorDefault", "integer"));
        this.mDisabledDreams = (Set) Arrays.stream(resources.getStringArray(InternalResourceLoadImpl.getIdentifier(applicationContext, "config_disabledDreamComponents", "array"))).map(new DreamBackend$$ExternalSyntheticLambda0()).collect(Collectors.toSet());
        this.mLoggableDreamPrefixes = Arrays.stream(resources.getStringArray(InternalResourceLoadImpl.getIdentifier(applicationContext, "config_loggable_dream_prefixes", "array"))).toList();
        this.mSupportedComplications = (Set) Arrays.stream(resources.getIntArray(InternalResourceLoadImpl.getIdentifier(applicationContext, "config_supportedDreamComplications", "array"))).boxed().collect(Collectors.toSet());
    }

    private String getActiveDreamComponentForStatsd() {
        ComponentName activeDream = getActiveDream();
        if (activeDream == null) {
            return "";
        }
        String strFlattenToShortString = activeDream.flattenToShortString();
        for (int i = 0; i < this.mLoggableDreamPrefixes.size(); i++) {
            if (strFlattenToShortString.startsWith((String) this.mLoggableDreamPrefixes.get(i))) {
                return strFlattenToShortString;
            }
        }
        return "other";
    }

    private int getWhenToDreamForStatsd() {
        int whenToDreamSetting = getWhenToDreamSetting();
        if (whenToDreamSetting == 0) {
            return 1;
        }
        if (whenToDreamSetting == 1) {
            return 2;
        }
        if (whenToDreamSetting != 2) {
            return whenToDreamSetting != 3 ? 0 : 3;
        }
        return 4;
    }

    @VisibleForTesting
    private int getWhenToDreamSetting(boolean z) {
        boolean z2 = this.mDreamsActivatedOnDockByDefault;
        if (!z) {
            z2 = getBoolean("screensaver_activate_on_dock", z2);
        }
        boolean z3 = this.mDreamsActivatedOnSleepByDefault;
        if (!z) {
            z3 = getBoolean("screensaver_activate_on_sleep", z3);
        }
        boolean z4 = this.mDreamsActivatedOnPosturedByDefault;
        if (!z) {
            z4 = getBoolean("screensaver_activate_on_postured", z4);
        }
        if (z2 && z3) {
            return 3;
        }
        if (z3) {
            return 0;
        }
        if (z2) {
            return 1;
        }
        return z4 ? 2 : 4;
    }

    @Deprecated
    public ComponentName getActiveDream() {
        IDreamManager iDreamManager = this.mDreamManager;
        if (iDreamManager == null) {
            return null;
        }
        try {
            ComponentName[] dreamComponents = iDreamManager.getDreamComponents();
            if (dreamComponents == null || dreamComponents.length <= 0) {
                return null;
            }
            return dreamComponents[0];
        } catch (RemoteException e) {
            Log.w("DreamBackend", "Failed to get active dream", e);
            return null;
        }
    }

    public CharSequence getActiveDreamName() throws PackageManager.NameNotFoundException {
        ComponentName activeDream = getActiveDream();
        if (activeDream != null) {
            PackageManager packageManager = this.mContext.getPackageManager();
            try {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(activeDream, 0);
                if (serviceInfo != null) {
                    return serviceInfo.loadLabel(packageManager);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return null;
    }

    public List<ComponentName> getActiveDreams() throws Resources.NotFoundException {
        IDreamManager iDreamManager = this.mDreamManager;
        if (iDreamManager == null) {
            return new ArrayList();
        }
        try {
            ComponentName[] dreamComponents = iDreamManager.getDreamComponents();
            if (dreamComponents != null && dreamComponents.length != 0) {
                this.mContext.getResources().getBoolean(InternalResLoader.getInternalResIdAsInt(this.mContext, "com.android.internal.R.bool.config_dreamSwitcherEnabled"));
                return Arrays.asList(dreamComponents[0]);
            }
            return new ArrayList();
        } catch (RemoteException e) {
            Log.w("DreamBackend", "Failed to get active dreams", e);
            return new ArrayList();
        }
    }

    public Drawable getActiveIcon() throws PackageManager.NameNotFoundException {
        ComponentName activeDream = getActiveDream();
        if (activeDream != null) {
            PackageManager packageManager = this.mContext.getPackageManager();
            try {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(activeDream, 0);
                if (serviceInfo != null) {
                    return serviceInfo.loadIcon(packageManager);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return null;
    }

    public final boolean getBoolean(String str, boolean z) {
        return Settings.Secure.getInt(this.mContext.getContentResolver(), str, z ? 1 : 0) == 1;
    }

    public ComponentName getDefaultDream() {
        IDreamManager iDreamManager = this.mDreamManager;
        if (iDreamManager == null) {
            return null;
        }
        try {
            return iDreamManager.getDefaultDreamComponentForUser(this.mContext.getUserId());
        } catch (RemoteException e) {
            Log.w("DreamBackend", "Failed to get default dream", e);
            return null;
        }
    }

    public int getDefaultWhenToDreamSetting() {
        return getWhenToDreamSetting(true);
    }

    public List<DreamInfo> getDreamInfos() throws Resources.NotFoundException {
        ComponentName componentName;
        DreamService.DreamMetadata dreamMetadata;
        List<ComponentName> activeDreams = getActiveDreams();
        PackageManager packageManager = this.mContext.getPackageManager();
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(new Intent("android.service.dreams.DreamService"), 128);
        ArrayList arrayList = new ArrayList(listQueryIntentServices.size());
        for (ResolveInfo resolveInfo : listQueryIntentServices) {
            ApplicationInfo applicationInfo = null;
            if (resolveInfo == null || resolveInfo.serviceInfo == null) {
                componentName = null;
            } else {
                ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
            }
            if (componentName != null && !this.mDisabledDreams.contains(componentName) && ((dreamMetadata = DreamService.getDreamMetadata(packageManager, resolveInfo.serviceInfo)) == null || dreamMetadata.userSelectable)) {
                DreamInfo dreamInfo = new DreamInfo();
                if (dreamMetadata != null) {
                    dreamInfo.settingsComponentName = dreamMetadata.settingsActivity;
                }
                dreamInfo.caption = resolveInfo.loadLabel(packageManager);
                resolveInfo.loadIcon(packageManager);
                String str = resolveInfo.resolvePackageName;
                if (str == null) {
                    ServiceInfo serviceInfo2 = resolveInfo.serviceInfo;
                    str = serviceInfo2.packageName;
                    applicationInfo = serviceInfo2.applicationInfo;
                }
                int i = resolveInfo.serviceInfo.descriptionRes;
                if (i != 0) {
                    packageManager.getText(str, i, applicationInfo);
                }
                dreamInfo.componentName = componentName;
                dreamInfo.isActive = activeDreams.indexOf(componentName) > -1;
                arrayList.add(dreamInfo);
            }
        }
        arrayList.sort(this.mComparator);
        return arrayList;
    }

    public final boolean getHomeControlsEnabled(UserHandle userHandle) {
        int identifier = userHandle.getIdentifier();
        return Settings.Secure.getIntForUser(this.mContext.getContentResolver(), "lockscreen_show_controls", 0, identifier) == 1 && Settings.Secure.getIntForUser(this.mContext.getContentResolver(), "screensaver_home_controls_enabled", 1, identifier) == 1;
    }

    public int getLowLightDisplayBehavior() {
        return Settings.Secure.getInt(this.mContext.getContentResolver(), "low_light_display_behavior", this.mLowLightDisplayBehaviorDefault);
    }

    public boolean getLowLightDisplayBehaviorEnabled() {
        return Settings.Secure.getInt(this.mContext.getContentResolver(), "low_light_display_behavior_enabled", this.mLowLightDisplayBehaviorEnabledDefault ? 1 : 0) != 0;
    }

    public boolean getRestrictToWirelessCharging() {
        return Settings.Secure.getInt(this.mContext.getContentResolver(), "screensaver_restrict_to_writeless_charging", this.mDreamOnlyOnWirelssChargingDefault ? 1 : 0) == 1;
    }

    public Set<Integer> getSupportedComplications() {
        return this.mSupportedComplications;
    }

    public final void logDreamSettingChangeToStatsd(int i) {
        int iMyUserId = UserHandle.myUserId();
        boolean z = getBoolean("screensaver_enabled", this.mDreamsEnabledByDefault);
        String activeDreamComponentForStatsd = getActiveDreamComponentForStatsd();
        int whenToDreamForStatsd = getWhenToDreamForStatsd();
        UserHandle userHandle = UserHandle.CURRENT;
        FrameworkStatsLog.write(705, iMyUserId, z, activeDreamComponentForStatsd, whenToDreamForStatsd, Settings.Secure.getIntForUser(this.mContext.getContentResolver(), "screensaver_complications_enabled", 1, userHandle.getIdentifier()) == 1, getHomeControlsEnabled(userHandle), i);
    }

    public void setActivatedOnDock(boolean z) {
        Settings.Secure.putInt(this.mContext.getContentResolver(), "screensaver_activate_on_dock", z ? 1 : 0);
    }

    public void setActivatedOnPostured(boolean z) {
        Settings.Secure.putInt(this.mContext.getContentResolver(), "screensaver_activate_on_postured", z ? 1 : 0);
    }

    public void setActivatedOnSleep(boolean z) {
        Settings.Secure.putInt(this.mContext.getContentResolver(), "screensaver_activate_on_sleep", z ? 1 : 0);
    }

    public void setActiveDream(ComponentName componentName) {
        IDreamManager iDreamManager = this.mDreamManager;
        if (iDreamManager == null) {
            return;
        }
        try {
            ComponentName[] componentNameArr = {componentName};
            if (componentName == null) {
                componentNameArr = null;
            }
            iDreamManager.setDreamComponents(componentNameArr);
            logDreamSettingChangeToStatsd(2);
        } catch (RemoteException e) {
            Log.w("DreamBackend", "Failed to set active dream to " + componentName, e);
        }
    }

    public void setActiveDreams(ComponentName[] componentNameArr) {
        Arrays.toString(componentNameArr);
        IDreamManager iDreamManager = this.mDreamManager;
        if (iDreamManager == null) {
            return;
        }
        try {
            iDreamManager.setDreamComponents(componentNameArr);
            logDreamSettingChangeToStatsd(2);
        } catch (RemoteException e) {
            Log.w("DreamBackend", "Failed to set active dreams to " + Arrays.toString(componentNameArr), e);
        }
    }

    public void setComplicationsEnabled(boolean z) {
        Settings.Secure.putInt(this.mContext.getContentResolver(), "screensaver_complications_enabled", z ? 1 : 0);
        logDreamSettingChangeToStatsd(4);
    }

    public void setEnabled(boolean z) {
        Settings.Secure.putInt(this.mContext.getContentResolver(), "screensaver_enabled", z ? 1 : 0);
        logDreamSettingChangeToStatsd(1);
    }

    public void setHomeControlsEnabled(boolean z) {
        Settings.Secure.putInt(this.mContext.getContentResolver(), "screensaver_home_controls_enabled", z ? 1 : 0);
        logDreamSettingChangeToStatsd(5);
    }

    public void setLowLightDisplayBehavior(int i) {
        Settings.Secure.putInt(this.mContext.getContentResolver(), "low_light_display_behavior", i);
    }

    public void setLowLightDisplayBehaviorEnabled(boolean z) {
        Settings.Secure.putInt(this.mContext.getContentResolver(), "low_light_display_behavior_enabled", z ? 1 : 0);
    }

    public void setRestrictToWirelessCharging(boolean z) {
        Settings.Secure.putInt(this.mContext.getContentResolver(), "screensaver_restrict_to_writeless_charging", z ? 1 : 0);
    }

    @VisibleForTesting
    public void setSupportedComplications(Set<Integer> set) {
        this.mSupportedComplications = set;
    }

    public void setWhenToDream(int i) {
        setEnabled(i != 4);
        if (i == 0) {
            setActivatedOnDock(false);
            setActivatedOnSleep(true);
            setActivatedOnPostured(false);
        } else if (i == 1) {
            setActivatedOnDock(true);
            setActivatedOnSleep(false);
            setActivatedOnPostured(false);
        } else if (i == 2) {
            setActivatedOnPostured(true);
            setActivatedOnSleep(false);
            setActivatedOnDock(false);
        } else if (i == 3) {
            setActivatedOnDock(true);
            setActivatedOnSleep(true);
            setActivatedOnPostured(false);
        }
        logDreamSettingChangeToStatsd(3);
    }

    public int getWhenToDreamSetting() {
        return getWhenToDreamSetting(false);
    }
}
