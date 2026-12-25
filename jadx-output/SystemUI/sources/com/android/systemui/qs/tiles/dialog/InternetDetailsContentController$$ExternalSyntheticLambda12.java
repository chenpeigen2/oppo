package com.android.systemui.qs.tiles.dialog;

import android.graphics.drawable.Drawable;
import android.telephony.SubscriptionInfo;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDetailsContentController$$ExternalSyntheticLambda12 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        SubscriptionInfo subscriptionInfo = (SubscriptionInfo) obj;
        Drawable drawable = InternetDetailsContentController.EMPTY_DRAWABLE;
        return (subscriptionInfo == null || subscriptionInfo.getDisplayName() == null) ? false : true;
    }
}
