package com.oplus.systemui.aod.utils;

import android.content.Context;
import com.oplus.systemui.aod.aodclock.constant.AodData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BaseAodSettingsObserver {
    private final Context context;
    private final AodData mAodData;

    public BaseAodSettingsObserver(Context context) {
        this.context = context;
        this.mAodData = AodData.getInstance(context);
    }

    public final Context getContext() {
        return this.context;
    }

    public final AodData getMAodData() {
        return this.mAodData;
    }

    public String[] getSecureKeys() {
        return null;
    }

    public String[] getSystemKeys() {
        return null;
    }

    public boolean updateSettings(String str) {
        return false;
    }

    public boolean updateSystemSettings(String str) {
        return false;
    }
}
