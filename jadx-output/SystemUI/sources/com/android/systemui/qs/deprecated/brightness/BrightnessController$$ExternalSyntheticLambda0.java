package com.android.systemui.qs.deprecated.brightness;

import com.oplusos.systemui.qs.util.QsSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BrightnessController f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        QsSettingsValueProxy.setBrightnessMode(this.f$0.mContext, this.f$1 ? 1 : 0);
    }
}
