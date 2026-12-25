package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import com.android.internal.accessibility.dialog.AccessibilityServiceWarning;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ServiceWarningDialogContentKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ AccessibilityServiceInfo f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AccessibilityServiceInfo accessibilityServiceInfo = this.f$0;
        Function0 function0 = this.f$1;
        Function0 function02 = this.f$2;
        ServiceWarningDialogContentKt$ServiceWarningDialogContent$1$1$1$1 serviceWarningDialogContentKt$ServiceWarningDialogContent$1$1$1$1 = new ServiceWarningDialogContentKt$ServiceWarningDialogContent$1$1$1$1(0);
        serviceWarningDialogContentKt$ServiceWarningDialogContent$1$1$1$1.$onAllowClick = function0;
        VarHandle.storeStoreFence();
        ServiceWarningDialogContentKt$ServiceWarningDialogContent$1$1$1$1 serviceWarningDialogContentKt$ServiceWarningDialogContent$1$1$1$12 = new ServiceWarningDialogContentKt$ServiceWarningDialogContent$1$1$1$1(1);
        serviceWarningDialogContentKt$ServiceWarningDialogContent$1$1$1$12.$onAllowClick = function02;
        VarHandle.storeStoreFence();
        return AccessibilityServiceWarning.createAccessibilityServiceWarningDialogContentView((Context) obj, accessibilityServiceInfo, serviceWarningDialogContentKt$ServiceWarningDialogContent$1$1$1$1, serviceWarningDialogContentKt$ServiceWarningDialogContent$1$1$1$12, ServiceWarningDialogContentKt$ServiceWarningDialogContent$1$1$1$3.INSTANCE);
    }
}
