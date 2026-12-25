package com.oplus.ocs.icdf.commonchannel.oaf;

import android.util.Log;
import com.oplus.ndsf.pocsecuritylib.PocSecurity;
import com.oplus.ocs.icdf.a;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import com.oplus.ocs.icdf.commonchannel.oaf.i;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.concurrent.ScheduledFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
class e implements i.d {
    final /* synthetic */ String a;
    final /* synthetic */ ScheduledFuture b;
    final /* synthetic */ com.oplus.ocs.icdf.model.a c;
    final /* synthetic */ String d;
    final /* synthetic */ i e;
    final /* synthetic */ a.b f;
    final /* synthetic */ PocSecurity g;
    final /* synthetic */ com.oplus.ocs.icdf.commonchannel.oaf.a h;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements CommonChannel.ChannelListener {
        public a() {
        }

        @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel.ChannelListener
        public void onClosed(int i) {
            e.this.h.f.remove(e.this.a);
        }
    }

    public e(com.oplus.ocs.icdf.commonchannel.oaf.a aVar, String str, ScheduledFuture scheduledFuture, com.oplus.ocs.icdf.model.a aVar2, String str2, i iVar, a.b bVar, PocSecurity pocSecurity) {
        this.h = aVar;
        this.a = str;
        this.b = scheduledFuture;
        this.c = aVar2;
        this.d = str2;
        this.e = iVar;
        this.f = bVar;
        this.g = pocSecurity;
    }

    @Override // com.oplus.ocs.icdf.commonchannel.oaf.i.d
    public boolean onBytesReceived(byte[] bArr) throws IllegalStateException, InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException {
        if (!com.oplus.ocs.icdf.commonchannel.d.b(bArr)) {
            return false;
        }
        if (this.h.j.remove(this.a) == null) {
            return true;
        }
        this.b.cancel(false);
        com.oplus.ocs.icdf.commonchannel.netty.a aVarA = com.oplus.ocs.icdf.commonchannel.oaf.a.a(this.h, this.c, this.d, com.oplus.ocs.icdf.commonchannel.d.a(bArr));
        this.e.a((i.d) null);
        if (aVarA == null) {
            Log.println(6, "ICDF.OafCommonChannelClientAdapter", "create extraNettyChannel failed");
            this.f.a(1, null);
            return true;
        }
        if (this.e.isClosed()) {
            Log.println(6, "ICDF.OafCommonChannelClientAdapter", "create extraNettyChannel failed, main channel closed");
            aVarA.close();
            this.f.a(1, null);
            return true;
        }
        this.h.f.put(this.a, aVarA);
        aVarA.setChannelListener(new a());
        byte[] bArr2 = new byte[64];
        System.arraycopy(bArr, 14, bArr2, 0, 64);
        this.g.deriveKey(bArr2);
        aVarA.a(this.g);
        this.f.a(0, aVarA);
        return true;
    }
}
