package com.oplus.systemui.keyguard.wallpaper.pictorial.app;

import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PictorialAppDataImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PictorialAppDataImpl f$0;

    public /* synthetic */ PictorialAppDataImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PictorialAppDataImpl pictorialAppDataImpl = this.f$0;
        switch (i) {
            case 0:
                pictorialAppDataImpl.mIsSupportWidgetTaglineMessageView = PictorialUtils.isWidgetTaglineSupport(pictorialAppDataImpl.mContext, pictorialAppDataImpl.mCurrentPictorialAppInfo.getPkgName());
                break;
            case 1:
                int i2 = PictorialAppDataImpl.$r8$clinit;
                pictorialAppDataImpl.clearPictorialAppForPgName("com.glance.internet");
                break;
            case 2:
                int i3 = PictorialAppDataImpl.$r8$clinit;
                pictorialAppDataImpl.clearPictorialAppForPgName("com.heytap.pictorial");
                pictorialAppDataImpl.clearPictorialAppForPgName("com.glance.internet");
                break;
            default:
                pictorialAppDataImpl.clearPictorialApp(pictorialAppDataImpl.mNextPictorialAppInfo);
                break;
        }
    }
}
