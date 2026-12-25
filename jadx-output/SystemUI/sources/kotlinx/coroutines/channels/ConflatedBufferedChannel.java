package kotlinx.coroutines.channels;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectInstance;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ConflatedBufferedChannel extends BufferedChannel {
    private final BufferOverflow onBufferOverflow;

    public ConflatedBufferedChannel(int i, BufferOverflow bufferOverflow, Function1 function1) {
        super(i, function1);
        this.onBufferOverflow = bufferOverflow;
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) Bundler$$ExternalSyntheticOutline0.m("This implementation does not support suspension for senders, use ", Reflection.getOrCreateKotlinClass(BufferedChannel.class).getSimpleName(), " instead"));
            throw null;
        }
        if (i >= 1) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final boolean isConflatedDropOldest() {
        return this.onBufferOverflow == BufferOverflow.DROP_OLDEST;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public void registerSelectForSend(SelectInstance selectInstance, Object obj) {
        Object objMo11133trySendJP2dKIU = mo11133trySendJP2dKIU(obj);
        if (!(objMo11133trySendJP2dKIU instanceof ChannelResult.Failed)) {
            selectInstance.selectInRegistrationPhase(Unit.INSTANCE);
        } else if (!(objMo11133trySendJP2dKIU instanceof ChannelResult.Closed)) {
            Path$$ExternalSyntheticBUOutline0.m$1("unreachable");
        } else {
            ChannelResult.m11140exceptionOrNullimpl(objMo11133trySendJP2dKIU);
            selectInstance.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    public Object send(Object obj, Continuation continuation) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException;
        Object objM11147trySendImplMj0NB7M = m11147trySendImplMj0NB7M(obj, true);
        if (!(objM11147trySendImplMj0NB7M instanceof ChannelResult.Closed)) {
            return Unit.INSTANCE;
        }
        ChannelResult.m11140exceptionOrNullimpl(objM11147trySendImplMj0NB7M);
        Function1 function1 = this.onUndeliveredElement;
        if (function1 == null || (undeliveredElementExceptionCallUndeliveredElementCatchingException = OnUndeliveredElementKt.callUndeliveredElementCatchingException(function1, obj, null)) == null) {
            throw getSendException();
        }
        ExceptionsKt__ExceptionsKt.addSuppressed(undeliveredElementExceptionCallUndeliveredElementCatchingException, getSendException());
        throw undeliveredElementExceptionCallUndeliveredElementCatchingException;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public Object sendBroadcast$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Object obj, Continuation continuation) {
        Object objM11147trySendImplMj0NB7M = m11147trySendImplMj0NB7M(obj, true);
        if (objM11147trySendImplMj0NB7M instanceof ChannelResult.Failed) {
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean(true);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    /* renamed from: trySend-JP2dKIU */
    public Object mo11133trySendJP2dKIU(Object obj) {
        return m11147trySendImplMj0NB7M(obj, false);
    }

    /* renamed from: trySendImpl-Mj0NB7M, reason: not valid java name */
    public final Object m11147trySendImplMj0NB7M(Object obj, boolean z) {
        Function1 function1;
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException;
        if (this.onBufferOverflow != BufferOverflow.DROP_LATEST) {
            return m11134trySendDropOldestJP2dKIU(obj);
        }
        Object objMo11133trySendJP2dKIU = super.mo11133trySendJP2dKIU(obj);
        if (!(objMo11133trySendJP2dKIU instanceof ChannelResult.Failed) || (objMo11133trySendJP2dKIU instanceof ChannelResult.Closed)) {
            return objMo11133trySendJP2dKIU;
        }
        if (!z || (function1 = this.onUndeliveredElement) == null || (undeliveredElementExceptionCallUndeliveredElementCatchingException = OnUndeliveredElementKt.callUndeliveredElementCatchingException(function1, obj, null)) == null) {
            return ChannelResult.Companion.m11146successJP2dKIU(Unit.INSTANCE);
        }
        throw undeliveredElementExceptionCallUndeliveredElementCatchingException;
    }
}
