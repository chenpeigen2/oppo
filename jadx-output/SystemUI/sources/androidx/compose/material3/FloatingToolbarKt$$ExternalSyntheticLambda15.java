package androidx.compose.material3;

import androidx.compose.runtime.State;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FloatingToolbarKt$$ExternalSyntheticLambda15 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ Function1 f$3;

    public /* synthetic */ FloatingToolbarKt$$ExternalSyntheticLambda15(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                String str = this.f$0;
                String str2 = this.f$1;
                State state = this.f$2;
                Function1 function1 = this.f$3;
                boolean zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                FloatingToolbarKt$$ExternalSyntheticLambda23 floatingToolbarKt$$ExternalSyntheticLambda23 = new FloatingToolbarKt$$ExternalSyntheticLambda23(0);
                floatingToolbarKt$$ExternalSyntheticLambda23.f$0 = function1;
                VarHandle.storeStoreFence();
                FloatingToolbarKt$$ExternalSyntheticLambda23 floatingToolbarKt$$ExternalSyntheticLambda232 = new FloatingToolbarKt$$ExternalSyntheticLambda23(1);
                floatingToolbarKt$$ExternalSyntheticLambda232.f$0 = function1;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.setCustomActions((SemanticsPropertyReceiver) obj, FloatingToolbarKt.customToolbarActions(zBooleanValue, floatingToolbarKt$$ExternalSyntheticLambda23, floatingToolbarKt$$ExternalSyntheticLambda232, str, str2));
                break;
            case 1:
                String str3 = this.f$0;
                String str4 = this.f$1;
                State state2 = this.f$2;
                Function1 function12 = this.f$3;
                boolean zBooleanValue2 = ((Boolean) state2.getValue()).booleanValue();
                FloatingToolbarKt$$ExternalSyntheticLambda23 floatingToolbarKt$$ExternalSyntheticLambda233 = new FloatingToolbarKt$$ExternalSyntheticLambda23(2);
                floatingToolbarKt$$ExternalSyntheticLambda233.f$0 = function12;
                VarHandle.storeStoreFence();
                FloatingToolbarKt$$ExternalSyntheticLambda23 floatingToolbarKt$$ExternalSyntheticLambda234 = new FloatingToolbarKt$$ExternalSyntheticLambda23(3);
                floatingToolbarKt$$ExternalSyntheticLambda234.f$0 = function12;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.setCustomActions((SemanticsPropertyReceiver) obj, FloatingToolbarKt.customToolbarActions(zBooleanValue2, floatingToolbarKt$$ExternalSyntheticLambda233, floatingToolbarKt$$ExternalSyntheticLambda234, str3, str4));
                break;
            case 2:
                String str5 = this.f$0;
                String str6 = this.f$1;
                State state3 = this.f$2;
                Function1 function13 = this.f$3;
                boolean zBooleanValue3 = ((Boolean) state3.getValue()).booleanValue();
                FloatingToolbarKt$$ExternalSyntheticLambda23 floatingToolbarKt$$ExternalSyntheticLambda235 = new FloatingToolbarKt$$ExternalSyntheticLambda23(4);
                floatingToolbarKt$$ExternalSyntheticLambda235.f$0 = function13;
                VarHandle.storeStoreFence();
                FloatingToolbarKt$$ExternalSyntheticLambda23 floatingToolbarKt$$ExternalSyntheticLambda236 = new FloatingToolbarKt$$ExternalSyntheticLambda23(5);
                floatingToolbarKt$$ExternalSyntheticLambda236.f$0 = function13;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.setCustomActions((SemanticsPropertyReceiver) obj, FloatingToolbarKt.customToolbarActions(zBooleanValue3, floatingToolbarKt$$ExternalSyntheticLambda235, floatingToolbarKt$$ExternalSyntheticLambda236, str5, str6));
                break;
            default:
                String str7 = this.f$0;
                String str8 = this.f$1;
                State state4 = this.f$2;
                Function1 function14 = this.f$3;
                boolean zBooleanValue4 = ((Boolean) state4.getValue()).booleanValue();
                FloatingToolbarKt$$ExternalSyntheticLambda23 floatingToolbarKt$$ExternalSyntheticLambda237 = new FloatingToolbarKt$$ExternalSyntheticLambda23(6);
                floatingToolbarKt$$ExternalSyntheticLambda237.f$0 = function14;
                VarHandle.storeStoreFence();
                FloatingToolbarKt$$ExternalSyntheticLambda23 floatingToolbarKt$$ExternalSyntheticLambda238 = new FloatingToolbarKt$$ExternalSyntheticLambda23(7);
                floatingToolbarKt$$ExternalSyntheticLambda238.f$0 = function14;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.setCustomActions((SemanticsPropertyReceiver) obj, FloatingToolbarKt.customToolbarActions(zBooleanValue4, floatingToolbarKt$$ExternalSyntheticLambda237, floatingToolbarKt$$ExternalSyntheticLambda238, str7, str8));
                break;
        }
        return Unit.INSTANCE;
    }
}
