package com.android.systemui.qs.tiles.dialog;

import android.graphics.drawable.Drawable;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import java.util.Set;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDetailsContentController$$ExternalSyntheticLambda1 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Set f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean zAdd;
        int i = this.$r8$classId;
        Set set = this.f$0;
        InternetDetailsContentController.C1DisplayInfo c1DisplayInfo = (InternetDetailsContentController.C1DisplayInfo) obj;
        switch (i) {
            case 0:
                Drawable drawable = InternetDetailsContentController.EMPTY_DRAWABLE;
                zAdd = set.add(c1DisplayInfo.originalName);
                break;
            default:
                Drawable drawable2 = InternetDetailsContentController.EMPTY_DRAWABLE;
                zAdd = set.add(c1DisplayInfo.uniqueName);
                break;
        }
        return !zAdd;
    }
}
