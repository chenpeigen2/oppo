package com.android.systemui.screencapture.ui;

import android.content.Context;
import android.view.Display;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.R;
import com.android.systemui.screencapture.common.ScreenCaptureUiComponent;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureUiDialogViewModel;
import com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureUiViewModel;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.EdgeToEdgeDialogDelegate;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureUiDialogFactory {
    private final Context appContext;
    private final Map<ScreenCaptureType, ScreenCaptureUiComponent.Builder> componentBuilders;
    private final SystemUIDialogFactory dialogFactory;
    private final ScreenCaptureUiDialogViewModel.Factory dialogViewModelFactory;
    private final ScreenCaptureUiViewModel.Factory viewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.ui.ScreenCaptureUiDialogFactory$create$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2 {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(((ScreenCaptureUiDialogViewModel) this.receiver).onTouchEvent((SystemUIDialog) obj, (MotionEvent) obj2));
        }
    }

    public ScreenCaptureUiDialogFactory(Context context, ScreenCaptureUiDialogViewModel.Factory factory, ScreenCaptureUiViewModel.Factory factory2, Map<ScreenCaptureType, ScreenCaptureUiComponent.Builder> map, SystemUIDialogFactory systemUIDialogFactory) {
        this.appContext = context;
        this.dialogViewModelFactory = factory;
        this.viewModelFactory = factory2;
        this.componentBuilders = map;
        this.dialogFactory = systemUIDialogFactory;
    }

    private final void setupWindow(Window window) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.setTitle("ScreenCaptureUi");
        window.setAttributes(attributes);
        window.addFlags(16777216);
        window.addPrivateFlags(536870912);
        window.setType(2024);
        window.setWindowAnimations(-1);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x022c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void DialogContent(com.android.systemui.statusbar.phone.SystemUIDialog r23, com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureUiDialogViewModel r24, com.android.systemui.screencapture.common.shared.model.ScreenCaptureType r25, android.view.Display r26, androidx.compose.runtime.Composer r27, int r28) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.ui.ScreenCaptureUiDialogFactory.DialogContent(com.android.systemui.statusbar.phone.SystemUIDialog, com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureUiDialogViewModel, com.android.systemui.screencapture.common.shared.model.ScreenCaptureType, android.view.Display, androidx.compose.runtime.Composer, int):void");
    }

    public final SystemUIDialog create(Display display, ScreenCaptureType screenCaptureType) {
        ScreenCaptureUiDialogViewModel screenCaptureUiDialogViewModelCreate = this.dialogViewModelFactory.create();
        SystemUIDialogFactory systemUIDialogFactory = this.dialogFactory;
        Context contextCreateWindowContext = this.appContext.createWindowContext(display, 2024, null);
        EdgeToEdgeDialogDelegate edgeToEdgeDialogDelegate = new EdgeToEdgeDialogDelegate(new AnonymousClass1(2, screenCaptureUiDialogViewModelCreate, ScreenCaptureUiDialogViewModel.class, "onTouchEvent", "onTouchEvent(Lcom/android/systemui/statusbar/phone/SystemUIDialog;Landroid/view/MotionEvent;)Z", 0));
        boolean z = !screenCaptureUiDialogViewModelCreate.isLargeScreen$2();
        ScreenCaptureUiDialogFactory$$ExternalSyntheticLambda0 screenCaptureUiDialogFactory$$ExternalSyntheticLambda0 = new ScreenCaptureUiDialogFactory$$ExternalSyntheticLambda0();
        screenCaptureUiDialogFactory$$ExternalSyntheticLambda0.f$0 = screenCaptureUiDialogViewModelCreate;
        screenCaptureUiDialogFactory$$ExternalSyntheticLambda0.f$1 = this;
        screenCaptureUiDialogFactory$$ExternalSyntheticLambda0.f$2 = screenCaptureType;
        screenCaptureUiDialogFactory$$ExternalSyntheticLambda0.f$3 = display;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, contextCreateWindowContext, R.style.Theme_SystemUI_Dialog_ScreenCapture, true, null, edgeToEdgeDialogDelegate, z, ComposableLambdaKt.composableLambdaInstance(-564706944, true, screenCaptureUiDialogFactory$$ExternalSyntheticLambda0), 20);
        Window window = componentSystemUIDialogCreate$default.getWindow();
        window.getClass();
        setupWindow(window);
        componentSystemUIDialogCreate$default.setCancelable(false);
        componentSystemUIDialogCreate$default.setCanceledOnTouchOutside(false);
        ScreenCaptureUiDialogFactory$create$3$1 screenCaptureUiDialogFactory$create$3$1 = new ScreenCaptureUiDialogFactory$create$3$1();
        screenCaptureUiDialogFactory$create$3$1.$dialogViewModel = screenCaptureUiDialogViewModelCreate;
        screenCaptureUiDialogFactory$create$3$1.$this_apply = componentSystemUIDialogCreate$default;
        VarHandle.storeStoreFence();
        componentSystemUIDialogCreate$default.setDismissOverride(screenCaptureUiDialogFactory$create$3$1);
        return componentSystemUIDialogCreate$default;
    }
}
