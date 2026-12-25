package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.PathIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface Path {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* renamed from: combine-xh6zSI8, reason: not valid java name */
        public final Path m3115combinexh6zSI8(int i, Path path, Path path2) {
            Path Path = AndroidPath_androidKt.Path();
            if (Path.mo2925opN5in7k0(path, path2, i)) {
                return Path;
            }
            Path$$ExternalSyntheticBUOutline0.m("Path.combine() failed.  This may be due an invalid path; in particular, check for NaN values.");
            return null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Direction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Direction[] $VALUES;
        public static final Direction Clockwise;
        public static final Direction CounterClockwise;

        static {
            Direction direction = new Direction("CounterClockwise", 0);
            CounterClockwise = direction;
            Direction direction2 = new Direction("Clockwise", 1);
            Clockwise = direction2;
            Direction[] directionArr = {direction, direction2};
            $VALUES = directionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(directionArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }
    }

    void addArc(Rect rect, float f, float f2);

    void addArcRad(Rect rect, float f, float f2);

    void addOval(Rect rect, Direction direction);

    /* renamed from: addPath-Uv8p0NA */
    void mo2923addPathUv8p0NA(Path path, long j);

    void addRect(Rect rect, Direction direction);

    void addRoundRect(RoundRect roundRect, Direction direction);

    default Path and(Path path) {
        Path Path = AndroidPath_androidKt.Path();
        Path.mo2925opN5in7k0(this, path, PathOperation.Companion.m3122getIntersectb3I0S0c());
        return Path;
    }

    void arcTo(Rect rect, float f, float f2, boolean z);

    default void arcToRad(Rect rect, float f, float f2, boolean z) {
        arcTo(rect, f * 57.29578f, f2 * 57.29578f, z);
    }

    Rect getBounds();

    /* renamed from: getFillType-Rg-k1Os */
    int mo2924getFillTypeRgk1Os();

    default PathIterator iterator() {
        return AndroidPathIterator_androidKt.PathIterator(this, PathIterator.ConicEvaluation.AsQuadratics, 0.25f);
    }

    default Path minus(Path path) {
        Path Path = AndroidPath_androidKt.Path();
        Path.mo2925opN5in7k0(this, path, PathOperation.Companion.m3121getDifferenceb3I0S0c());
        return Path;
    }

    /* renamed from: op-N5in7k0 */
    boolean mo2925opN5in7k0(Path path, Path path2, int i);

    default Path or(Path path) {
        return plus(path);
    }

    default Path plus(Path path) {
        Path Path = AndroidPath_androidKt.Path();
        Path.mo2925opN5in7k0(this, path, PathOperation.Companion.m3124getUnionb3I0S0c());
        return Path;
    }

    /* renamed from: setFillType-oQ8Xj4U */
    void mo2926setFillTypeoQ8Xj4U(int i);

    /* renamed from: transform-58bKbWc */
    default void mo2927transform58bKbWc(float[] fArr) {
    }

    default Path xor(Path path) {
        Path Path = AndroidPath_androidKt.Path();
        Path.mo2925opN5in7k0(this, path, PathOperation.Companion.m3125getXorb3I0S0c());
        return Path;
    }

    default PathIterator iterator(PathIterator.ConicEvaluation conicEvaluation, float f) {
        return AndroidPathIterator_androidKt.PathIterator(this, conicEvaluation, f);
    }
}
