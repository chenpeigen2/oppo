package com.heytap.accessory.bean;

import com.heytap.accessory.bean.AdvertiseSetting;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AdvertiseSetting$Builder$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AdvertiseSetting$Builder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        byte[] bArr = (byte[]) obj;
        switch (this.$r8$classId) {
            case 0:
                AdvertiseSetting.Builder.lambda$setModelId$0(bArr);
                break;
            case 1:
                AdvertiseSetting.Builder.lambda$setNickName$1(bArr);
                break;
            default:
                AdvertiseSetting.Builder.lambda$setRdi$2(bArr);
                break;
        }
    }
}
