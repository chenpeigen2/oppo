package com.oplus.systemui.privacy;

import com.android.systemui.privacy.OplusPrivacyConfigEx;
import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.privacy.PrivacyType;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPrivacyConfigExImpl extends OplusPrivacyConfigEx {
    @Override // com.android.systemui.privacy.OplusPrivacyConfigEx
    public PrivacyType dominantPrivacyType(List<PrivacyItem> list) {
        return OplusPrivacyConfigExImplKt.access$resolveDominantPrivacyType(list);
    }

    @Override // com.android.systemui.privacy.OplusPrivacyConfigEx
    public int privacyDotFillColorResForPrivacyItems(List<PrivacyItem> list) {
        OplusPrivacyConfigKind oplusPrivacyConfigKindFromPrivacyType;
        PrivacyType privacyTypeAccess$resolveDominantPrivacyType = OplusPrivacyConfigExImplKt.access$resolveDominantPrivacyType(list);
        if (privacyTypeAccess$resolveDominantPrivacyType == null || (oplusPrivacyConfigKindFromPrivacyType = OplusPrivacyConfigKind.Companion.fromPrivacyType(privacyTypeAccess$resolveDominantPrivacyType)) == null) {
            oplusPrivacyConfigKindFromPrivacyType = OplusPrivacyConfigKind.NONE;
        }
        return oplusPrivacyConfigKindFromPrivacyType.fillColorRes();
    }
}
