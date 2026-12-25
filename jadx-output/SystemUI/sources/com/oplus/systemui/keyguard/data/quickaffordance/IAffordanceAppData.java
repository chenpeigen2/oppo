package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IAffordanceAppData {
    String getAffordanceId();

    String getLockStartAction();

    String getSetDialogMessage(Context context);

    String getSetDialogTitle(Context context);

    String getSignature(String str);

    String getUnlockStartAction();

    boolean isSupportShortCut(Context context);
}
