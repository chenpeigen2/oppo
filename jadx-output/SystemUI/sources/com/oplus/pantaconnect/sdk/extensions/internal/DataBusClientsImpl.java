package com.oplus.pantaconnect.sdk.extensions.internal;

import android.os.Process;
import com.oplus.pantaconnect.sdk.DataBusOption;
import com.oplus.pantaconnect.sdk.InternalDataBusEvent;
import com.oplus.pantaconnect.sdk.InternalDataBusPayload;
import com.oplus.pantaconnect.sdk.InternalTopic;
import com.oplus.pantaconnect.sdk.RequestScope;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.extensions.Topic;
import com.oplus.pantaconnect.sdk.ipc.AppIpc;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DataBusClientsImpl implements DataBusClients {
    private final DataBusOption buildDataBusOption(Topic topic) {
        return DataBusOption.newBuilder().setPid(Process.myPid()).setClientId(getIdentityHash()).setTopic(toInternal(topic)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Topic get(InternalTopic internalTopic) {
        return new RealTopic(internalTopic.getName(), internalTopic.getTag());
    }

    private final int getIdentityHash() {
        return System.identityHashCode(this);
    }

    private final InternalTopic toInternal(Topic topic) {
        return InternalTopic.newBuilder().setName(topic.getName()).setTag(topic.getTag()).build();
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.internal.DataBusClients
    public SealedResult createPublisher(Topic topic) {
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DATA_BUS, "createPublisher", null, buildDataBusOption(topic).toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.internal.DataBusClients
    public SealedResult createSubscriber(Topic topic) {
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DATA_BUS, "createSubscriber", null, buildDataBusOption(topic).toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.internal.DataBusClients
    public void observeSubscriber(Topic topic, final Function2 function2) {
        AppIpc.remoteRequest$default(RequestScope.DATA_BUS, "observeSubscriber", null, buildDataBusOption(topic).toByteArray(), new Function1() { // from class: com.oplus.pantaconnect.sdk.extensions.internal.DataBusClientsImpl.observeSubscriber.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(byte[] bArr) {
                InternalDataBusEvent from = InternalDataBusEvent.parseFrom(bArr);
                if (Intrinsics.areEqual(from.getEvent(), "state_sub_available")) {
                    function2.invoke(this.get(from.getTopic()), Boolean.valueOf(Boolean.parseBoolean(from.getParam())));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.internal.DataBusClients
    public SealedResult publish(Topic topic, String str) {
        return SealedResult.parseFrom(AppIpc.remoteRequest(RequestScope.DATA_BUS, "publish", str, buildDataBusOption(topic).toByteArray()));
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.internal.DataBusClients
    public SealedResult removePublisher(Topic topic) {
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DATA_BUS, "removePublisher", null, buildDataBusOption(topic).toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.internal.DataBusClients
    public SealedResult removeSubscriber(Topic topic) {
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DATA_BUS, "removeSubscriber", null, buildDataBusOption(topic).toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.internal.DataBusClients
    public void subscribe(Topic topic, final Function3 function3) {
        AppIpc.remoteRequest$default(RequestScope.DATA_BUS, "subscribe", null, buildDataBusOption(topic).toByteArray(), new Function1() { // from class: com.oplus.pantaconnect.sdk.extensions.internal.DataBusClientsImpl.subscribe.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(byte[] bArr) {
                InternalDataBusPayload from = InternalDataBusPayload.parseFrom(bArr);
                function3.invoke(this.get(from.getTopic()), from.getMessage(), from.getPubDeviceId());
                return Boolean.TRUE;
            }
        }, 4, null);
    }
}
