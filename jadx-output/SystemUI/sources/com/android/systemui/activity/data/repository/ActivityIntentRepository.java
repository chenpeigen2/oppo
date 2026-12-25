package com.android.systemui.activity.data.repository;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface ActivityIntentRepository {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final ActivityInfo toActivityInfo(List<? extends ResolveInfo> list, Intent intent, int i, int i2, PackageManager packageManager) {
            if (list.isEmpty()) {
                return null;
            }
            if (list.size() == 1) {
                return list.get(0).activityInfo;
            }
            ResolveInfo resolveInfoResolveActivityAsUser = packageManager.resolveActivityAsUser(intent, i, i2);
            if (resolveInfoResolveActivityAsUser != null) {
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ResolveInfo resolveInfo = list.get(i3);
                    if (Intrinsics.areEqual(resolveInfo.activityInfo.name, resolveInfoResolveActivityAsUser.activityInfo.name) && Intrinsics.areEqual(resolveInfo.activityInfo.packageName, resolveInfoResolveActivityAsUser.activityInfo.packageName)) {
                        return resolveInfoResolveActivityAsUser.activityInfo;
                    }
                }
            }
            return null;
        }

        public final boolean wouldActivityInfoShowOverLockscreen(ActivityInfo activityInfo) {
            return activityInfo != null && (activityInfo.flags & 8389632) > 0;
        }
    }

    static ActivityInfo toActivityInfo(List<? extends ResolveInfo> list, Intent intent, int i, int i2, PackageManager packageManager) {
        return Companion.toActivityInfo(list, intent, i, i2, packageManager);
    }

    static boolean wouldActivityInfoShowOverLockscreen(ActivityInfo activityInfo) {
        return Companion.wouldActivityInfoShowOverLockscreen(activityInfo);
    }

    <T> void wouldPendingIntentShowOverLockscreen(PendingIntent pendingIntent, int i, Executor executor, T t, WouldPendingIntentShowOverLockscreenCallback wouldPendingIntentShowOverLockscreenCallback);
}
