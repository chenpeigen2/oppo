package com.oplus.ocs.icdf.commonchannel.oaf;

import android.util.Log;
import com.oplus.ocs.icdf.a;
import com.oplus.ocs.icdf.commonchannel.oaf.i;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
class d implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ i b;
    final /* synthetic */ a.b c;
    final /* synthetic */ a d;

    public d(a aVar, String str, i iVar, a.b bVar) {
        this.d = aVar;
        this.a = str;
        this.b = iVar;
        this.c = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.d.j.remove(this.a) == null) {
            return;
        }
        Log.println(5, "ICDF.OafCommonChannelClientAdapter", "wait createExtraNettyChannel response timeout, peerAgent " + this.a);
        this.b.a((i.d) null);
        this.c.a(1, null);
    }
}
