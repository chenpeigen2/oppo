package com.android.systemui.theme;

import android.content.om.OverlayIdentifier;
import android.content.om.OverlayInfo;
import android.util.ArrayMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ThemeOverlayApplier$$ExternalSyntheticLambda3 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                OverlayInfo overlayInfo = (OverlayInfo) obj;
                return ((Set) ((ArrayMap) ((ThemeOverlayApplier) obj2).mTargetPackageToCategories).get(overlayInfo.targetPackageName)).contains(overlayInfo.category);
            case 1:
                boolean z = ThemeOverlayApplier.DEBUG;
                return ((Set) obj2).contains(((OverlayInfo) obj).category);
            default:
                boolean z2 = ThemeOverlayApplier.DEBUG;
                return !((ArrayMap) ((Map) obj2)).containsValue(new OverlayIdentifier(((OverlayInfo) obj).packageName));
        }
    }
}
