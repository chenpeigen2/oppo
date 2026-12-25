package com.oplus.systemui.plugins.tileservice.plugin;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import com.oplus.systemui.plugins.tileservice.plugin.TileStateController;
import com.oplus.systemui.plugins.tileservice.util.TileThreadUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class TileStateController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ TileStateController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return TileStateController.$r8$lambda$JV_ywhmOBuhnJNJ5rXFDqKjtc0g((TileStateController) obj);
            default:
                final TileStateController.CustomTileContentProviderInfo customTileContentProviderInfo = (TileStateController.CustomTileContentProviderInfo) obj;
                final Handler workHandler = TileThreadUtil.getWorkHandler();
                return new ContentObserver(workHandler) { // from class: com.oplus.systemui.plugins.tileservice.plugin.TileStateController$CustomTileContentProviderInfo$observer$2$1
                    @Override // android.database.ContentObserver
                    public final void onChange(boolean z, Uri uri, int i2) {
                        Context context = (Context) customTileContentProviderInfo.contextReference.get();
                        if (context == null) {
                            return;
                        }
                        int statusFromProvider = customTileContentProviderInfo.getStatusFromProvider(context);
                        customTileContentProviderInfo.observedStatus.set(statusFromProvider);
                        Function1 function1 = (Function1) customTileContentProviderInfo.callBackReference.get();
                        if (function1 != null) {
                            function1.invoke(Integer.valueOf(statusFromProvider));
                        }
                    }
                };
        }
    }
}
