package com.android.systemui;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import com.android.systemui.activity.data.repository.ActivityIntentRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ActivityIntentHelper {
    public final PackageManager mPm;

    public ActivityIntentHelper(Context context) {
        this.mPm = context.getPackageManager();
    }

    public final ActivityInfo getTargetActivityInfo(Intent intent, int i, boolean z) {
        ActivityIntentRepository.Companion.getClass();
        int i2 = !z ? 852096 : 65664;
        return ActivityIntentRepository.toActivityInfo(this.mPm.queryIntentActivitiesAsUser(intent, i2, i), intent, i2, i, this.mPm);
    }

    public final boolean wouldPendingShowOverLockscreen(int i, PendingIntent pendingIntent) {
        ActivityIntentRepository.Companion.getClass();
        return ActivityIntentRepository.wouldActivityInfoShowOverLockscreen(ActivityIntentRepository.toActivityInfo(pendingIntent.queryIntentComponents(852096), pendingIntent.getIntent(), 852096, i, this.mPm));
    }
}
