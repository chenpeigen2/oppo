package com.android.systemui.privacy;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class PrivacyDialogControllerV2$showDialog$1$1$delegate$2 extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        PrivacyDialogControllerV2.access$closeApp((PrivacyDialogControllerV2) this.receiver, (String) obj, iIntValue);
        return Unit.INSTANCE;
    }
}
