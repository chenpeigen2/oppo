package com.android.systemui.qs.tiles.dialog;

import android.graphics.drawable.Drawable;
import android.telephony.SubscriptionInfo;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDetailsContentController$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ InternetDetailsContentController f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        InternetDetailsContentController internetDetailsContentController = this.f$0;
        Drawable drawable = InternetDetailsContentController.EMPTY_DRAWABLE;
        Stream<SubscriptionInfo> streamFilter = internetDetailsContentController.getActiveSubscriptionInfoList().stream().filter(new InternetDetailsContentController$$ExternalSyntheticLambda12());
        InternetDetailsContentController$$ExternalSyntheticLambda5 internetDetailsContentController$$ExternalSyntheticLambda5 = new InternetDetailsContentController$$ExternalSyntheticLambda5(1);
        internetDetailsContentController$$ExternalSyntheticLambda5.f$0 = internetDetailsContentController;
        VarHandle.storeStoreFence();
        return streamFilter.map(internetDetailsContentController$$ExternalSyntheticLambda5);
    }
}
