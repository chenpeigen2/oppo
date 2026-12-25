package com.oplus.systemui.shade;

import android.view.View;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationPanelNsslScaleAnimationManager {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final NotificationPanelNsslScaleAnimationManager create(Config config) {
            return new NotificationPanelNsslScaleAnimationManagerImpl(config);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Config {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Config[] $VALUES;
        public static final Config BB_PLUS_ALPHA_SCALE;
        public static final Config LEGACY_SCALE_ONLY;

        static {
            Config config = new Config("LEGACY_SCALE_ONLY", 0);
            LEGACY_SCALE_ONLY = config;
            Config config2 = new Config("BB_PLUS_ALPHA_SCALE", 1);
            BB_PLUS_ALPHA_SCALE = config2;
            Config[] configArr = {config, config2};
            $VALUES = configArr;
            $ENTRIES = EnumEntriesKt.enumEntries(configArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Config valueOf(String str) {
            return (Config) Enum.valueOf(Config.class, str);
        }

        public static Config[] values() {
            return (Config[]) $VALUES.clone();
        }
    }

    void cancelViewAnimation(View view, String str);

    void hide(View view, boolean z, Function1 function1, Function1 function12, Function1 function13);

    boolean isAnimationRunning(View view);

    void show(View view, boolean z, Function1 function1, Function1 function12, Function1 function13);
}
