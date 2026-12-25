package com.android.systemui.keyguard.anim.transition;

import android.window.ITransitionInfoExt;
import android.window.OplusTransitionExtendedInfo;
import android.window.TransitionInfo;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusTransitionExtendedInfoUtil {
    public static final OplusTransitionExtendedInfoUtil INSTANCE = new OplusTransitionExtendedInfoUtil();
    private static final String TAG = "OplusTransitionExtendedInfoUtil";
    private static final Lazy inPreReadyAccessor$delegate;
    private static final Lazy preStartAccessor$delegate;
    private static final Lazy transitionInfoExtField$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class BooleanAccessor {
        private final Field field;
        private final Method method;

        public BooleanAccessor(Method method, Field field) {
            this.method = method;
            this.field = field;
        }

        public final Method component1() {
            return this.method;
        }

        public final Field component2() {
            return this.field;
        }

        public final BooleanAccessor copy(Method method, Field field) {
            return new BooleanAccessor(method, field);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BooleanAccessor)) {
                return false;
            }
            BooleanAccessor booleanAccessor = (BooleanAccessor) obj;
            return Intrinsics.areEqual(this.method, booleanAccessor.method) && Intrinsics.areEqual(this.field, booleanAccessor.field);
        }

        public final Field getField() {
            return this.field;
        }

        public final Method getMethod() {
            return this.method;
        }

        public final int hashCode() {
            Method method = this.method;
            int iHashCode = (method == null ? 0 : method.hashCode()) * 31;
            Field field = this.field;
            return iHashCode + (field != null ? field.hashCode() : 0);
        }

        public String toString() {
            return "BooleanAccessor(method=" + this.method + ", field=" + this.field + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class PreStartFlags {
        public final boolean inPreReady;
        public final boolean preStart;

        public PreStartFlags(boolean z, boolean z2) {
            this.inPreReady = z;
            this.preStart = z2;
        }

        public final PreStartFlags copy(boolean z, boolean z2) {
            return new PreStartFlags(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreStartFlags)) {
                return false;
            }
            PreStartFlags preStartFlags = (PreStartFlags) obj;
            return this.inPreReady == preStartFlags.inPreReady && this.preStart == preStartFlags.preStart;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.preStart) + (Boolean.hashCode(this.inPreReady) * 31);
        }

        public String toString() {
            return IconProvider$$ExternalSyntheticOutline0.m("PreStartFlags(inPreReady=", ", preStart=", ")", this.inPreReady, this.preStart);
        }
    }

    static {
        final int i = 0;
        transitionInfoExtField$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objM10817constructorimpl;
                switch (i) {
                    case 0:
                        try {
                            Field declaredField = TransitionInfo.class.getDeclaredField("mExt");
                            declaredField.setAccessible(true);
                            objM10817constructorimpl = Result.m10817constructorimpl(declaredField);
                        } catch (Throwable th) {
                            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                        if (thM10818exceptionOrNullimpl != null) {
                            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("transitionInfoExtField err=", thM10818exceptionOrNullimpl.getMessage(), "OplusTransitionExtendedInfoUtil");
                        }
                        if (objM10817constructorimpl instanceof Result.Failure) {
                            objM10817constructorimpl = null;
                        }
                        return (Field) objM10817constructorimpl;
                    case 1:
                        OplusTransitionExtendedInfoUtil.INSTANCE.getClass();
                        return OplusTransitionExtendedInfoUtil.resolveBooleanAccessor("getInPreReady", "isInPreReady", "mInPreReady");
                    default:
                        OplusTransitionExtendedInfoUtil.INSTANCE.getClass();
                        return OplusTransitionExtendedInfoUtil.resolveBooleanAccessor("getPreStart", "isPreStart", "mPreStart");
                }
            }
        });
        final int i2 = 1;
        inPreReadyAccessor$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objM10817constructorimpl;
                switch (i2) {
                    case 0:
                        try {
                            Field declaredField = TransitionInfo.class.getDeclaredField("mExt");
                            declaredField.setAccessible(true);
                            objM10817constructorimpl = Result.m10817constructorimpl(declaredField);
                        } catch (Throwable th) {
                            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                        if (thM10818exceptionOrNullimpl != null) {
                            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("transitionInfoExtField err=", thM10818exceptionOrNullimpl.getMessage(), "OplusTransitionExtendedInfoUtil");
                        }
                        if (objM10817constructorimpl instanceof Result.Failure) {
                            objM10817constructorimpl = null;
                        }
                        return (Field) objM10817constructorimpl;
                    case 1:
                        OplusTransitionExtendedInfoUtil.INSTANCE.getClass();
                        return OplusTransitionExtendedInfoUtil.resolveBooleanAccessor("getInPreReady", "isInPreReady", "mInPreReady");
                    default:
                        OplusTransitionExtendedInfoUtil.INSTANCE.getClass();
                        return OplusTransitionExtendedInfoUtil.resolveBooleanAccessor("getPreStart", "isPreStart", "mPreStart");
                }
            }
        });
        final int i3 = 2;
        preStartAccessor$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objM10817constructorimpl;
                switch (i3) {
                    case 0:
                        try {
                            Field declaredField = TransitionInfo.class.getDeclaredField("mExt");
                            declaredField.setAccessible(true);
                            objM10817constructorimpl = Result.m10817constructorimpl(declaredField);
                        } catch (Throwable th) {
                            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                        if (thM10818exceptionOrNullimpl != null) {
                            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("transitionInfoExtField err=", thM10818exceptionOrNullimpl.getMessage(), "OplusTransitionExtendedInfoUtil");
                        }
                        if (objM10817constructorimpl instanceof Result.Failure) {
                            objM10817constructorimpl = null;
                        }
                        return (Field) objM10817constructorimpl;
                    case 1:
                        OplusTransitionExtendedInfoUtil.INSTANCE.getClass();
                        return OplusTransitionExtendedInfoUtil.resolveBooleanAccessor("getInPreReady", "isInPreReady", "mInPreReady");
                    default:
                        OplusTransitionExtendedInfoUtil.INSTANCE.getClass();
                        return OplusTransitionExtendedInfoUtil.resolveBooleanAccessor("getPreStart", "isPreStart", "mPreStart");
                }
            }
        });
    }

    public static final OplusTransitionExtendedInfo getExtendedInfo(TransitionInfo transitionInfo) {
        Object objM10817constructorimpl;
        if (transitionInfo == null) {
            return null;
        }
        try {
            Field transitionInfoExtField = INSTANCE.getTransitionInfoExtField();
            Object obj = transitionInfoExtField != null ? transitionInfoExtField.get(transitionInfo) : null;
            ITransitionInfoExt iTransitionInfoExt = obj instanceof ITransitionInfoExt ? (ITransitionInfoExt) obj : null;
            Object extendedInfo = iTransitionInfoExt != null ? iTransitionInfoExt.getExtendedInfo() : null;
            objM10817constructorimpl = Result.m10817constructorimpl(extendedInfo instanceof OplusTransitionExtendedInfo ? (OplusTransitionExtendedInfo) extendedInfo : null);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getExtendedInfo err=", thM10818exceptionOrNullimpl.getMessage(), TAG);
        }
        return (OplusTransitionExtendedInfo) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
    }

    private final BooleanAccessor getInPreReadyAccessor() {
        return (BooleanAccessor) inPreReadyAccessor$delegate.getValue();
    }

    private final BooleanAccessor getPreStartAccessor() {
        return (BooleanAccessor) preStartAccessor$delegate.getValue();
    }

    private final Field getTransitionInfoExtField() {
        return (Field) transitionInfoExtField$delegate.getValue();
    }

    public static final boolean isInPreReady(TransitionInfo transitionInfo) {
        return readBoolean(getExtendedInfo(transitionInfo), INSTANCE.getInPreReadyAccessor());
    }

    public static final boolean isPreStart(TransitionInfo transitionInfo) {
        return readBoolean(getExtendedInfo(transitionInfo), INSTANCE.getPreStartAccessor());
    }

    public static boolean readBoolean(OplusTransitionExtendedInfo oplusTransitionExtendedInfo, BooleanAccessor booleanAccessor) {
        Object objM10817constructorimpl;
        Object objM10817constructorimpl2;
        if (oplusTransitionExtendedInfo != null) {
            Method method = booleanAccessor.getMethod();
            if (method != null) {
                try {
                    Object objInvoke = method.invoke(oplusTransitionExtendedInfo, null);
                    Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                    objM10817constructorimpl2 = Result.m10817constructorimpl(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
                } catch (Throwable th) {
                    objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
                if (thM10818exceptionOrNullimpl != null) {
                    KgdLogUtil.e(TAG, "readBoolean(" + method.getName() + ") err=" + thM10818exceptionOrNullimpl.getMessage());
                }
                Boolean bool2 = Boolean.FALSE;
                if (objM10817constructorimpl2 instanceof Result.Failure) {
                    objM10817constructorimpl2 = bool2;
                }
                return ((Boolean) objM10817constructorimpl2).booleanValue();
            }
            Field field = booleanAccessor.getField();
            if (field != null) {
                try {
                    objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(field.getBoolean(oplusTransitionExtendedInfo)));
                } catch (Throwable th2) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl2 != null) {
                    KgdLogUtil.e(TAG, "readBoolean(" + field.getName() + ") err=" + thM10818exceptionOrNullimpl2.getMessage());
                }
                Boolean bool3 = Boolean.FALSE;
                if (objM10817constructorimpl instanceof Result.Failure) {
                    objM10817constructorimpl = bool3;
                }
                return ((Boolean) objM10817constructorimpl).booleanValue();
            }
        }
        return false;
    }

    public static final PreStartFlags readPreStartFlags(TransitionInfo transitionInfo) {
        OplusTransitionExtendedInfo extendedInfo = getExtendedInfo(transitionInfo);
        OplusTransitionExtendedInfoUtil oplusTransitionExtendedInfoUtil = INSTANCE;
        return new PreStartFlags(readBoolean(extendedInfo, oplusTransitionExtendedInfoUtil.getInPreReadyAccessor()), readBoolean(extendedInfo, oplusTransitionExtendedInfoUtil.getPreStartAccessor()));
    }

    public static BooleanAccessor resolveBooleanAccessor(String... strArr) {
        Object objM10817constructorimpl;
        String str = (String) ArraysKt___ArraysKt.last(strArr);
        int length = strArr.length - 1;
        for (int i = 0; i < length; i++) {
            try {
                Class[] clsArr = new Class[0];
                Method declaredMethod = OplusTransitionExtendedInfo.class.getDeclaredMethod(strArr[i], null);
                declaredMethod.setAccessible(true);
                return new BooleanAccessor(declaredMethod, null);
            } catch (Throwable th) {
                Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
        }
        try {
            Field declaredField = OplusTransitionExtendedInfo.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            objM10817constructorimpl = Result.m10817constructorimpl(declaredField);
        } catch (Throwable th2) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KgdLogUtil.e(TAG, "resolveBooleanAccessor(" + str + ") err=" + thM10818exceptionOrNullimpl.getMessage());
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        return new BooleanAccessor(null, (Field) objM10817constructorimpl);
    }
}
