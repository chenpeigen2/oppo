package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.VerticalAlignmentLine;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockIconAlignmentLines {
    private static final HorizontalAlignmentLine Bottom;
    public static final LockIconAlignmentLines INSTANCE = new LockIconAlignmentLines();
    private static final VerticalAlignmentLine Left;
    private static final VerticalAlignmentLine Right;
    private static final HorizontalAlignmentLine Top;

    static {
        final int i = 0;
        Left = new VerticalAlignmentLine(new Function2() { // from class: com.android.systemui.keyguard.ui.composable.elements.LockIconAlignmentLines$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int iMin;
                Integer num = (Integer) obj;
                switch (i) {
                    case 0:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 1:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 2:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    default:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                }
                return Integer.valueOf(iMin);
            }
        });
        final int i2 = 1;
        Top = new HorizontalAlignmentLine(new Function2() { // from class: com.android.systemui.keyguard.ui.composable.elements.LockIconAlignmentLines$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int iMin;
                Integer num = (Integer) obj;
                switch (i2) {
                    case 0:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 1:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 2:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    default:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                }
                return Integer.valueOf(iMin);
            }
        });
        final int i3 = 2;
        Right = new VerticalAlignmentLine(new Function2() { // from class: com.android.systemui.keyguard.ui.composable.elements.LockIconAlignmentLines$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int iMin;
                Integer num = (Integer) obj;
                switch (i3) {
                    case 0:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 1:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 2:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    default:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                }
                return Integer.valueOf(iMin);
            }
        });
        final int i4 = 3;
        Bottom = new HorizontalAlignmentLine(new Function2() { // from class: com.android.systemui.keyguard.ui.composable.elements.LockIconAlignmentLines$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int iMin;
                Integer num = (Integer) obj;
                switch (i4) {
                    case 0:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 1:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 2:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    default:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                }
                return Integer.valueOf(iMin);
            }
        });
    }

    public final HorizontalAlignmentLine getBottom() {
        return Bottom;
    }

    public final VerticalAlignmentLine getLeft() {
        return Left;
    }

    public final VerticalAlignmentLine getRight() {
        return Right;
    }

    public final HorizontalAlignmentLine getTop() {
        return Top;
    }
}
