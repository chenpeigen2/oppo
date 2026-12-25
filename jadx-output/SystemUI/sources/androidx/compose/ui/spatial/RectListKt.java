package androidx.compose.ui.spatial;

import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class RectListKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long TombStone = (Math.min(0, Transitions.TRANSIT_MOVE_LETTERBOX_REACHABILITY) << 50) | 1125899906842623L;

    public static final int distanceScoreAlongAxis(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i - i2;
        return (((Math.max(i4, i6) + (i3 - i4)) - Math.min(i3, i5)) + 1) * (i7 + 1);
    }

    public static final long getEverythingButLastChildOffset() {
        return -1151795604700004353L;
    }

    public static final long getEverythingButParentId() {
        return -1125899873288193L;
    }

    public static final long getTombStone() {
        return TombStone;
    }
}
