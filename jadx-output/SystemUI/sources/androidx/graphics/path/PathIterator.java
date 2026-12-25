package androidx.graphics.path;

import android.graphics.Path;
import androidx.graphics.path.PathSegment;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PathIterator implements Iterator, KMappedMarker {
    private final ConicEvaluation conicEvaluation;
    private final PathIteratorImpl implementation;
    private final Path path;
    public final float tolerance;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConicEvaluation {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ConicEvaluation[] $VALUES;
        public static final ConicEvaluation AsConic;
        public static final ConicEvaluation AsQuadratics;

        static {
            ConicEvaluation conicEvaluation = new ConicEvaluation("AsConic", 0);
            AsConic = conicEvaluation;
            ConicEvaluation conicEvaluation2 = new ConicEvaluation("AsQuadratics", 1);
            AsQuadratics = conicEvaluation2;
            ConicEvaluation[] conicEvaluationArr = {conicEvaluation, conicEvaluation2};
            $VALUES = conicEvaluationArr;
            $ENTRIES = EnumEntriesKt.enumEntries(conicEvaluationArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ConicEvaluation valueOf(String str) {
            return (ConicEvaluation) Enum.valueOf(ConicEvaluation.class, str);
        }

        public static ConicEvaluation[] values() {
            return (ConicEvaluation[]) $VALUES.clone();
        }
    }

    public PathIterator(Path path, ConicEvaluation conicEvaluation, float f) {
        this.path = path;
        this.conicEvaluation = conicEvaluation;
        this.tolerance = f;
        this.implementation = new PathIteratorApi34Impl(path, conicEvaluation, f);
    }

    public final ConicEvaluation getConicEvaluation() {
        return this.conicEvaluation;
    }

    public final Path getPath() {
        return this.path;
    }

    public final float getTolerance() {
        return this.tolerance;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.implementation.hasNext();
    }

    public final PathSegment.Type next(float[] fArr, int i) {
        return this.implementation.next(fArr, i);
    }

    public final PathSegment.Type peek() {
        return this.implementation.peek();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final PathSegment.Type next(float[] fArr) {
        return next(fArr, 0);
    }

    @Override // java.util.Iterator
    public PathSegment next() {
        return this.implementation.next();
    }
}
