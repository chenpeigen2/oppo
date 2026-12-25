package com.oplus.keyguard;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IOplusStyleKeyguard extends IOplusStyleBase {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback extends IOplusStyleBaseCallback {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes8.dex */
        public abstract class DefaultImpls {
            public static void onKeyguardPluginLoadedSuccess(Callback callback) {
            }

            public static void onKeyguardPluginUnavailable(Callback callback) {
            }
        }

        @Override // com.oplus.keyguard.IOplusStyleBaseCallback
        /* synthetic */ Bundle onCall(String str, Bundle bundle);
    }

    String getDumpMessage(String[] strArr);

    String getStyleData();

    String getStyleDataForApply();

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ View getView(int i);

    void onAppConfigChanged(Configuration configuration);

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ Bundle onCall(String str, Bundle bundle);

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ void registerCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback);

    void setStyleData(String str);

    void setSuperPowerSaveEnable(boolean z);

    void setUp(int i);

    void setWallpaperBitmap(Bitmap bitmap, Bundle bundle);

    void transFrom(String str, int i, boolean z, boolean z2);

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ void unregisterCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback);
}
