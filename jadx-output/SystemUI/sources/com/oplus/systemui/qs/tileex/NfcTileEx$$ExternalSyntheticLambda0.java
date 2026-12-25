package com.oplus.systemui.qs.tileex;

import android.os.customize.OplusCustomizeRestrictionManager;
import com.oplus.systemui.qs.tileex.NfcTileEx;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NfcTileEx$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NfcTileEx f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NfcTileEx nfcTileEx = this.f$0;
        NfcTileEx.Companion companion = NfcTileEx.Companion;
        return OplusCustomizeRestrictionManager.getInstance(nfcTileEx.getContext());
    }
}
