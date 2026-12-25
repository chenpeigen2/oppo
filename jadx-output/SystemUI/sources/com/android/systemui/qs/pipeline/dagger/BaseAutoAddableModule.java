package com.android.systemui.qs.pipeline.dagger;

import android.content.res.Resources;
import com.android.systemui.qs.pipeline.domain.autoaddable.A11yShortcutAutoAddable;
import com.android.systemui.qs.pipeline.domain.autoaddable.A11yShortcutAutoAddableList;
import com.android.systemui.qs.pipeline.domain.autoaddable.AutoAddableSetting;
import com.android.systemui.qs.pipeline.domain.autoaddable.AutoAddableSettingList;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface BaseAutoAddableModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final Set<AutoAddable> providesA11yShortcutAutoAddable(A11yShortcutAutoAddable.Factory factory) {
            return A11yShortcutAutoAddableList.INSTANCE.getA11yShortcutAutoAddables(factory);
        }

        public final Set<AutoAddable> providesAutoAddableSetting(Resources resources, AutoAddableSetting.Factory factory) {
            return CollectionsKt___CollectionsKt.toSet(AutoAddableSettingList.INSTANCE.parseSettingsResource(resources, factory));
        }
    }
}
