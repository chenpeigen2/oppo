package com.oplus.flashback.manager;

import com.oplus.flashback.model.data.FlashViewsImpl;
import com.oplus.flashback.utils.LogUtils;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FlashBackManager$$ExternalSyntheticLambda5 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ FlashBackManager$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                String str = this.f$0;
                int i = this.f$1;
                FlashViewsImpl flashViewsImpl = (FlashViewsImpl) obj;
                if (Intrinsics.areEqual(flashViewsImpl.getLinkedAppName(), str)) {
                    LogUtils.d(FlashBackManager.TAG, "onAppExit to call FlashViewsImpl.switchToForeground packageName: = " + str + ", uid = " + i + ')');
                    flashViewsImpl.switchToForeground(false);
                    break;
                }
                break;
            default:
                String str2 = this.f$0;
                int i2 = this.f$1;
                FlashViewsImpl flashViewsImpl2 = (FlashViewsImpl) obj;
                if (Intrinsics.areEqual(flashViewsImpl2.getLinkedAppName(), str2)) {
                    LogUtils.d(FlashBackManager.TAG, "onAppEnter to call FlashViewsImpl.switchToForeground packageName: = " + str2 + ", uid = " + i2 + ')');
                    flashViewsImpl2.switchToForeground(true);
                    break;
                }
                break;
        }
    }
}
