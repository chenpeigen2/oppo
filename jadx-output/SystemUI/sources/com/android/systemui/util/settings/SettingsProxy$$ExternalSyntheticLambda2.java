package com.android.systemui.util.settings;

import android.database.ContentObserver;
import android.net.Uri;
import com.android.systemui.util.settings.SettingsProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SettingsProxy$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SettingsProxy f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ ContentObserver f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                SettingsProxy settingsProxy = this.f$0;
                String str = (String) this.f$1;
                ContentObserver contentObserver = this.f$2;
                SettingsProxy.Companion companion = SettingsProxy.Companion;
                settingsProxy.registerContentObserverSync(settingsProxy.getUriFor(str), contentObserver);
                break;
            default:
                SettingsProxy settingsProxy2 = this.f$0;
                Uri uri = (Uri) this.f$1;
                ContentObserver contentObserver2 = this.f$2;
                SettingsProxy.Companion companion2 = SettingsProxy.Companion;
                settingsProxy2.registerContentObserverSync(uri, contentObserver2);
                break;
        }
        return Unit.INSTANCE;
    }
}
