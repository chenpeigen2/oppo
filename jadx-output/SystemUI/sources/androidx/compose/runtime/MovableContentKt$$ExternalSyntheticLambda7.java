package androidx.compose.runtime;

import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MovableContentKt$$ExternalSyntheticLambda7 implements Function4 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MovableContent f$0;

    public /* synthetic */ MovableContentKt$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3 = this.$r8$classId;
        MovableContent movableContent = this.f$0;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        switch (i3) {
            case 0:
                if ((iIntValue & 6) == 0) {
                    i = iIntValue | ((iIntValue & 8) == 0 ? composer.changed(obj) : composer.changedInstance(obj) ? 4 : 2);
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i |= (iIntValue & 64) == 0 ? composer.changed(obj2) : composer.changedInstance(obj2) ? 32 : 16;
                }
                if (composer.shouldExecute((i & 147) != 146, i & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1349529900, i, -1, "androidx.compose.runtime.movableContentWithReceiverOf.<anonymous> (MovableContent.kt:197)");
                    }
                    composer.insertMovableContent(movableContent, TuplesKt.to(obj, obj2));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                if ((iIntValue & 6) == 0) {
                    i2 = iIntValue | ((iIntValue & 8) == 0 ? composer.changed(obj) : composer.changedInstance(obj) ? 4 : 2);
                } else {
                    i2 = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i2 |= (iIntValue & 64) == 0 ? composer.changed(obj2) : composer.changedInstance(obj2) ? 32 : 16;
                }
                if (composer.shouldExecute((i2 & 147) != 146, i2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-525773808, i2, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:88)");
                    }
                    composer.insertMovableContent(movableContent, TuplesKt.to(obj, obj2));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
