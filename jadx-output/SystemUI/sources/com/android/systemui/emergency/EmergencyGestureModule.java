package com.android.systemui.emergency;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.R;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EmergencyGestureModule {
    public static final EmergencyGestureModule INSTANCE = new EmergencyGestureModule();
    private static final String TAG = "EmergencyGestureModule";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface EmergencyGestureIntentFactory {
        Intent invoke(String str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.emergency.EmergencyGestureModule$emergencyGestureIntentFactory$1, reason: invalid class name */
    public final class AnonymousClass1 implements EmergencyGestureIntentFactory {
        public /* synthetic */ PackageManager $packageManager;
        public /* synthetic */ Resources $resources;

        @Override // com.android.systemui.emergency.EmergencyGestureModule.EmergencyGestureIntentFactory
        public final Intent invoke(String str) {
            return EmergencyGestureModule.access$getEmergencyActionIntent(EmergencyGestureModule.INSTANCE, this.$packageManager, this.$resources, str);
        }
    }

    public static final Intent access$getEmergencyActionIntent(EmergencyGestureModule emergencyGestureModule, PackageManager packageManager, Resources resources, String str) throws Resources.NotFoundException {
        ResolveInfo resolveInfo;
        emergencyGestureModule.getClass();
        Intent intent = new Intent(str);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE);
        if (!listQueryIntentActivities.isEmpty()) {
            String string = resources.getString(R.string.config_preferredEmergencySosPackage);
            if (!TextUtils.isEmpty(string)) {
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        resolveInfo = listQueryIntentActivities.get(0);
                        break;
                    }
                    ResolveInfo next = it.next();
                    if (TextUtils.equals(next.activityInfo.packageName, string)) {
                        resolveInfo = next;
                        break;
                    }
                }
            } else {
                resolveInfo = listQueryIntentActivities.get(0);
            }
        } else {
            resolveInfo = null;
        }
        if (resolveInfo == null) {
            Log.wtf(TAG, "Couldn't find an app to process the emergency intent.");
            return null;
        }
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
        intent.setFlags(268435456);
        return intent;
    }

    public final EmergencyGestureIntentFactory emergencyGestureIntentFactory(PackageManager packageManager, Resources resources) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$packageManager = packageManager;
        anonymousClass1.$resources = resources;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final String getTAG() {
        return TAG;
    }
}
