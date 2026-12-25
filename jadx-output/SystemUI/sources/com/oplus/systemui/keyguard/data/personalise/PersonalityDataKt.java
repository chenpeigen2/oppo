package com.oplus.systemui.keyguard.data.personalise;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class PersonalityDataKt {
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isThereStyleWidgetInStyleData(java.lang.String r5) {
        /*
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            r1 = 0
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L31
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L31
            java.lang.String r3 = "widgetStyleConfig"
            org.json.JSONObject r2 = r2.getJSONObject(r3)     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L2f
            java.lang.String r3 = "styleWidgetsConfig"
            org.json.JSONObject r2 = r2.getJSONObject(r3)     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L2f
            java.lang.String r3 = "gridDataString"
            org.json.JSONArray r2 = r2.getJSONArray(r3)     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L2f
            int r2 = r2.length()     // Catch: java.lang.Throwable -> L31
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L31
            if (r2 <= 0) goto L2f
            goto L33
        L2f:
            r3 = r1
            goto L33
        L31:
            r0 = move-exception
            goto L3f
        L33:
            if (r3 == 0) goto L36
            r0 = 1
        L36:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L31
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)     // Catch: java.lang.Throwable -> L31
            goto L47
        L3f:
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)
        L47:
            java.lang.Throwable r2 = kotlin.Result.m10818exceptionOrNullimpl(r0)
            if (r2 != 0) goto L4e
            goto L65
        L4e:
            java.lang.String r0 = "data parsing errors"
            r2 = 8
            java.lang.String r3 = "Common"
            java.lang.String r4 = "PersonalityData"
            com.oplusos.systemui.common.util.LogUtil.i$default(r3, r4, r0, r1, r2)
            boolean r5 = com.oplus.keyguard.util.KeyguardStyleUtils.isStyleWidgetExists(r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r5)
        L65:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r1 = r0 instanceof kotlin.Result.Failure
            if (r1 == 0) goto L6c
            r0 = r5
        L6c:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.data.personalise.PersonalityDataKt.isThereStyleWidgetInStyleData(java.lang.String):boolean");
    }
}
