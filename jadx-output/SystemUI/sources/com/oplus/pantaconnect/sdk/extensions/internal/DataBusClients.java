package com.oplus.pantaconnect.sdk.extensions.internal;

import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.extensions.Topic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface DataBusClients {
    SealedResult createPublisher(Topic topic);

    SealedResult createSubscriber(Topic topic);

    void observeSubscriber(Topic topic, Function2 function2);

    SealedResult publish(Topic topic, String str);

    SealedResult removePublisher(Topic topic);

    SealedResult removeSubscriber(Topic topic);

    void subscribe(Topic topic, Function3 function3);
}
