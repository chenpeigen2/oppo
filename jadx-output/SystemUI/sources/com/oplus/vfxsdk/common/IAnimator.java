package com.oplus.vfxsdk.common;

import com.oplus.vfxsdk.common.Animator;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IAnimator {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract class DefaultImpls {
        public static HashMap<String, PassParams[]> getAllTrigers(IAnimator iAnimator) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                return animator.getAllTrigers();
            }
            return null;
        }

        public static HashMap<String, Animator> getAnimators(IAnimator iAnimator) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                return animator.getAnimators();
            }
            return null;
        }

        public static PassParams[] getTriger(IAnimator iAnimator, String str) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                return animator.getTriger(str);
            }
            return null;
        }

        public static void onTriger(IAnimator iAnimator, String str, boolean z, Function0 function0) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                animator.onTriger(str, z, function0);
            }
        }

        public static void pauseAnim(IAnimator iAnimator, String str) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                animator.pauseAnim(str);
            }
        }

        public static void playAnim(IAnimator iAnimator, String str) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                animator.playAnim(str);
            }
        }

        public static void playAnimTo(IAnimator iAnimator, String str, float f) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                animator.playAnimTo(str, f);
            }
        }

        public static void restartAnim(IAnimator iAnimator, String str) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                animator.restartAnim(str);
            }
        }

        public static void seekAnimNext(IAnimator iAnimator, String str) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                animator.seekAnimNext(str);
            }
        }

        public static void seekAnimTo(IAnimator iAnimator, String str, float f) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                animator.seekAnimTo(str, f);
            }
        }

        public static void seekAnimToEnd(IAnimator iAnimator, String str) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                animator.seekAnimToEnd(str);
            }
        }

        public static void setAnimEndListener(IAnimator iAnimator, String str, Function0 function0) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                animator.setAnimEndListener(str, function0);
            }
        }

        public static void setAnimMode(IAnimator iAnimator, String str, Animator.AnimMode animMode) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                animator.setAnimMode(str, animMode);
            }
        }

        public static void setAnimUpdateListener(IAnimator iAnimator, String str, Function1 function1) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                animator.setAnimUpdateListener(str, function1);
            }
        }

        public static void setAnimatorEndCb(IAnimator iAnimator, Function0 function0) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                animator.setAnimatorEndCb(function0);
            }
        }

        public static void setAnimatorStartCb(IAnimator iAnimator, Function0 function0) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                animator.setAnimatorStartCb(function0);
            }
        }

        public static void stopAnim(IAnimator iAnimator, String str) {
            AbsAnimator animator = iAnimator.getAnimator();
            if (animator != null) {
                animator.stopAnim(str);
            }
        }
    }

    HashMap<String, PassParams[]> getAllTrigers();

    AbsAnimator getAnimator();

    HashMap<String, Animator> getAnimators();

    PassParams[] getTriger(String str);

    void onTriger(String str, boolean z, Function0 function0);

    void pauseAnim(String str);

    void playAnim(String str);

    void playAnimTo(String str, float f);

    void restartAnim(String str);

    void seekAnimNext(String str);

    void seekAnimTo(String str, float f);

    void seekAnimToEnd(String str);

    void setAnimEndListener(String str, Function0 function0);

    void setAnimMode(String str, Animator.AnimMode animMode);

    void setAnimUpdateListener(String str, Function1 function1);

    void setAnimatorEndCb(Function0 function0);

    void setAnimatorStartCb(Function0 function0);

    void stopAnim(String str);
}
