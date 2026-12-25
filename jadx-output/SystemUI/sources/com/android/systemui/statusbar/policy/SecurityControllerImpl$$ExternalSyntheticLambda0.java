package com.android.systemui.statusbar.policy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SecurityControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SecurityControllerImpl f$0;
    public /* synthetic */ int f$1;

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws java.lang.Throwable {
        /*
            r9 = this;
            com.android.systemui.statusbar.policy.SecurityControllerImpl r0 = r9.f$0
            int r9 = r9.f$1
            java.lang.String r1 = "Refreshing CA Certs "
            boolean r2 = com.android.systemui.statusbar.policy.SecurityControllerImpl.DEBUG
            java.lang.String r3 = "SecurityController"
            r4 = 0
            android.content.Context r5 = r0.mContext     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6e
            android.os.UserHandle r6 = android.os.UserHandle.of(r9)     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6e
            android.security.KeyChain$KeyChainConnection r5 = android.security.KeyChain.bindAsUser(r5, r6)     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6e
            android.security.IKeyChainService r6 = r5.getService()     // Catch: java.lang.Throwable -> L60
            android.content.pm.StringParceledListSlice r6 = r6.getUserCaAliases()     // Catch: java.lang.Throwable -> L60
            java.util.List r6 = r6.getList()     // Catch: java.lang.Throwable -> L60
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Throwable -> L60
            r6 = r6 ^ 1
            android.util.Pair r7 = new android.util.Pair     // Catch: java.lang.Throwable -> L60
            java.lang.Integer r8 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L60
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Throwable -> L60
            r7.<init>(r8, r6)     // Catch: java.lang.Throwable -> L60
            r5.close()     // Catch: java.lang.Throwable -> L5b java.lang.Throwable -> L5e
            if (r2 == 0) goto L48
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r1)
            r9.append(r7)
            java.lang.String r9 = r9.toString()
            android.util.Log.d(r3, r9)
        L48:
            java.lang.Object r9 = r7.second
            if (r9 == 0) goto La3
            android.util.ArrayMap r1 = r0.mHasCACerts
            java.lang.Object r2 = r7.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            r1.put(r2, r9)
            r0.fireCallbacks()
            return
        L5b:
            r9 = move-exception
            r4 = r7
            goto La4
        L5e:
            r5 = move-exception
            goto L72
        L60:
            r6 = move-exception
            if (r5 == 0) goto L71
            r5.close()     // Catch: java.lang.Throwable -> L67
            goto L71
        L67:
            r5 = move-exception
            r6.addSuppressed(r5)     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6e java.lang.Throwable -> L6e java.lang.Throwable -> L6e java.lang.Throwable -> L6e
            goto L71
        L6c:
            r9 = move-exception
            goto La4
        L6e:
            r5 = move-exception
            r7 = r4
            goto L72
        L71:
            throw r6     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6e java.lang.Throwable -> L6e java.lang.Throwable -> L6e java.lang.Throwable -> L6e
        L72:
            java.lang.String r6 = "failed to get CA certs"
            android.util.Log.i(r3, r6, r5)     // Catch: java.lang.Throwable -> L5b
            android.util.Pair r5 = new android.util.Pair     // Catch: java.lang.Throwable -> L5b
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L5b
            r5.<init>(r9, r4)     // Catch: java.lang.Throwable -> L5b
            if (r2 == 0) goto L91
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r1)
            r9.append(r5)
            java.lang.String r9 = r9.toString()
            android.util.Log.d(r3, r9)
        L91:
            java.lang.Object r9 = r5.second
            if (r9 == 0) goto La3
            android.util.ArrayMap r1 = r0.mHasCACerts
            java.lang.Object r2 = r5.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            r1.put(r2, r9)
            r0.fireCallbacks()
        La3:
            return
        La4:
            if (r2 == 0) goto Lb5
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r4)
            java.lang.String r1 = r2.toString()
            android.util.Log.d(r3, r1)
        Lb5:
            if (r4 == 0) goto Lc9
            java.lang.Object r1 = r4.second
            if (r1 == 0) goto Lc9
            android.util.ArrayMap r2 = r0.mHasCACerts
            java.lang.Object r3 = r4.first
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r2.put(r3, r1)
            r0.fireCallbacks()
        Lc9:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.SecurityControllerImpl$$ExternalSyntheticLambda0.run():void");
    }
}
