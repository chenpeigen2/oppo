package androidx.media3.session;

import android.os.SystemClock;
import androidx.core.util.Preconditions;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.Tracks;
import androidx.media3.session.PlayerInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MediaUtils {
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int calculateBufferedPercentage(long r16, long r18) {
        /*
            r0 = r16
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            if (r4 == 0) goto L7f
            int r2 = (r18 > r2 ? 1 : (r18 == r2 ? 0 : -1))
            if (r2 != 0) goto L12
            goto L7f
        L12:
            r2 = 0
            int r4 = (r18 > r2 ? 1 : (r18 == r2 ? 0 : -1))
            r6 = 100
            if (r4 != 0) goto L1b
            return r6
        L1b:
            java.lang.String r4 = androidx.media3.common.util.Util.DEVICE_DEBUG_INFO
            int r4 = java.lang.Long.numberOfLeadingZeros(r0)
            long r7 = ~r0
            int r7 = java.lang.Long.numberOfLeadingZeros(r7)
            int r7 = r7 + r4
            r8 = 100
            int r4 = java.lang.Long.numberOfLeadingZeros(r8)
            int r4 = r4 + r7
            r10 = -101(0xffffffffffffff9b, double:NaN)
            int r7 = java.lang.Long.numberOfLeadingZeros(r10)
            int r7 = r7 + r4
            r4 = 65
            r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r7 <= r4) goto L41
            long r2 = r0 * r8
            goto L61
        L41:
            long r12 = r0 ^ r8
            r4 = 63
            long r12 = r12 >>> r4
            long r12 = r12 + r10
            r4 = 64
            if (r7 >= r4) goto L4d
            r4 = 1
            goto L4e
        L4d:
            r4 = r5
        L4e:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L53
            goto L5e
        L53:
            long r3 = r0 * r8
            if (r2 == 0) goto L60
            long r14 = r3 / r0
            int r2 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r2 != 0) goto L5e
            goto L60
        L5e:
            r2 = r12
            goto L61
        L60:
            r2 = r3
        L61:
            int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r4 == 0) goto L6e
            r10 = -9223372036854775808
            int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r4 == 0) goto L6e
            long r2 = r2 / r18
            goto L72
        L6e:
            long r2 = r18 / r8
            long r2 = r0 / r2
        L72:
            int r0 = com.google.common.primitives.Ints.saturatedCast(r2)
            int r0 = java.lang.Math.min(r0, r6)
            int r0 = java.lang.Math.max(r5, r0)
            return r0
        L7f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.session.MediaUtils.calculateBufferedPercentage(long, long):int");
    }

    public static long getUpdatedCurrentPositionMs(PlayerInfo playerInfo, long j, long j2, long j3) {
        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
        SessionPositionInfo sessionPositionInfo2 = playerInfo.sessionPositionInfo;
        boolean z = sessionPositionInfo.equals(SessionPositionInfo.DEFAULT) || j2 < sessionPositionInfo2.eventTimeMs;
        if (playerInfo.isPlaying) {
            if (z || j == -9223372036854775807L) {
                if (j3 == -9223372036854775807L) {
                    j3 = SystemClock.elapsedRealtime() - sessionPositionInfo2.eventTimeMs;
                }
                long j4 = sessionPositionInfo2.positionInfo.positionMs + ((long) (j3 * playerInfo.playbackParameters.speed));
                long j5 = sessionPositionInfo2.durationMs;
                return j5 != -9223372036854775807L ? Math.min(j4, j5) : j4;
            }
        } else if (z || j == -9223372036854775807L) {
            return sessionPositionInfo2.positionInfo.positionMs;
        }
        return j;
    }

    public static PlayerInfo mergePlayerInfo(PlayerInfo playerInfo, PlayerInfo playerInfo2, PlayerInfo.BundlingExclusions bundlingExclusions, Player.Commands commands, boolean z, SessionToken sessionToken) {
        PlayerInfo playerInfoBuild;
        if (bundlingExclusions.isTimelineExcluded && commands.contains(17)) {
            Timeline timeline = playerInfo.timeline;
            Preconditions.checkState("Invalid PlayerInfo update, old index: " + playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex + " (count=" + timeline.getWindowCount() + "), new index = " + playerInfo2.sessionPositionInfo.positionInfo.mediaItemIndex + ", sent from " + sessionToken.getPackageName() + ", interface version=" + sessionToken.getInterfaceVersion(), timeline.isEmpty() || playerInfo2.sessionPositionInfo.positionInfo.mediaItemIndex < timeline.getWindowCount());
            playerInfoBuild = new PlayerInfo.Builder(playerInfo2).setTimeline(timeline).build();
        } else {
            playerInfoBuild = playerInfo2;
        }
        if (bundlingExclusions.areCurrentTracksExcluded && commands.contains(30)) {
            Tracks tracks = playerInfo.currentTracks;
            playerInfoBuild.getClass();
            playerInfoBuild = new PlayerInfo.Builder(playerInfoBuild).setCurrentTracks(tracks).build();
        }
        if (!z || playerInfo2.volume != 0.0f) {
            return playerInfoBuild;
        }
        float f = playerInfo.unmuteVolume;
        playerInfoBuild.getClass();
        return new PlayerInfo.Builder(playerInfoBuild).setUnmuteVolume(f).build();
    }
}
