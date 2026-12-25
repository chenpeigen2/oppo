package com.android.systemui.kairos;

import androidx.fragment.app.Fragment$$ExternalSyntheticBUOutline0;
import com.android.systemui.kairos.internal.CompletableLazy;
import com.android.systemui.kairos.internal.IncrementalImpl;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitScope;
import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IncrementalLoop extends Incremental {
    private final CompletableLazy deferred;
    private final Init init;
    private Incremental loopback;
    private final NameData nameData;

    public static IncrementalImpl $r8$lambda$pIxkJ6BV2VgCGwgY2e3ZBB5psGA(IncrementalLoop incrementalLoop, InitScope initScope) {
        return (IncrementalImpl) ((Incremental) incrementalLoop.deferred.getValue()).getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect(initScope);
    }

    public IncrementalLoop(String str) {
        NameData nameData = (str == null || (nameData = TaggingKt.toNameData(TaggingKt.nameTag(str), "IncrementalLoop")) == null) ? NameTaggingDisabled.INSTANCE : nameData;
        this.nameData = nameData;
        TaggingKt.forceInit(nameData);
        this.deferred = new CompletableLazy(str, 1);
        IncrementalLoop$$ExternalSyntheticLambda0 incrementalLoop$$ExternalSyntheticLambda0 = new IncrementalLoop$$ExternalSyntheticLambda0();
        incrementalLoop$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.init = new Init(nameData, incrementalLoop$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.kairos.Incremental, com.android.systemui.kairos.State
    public Init getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.init;
    }

    public final Incremental getLoopback() {
        return this.loopback;
    }

    public final NameData getNameData$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.nameData;
    }

    public final Incremental getValue(Object obj, KProperty kProperty) {
        return this;
    }

    public final void setLoopback(Incremental incremental) {
        if (incremental != null) {
            if (this.deferred.isInitialized()) {
                Fragment$$ExternalSyntheticBUOutline0.m$1("IncrementalLoop(", this.nameData, ").loopback has already been set.");
            } else {
                this.deferred.setValue(incremental);
                this.loopback = incremental;
            }
        }
    }

    public final void setValue(Object obj, KProperty kProperty, Incremental incremental) {
        setLoopback(incremental);
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(IncrementalLoop.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }
}
