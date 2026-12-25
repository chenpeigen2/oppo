package androidx.compose.runtime;

import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MovableContentKt$$ExternalSyntheticLambda1 implements Function5 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MovableContent f$0;

    public /* synthetic */ MovableContentKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i;
        int i2;
        int i3 = this.$r8$classId;
        MovableContent movableContent = this.f$0;
        switch (i3) {
            case 0:
                Composer composer = (Composer) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                if ((iIntValue & 6) == 0) {
                    i = ((iIntValue & 8) == 0 ? composer.changed(obj) : composer.changedInstance(obj) ? 4 : 2) | iIntValue;
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i |= (iIntValue & 64) == 0 ? composer.changed(obj2) : composer.changedInstance(obj2) ? 32 : 16;
                }
                if ((iIntValue & 384) == 0) {
                    i |= (iIntValue & 512) == 0 ? composer.changed(obj3) : composer.changedInstance(obj3) ? 256 : 128;
                }
                if (composer.shouldExecute((i & 1171) != 1170, i & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1477386365, i, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:115)");
                    }
                    composer.insertMovableContent(movableContent, new Triple(obj, obj2, obj3));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Composer composer2 = (Composer) obj4;
                int iIntValue2 = ((Integer) obj5).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i2 = ((iIntValue2 & 8) == 0 ? composer2.changed(obj) : composer2.changedInstance(obj) ? 4 : 2) | iIntValue2;
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= (iIntValue2 & 64) == 0 ? composer2.changed(obj2) : composer2.changedInstance(obj2) ? 32 : 16;
                }
                if ((iIntValue2 & 384) == 0) {
                    i2 |= (iIntValue2 & 512) == 0 ? composer2.changed(obj3) : composer2.changedInstance(obj3) ? 256 : 128;
                }
                if (composer2.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2121535275, i2, -1, "androidx.compose.runtime.movableContentWithReceiverOf.<anonymous> (MovableContent.kt:222)");
                    }
                    composer2.insertMovableContent(movableContent, new Triple(obj, obj2, obj3));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
