package com.android.wm.shell.compatui.letterbox;

import android.graphics.Rect;
import android.view.SurfaceControl;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxUtils {
    public static final LetterboxUtils INSTANCE = new LetterboxUtils();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Maps {
        public static final Maps INSTANCE = new Maps();

        private Maps() {
        }

        public static /* synthetic */ void runOnFilteredItem$default(Maps maps, Map map, Function1 function1, Function2 function2, int i, Object obj) {
            if ((i & 2) != 0) {
                function2 = new LetterboxUtils$Maps$$ExternalSyntheticLambda0(0);
            }
            maps.runOnFilteredItem(map, function1, function2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit runOnFilteredItem$lambda$3(Object obj, Object obj2) {
            return Unit.INSTANCE;
        }

        public static /* synthetic */ void runOnItem$default(Maps maps, Map map, Object obj, Function1 function1, Function2 function2, int i, Object obj2) {
            if ((i & 2) != 0) {
                function1 = new LetterboxUtils$Maps$$ExternalSyntheticLambda1();
            }
            if ((i & 4) != 0) {
                function2 = new LetterboxUtils$Maps$$ExternalSyntheticLambda0(1);
            }
            maps.runOnItem(map, obj, function1, function2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit runOnItem$lambda$0(Object obj) {
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit runOnItem$lambda$1(Object obj, Map map) {
            return Unit.INSTANCE;
        }

        public final <V, K> void runOnFilteredItem(Map<K, V> map, final Function1 function1, final Function2 function2) {
            map.forEach(new BiConsumer() { // from class: com.android.wm.shell.compatui.letterbox.LetterboxUtils$Maps$runOnFilteredItem$2
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    if (((Boolean) function1.invoke(obj)).booleanValue()) {
                        function2.invoke(obj, obj2);
                    }
                }
            });
        }

        public final <V, K> void runOnItem(Map<K, V> map, K k, Function1 function1, Function2 function2) {
            V v = map.get(k);
            if (v != null) {
                function1.invoke(v);
            } else {
                function2.invoke(k, map);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Transactions {
        public static final Transactions INSTANCE = new Transactions();

        private Transactions() {
        }

        public final SurfaceControl.Transaction moveAndCrop(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect) {
            SurfaceControl.Transaction windowCrop = transaction.setPosition(surfaceControl, rect.left, rect.top).setWindowCrop(surfaceControl, rect.width(), rect.height());
            windowCrop.setVisibility(surfaceControl, !rect.isEmpty());
            return windowCrop;
        }
    }

    private LetterboxUtils() {
    }
}
