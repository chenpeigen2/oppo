package com.android.systemui.qs.tiles.dialog;

import android.content.Context;
import java.util.Set;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDetailsContentController$$ExternalSyntheticLambda11 implements Function {
    public /* synthetic */ Set f$0;
    public /* synthetic */ Context f$1;

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    @Override // java.util.function.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object apply(java.lang.Object r3) {
        /*
            r2 = this;
            java.util.Set r0 = r2.f$0
            android.content.Context r2 = r2.f$1
            com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$1DisplayInfo r3 = (com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.C1DisplayInfo) r3
            android.graphics.drawable.Drawable r1 = com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.EMPTY_DRAWABLE
            java.lang.CharSequence r1 = r3.originalName
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L7f
            android.telephony.SubscriptionInfo r0 = r3.subscriptionInfo
            if (r0 == 0) goto L3d
            java.lang.Class<android.telephony.TelephonyManager> r1 = android.telephony.TelephonyManager.class
            java.lang.Object r2 = r2.getSystemService(r1)
            android.telephony.TelephonyManager r2 = (android.telephony.TelephonyManager) r2
            int r1 = r0.getSubscriptionId()
            android.telephony.TelephonyManager r2 = r2.createForSubscriptionId(r1)
            java.lang.String r2 = r2.getLine1Number()
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 == 0) goto L32
            java.lang.String r2 = r0.getNumber()
        L32:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L3d
            java.lang.String r2 = android.telephony.PhoneNumberUtils.formatNumber(r2)
            goto L3e
        L3d:
            r2 = 0
        L3e:
            android.text.BidiFormatter r0 = android.text.BidiFormatter.getInstance()
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.LTR
            java.lang.String r2 = r0.unicodeWrap(r2, r1)
            if (r2 == 0) goto L5b
            int r0 = r2.length()
            r1 = 4
            if (r0 <= r1) goto L5d
            int r0 = r2.length()
            int r0 = r0 - r1
            java.lang.String r2 = r2.substring(r0)
            goto L5d
        L5b:
            java.lang.String r2 = ""
        L5d:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            java.lang.CharSequence r1 = r3.originalName
            if (r0 == 0) goto L68
            r3.uniqueName = r1
            return r3
        L68:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r3.uniqueName = r2
            return r3
        L7f:
            java.lang.CharSequence r2 = r3.originalName
            r3.uniqueName = r2
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$$ExternalSyntheticLambda11.apply(java.lang.Object):java.lang.Object");
    }
}
