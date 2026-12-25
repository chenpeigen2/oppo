package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function6;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MovableContentKt$$ExternalSyntheticLambda3 implements Function6 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MovableContent f$0;

    public /* synthetic */ MovableContentKt$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int i;
        int i2;
        int i3 = this.$r8$classId;
        MovableContent movableContent = this.f$0;
        switch (i3) {
            case 0:
                Composer composer = (Composer) obj5;
                int iIntValue = ((Integer) obj6).intValue();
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
                if ((iIntValue & 3072) == 0) {
                    i |= (iIntValue & 4096) == 0 ? composer.changed(obj4) : composer.changedInstance(obj4) ? 2048 : 1024;
                }
                if (composer.shouldExecute((i & 9363) != 9362, i & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1304803723, i, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:146)");
                    }
                    composer.insertMovableContent(movableContent, new Object[]{obj, obj2, obj3, obj4});
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Composer composer2 = (Composer) obj5;
                int iIntValue2 = ((Integer) obj6).intValue();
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
                if ((iIntValue2 & 3072) == 0) {
                    i2 |= (iIntValue2 & 4096) == 0 ? composer2.changed(obj4) : composer2.changedInstance(obj4) ? 2048 : 1024;
                }
                if (composer2.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(572330192, i2, -1, "androidx.compose.runtime.movableContentWithReceiverOf.<anonymous> (MovableContent.kt:252)");
                    }
                    composer2.insertMovableContent(movableContent, new Object[]{obj, obj2, obj3, obj4});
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
