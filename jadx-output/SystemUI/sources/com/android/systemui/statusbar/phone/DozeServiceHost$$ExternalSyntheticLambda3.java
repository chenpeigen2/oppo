package com.android.systemui.statusbar.phone;

import android.view.KeyEvent;
import com.android.systemui.doze.DozeReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DozeServiceHost$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ DozeServiceHost f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DozeServiceHost dozeServiceHost = this.f$0;
        dozeServiceHost.mDozeInteractor.dozeTimeTick();
        dozeServiceHost.mAuthController.dozeTimeTick();
        KeyEvent.Callback callback = dozeServiceHost.mAmbientIndicationContainer;
        if (callback instanceof DozeReceiver) {
            ((DozeReceiver) callback).dozeTimeTick();
        }
        return Unit.INSTANCE;
    }
}
