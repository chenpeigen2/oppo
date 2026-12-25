package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.vector.PathNode;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.zoom.ui.tips.TipsManager;
import java.util.ArrayList;
import okio.internal.ByteString$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PathNodeKt {
    public static final void addPathNodes(char c, ArrayList<PathNode> arrayList, float[] fArr, int i) {
        int i2 = 2;
        int i3 = 0;
        switch (c) {
            case 'A':
                int i4 = i - 7;
                for (int i5 = 0; i5 <= i4; i5 += 7) {
                    arrayList.add(new PathNode.ArcTo(fArr[i5], fArr[i5 + 1], fArr[i5 + 2], Float.compare(fArr[i5 + 3], 0.0f) != 0, Float.compare(fArr[i5 + 4], 0.0f) != 0, fArr[i5 + 5], fArr[i5 + 6]));
                }
                break;
            case 'C':
                int i6 = i - 6;
                while (i3 <= i6) {
                    arrayList.add(new PathNode.CurveTo(fArr[i3], fArr[i3 + 1], fArr[i3 + 2], fArr[i3 + 3], fArr[i3 + 4], fArr[i3 + 5]));
                    i3 += 6;
                }
                break;
            case 'H':
                int i7 = i - 1;
                while (i3 <= i7) {
                    arrayList.add(new PathNode.HorizontalTo(fArr[i3]));
                    i3++;
                }
                break;
            case 'L':
                int i8 = i - 2;
                while (i3 <= i8) {
                    arrayList.add(new PathNode.LineTo(fArr[i3], fArr[i3 + 1]));
                    i3 += 2;
                }
                break;
            case 'M':
                int i9 = i - 2;
                if (i9 >= 0) {
                    arrayList.add(new PathNode.MoveTo(fArr[0], fArr[1]));
                    while (i2 <= i9) {
                        arrayList.add(new PathNode.LineTo(fArr[i2], fArr[i2 + 1]));
                        i2 += 2;
                    }
                    break;
                }
                break;
            case 'Q':
                int i10 = i - 4;
                while (i3 <= i10) {
                    arrayList.add(new PathNode.QuadTo(fArr[i3], fArr[i3 + 1], fArr[i3 + 2], fArr[i3 + 3]));
                    i3 += 4;
                }
                break;
            case 'S':
                int i11 = i - 4;
                while (i3 <= i11) {
                    arrayList.add(new PathNode.ReflectiveCurveTo(fArr[i3], fArr[i3 + 1], fArr[i3 + 2], fArr[i3 + 3]));
                    i3 += 4;
                }
                break;
            case 'T':
                int i12 = i - 2;
                while (i3 <= i12) {
                    arrayList.add(new PathNode.ReflectiveQuadTo(fArr[i3], fArr[i3 + 1]));
                    i3 += 2;
                }
                break;
            case 'V':
                int i13 = i - 1;
                while (i3 <= i13) {
                    arrayList.add(new PathNode.VerticalTo(fArr[i3]));
                    i3++;
                }
                break;
            case 'Z':
            case AFConstants.ACTION_DEVICE_INTERNAL_CONNECT /* 122 */:
                arrayList.add(PathNode.Close.INSTANCE);
                break;
            case TipsManager.POSITION_CORRECTION_VALUE_97 /* 97 */:
                int i14 = i - 7;
                for (int i15 = 0; i15 <= i14; i15 += 7) {
                    arrayList.add(new PathNode.RelativeArcTo(fArr[i15], fArr[i15 + 1], fArr[i15 + 2], Float.compare(fArr[i15 + 3], 0.0f) != 0, Float.compare(fArr[i15 + 4], 0.0f) != 0, fArr[i15 + 5], fArr[i15 + 6]));
                }
                break;
            case AFConstants.RESULT_FILE_TRANSFER_SETUP_RSP /* 99 */:
                int i16 = i - 6;
                while (i3 <= i16) {
                    arrayList.add(new PathNode.RelativeCurveTo(fArr[i3], fArr[i3 + 1], fArr[i3 + 2], fArr[i3 + 3], fArr[i3 + 4], fArr[i3 + 5]));
                    i3 += 6;
                }
                break;
            case 'h':
                int i17 = i - 1;
                while (i3 <= i17) {
                    arrayList.add(new PathNode.RelativeHorizontalTo(fArr[i3]));
                    i3++;
                }
                break;
            case 'l':
                int i18 = i - 2;
                while (i3 <= i18) {
                    arrayList.add(new PathNode.RelativeLineTo(fArr[i3], fArr[i3 + 1]));
                    i3 += 2;
                }
                break;
            case AFConstants.ACTION_DEVICE_STATE_CHANGED /* 109 */:
                int i19 = i - 2;
                if (i19 >= 0) {
                    arrayList.add(new PathNode.RelativeMoveTo(fArr[0], fArr[1]));
                    while (i2 <= i19) {
                        arrayList.add(new PathNode.RelativeLineTo(fArr[i2], fArr[i2 + 1]));
                        i2 += 2;
                    }
                    break;
                }
                break;
            case AFConstants.ACTION_DEVICE_CONNECTION_FAILED /* 113 */:
                int i20 = i - 4;
                while (i3 <= i20) {
                    arrayList.add(new PathNode.RelativeQuadTo(fArr[i3], fArr[i3 + 1], fArr[i3 + 2], fArr[i3 + 3]));
                    i3 += 4;
                }
                break;
            case AFConstants.ACTION_DEVICE_DETACHED /* 115 */:
                int i21 = i - 4;
                while (i3 <= i21) {
                    arrayList.add(new PathNode.RelativeReflectiveCurveTo(fArr[i3], fArr[i3 + 1], fArr[i3 + 2], fArr[i3 + 3]));
                    i3 += 4;
                }
                break;
            case 't':
                int i22 = i - 2;
                while (i3 <= i22) {
                    arrayList.add(new PathNode.RelativeReflectiveQuadTo(fArr[i3], fArr[i3 + 1]));
                    i3 += 2;
                }
                break;
            case 'v':
                int i23 = i - 1;
                while (i3 <= i23) {
                    arrayList.add(new PathNode.RelativeVerticalTo(fArr[i3]));
                    i3++;
                }
                break;
            default:
                ByteString$$ExternalSyntheticBUOutline0.m(c, "Unknown command for: ");
                break;
        }
    }
}
