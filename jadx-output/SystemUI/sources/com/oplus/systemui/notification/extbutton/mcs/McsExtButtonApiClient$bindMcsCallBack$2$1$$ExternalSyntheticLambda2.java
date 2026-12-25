package com.oplus.systemui.notification.extbutton.mcs;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class McsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str = this.f$0;
        String str2 = this.f$1;
        int length = this.f$2.length();
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("phase=aar.callback.onSilentDialogShow groupExtButtonKey=", str, " title=", str2, " contentLen=");
        sbM.append(length);
        return sbM.toString();
    }
}
