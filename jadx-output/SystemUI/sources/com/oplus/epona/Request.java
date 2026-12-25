package com.oplus.epona;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.epona.route.RouteData;
import com.oplus.utils.Logger;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Request implements Parcelable {
    public static final Parcelable.Creator<Request> CREATOR = new AnonymousClass1();
    public String mActionName;
    public Bundle mBundle;
    public String mCallerPackageName;
    public String mComponentName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.epona.Request$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Request request = new Request();
            request.mComponentName = parcel.readString();
            request.mActionName = parcel.readString();
            request.mBundle = parcel.readBundle(Request.class.getClassLoader());
            VarHandle.storeStoreFence();
            return request;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new Request[i];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public String mActionName;
        public Bundle mBundle;
        public String mComponentName;

        public Builder setActionName(String str) {
            this.mActionName = str;
            return this;
        }

        public Builder setComponentName(String str) {
            this.mComponentName = str;
            return this;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String getActionName() {
        return this.mActionName;
    }

    public Bundle getBundle() {
        return this.mBundle;
    }

    public String getCallerPackageName() {
        String strSubstring;
        if (TextUtils.isEmpty(this.mCallerPackageName)) {
            Bundle bundle = this.mBundle;
            if (bundle != null) {
                this.mCallerPackageName = bundle.getString("com.oplus.appplatform.CALLING_PACKAGE_NAME_KEY");
            }
            if (TextUtils.isEmpty(this.mCallerPackageName)) {
                int callingUid = Binder.getCallingUid();
                int callingPid = Binder.getCallingPid();
                Context context = Epona.getContext();
                String str = "";
                if (context != null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                    if (packagesForUid == null || packagesForUid.length != 1) {
                        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                        if (activityManager != null) {
                            Iterator<ActivityManager.RunningAppProcessInfo> it = activityManager.getRunningAppProcesses().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                ActivityManager.RunningAppProcessInfo next = it.next();
                                try {
                                } catch (Exception e) {
                                    Logger.e("Epona->PackageUtils", "get processName form running app processes exception %s", e.getMessage());
                                }
                                if (next.pid == callingPid) {
                                    String[] strArr = next.pkgList;
                                    if (strArr == null || strArr.length == 0) {
                                        String str2 = next.processName;
                                        if (str2.contains(UserA11yQsShortcutsRepository.SETTING_SEPARATOR)) {
                                            strSubstring = str2.substring(0, str2.indexOf(UserA11yQsShortcutsRepository.SETTING_SEPARATOR));
                                        } else {
                                            str = str2;
                                        }
                                    } else {
                                        strSubstring = strArr[0];
                                    }
                                    str = strSubstring;
                                }
                            }
                        }
                    } else {
                        str = packagesForUid[0];
                    }
                }
                this.mCallerPackageName = str;
            }
        }
        return this.mCallerPackageName;
    }

    public String getComponentName() {
        return this.mComponentName;
    }

    public RouteData getRouteData() {
        return null;
    }

    public final String toString() {
        return "CallerPackage:" + getCallerPackageName() + " ,componentName:" + this.mComponentName + " ,actionName:" + this.mActionName;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mComponentName);
        parcel.writeString(this.mActionName);
        parcel.writeBundle(this.mBundle);
    }
}
