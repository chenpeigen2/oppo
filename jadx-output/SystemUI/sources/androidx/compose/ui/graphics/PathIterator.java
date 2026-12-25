package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.PathSegment;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PathIterator extends Iterator, KMappedMarker {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConicEvaluation {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ConicEvaluation[] $VALUES;
        public static final ConicEvaluation AsQuadratics;

        static {
            ConicEvaluation conicEvaluation = new ConicEvaluation("AsConic", 0);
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

    ConicEvaluation getConicEvaluation();

    Path getPath();

    float getTolerance();

    @Override // java.util.Iterator
    boolean hasNext();

    PathSegment.Type next(float[] fArr, int i);

    @Override // java.util.Iterator
    PathSegment next();
}
