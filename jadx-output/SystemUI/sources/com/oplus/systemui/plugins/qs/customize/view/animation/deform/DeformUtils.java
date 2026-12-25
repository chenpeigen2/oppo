package com.oplus.systemui.plugins.qs.customize.view.animation.deform;

import android.util.Size;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.model.SpanSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DeformUtils {
    public static final DeformUtils INSTANCE = new DeformUtils();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Direction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Direction[] $VALUES;
        public static final Direction DOWN;
        public static final Direction LEFT;
        public static final Direction LEFT_DOWN;
        public static final Direction LEFT_UP;
        public static final Direction RIGHT;
        public static final Direction RIGHT_DOWN;
        public static final Direction RIGHT_UP;
        public static final Direction UP;

        static {
            Direction direction = new Direction("RIGHT", 0);
            RIGHT = direction;
            Direction direction2 = new Direction("RIGHT_UP", 1);
            RIGHT_UP = direction2;
            Direction direction3 = new Direction("UP", 2);
            UP = direction3;
            Direction direction4 = new Direction("LEFT_UP", 3);
            LEFT_UP = direction4;
            Direction direction5 = new Direction("LEFT", 4);
            LEFT = direction5;
            Direction direction6 = new Direction("LEFT_DOWN", 5);
            LEFT_DOWN = direction6;
            Direction direction7 = new Direction("DOWN", 6);
            DOWN = direction7;
            Direction direction8 = new Direction("RIGHT_DOWN", 7);
            RIGHT_DOWN = direction8;
            Direction[] directionArr = {direction, direction2, direction3, direction4, direction5, direction6, direction7, direction8};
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

    public static final Direction calculateDirection(float f, float f2) {
        float fAtan2 = (float) Math.atan2(f2, f);
        double d = fAtan2 < 0.0f ? fAtan2 + 6.283185307179586d : fAtan2;
        return d <= 0.39269908169872414d ? Direction.RIGHT : d <= 1.1780972450961724d ? Direction.RIGHT_UP : d <= 1.9634954084936207d ? Direction.UP : d <= 2.748893571891069d ? Direction.LEFT_UP : d <= 3.5342917352885173d ? Direction.LEFT : d <= 4.319689898685965d ? Direction.LEFT_DOWN : d <= 5.105088062083414d ? Direction.DOWN : d <= 5.890486225480862d ? Direction.RIGHT_DOWN : Direction.RIGHT;
    }

    public static final float computeProgress(int i, int i2, int i3) {
        if ((i == 0 && i2 == 0) || i < 0 || i2 < 0) {
            return -1.0f;
        }
        if (i != i2) {
            return (i3 - i) / (i2 - i);
        }
        float f = i == i3 ? 0.0f : (i3 - i) / i;
        return f > 0.0f ? f + 1.0f : f;
    }

    public static final Pair<SpanSize, Size> locatedSpanSize(int i, int i2, List<Pair<SpanSize, Size>> list) {
        Object next;
        Object next2;
        Object next3 = null;
        if (i < 0 || i2 < 0) {
            Path$$ExternalSyntheticBUOutline0.m(TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "locatedSpanSize has illegal params: ", ", "));
            return null;
        }
        if (list.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m("locatedSpanSize allSelectable is empty");
            return null;
        }
        List<Pair<SpanSize, Size>> list2 = list;
        Iterator<T> it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Pair pair = (Pair) next;
            if (((Size) pair.getSecond()).getWidth() >= i && ((Size) pair.getSecond()).getHeight() >= i2) {
                break;
            }
        }
        Pair<SpanSize, Size> pair2 = (Pair) next;
        if (pair2 != null) {
            return pair2;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((Size) ((Pair) obj).getSecond()).getWidth() >= i) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                int rowSpan = ((SpanSize) ((Pair) next2).getFirst()).getRowSpan();
                do {
                    Object next4 = it2.next();
                    int rowSpan2 = ((SpanSize) ((Pair) next4).getFirst()).getRowSpan();
                    if (rowSpan < rowSpan2) {
                        next2 = next4;
                        rowSpan = rowSpan2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next2 = null;
        }
        Pair<SpanSize, Size> pair3 = (Pair) next2;
        if (pair3 != null) {
            return pair3;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (((Size) ((Pair) obj2).getSecond()).getHeight() >= i2) {
                arrayList2.add(obj2);
            }
        }
        Iterator it3 = arrayList2.iterator();
        if (it3.hasNext()) {
            next3 = it3.next();
            if (it3.hasNext()) {
                int colSpan = ((SpanSize) ((Pair) next3).getFirst()).getColSpan();
                do {
                    Object next5 = it3.next();
                    int colSpan2 = ((SpanSize) ((Pair) next5).getFirst()).getColSpan();
                    if (colSpan < colSpan2) {
                        next3 = next5;
                        colSpan = colSpan2;
                    }
                } while (it3.hasNext());
            }
        }
        Pair<SpanSize, Size> pair4 = (Pair) next3;
        return pair4 == null ? (Pair) CollectionsKt___CollectionsKt.last((List) list) : pair4;
    }
}
