package com.android.systemui.communal.ui.compose;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EnableWidgetDialogKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ SystemUIDialogFactory f$1;
    public /* synthetic */ Context f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ MutableState f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        SystemUIDialogFactory systemUIDialogFactory = this.f$1;
        Context context = this.f$2;
        String str = this.f$3;
        String str2 = this.f$4;
        Function0 function0 = this.f$5;
        Function0 function02 = this.f$6;
        MutableState mutableState = this.f$7;
        if (z) {
            context.getClass();
            EnableWidgetDialogKt$$ExternalSyntheticLambda2 enableWidgetDialogKt$$ExternalSyntheticLambda2 = new EnableWidgetDialogKt$$ExternalSyntheticLambda2();
            enableWidgetDialogKt$$ExternalSyntheticLambda2.f$0 = str;
            enableWidgetDialogKt$$ExternalSyntheticLambda2.f$1 = str2;
            enableWidgetDialogKt$$ExternalSyntheticLambda2.f$2 = function0;
            enableWidgetDialogKt$$ExternalSyntheticLambda2.f$3 = function02;
            VarHandle.storeStoreFence();
            mutableState.setValue(SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, context, 0, false, null, null, false, ComposableLambdaKt.composableLambdaInstance(426866617, true, enableWidgetDialogKt$$ExternalSyntheticLambda2), 126));
            ComponentSystemUIDialog componentSystemUIDialog = (ComponentSystemUIDialog) mutableState.getValue();
            if (componentSystemUIDialog != null) {
                componentSystemUIDialog.setCancelable(true);
                componentSystemUIDialog.setCanceledOnTouchOutside(true);
                EnableWidgetDialogKt$EnableWidgetDialog$1$1$2$1 enableWidgetDialogKt$EnableWidgetDialog$1$1$2$1 = new EnableWidgetDialogKt$EnableWidgetDialog$1$1$2$1();
                enableWidgetDialogKt$EnableWidgetDialog$1$1$2$1.$onCancel = function02;
                VarHandle.storeStoreFence();
                componentSystemUIDialog.setOnCancelListener(enableWidgetDialogKt$EnableWidgetDialog$1$1$2$1);
                componentSystemUIDialog.show();
            }
        }
        EnableWidgetDialogKt$EnableWidgetDialog$lambda$7$lambda$6$$inlined$onDispose$1 enableWidgetDialogKt$EnableWidgetDialog$lambda$7$lambda$6$$inlined$onDispose$1 = new EnableWidgetDialogKt$EnableWidgetDialog$lambda$7$lambda$6$$inlined$onDispose$1();
        enableWidgetDialogKt$EnableWidgetDialog$lambda$7$lambda$6$$inlined$onDispose$1.$dialog$delegate$inlined = mutableState;
        VarHandle.storeStoreFence();
        return enableWidgetDialogKt$EnableWidgetDialog$lambda$7$lambda$6$$inlined$onDispose$1;
    }
}
