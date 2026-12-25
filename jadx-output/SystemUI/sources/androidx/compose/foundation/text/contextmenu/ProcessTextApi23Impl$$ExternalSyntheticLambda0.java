package androidx.compose.foundation.text.contextmenu;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ProcessTextApi23Impl$$ExternalSyntheticLambda0 implements Function1 {
    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r8) {
        /*
            r7 = this;
            android.content.Context r8 = (android.content.Context) r8
            android.content.pm.PackageManager r7 = r8.getPackageManager()
            androidx.compose.foundation.text.contextmenu.ProcessTextApi23Impl r0 = androidx.compose.foundation.text.contextmenu.ProcessTextApi23Impl.INSTANCE
            r0.getClass()
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r1 = "android.intent.action.PROCESS_TEXT"
            android.content.Intent r0 = r0.setAction(r1)
            java.lang.String r1 = "text/plain"
            android.content.Intent r0 = r0.setType(r1)
            r1 = 0
            java.util.List r7 = r7.queryIntentActivities(r0, r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r7.size()
            r0.<init>(r2)
            r2 = r7
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
        L31:
            if (r1 >= r2) goto L63
            java.lang.Object r3 = r7.get(r1)
            r4 = r3
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            androidx.compose.foundation.text.contextmenu.ProcessTextApi23Impl r5 = androidx.compose.foundation.text.contextmenu.ProcessTextApi23Impl.INSTANCE
            r5.getClass()
            java.lang.String r5 = r8.getPackageName()
            android.content.pm.ActivityInfo r6 = r4.activityInfo
            java.lang.String r6 = r6.packageName
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L5d
            android.content.pm.ActivityInfo r4 = r4.activityInfo
            boolean r5 = r4.exported
            if (r5 == 0) goto L60
            java.lang.String r4 = r4.permission
            if (r4 == 0) goto L5d
            int r4 = r8.checkSelfPermission(r4)
            if (r4 != 0) goto L60
        L5d:
            r0.add(r3)
        L60:
            int r1 = r1 + 1
            goto L31
        L63:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.ProcessTextApi23Impl$$ExternalSyntheticLambda0.invoke(java.lang.Object):java.lang.Object");
    }
}
