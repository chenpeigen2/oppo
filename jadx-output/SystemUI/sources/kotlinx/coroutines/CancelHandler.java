package kotlinx.coroutines;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface CancelHandler extends NotCompleted {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class UserSupplied implements CancelHandler {
        private final Function1 handler;

        public UserSupplied(Function1 function1) {
            this.handler = function1;
        }

        @Override // kotlinx.coroutines.CancelHandler
        public void invoke(Throwable th) {
            this.handler.invoke(th);
        }

        public String toString() {
            return CarZone$$ExternalSyntheticOutline0.m("CancelHandler.UserSupplied[", DebugStringsKt.getClassSimpleName(this.handler), "@", DebugStringsKt.getHexAddress(this), "]");
        }
    }

    void invoke(Throwable th);
}
