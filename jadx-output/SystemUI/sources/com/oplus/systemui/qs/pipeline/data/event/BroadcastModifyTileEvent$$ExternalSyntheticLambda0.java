package com.oplus.systemui.qs.pipeline.data.event;

import android.content.Intent;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.qs.pipeline.data.model.TileModifySignal;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class BroadcastModifyTileEvent$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String string;
        Intent intent = (Intent) obj;
        String stringExtra = intent.getStringExtra("tile");
        if (stringExtra == null || (string = StringsKt__StringsKt.trim(stringExtra).toString()) == null) {
            string = "";
        }
        boolean booleanExtra = intent.getBooleanExtra("hide", false);
        int intExtra = intent.getIntExtra(ItemInfo.KEY_POSITION, -1);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(intExtra, "BroadcastModifyTileEvent-->", "SystemUi--Statusbar", KeyguardLogger$$ExternalSyntheticOutline0.m("hideTileReceiver: tile=", string, ", hide=", booleanExtra, ", pos="));
        }
        TileSpec tileSpecCreate = TileSpec.Companion.create(string);
        return booleanExtra ? new TileModifySignal.Remove(SetsKt__SetsJVMKt.setOf(tileSpecCreate)) : new TileModifySignal.Add(tileSpecCreate, intExtra);
    }
}
