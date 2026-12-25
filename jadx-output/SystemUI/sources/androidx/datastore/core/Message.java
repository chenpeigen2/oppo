package androidx.datastore.core;

import androidx.tracing.PropagationToken;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Message {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Update extends Message {
        private final CompletableDeferred ack;
        private final CoroutineContext callerContext;
        private final State lastState;
        private final PropagationToken token;
        private final Function2 transform;

        public Update(Function2 function2, CompletableDeferred completableDeferred, State state, CoroutineContext coroutineContext, PropagationToken propagationToken) {
            this.transform = function2;
            this.ack = completableDeferred;
            this.lastState = state;
            this.callerContext = coroutineContext;
            this.token = propagationToken;
        }

        public final CompletableDeferred getAck() {
            return this.ack;
        }

        public final CoroutineContext getCallerContext() {
            return this.callerContext;
        }

        @Override // androidx.datastore.core.Message
        public State getLastState() {
            return this.lastState;
        }

        public final PropagationToken getToken() {
            return this.token;
        }

        public final Function2 getTransform() {
            return this.transform;
        }
    }

    public abstract State getLastState();
}
