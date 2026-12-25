package com.oplus.systemui.aod.bitmoji;

import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBitmojiStepsManager$queryStepsIfNeeded$1$future$1 implements Callable {
    public /* synthetic */ OplusBitmojiStepsManager this$0;

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object call() throws java.lang.Throwable {
        /*
            r12 = this;
            java.lang.String r0 = "Aod"
            com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager r12 = r12.this$0
            java.lang.String r1 = "OplusBitmojiSetpsHelper-->"
            java.lang.String r2 = "mLastHourSteps = "
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4 = 0
            android.content.Context r5 = com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager.access$getMContext$p(r12)     // Catch: java.lang.Throwable -> Lab android.os.RemoteException -> Lae
            android.content.ContentResolver r6 = r5.getContentResolver()     // Catch: java.lang.Throwable -> Lab android.os.RemoteException -> Lae
            android.net.Uri r7 = com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager.STEPS_INFO_CONTENT_URI     // Catch: java.lang.Throwable -> Lab android.os.RemoteException -> Lae
            java.lang.String r5 = "sum(minute_step) as total_steps"
            java.lang.String[] r8 = new java.lang.String[]{r5}     // Catch: java.lang.Throwable -> Lab android.os.RemoteException -> Lae
            java.lang.String r9 = "minute_time between ? and ? "
            java.lang.String r5 = com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager.access$getBeforeTime(r12)     // Catch: java.lang.Throwable -> Lab android.os.RemoteException -> Lae
            java.lang.String r10 = com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager.access$getCurrentStringTime(r12)     // Catch: java.lang.Throwable -> Lab android.os.RemoteException -> Lae
            java.lang.String[] r10 = new java.lang.String[]{r5, r10}     // Catch: java.lang.Throwable -> Lab android.os.RemoteException -> Lae
            r11 = 0
            android.database.Cursor r5 = r6.query(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Lab android.os.RemoteException -> Lae
            if (r5 == 0) goto L9a
            boolean r6 = r5.moveToNext()     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            if (r6 == 0) goto L9a
            java.lang.String r6 = "total_steps"
            int r6 = r5.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            int r6 = r5.getInt(r6)     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            r12.steps = r6     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            if (r6 == 0) goto L73
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r0)     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            if (r6 == 0) goto L73
            java.lang.String r6 = "SystemUi--Aod"
            int r7 = r12.getSteps()     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            r8.append(r7)     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            java.lang.String r2 = r8.toString()     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            java.lang.String r1 = r1.concat(r2)     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            android.util.Log.d(r6, r1)     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            goto L73
        L6f:
            r0 = move-exception
            r12 = r0
            r4 = r5
            goto Lbf
        L73:
            r1 = 0
        L74:
            java.util.ArrayList r2 = com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager.access$getMCallbacks$p(r12)     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            if (r1 >= r2) goto L9a
            java.util.ArrayList r2 = com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager.access$getMCallbacks$p(r12)     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager$StepsChangeCallBack r2 = (com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager.StepsChangeCallBack) r2     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            if (r2 == 0) goto L97
            int r6 = r12.getSteps()     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            r2.onStepsChange(r6)     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
        L97:
            int r1 = r1 + 1
            goto L74
        L9a:
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            r6 = 3600000(0x36ee80, double:1.7786363E-317)
            long r1 = r1 + r6
            com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager.access$startSchedule(r12, r1)     // Catch: java.lang.Throwable -> L6f android.os.RemoteException -> Laf
            if (r5 == 0) goto Lbe
            r5.close()
            return r3
        Lab:
            r0 = move-exception
            r12 = r0
            goto Lbf
        Lae:
            r5 = r4
        Laf:
            java.lang.String r12 = "OplusBitmojiSetpsHelper"
            java.lang.String r1 = "query error"
            r2 = 8
            com.oplusos.systemui.common.util.LogUtil.w$default(r0, r12, r1, r4, r2)     // Catch: java.lang.Throwable -> L6f
            if (r5 == 0) goto Lbe
            r5.close()
        Lbe:
            return r3
        Lbf:
            if (r4 == 0) goto Lc4
            r4.close()
        Lc4:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager$queryStepsIfNeeded$1$future$1.call():java.lang.Object");
    }
}
