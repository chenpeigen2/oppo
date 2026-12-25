package com.coui.animatekit.core.dsl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PlayMode {
    public static final /* synthetic */ PlayMode[] $VALUES;
    public static final PlayMode PARALLEL;
    public static final PlayMode SEQUENTIAL;

    static {
        PlayMode playMode = new PlayMode("PARALLEL", 0);
        PARALLEL = playMode;
        PlayMode playMode2 = new PlayMode("SEQUENTIAL", 1);
        SEQUENTIAL = playMode2;
        $VALUES = new PlayMode[]{playMode, playMode2};
    }

    public static PlayMode valueOf(String str) {
        return (PlayMode) Enum.valueOf(PlayMode.class, str);
    }

    public static PlayMode[] values() {
        return (PlayMode[]) $VALUES.clone();
    }
}
