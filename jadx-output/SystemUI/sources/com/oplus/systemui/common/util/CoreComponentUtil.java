package com.oplus.systemui.common.util;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.text.TextUtils;
import android.util.Log;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.ActionReceiver;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.broadcast.ReceiverData;
import com.oplusos.systemui.common.observer.UriObserver;
import com.oplusos.systemui.common.util.memory.BaseUtil;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class CoreComponentUtil extends BaseUtil {
    public static void dump(PrintWriter printWriter) {
        try {
            printWriter.println("\nDump core object amounts : ");
            BaseUtil.countInstancesForClass(printWriter, Application.class);
            BaseUtil.countInstancesForClass(printWriter, ContentProvider.class);
            BaseUtil.countInstancesForClass(printWriter, BroadcastReceiver.class);
            BaseUtil.countInstancesForClass(printWriter, ActionReceiver.class);
            BaseUtil.countInstancesForClass(printWriter, ReceiverData.class);
            BaseUtil.countInstancesForClass(printWriter, ContentObserver.class);
            BaseUtil.countInstancesForClass(printWriter, UriObserver.class);
            BaseUtil.countInstancesForClass(printWriter, UriObserver.UserUriObserver.class);
            dumpsysContext(printWriter);
            dumpsysResources(printWriter);
            dumpsysActivity(printWriter);
            dumpsysService(printWriter);
            dumpsysFragment(printWriter);
        } catch (Exception e) {
            Log.e("BaseUtil", "dump: Exception ", e);
        }
    }

    public static void dumpsysActivity(PrintWriter printWriter) {
        printWriter.println("");
        BaseUtil.countInstancesForClass(printWriter, Activity.class);
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Activity activity = (Activity) obj;
            map.put(activity.getComponentName().toShortString(), activity);
        }
        Iterator it = new TreeSet(map.keySet()).iterator();
        while (it.hasNext()) {
            Activity activity2 = (Activity) map.get((String) it.next());
            printWriter.println(activity2.getClass().getCanonicalName() + " ComponentName=" + activity2.getComponentName().toString());
        }
    }

    public static void dumpsysContext(PrintWriter printWriter) {
        printWriter.println("");
        BaseUtil.countInstancesForClass(printWriter, Context.class);
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            Context context = (Context) obj;
            String canonicalName = context.getClass().getCanonicalName();
            BaseUtil.increaseCountsInMap(map, canonicalName);
            String packageName = context.getPackageName();
            if (!"com.android.systemui".equals(packageName)) {
                arrayList.add("\t" + canonicalName + " for package: " + packageName);
            }
        }
        Iterator it = new TreeSet(map.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("\t", str, " amount=");
            sbM.append(map.get(str));
            printWriter.println(sbM.toString());
        }
        if (arrayList.size() > 0) {
            printWriter.println("Remote context:");
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                printWriter.println((String) obj2);
            }
        }
    }

    public static void dumpsysFragment(PrintWriter printWriter) throws Resources.NotFoundException {
        printWriter.println("");
        BaseUtil.countInstancesForClass(printWriter, Fragment.class);
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Fragment fragment = (Fragment) obj;
            String resourceEntryName = "Unknow_" + fragment.hashCode();
            try {
                resourceEntryName = fragment.getResources().getResourceEntryName(fragment.getId());
            } catch (Exception unused) {
            }
            map.put(resourceEntryName, fragment);
        }
        Iterator it = new TreeSet(map.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Fragment fragment2 = (Fragment) map.get(str);
            StringBuilder sb = new StringBuilder("\t");
            sb.append(fragment2.getClass().getCanonicalName());
            sb.append(" : ");
            sb.append(fragment2.toString());
            sb.append(" : ");
            sb.append(str != null ? " idString=".concat(str) : " cannot get idString. ");
            printWriter.println(sb.toString());
        }
    }

    public static void dumpsysResources(PrintWriter printWriter) {
        String str;
        printWriter.println("");
        BaseUtil.countInstancesForClass(printWriter, Resources.class);
        ArrayList arrayList = new ArrayList();
        int size = arrayList.size();
        String[] strArr = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String[] apkPaths = ((Resources) obj).getAssets().getApkPaths();
            if (apkPaths != null && apkPaths.length != 0) {
                boolean z = true;
                for (String str2 : apkPaths) {
                    if (str2.contains("com.android.systemui")) {
                        z = false;
                        if (strArr == null) {
                            strArr = apkPaths;
                        }
                    }
                }
                if (z) {
                    if (strArr != null) {
                        List listAsList = Arrays.asList(strArr);
                        int length = apkPaths.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                str = "/system/framework/framework-res.apk";
                                break;
                            }
                            str = apkPaths[i2];
                            if (!listAsList.contains(str)) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        ActionReceiver$$ExternalSyntheticOutline1.m("\tRemote context resources to : ", str, printWriter);
                    }
                }
            }
        }
    }

    public static void dumpsysService(PrintWriter printWriter) {
        printWriter.println("");
        BaseUtil.countInstancesForClass(printWriter, Service.class);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(obj.getClass().getCanonicalName());
        }
        Iterator it = new TreeSet(arrayList).iterator();
        while (it.hasNext()) {
            ActionReceiver$$ExternalSyntheticOutline1.m("\t", (String) it.next(), printWriter);
        }
    }
}
