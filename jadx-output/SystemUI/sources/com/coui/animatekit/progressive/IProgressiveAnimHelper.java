package com.coui.animatekit.progressive;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IProgressiveAnimHelper {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public abstract class DefaultImpls {
        public static void cancel(IProgressiveAnimHelper iProgressiveAnimHelper) {
        }

        public static void cancelRubberband(IProgressiveAnimHelper iProgressiveAnimHelper) {
        }

        public static void flingToRubberband(IProgressiveAnimHelper iProgressiveAnimHelper, Function1 function1) {
        }

        public static boolean isAnyLogicEnd(IProgressiveAnimHelper iProgressiveAnimHelper) {
            return true;
        }

        public static boolean isLogicRunning(IProgressiveAnimHelper iProgressiveAnimHelper) {
            return false;
        }

        public static boolean isRubberbandLogicRunning(IProgressiveAnimHelper iProgressiveAnimHelper) {
            return false;
        }

        public static boolean isRubberbandRunning(IProgressiveAnimHelper iProgressiveAnimHelper) {
            return false;
        }

        public static boolean isRunning(IProgressiveAnimHelper iProgressiveAnimHelper) {
            return false;
        }

        public static void moveToRubberband(IProgressiveAnimHelper iProgressiveAnimHelper, float f, int i) {
        }

        public static void registerContainer(IProgressiveAnimHelper iProgressiveAnimHelper, ViewGroup viewGroup, View view) {
        }

        public static void setOnProgressCallback(IProgressiveAnimHelper iProgressiveAnimHelper, int i, int i2, Function1 function1) {
        }

        public static void skipRubberbandToEnd(IProgressiveAnimHelper iProgressiveAnimHelper) {
        }

        public static void skipToEnd(IProgressiveAnimHelper iProgressiveAnimHelper) {
        }

        public static void unregisterContainer(IProgressiveAnimHelper iProgressiveAnimHelper, ViewGroup viewGroup) {
        }
    }

    void addGroup(View view, View... viewArr);

    void downTo(MotionEvent motionEvent, int i);

    void flingTo(int i, Function1 function1);

    void flingToRubberband(Function1 function1);

    void register(View... viewArr);

    void registerContainer(ViewGroup viewGroup, View view);

    void removeGroup(View view);

    void setOnProgressCallback(int i, int i2, Function1 function1);

    void setOnTranslationChangedCallback(Function2 function2);

    void unregister(View... viewArr);

    void unregisterContainer(ViewGroup viewGroup);
}
