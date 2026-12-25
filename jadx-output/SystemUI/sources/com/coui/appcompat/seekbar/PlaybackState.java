package com.coui.appcompat.seekbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PlaybackState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlaybackState[] $VALUES;
    public static final PlaybackState IDLE;
    public static final PlaybackState LOADING_BUFFERING;
    public static final PlaybackState LOADING_INITIAL;
    public static final PlaybackState PAUSED;
    public static final PlaybackState PLAYING;

    static {
        PlaybackState playbackState = new PlaybackState("IDLE", 0);
        IDLE = playbackState;
        PlaybackState playbackState2 = new PlaybackState("LOADING_INITIAL", 1);
        LOADING_INITIAL = playbackState2;
        PlaybackState playbackState3 = new PlaybackState("PLAYING", 2);
        PLAYING = playbackState3;
        PlaybackState playbackState4 = new PlaybackState("PAUSED", 3);
        PAUSED = playbackState4;
        PlaybackState playbackState5 = new PlaybackState("LOADING_BUFFERING", 4);
        LOADING_BUFFERING = playbackState5;
        PlaybackState[] playbackStateArr = {playbackState, playbackState2, playbackState3, playbackState4, playbackState5};
        $VALUES = playbackStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playbackStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PlaybackState valueOf(String str) {
        return (PlaybackState) Enum.valueOf(PlaybackState.class, str);
    }

    public static PlaybackState[] values() {
        return (PlaybackState[]) $VALUES.clone();
    }
}
