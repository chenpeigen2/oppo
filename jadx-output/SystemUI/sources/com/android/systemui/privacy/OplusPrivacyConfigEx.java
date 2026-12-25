package com.android.systemui.privacy;

import com.android.systemui.R;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusPrivacyConfigEx {
    public PrivacyType dominantPrivacyType(List<PrivacyItem> list) {
        PrivacyItem privacyItem = (PrivacyItem) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (privacyItem != null) {
            return privacyItem.getPrivacyType();
        }
        return null;
    }

    public int privacyDotFillColorResForPrivacyItems(List<PrivacyItem> list) {
        return R.color.privacy_chip_background;
    }
}
