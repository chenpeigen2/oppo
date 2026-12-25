package androidx.activity;

import androidx.navigationevent.DirectNavigationEventInput;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ComponentDialog$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ComponentDialog f$0;

    public /* synthetic */ ComponentDialog$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ComponentDialog componentDialog = this.f$0;
        switch (i) {
            case 0:
                int i2 = ComponentDialog.$r8$clinit;
                DirectNavigationEventInput directNavigationEventInput = new DirectNavigationEventInput();
                componentDialog.getNavigationEventDispatcher().addInput(directNavigationEventInput);
                return directNavigationEventInput;
            default:
                int i3 = ComponentDialog.$r8$clinit;
                ComponentDialog$$ExternalSyntheticLambda2 componentDialog$$ExternalSyntheticLambda2 = new ComponentDialog$$ExternalSyntheticLambda2();
                componentDialog$$ExternalSyntheticLambda2.f$0 = componentDialog;
                VarHandle.storeStoreFence();
                return new OnBackPressedDispatcher(componentDialog$$ExternalSyntheticLambda2);
        }
    }
}
