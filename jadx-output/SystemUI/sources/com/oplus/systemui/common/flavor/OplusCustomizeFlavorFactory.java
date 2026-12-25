package com.oplus.systemui.common.flavor;

import android.util.Log;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusCustomizeFlavorFactory extends OplusFlavorFactory {
    @Override // com.oplus.systemui.common.flavor.OplusFlavorFactory
    public PictorialFactory getPictorialFactory(int i) {
        Log.i("OplusDependencyImpl", "OplusCustomizeFlavorFactory main");
        return new OplusPictorialFactory();
    }
}
