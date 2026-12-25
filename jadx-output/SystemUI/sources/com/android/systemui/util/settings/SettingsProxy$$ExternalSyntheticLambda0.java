package com.android.systemui.util.settings;

import android.database.ContentObserver;
import com.android.systemui.util.settings.SettingsProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class SettingsProxy$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SettingsProxy f$0;
    public /* synthetic */ ContentObserver f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SettingsProxy settingsProxy = this.f$0;
        ContentObserver contentObserver = this.f$1;
        SettingsProxy.Companion companion = SettingsProxy.Companion;
        settingsProxy.unregisterContentObserverSync(contentObserver);
        return Unit.INSTANCE;
    }
}
