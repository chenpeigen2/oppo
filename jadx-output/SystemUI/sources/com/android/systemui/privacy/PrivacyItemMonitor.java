package com.android.systemui.privacy;

import com.android.systemui.Dumpable;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PrivacyItemMonitor extends Dumpable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
    }

    List<PrivacyItem> getActivePrivacyItems();

    void startListening(Callback callback);
}
