package com.oplus.systemui.notification.lockscreen.capsule;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView;
import com.oplus.systemui.notification.lockscreen.capsule.modle.datahandler.CapsuleDataChangeInterceptor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class CapsuleItemView$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ CapsuleItemView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CapsuleItemView capsuleItemView = this.f$0;
        CapsuleItemView.Companion companion = CapsuleItemView.Companion;
        return new CapsuleDataChangeInterceptor(FileProvider$$ExternalSyntheticOutline0.m("BindToStackView:", capsuleItemView.getKey()));
    }
}
