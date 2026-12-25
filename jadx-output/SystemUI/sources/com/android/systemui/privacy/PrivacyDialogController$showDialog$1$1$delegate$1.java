package com.android.systemui.privacy;

import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class PrivacyDialogController$showDialog$1$1$delegate$1 extends FunctionReferenceImpl implements Function4 {
    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        PrivacyDialogController.access$startActivity((PrivacyDialogController) this.receiver, (String) obj, ((Number) obj2).intValue(), (Intent) obj4);
        return Unit.INSTANCE;
    }
}
