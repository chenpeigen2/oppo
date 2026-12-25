package com.android.systemui.media;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusMediaProjectionEx {
    public abstract boolean checkIsSystemScreenRecord(Activity activity, String str, PackageManager packageManager, int i);

    public abstract boolean forbidRecordScreenState(Activity activity, String str);

    public abstract int getUid(int i, Intent intent);

    public abstract boolean isAppInCustomVoIPRecordList(Activity activity, String str, int i);

    public abstract void stopMediaProjection(String str);
}
