package com.oplus.systemui.privacy;

import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.privacy.PrivacyType;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusPrivacyConfigExImplKt {
    public static final PrivacyType access$resolveDominantPrivacyType(List list) {
        PrivacyType privacyType = null;
        if (list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        int i = Integer.MAX_VALUE;
        while (it.hasNext()) {
            PrivacyType privacyType2 = ((PrivacyItem) it.next()).getPrivacyType();
            int iOrdinal = OplusPrivacyConfigKind.Companion.fromPrivacyType(privacyType2).ordinal();
            if (iOrdinal < i) {
                privacyType = privacyType2;
                i = iOrdinal;
            }
        }
        return privacyType;
    }
}
