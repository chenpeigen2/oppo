package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.SwipeDirection;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SwipeDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwipeDirection[] $VALUES;
    public static final SwipeDirection Down;
    public static final SwipeDirection End;
    public static final SwipeDirection Left;
    public static final SwipeDirection Right;
    public static final SwipeDirection Start;
    public static final SwipeDirection Up;
    private final Function1 resolve;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Resolved {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Resolved[] $VALUES;
        public static final Resolved Down;
        public static final Resolved Left;
        public static final Resolved Right;
        public static final Resolved Up;
        private final Orientation orientation;

        static {
            Orientation orientation = Orientation.Vertical;
            Resolved resolved = new Resolved("Up", 0, orientation);
            Up = resolved;
            Resolved resolved2 = new Resolved("Down", 1, orientation);
            Down = resolved2;
            Orientation orientation2 = Orientation.Horizontal;
            Resolved resolved3 = new Resolved("Left", 2, orientation2);
            Left = resolved3;
            Resolved resolved4 = new Resolved("Right", 3, orientation2);
            Right = resolved4;
            Resolved[] resolvedArr = {resolved, resolved2, resolved3, resolved4};
            $VALUES = resolvedArr;
            $ENTRIES = EnumEntriesKt.enumEntries(resolvedArr);
        }

        public Resolved(String str, int i, Orientation orientation) {
            this.orientation = orientation;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Resolved valueOf(String str) {
            return (Resolved) Enum.valueOf(Resolved.class, str);
        }

        public static Resolved[] values() {
            return (Resolved[]) $VALUES.clone();
        }

        public final Orientation getOrientation() {
            return this.orientation;
        }
    }

    static {
        final int i = 0;
        SwipeDirection swipeDirection = new SwipeDirection("Up", 0, new Function1() { // from class: com.android.compose.animation.scene.SwipeDirection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LayoutDirection layoutDirection = (LayoutDirection) obj;
                switch (i) {
                    case 0:
                        SwipeDirection swipeDirection2 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Up;
                    case 1:
                        SwipeDirection swipeDirection3 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Down;
                    case 2:
                        SwipeDirection swipeDirection4 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Left;
                    case 3:
                        SwipeDirection swipeDirection5 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Right;
                    case 4:
                        SwipeDirection swipeDirection6 = SwipeDirection.Up;
                        return layoutDirection == LayoutDirection.Ltr ? SwipeDirection.Resolved.Left : SwipeDirection.Resolved.Right;
                    default:
                        SwipeDirection swipeDirection7 = SwipeDirection.Up;
                        return layoutDirection == LayoutDirection.Ltr ? SwipeDirection.Resolved.Right : SwipeDirection.Resolved.Left;
                }
            }
        });
        Up = swipeDirection;
        final int i2 = 1;
        SwipeDirection swipeDirection2 = new SwipeDirection("Down", 1, new Function1() { // from class: com.android.compose.animation.scene.SwipeDirection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LayoutDirection layoutDirection = (LayoutDirection) obj;
                switch (i2) {
                    case 0:
                        SwipeDirection swipeDirection22 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Up;
                    case 1:
                        SwipeDirection swipeDirection3 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Down;
                    case 2:
                        SwipeDirection swipeDirection4 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Left;
                    case 3:
                        SwipeDirection swipeDirection5 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Right;
                    case 4:
                        SwipeDirection swipeDirection6 = SwipeDirection.Up;
                        return layoutDirection == LayoutDirection.Ltr ? SwipeDirection.Resolved.Left : SwipeDirection.Resolved.Right;
                    default:
                        SwipeDirection swipeDirection7 = SwipeDirection.Up;
                        return layoutDirection == LayoutDirection.Ltr ? SwipeDirection.Resolved.Right : SwipeDirection.Resolved.Left;
                }
            }
        });
        Down = swipeDirection2;
        final int i3 = 2;
        SwipeDirection swipeDirection3 = new SwipeDirection("Left", 2, new Function1() { // from class: com.android.compose.animation.scene.SwipeDirection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LayoutDirection layoutDirection = (LayoutDirection) obj;
                switch (i3) {
                    case 0:
                        SwipeDirection swipeDirection22 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Up;
                    case 1:
                        SwipeDirection swipeDirection32 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Down;
                    case 2:
                        SwipeDirection swipeDirection4 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Left;
                    case 3:
                        SwipeDirection swipeDirection5 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Right;
                    case 4:
                        SwipeDirection swipeDirection6 = SwipeDirection.Up;
                        return layoutDirection == LayoutDirection.Ltr ? SwipeDirection.Resolved.Left : SwipeDirection.Resolved.Right;
                    default:
                        SwipeDirection swipeDirection7 = SwipeDirection.Up;
                        return layoutDirection == LayoutDirection.Ltr ? SwipeDirection.Resolved.Right : SwipeDirection.Resolved.Left;
                }
            }
        });
        Left = swipeDirection3;
        final int i4 = 3;
        SwipeDirection swipeDirection4 = new SwipeDirection("Right", 3, new Function1() { // from class: com.android.compose.animation.scene.SwipeDirection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LayoutDirection layoutDirection = (LayoutDirection) obj;
                switch (i4) {
                    case 0:
                        SwipeDirection swipeDirection22 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Up;
                    case 1:
                        SwipeDirection swipeDirection32 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Down;
                    case 2:
                        SwipeDirection swipeDirection42 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Left;
                    case 3:
                        SwipeDirection swipeDirection5 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Right;
                    case 4:
                        SwipeDirection swipeDirection6 = SwipeDirection.Up;
                        return layoutDirection == LayoutDirection.Ltr ? SwipeDirection.Resolved.Left : SwipeDirection.Resolved.Right;
                    default:
                        SwipeDirection swipeDirection7 = SwipeDirection.Up;
                        return layoutDirection == LayoutDirection.Ltr ? SwipeDirection.Resolved.Right : SwipeDirection.Resolved.Left;
                }
            }
        });
        Right = swipeDirection4;
        final int i5 = 4;
        SwipeDirection swipeDirection5 = new SwipeDirection("Start", 4, new Function1() { // from class: com.android.compose.animation.scene.SwipeDirection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LayoutDirection layoutDirection = (LayoutDirection) obj;
                switch (i5) {
                    case 0:
                        SwipeDirection swipeDirection22 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Up;
                    case 1:
                        SwipeDirection swipeDirection32 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Down;
                    case 2:
                        SwipeDirection swipeDirection42 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Left;
                    case 3:
                        SwipeDirection swipeDirection52 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Right;
                    case 4:
                        SwipeDirection swipeDirection6 = SwipeDirection.Up;
                        return layoutDirection == LayoutDirection.Ltr ? SwipeDirection.Resolved.Left : SwipeDirection.Resolved.Right;
                    default:
                        SwipeDirection swipeDirection7 = SwipeDirection.Up;
                        return layoutDirection == LayoutDirection.Ltr ? SwipeDirection.Resolved.Right : SwipeDirection.Resolved.Left;
                }
            }
        });
        Start = swipeDirection5;
        final int i6 = 5;
        SwipeDirection swipeDirection6 = new SwipeDirection("End", 5, new Function1() { // from class: com.android.compose.animation.scene.SwipeDirection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LayoutDirection layoutDirection = (LayoutDirection) obj;
                switch (i6) {
                    case 0:
                        SwipeDirection swipeDirection22 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Up;
                    case 1:
                        SwipeDirection swipeDirection32 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Down;
                    case 2:
                        SwipeDirection swipeDirection42 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Left;
                    case 3:
                        SwipeDirection swipeDirection52 = SwipeDirection.Up;
                        return SwipeDirection.Resolved.Right;
                    case 4:
                        SwipeDirection swipeDirection62 = SwipeDirection.Up;
                        return layoutDirection == LayoutDirection.Ltr ? SwipeDirection.Resolved.Left : SwipeDirection.Resolved.Right;
                    default:
                        SwipeDirection swipeDirection7 = SwipeDirection.Up;
                        return layoutDirection == LayoutDirection.Ltr ? SwipeDirection.Resolved.Right : SwipeDirection.Resolved.Left;
                }
            }
        });
        End = swipeDirection6;
        SwipeDirection[] swipeDirectionArr = {swipeDirection, swipeDirection2, swipeDirection3, swipeDirection4, swipeDirection5, swipeDirection6};
        $VALUES = swipeDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(swipeDirectionArr);
    }

    public SwipeDirection(String str, int i, Function1 function1) {
        this.resolve = function1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SwipeDirection valueOf(String str) {
        return (SwipeDirection) Enum.valueOf(SwipeDirection.class, str);
    }

    public static SwipeDirection[] values() {
        return (SwipeDirection[]) $VALUES.clone();
    }

    public final Function1 getResolve$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.resolve;
    }

    public final SwipeDirection reversed() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return Down;
        }
        if (iOrdinal == 1) {
            return Up;
        }
        if (iOrdinal == 2) {
            return Right;
        }
        if (iOrdinal == 3) {
            return Left;
        }
        if (iOrdinal == 4) {
            return End;
        }
        if (iOrdinal == 5) {
            return Start;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
