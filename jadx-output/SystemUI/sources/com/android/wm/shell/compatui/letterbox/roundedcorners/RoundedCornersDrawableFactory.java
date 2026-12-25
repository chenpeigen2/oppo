package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface RoundedCornersDrawableFactory<T extends Drawable> {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Position {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Position[] $VALUES;
        public static final Position TOP_LEFT = new Position("TOP_LEFT", 0);
        public static final Position TOP_RIGHT = new Position("TOP_RIGHT", 1);
        public static final Position BOTTOM_RIGHT = new Position("BOTTOM_RIGHT", 2);
        public static final Position BOTTOM_LEFT = new Position("BOTTOM_LEFT", 3);

        private static final /* synthetic */ Position[] $values() {
            return new Position[]{TOP_LEFT, TOP_RIGHT, BOTTOM_RIGHT, BOTTOM_LEFT};
        }

        static {
            Position[] positionArr$values = $values();
            $VALUES = positionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(positionArr$values);
        }

        private Position(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Position valueOf(String str) {
            return (Position) Enum.valueOf(Position.class, str);
        }

        public static Position[] values() {
            return (Position[]) $VALUES.clone();
        }
    }

    static /* synthetic */ Drawable getRoundedCornerDrawable$default(RoundedCornersDrawableFactory roundedCornersDrawableFactory, Color color, Position position, float f, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: getRoundedCornerDrawable");
            return null;
        }
        if ((i & 4) != 0) {
            f = 0.0f;
        }
        return roundedCornersDrawableFactory.getRoundedCornerDrawable(color, position, f);
    }

    T getRoundedCornerDrawable(Color color, Position position, float f);
}
