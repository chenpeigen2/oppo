package com.oplus.tingle.ipc;

import android.app.Application;
import android.os.IBinder;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class Slave {
    public static Application mApp;
    public static IBinder sMaster;
    public static final List sProxy = new CopyOnWriteArrayList();

    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean getMaster(android.content.Context r7) throws android.os.RemoteException {
        /*
            java.lang.String r0 = "Engine"
            java.lang.String r1 = "content://"
            r2 = 0
            r3 = 0
            android.content.ContentResolver r4 = r7.getContentResolver()     // Catch: java.lang.Exception -> L32
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L32
            r5.<init>(r1)     // Catch: java.lang.Exception -> L32
            java.lang.String r1 = com.oplus.tingle.Constants.getMasterProviderUri()     // Catch: java.lang.Exception -> L32
            r5.append(r1)     // Catch: java.lang.Exception -> L32
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Exception -> L32
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.Exception -> L32
            android.database.Cursor r1 = r4.query(r1, r3, r3, r3)     // Catch: java.lang.Exception -> L32
            if (r1 != 0) goto L36
            java.lang.String r4 = "Get query cursor null."
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L34
            com.oplus.tingle.ipc.utils.Logger.e(r0, r4, r5)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L30
            r1.close()     // Catch: java.lang.Exception -> L32
        L30:
            r4 = r3
            goto L78
        L32:
            r1 = move-exception
            goto L60
        L34:
            r4 = move-exception
            goto L53
        L36:
            java.lang.String[] r4 = com.oplus.tingle.ipc.cursor.ProviderCursor.DEFAULT_COLUMNS     // Catch: java.lang.Throwable -> L34
            android.os.Bundle r4 = r1.getExtras()     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L45
            java.lang.String r5 = "IBinder"
            android.os.IBinder r4 = r4.getBinder(r5)     // Catch: java.lang.Throwable -> L34
            goto L4f
        L45:
            java.lang.String r4 = "ProviderCursor"
            java.lang.String r5 = "Get cursor bundle null."
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L34
            com.oplus.tingle.ipc.utils.Logger.e(r4, r5, r6)     // Catch: java.lang.Throwable -> L34
            r4 = r3
        L4f:
            r1.close()     // Catch: java.lang.Exception -> L32
            goto L78
        L53:
            throw r4     // Catch: java.lang.Throwable -> L54
        L54:
            r5 = move-exception
            if (r1 == 0) goto L5f
            r1.close()     // Catch: java.lang.Throwable -> L5b
            goto L5f
        L5b:
            r1 = move-exception
            r4.addSuppressed(r1)     // Catch: java.lang.Exception -> L32
        L5f:
            throw r5     // Catch: java.lang.Exception -> L32
        L60:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Close cursor failed : "
            r4.<init>(r5)
            java.lang.String r1 = r1.toString()
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            java.lang.Object[] r4 = new java.lang.Object[r2]
            com.oplus.tingle.ipc.utils.Logger.e(r0, r1, r4)
            goto L30
        L78:
            if (r4 != 0) goto L9d
            android.content.ContentResolver r7 = r7.getContentResolver()
            java.lang.String r1 = com.oplus.tingle.Constants.getMasterProviderUri()
            java.lang.String r4 = "sendBinder"
            android.os.Bundle r7 = r7.call(r1, r4, r3, r3)
            if (r7 == 0) goto L95
            java.lang.String r0 = com.oplus.tingle.Constants.getExtraBinder()
            android.os.IBinder r7 = r7.getBinder(r0)
            r4 = r7
            goto L9d
        L95:
            java.lang.String r7 = "Get Master IBinder from provider call is null"
            java.lang.Object[] r1 = new java.lang.Object[r2]
            com.oplus.tingle.ipc.utils.Logger.e(r0, r7, r1)
            r4 = r3
        L9d:
            java.lang.String r7 = "Slave"
            if (r4 == 0) goto Lc1
            com.oplus.tingle.ipc.Slave$$ExternalSyntheticLambda0 r0 = new com.oplus.tingle.ipc.Slave$$ExternalSyntheticLambda0     // Catch: android.os.RemoteException -> Laa
            r0.<init>()     // Catch: android.os.RemoteException -> Laa
            r4.linkToDeath(r0, r2)     // Catch: android.os.RemoteException -> Laa
            goto Lbe
        Laa:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "GetMaster linkToDeath Error : "
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.Object[] r1 = new java.lang.Object[r2]
            com.oplus.tingle.ipc.utils.Logger.e(r7, r0, r1)
        Lbe:
            com.oplus.tingle.ipc.Slave.sMaster = r4
            goto Lca
        Lc1:
            com.oplus.tingle.ipc.Slave.sMaster = r3
            java.lang.String r0 = "Get Binder is null, reset sMaster = null."
            java.lang.Object[] r1 = new java.lang.Object[r2]
            com.oplus.tingle.ipc.utils.Logger.e(r7, r0, r1)
        Lca:
            android.os.IBinder r7 = com.oplus.tingle.ipc.Slave.sMaster
            if (r7 == 0) goto Lcf
            r2 = 1
        Lcf:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tingle.ipc.Slave.getMaster(android.content.Context):boolean");
    }
}
