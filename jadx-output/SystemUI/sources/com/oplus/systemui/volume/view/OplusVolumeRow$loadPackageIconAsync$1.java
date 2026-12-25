package com.oplus.systemui.volume.view;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.oplus.systemui.navigationbar.utils.OplusNavBarUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeRow$loadPackageIconAsync$1 implements Runnable {
    public /* synthetic */ OplusVolumeRow$$ExternalSyntheticLambda0 $callback;
    public /* synthetic */ Object $pkg;
    public final /* synthetic */ int $r8$classId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.view.OplusVolumeRow$loadPackageIconAsync$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ OplusVolumeRow$$ExternalSyntheticLambda0 $callback;

        @Override // java.lang.Runnable
        public final void run() {
            this.$callback.invoke(null);
        }
    }

    public /* synthetic */ OplusVolumeRow$loadPackageIconAsync$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                try {
                    Drawable packageIconBlock = OplusNavBarUtils.getPackageIconBlock((String) this.$pkg);
                    Handler handler = new Handler(Looper.getMainLooper());
                    OplusVolumeRow$$ExternalSyntheticLambda0 oplusVolumeRow$$ExternalSyntheticLambda0 = this.$callback;
                    OplusVolumeRow$loadPackageIconAsync$1 oplusVolumeRow$loadPackageIconAsync$1 = new OplusVolumeRow$loadPackageIconAsync$1(1);
                    oplusVolumeRow$loadPackageIconAsync$1.$callback = oplusVolumeRow$$ExternalSyntheticLambda0;
                    oplusVolumeRow$loadPackageIconAsync$1.$pkg = packageIconBlock;
                    VarHandle.storeStoreFence();
                    handler.post(oplusVolumeRow$loadPackageIconAsync$1);
                    break;
                } catch (Exception e) {
                    Handler handler2 = new Handler(Looper.getMainLooper());
                    OplusVolumeRow$$ExternalSyntheticLambda0 oplusVolumeRow$$ExternalSyntheticLambda02 = this.$callback;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                    anonymousClass2.$callback = oplusVolumeRow$$ExternalSyntheticLambda02;
                    VarHandle.storeStoreFence();
                    handler2.post(anonymousClass2);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                        String string = e.toString();
                        if (string == null) {
                            string = "";
                        }
                        Log.d("SystemUi--Volume", "OplusVolumeRow-->".concat(string));
                        return;
                    }
                    return;
                }
            default:
                this.$callback.invoke((Drawable) this.$pkg);
                break;
        }
    }
}
