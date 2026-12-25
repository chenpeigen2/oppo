package com.oplus.systemui.keyguard.wallpaper.pictorial.app;

import android.content.Context;
import android.provider.Settings;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PictorialAppDataImpl$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ PictorialAppDataImpl f$0;
    public /* synthetic */ Context f$1;

    @Override // java.lang.Runnable
    public final void run() {
        PictorialAppDataImpl pictorialAppDataImpl = this.f$0;
        Context context = this.f$1;
        int i = PictorialAppDataImpl.$r8$clinit;
        try {
            Settings.System.putIntForUser(context.getContentResolver(), "oplus_customize_pictorial_support_tagline", 0, pictorialAppDataImpl.mCurrentUser);
        } catch (Exception e) {
            KgdLogUtil.e("PictorialAppData", "setDevicesSupportTaglineState error=", e);
        }
    }
}
