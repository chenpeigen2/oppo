package kotlinx.coroutines.channels;

import com.android.wm.shell.common.split.SplitLayout;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.SystemPropsKt;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectClause2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface Channel extends SendChannel, ReceiveChannel {
    public static final String DEFAULT_BUFFER_PROPERTY_NAME = "kotlinx.coroutines.channels.defaultBuffer";
    public static final Factory Factory = Factory.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Factory {
        public static final /* synthetic */ Factory $$INSTANCE = new Factory();
        public static final int CHANNEL_DEFAULT_CAPACITY = SystemPropsKt.systemProp("kotlinx.coroutines.channels.defaultBuffer", 64, 1, SplitLayout.RESTING_DIM_LAYER);
        public static final String DEFAULT_BUFFER_PROPERTY_NAME = "kotlinx.coroutines.channels.defaultBuffer";

        public static /* synthetic */ void getDEFAULT_BUFFER_PROPERTY_NAME$annotations() {
        }

        public final int getCHANNEL_DEFAULT_CAPACITY$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
            return CHANNEL_DEFAULT_CAPACITY;
        }
    }

    /* synthetic */ void cancel(CancellationException cancellationException);

    @Override // kotlinx.coroutines.channels.SendChannel
    /* synthetic */ boolean close(Throwable th);

    /* synthetic */ SelectClause1 getOnReceive();

    /* synthetic */ SelectClause1 getOnReceiveCatching();

    /* bridge */ /* synthetic */ default SelectClause1 getOnReceiveOrNull() {
        return super.getOnReceiveOrNull();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* synthetic */ SelectClause2 getOnSend();

    @Override // kotlinx.coroutines.channels.SendChannel
    /* synthetic */ void invokeOnClose(Function1 function1);

    /* synthetic */ ChannelIterator iterator();

    @Deprecated
    /* bridge */ /* synthetic */ default Object poll() {
        return super.poll();
    }

    /* synthetic */ Object receive(Continuation continuation);

    /* renamed from: receiveCatching-JP2dKIU */
    /* synthetic */ Object mo11130receiveCatchingJP2dKIU(Continuation continuation);

    @Deprecated
    /* bridge */ /* synthetic */ default Object receiveOrNull(Continuation continuation) {
        return super.receiveOrNull(continuation);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* synthetic */ Object send(Object obj, Continuation continuation);

    /* renamed from: tryReceive-PtdJZtk */
    /* synthetic */ Object mo11132tryReceivePtdJZtk();

    @Override // kotlinx.coroutines.channels.SendChannel
    /* renamed from: trySend-JP2dKIU */
    /* synthetic */ Object mo11133trySendJP2dKIU(Object obj);
}
