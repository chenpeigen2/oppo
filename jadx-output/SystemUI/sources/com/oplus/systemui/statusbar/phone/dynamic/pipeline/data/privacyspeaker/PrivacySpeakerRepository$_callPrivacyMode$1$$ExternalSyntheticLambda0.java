package com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.privacyspeaker;

import com.android.systemui.util.settings.GlobalSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PrivacySpeakerRepository$_callPrivacyMode$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ GlobalSettings f$0;
    public /* synthetic */ PrivacySpeakerRepository$_callPrivacyMode$1$observer$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.unregisterContentObserverSync(this.f$1);
        return Unit.INSTANCE;
    }
}
