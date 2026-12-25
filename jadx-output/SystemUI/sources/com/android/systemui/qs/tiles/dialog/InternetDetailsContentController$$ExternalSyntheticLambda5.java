package com.android.systemui.qs.tiles.dialog;

import android.graphics.drawable.Drawable;
import android.telephony.SubscriptionInfo;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import java.util.Set;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDetailsContentController$$ExternalSyntheticLambda5 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Set set = (Set) this.f$0;
                InternetDetailsContentController.C1DisplayInfo c1DisplayInfo = (InternetDetailsContentController.C1DisplayInfo) obj;
                Drawable drawable = InternetDetailsContentController.EMPTY_DRAWABLE;
                if (set.contains(c1DisplayInfo.uniqueName)) {
                    c1DisplayInfo.uniqueName = ((Object) c1DisplayInfo.originalName) + " " + c1DisplayInfo.subscriptionInfo.getSubscriptionId();
                }
                return c1DisplayInfo;
            default:
                SubscriptionInfo subscriptionInfo = (SubscriptionInfo) obj;
                Drawable drawable2 = InternetDetailsContentController.EMPTY_DRAWABLE;
                String strTrim = subscriptionInfo.getDisplayName().toString().trim();
                InternetDetailsContentController.C1DisplayInfo c1DisplayInfo2 = new InternetDetailsContentController.C1DisplayInfo();
                c1DisplayInfo2.subscriptionInfo = subscriptionInfo;
                c1DisplayInfo2.originalName = strTrim;
                return c1DisplayInfo2;
        }
    }
}
