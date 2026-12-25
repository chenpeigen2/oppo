package com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.securepayment;

import android.database.ContentObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SecurePaymentRepository$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SecurePaymentRepository f$0;
    public /* synthetic */ SecurePaymentRepository$1$processObserver$1 f$1;
    public /* synthetic */ Ref$ObjectRef f$2;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SecurePaymentRepository securePaymentRepository = this.f$0;
        SecurePaymentRepository$1$processObserver$1 securePaymentRepository$1$processObserver$1 = this.f$1;
        Ref$ObjectRef ref$ObjectRef = this.f$2;
        securePaymentRepository.commonProcessObserver.removeProcessObserver(securePaymentRepository$1$processObserver$1);
        ContentObserver contentObserver = (ContentObserver) ref$ObjectRef.element;
        if (contentObserver != null) {
            securePaymentRepository.globalSettings.unregisterContentObserverSync(contentObserver);
        }
        return Unit.INSTANCE;
    }
}
