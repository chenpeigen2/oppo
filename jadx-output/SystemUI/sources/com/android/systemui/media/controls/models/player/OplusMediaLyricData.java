package com.android.systemui.media.controls.models.player;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusMediaLyricData {
    public static final Companion Companion = new Companion();
    public static final String LYRIC_INFO_KEY_ARTIST = "artist";
    public static final String LYRIC_INFO_KEY_LYRIC = "lyric";
    public static final String LYRIC_INFO_KEY_SONG_ID = "songId";
    public static final String LYRIC_INFO_KEY_SONG_NAME = "songName";
    public static final String METADATA_KEY_OPLUS_MEDIA_CONFIG = "oplus.media.config";
    public static final String METADATA_OPLUS_LYRIC_INFO_KEY = "lyricInfo";
    private String artist;
    public final int displayPolicy;
    public int lastIndex;
    public long lastPosition;
    private List<Pair<Long, String>> lines;
    private String oriLyric;
    private String song;
    private String songId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public /* synthetic */ OplusMediaLyricData(int i, int i2, String str, String str2) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (String) null);
    }

    public final boolean checkSongInfoChanged(OplusMediaLyricData oplusMediaLyricData) {
        if (this.songId != null) {
            return !Intrinsics.areEqual(r0, oplusMediaLyricData != null ? oplusMediaLyricData.songId : null);
        }
        if (Intrinsics.areEqual(this.song, oplusMediaLyricData != null ? oplusMediaLyricData.song : null)) {
            if (Intrinsics.areEqual(this.artist, oplusMediaLyricData != null ? oplusMediaLyricData.artist : null)) {
                return false;
            }
        }
        return true;
    }

    public final String component2() {
        return this.song;
    }

    public final String component3() {
        return this.artist;
    }

    public final String component4() {
        return this.songId;
    }

    public final OplusMediaLyricData copy(int i, String str, String str2, String str3) {
        return new OplusMediaLyricData(i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusMediaLyricData)) {
            return false;
        }
        OplusMediaLyricData oplusMediaLyricData = (OplusMediaLyricData) obj;
        return this.displayPolicy == oplusMediaLyricData.displayPolicy && Intrinsics.areEqual(this.song, oplusMediaLyricData.song) && Intrinsics.areEqual(this.artist, oplusMediaLyricData.artist) && Intrinsics.areEqual(this.songId, oplusMediaLyricData.songId);
    }

    public final String getArtist() {
        return this.artist;
    }

    public final String getCurrentLyric(long j) {
        String second;
        if (j < this.lastPosition) {
            this.lastPosition = 0L;
            this.lastIndex = 0;
        }
        int size = this.lines.size();
        Pair<Long, String> pair = null;
        for (int i = this.lastIndex; i < size && this.lines.get(i).getFirst().longValue() <= j; i++) {
            pair = this.lines.get(i);
            this.lastIndex = i;
        }
        this.lastPosition = j;
        if (this.lastIndex == 0) {
            return (pair == null || (second = pair.getSecond()) == null) ? getSongInfo() : second;
        }
        if (pair != null) {
            return pair.getSecond();
        }
        return null;
    }

    public final int getDisplayPolicy() {
        return this.displayPolicy;
    }

    public final List<Pair<Long, String>> getLines() {
        return this.lines;
    }

    public final String getOriLyric() {
        return this.oriLyric;
    }

    public final String getSong() {
        return this.song;
    }

    public final String getSongId() {
        return this.songId;
    }

    public final String getSongInfo() {
        return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(this.song, " - ", this.artist);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.displayPolicy) * 31;
        String str = this.song;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.artist;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.songId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isEnabled(int i) {
        return (this.lines.isEmpty() || (this.displayPolicy & i) == 0) ? false : true;
    }

    public final void setArtist(String str) {
        this.artist = str;
    }

    public final void setLines(List<Pair<Long, String>> list) {
        this.lines = list;
    }

    public final void setOriLyric(String str) {
        this.oriLyric = str;
        this.lines = LyricParser.INSTANCE.parse(str);
    }

    public final void setSong(String str) {
        this.song = str;
    }

    public final void setSongId(String str) {
        this.songId = str;
    }

    public String toString() {
        String str = this.song;
        String str2 = this.artist;
        String str3 = this.songId;
        List<Pair<Long, String>> list = this.lines;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("LyricData[song=", str, ", artist=", str2, ", songid=");
        sbM.append(str3);
        sbM.append(", lines=");
        sbM.append(list);
        sbM.append("]");
        return sbM.toString();
    }

    public final OplusMediaLyricData updateIfNeed(OplusMediaLyricData oplusMediaLyricData) {
        String str = this.songId;
        return ((str == null || Intrinsics.areEqual(str, oplusMediaLyricData.songId)) && Intrinsics.areEqual(this.song, oplusMediaLyricData.song) && Intrinsics.areEqual(this.artist, oplusMediaLyricData.artist) && getOriLyric() == null && oplusMediaLyricData.getOriLyric() != null) ? oplusMediaLyricData : this;
    }

    public OplusMediaLyricData(int i, String str, String str2, String str3) {
        this.displayPolicy = i;
        this.song = str;
        this.artist = str2;
        this.songId = str3;
        this.lines = CollectionsKt__CollectionsKt.emptyList();
    }
}
