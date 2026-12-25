package androidx.compose.ui.graphics;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PathSegment {
    private final float[] points;
    private final Type type;
    public final float weight;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type Close;
        public static final Type Conic;
        public static final Type Cubic;
        public static final Type Done;
        public static final Type Line;
        public static final Type Move;
        public static final Type Quadratic;

        static {
            Type type = new Type("Move", 0);
            Move = type;
            Type type2 = new Type("Line", 1);
            Line = type2;
            Type type3 = new Type("Quadratic", 2);
            Quadratic = type3;
            Type type4 = new Type("Conic", 3);
            Conic = type4;
            Type type5 = new Type("Cubic", 4);
            Cubic = type5;
            Type type6 = new Type("Close", 5);
            Close = type6;
            Type type7 = new Type("Done", 6);
            Done = type7;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public PathSegment(Type type, float[] fArr, float f) {
        this.type = type;
        this.points = fArr;
        this.weight = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && PathSegment.class == obj.getClass()) {
            PathSegment pathSegment = (PathSegment) obj;
            if (this.type == pathSegment.type && Arrays.equals(this.points, pathSegment.points) && this.weight == pathSegment.weight) {
                return true;
            }
        }
        return false;
    }

    public final float[] getPoints() {
        return this.points;
    }

    public final Type getType() {
        return this.type;
    }

    public final float getWeight() {
        return this.weight;
    }

    public final int hashCode() {
        return Float.hashCode(this.weight) + DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.points, this.type.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PathSegment(type=");
        sb.append(this.type);
        sb.append(", points=");
        PathSegment$$ExternalSyntheticOutline0.m(this.points, sb, ", weight=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.weight, ')');
    }
}
