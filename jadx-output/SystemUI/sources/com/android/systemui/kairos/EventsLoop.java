package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.CompletableLazy;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitScope;
import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EventsLoop extends Events {
    private final CompletableLazy deferred;
    private final Init init;
    private Events loopback;
    private final NameData nameData;

    public static EventsImpl $r8$lambda$EC1j68d2w2avhyuMBVvs29Z8CmE(EventsLoop eventsLoop, InitScope initScope) {
        return (EventsImpl) EventsKt.getInit((Events) eventsLoop.deferred.getValue()).connect(initScope);
    }

    public EventsLoop() {
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        this.nameData = nameTaggingDisabled;
        this.deferred = new CompletableLazy((String) null, 3);
        EventsLoop$$ExternalSyntheticLambda0 eventsLoop$$ExternalSyntheticLambda0 = new EventsLoop$$ExternalSyntheticLambda0();
        eventsLoop$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.init = new Init(nameTaggingDisabled, eventsLoop$$ExternalSyntheticLambda0);
    }

    public final Init getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.init;
    }

    public final Events getLoopback() {
        return this.loopback;
    }

    public final Events getValue(Object obj, KProperty kProperty) {
        return this;
    }

    public final void setLoopback(Events events) {
        if (events != null) {
            if (this.deferred.isInitialized()) {
                Path$$ExternalSyntheticBUOutline0.m$1("EventsLoop.loopback has already been set.");
            } else {
                this.deferred.setValue(events);
                this.loopback = events;
            }
        }
    }

    public final void setValue(Object obj, KProperty kProperty, Events events) {
        setLoopback(events);
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(EventsLoop.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
