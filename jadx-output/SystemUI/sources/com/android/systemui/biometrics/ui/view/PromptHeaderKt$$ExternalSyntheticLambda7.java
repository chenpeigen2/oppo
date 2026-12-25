package com.android.systemui.biometrics.ui.view;

import android.content.Context;
import android.hardware.biometrics.PromptContentView;
import android.widget.LinearLayout;
import com.android.systemui.biometrics.ui.binder.BiometricCustomizedViewBinder;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PromptHeaderKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ PromptContentView f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PromptContentView promptContentView = this.f$0;
        Function0 function0 = this.f$1;
        LinearLayout linearLayout = new LinearLayout((Context) obj);
        linearLayout.setOrientation(1);
        BiometricCustomizedViewBinder biometricCustomizedViewBinder = BiometricCustomizedViewBinder.INSTANCE;
        PromptHeaderKt$$ExternalSyntheticLambda9 promptHeaderKt$$ExternalSyntheticLambda9 = new PromptHeaderKt$$ExternalSyntheticLambda9();
        promptHeaderKt$$ExternalSyntheticLambda9.f$0 = function0;
        VarHandle.storeStoreFence();
        biometricCustomizedViewBinder.bind(linearLayout, promptContentView, promptHeaderKt$$ExternalSyntheticLambda9);
        return linearLayout;
    }
}
