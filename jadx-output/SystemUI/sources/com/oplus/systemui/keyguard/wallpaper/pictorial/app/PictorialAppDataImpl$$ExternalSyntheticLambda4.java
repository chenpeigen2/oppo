package com.oplus.systemui.keyguard.wallpaper.pictorial.app;

import android.content.Context;
import android.provider.Settings;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PictorialAppDataImpl$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ PictorialAppDataImpl f$0;
    public /* synthetic */ PictorialCursorHelper f$1;
    public /* synthetic */ Context f$2;
    public /* synthetic */ PictorialMediator.AnonymousClass30 f$3;

    @Override // java.lang.Runnable
    public final void run() {
        PictorialAppDataImpl pictorialAppDataImpl = this.f$0;
        PictorialCursorHelper pictorialCursorHelper = this.f$1;
        Context context = this.f$2;
        PictorialMediator.AnonymousClass30 anonymousClass30 = this.f$3;
        int i = PictorialAppDataImpl.$r8$clinit;
        pictorialAppDataImpl.getClass();
        if (pictorialCursorHelper.getPictorialSupportTaglineStatus(context.getContentResolver(), pictorialAppDataImpl.getSupportTaglineUri())) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialAppData", " check isCpSupportTaglineMessage,the devices is Support，App is support");
            }
            pictorialAppDataImpl.setDevicesSupportTaglineState(context);
            anonymousClass30.supportTagline();
            pictorialAppDataImpl.mIsSupportTaglineMessageView = true;
            return;
        }
        pictorialAppDataImpl.setDevicesSupportTaglineState(context);
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialMediator", "checkSupportTaglineMessage unSupportTaglineMessageView disEnablePictorialTaglineSwitch");
        }
        PictorialMediator pictorialMediator = anonymousClass30.this$0;
        Settings.System.putIntForUser(pictorialMediator.mContentResolver, "oplus_customize_pictorial_tagline", -1, KeyguardUpdateMonitor.getCurrentUser());
        pictorialMediator.mTaglineSwitchOn = false;
    }
}
