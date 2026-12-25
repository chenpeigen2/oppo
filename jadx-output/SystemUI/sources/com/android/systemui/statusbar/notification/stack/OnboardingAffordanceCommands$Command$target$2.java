package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.commandline.ValueParser;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OnboardingAffordanceCommands$Command$target$2 implements ValueParser {
    public static final OnboardingAffordanceCommands$Command$target$2 INSTANCE = new OnboardingAffordanceCommands$Command$target$2();

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        if (r2.equals("summaries") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0026, code lost:
    
        if (r2.equals("bundles") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002f, code lost:
    
        if (r2.equals("s") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
    
        return kotlin.Result.m10817constructorimpl(com.android.systemui.statusbar.notification.stack.OnboardingAffordanceCommands.Target.Summarization);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
    
        if (r2.equals(com.heytap.mcs.extend.hangviews.HangViewsConstants.JSON_ITEM_BLACK) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        return kotlin.Result.m10817constructorimpl(com.android.systemui.statusbar.notification.stack.OnboardingAffordanceCommands.Target.Bundle);
     */
    @Override // com.android.systemui.statusbar.commandline.ValueParser
    /* renamed from: parseValue-IoAF18A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo5703parseValueIoAF18A(java.lang.String r2) {
        /*
            r1 = this;
            int r1 = r2.hashCode()
            r0 = 98
            if (r1 == r0) goto L39
            r0 = 115(0x73, float:1.61E-43)
            if (r1 == r0) goto L29
            r0 = 235331633(0xe06e031, float:1.662472E-30)
            if (r1 == r0) goto L20
            r0 = 1513825988(0x5a3b26c4, float:1.3169611E16)
            if (r1 == r0) goto L17
            goto L41
        L17:
            java.lang.String r1 = "summaries"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L32
            goto L41
        L20:
            java.lang.String r1 = "bundles"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L55
            goto L41
        L29:
            java.lang.String r1 = "s"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L32
            goto L41
        L32:
            com.android.systemui.statusbar.notification.stack.OnboardingAffordanceCommands$Target r1 = com.android.systemui.statusbar.notification.stack.OnboardingAffordanceCommands.Target.Summarization
            java.lang.Object r1 = kotlin.Result.m10817constructorimpl(r1)
            return r1
        L39:
            java.lang.String r1 = "b"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L55
        L41:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "unknown target: "
            java.lang.String r2 = r0.concat(r2)
            r1.<init>(r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m10817constructorimpl(r1)
            return r1
        L55:
            com.android.systemui.statusbar.notification.stack.OnboardingAffordanceCommands$Target r1 = com.android.systemui.statusbar.notification.stack.OnboardingAffordanceCommands.Target.Bundle
            java.lang.Object r1 = kotlin.Result.m10817constructorimpl(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.OnboardingAffordanceCommands$Command$target$2.mo5703parseValueIoAF18A(java.lang.String):java.lang.Object");
    }
}
