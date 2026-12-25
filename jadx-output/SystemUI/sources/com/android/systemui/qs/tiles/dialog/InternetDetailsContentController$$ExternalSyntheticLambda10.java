package com.android.systemui.qs.tiles.dialog;

import android.graphics.drawable.Drawable;
import android.telephony.SubscriptionInfo;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDetailsContentController$$ExternalSyntheticLambda10 implements Predicate {
    public /* synthetic */ int f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f$0;
        Drawable drawable = InternetDetailsContentController.EMPTY_DRAWABLE;
        return ((SubscriptionInfo) obj).getSubscriptionId() == i;
    }
}
