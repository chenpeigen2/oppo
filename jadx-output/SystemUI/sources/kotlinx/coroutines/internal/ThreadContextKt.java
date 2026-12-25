package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.ThreadContextElement;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ThreadContextKt {
    public static final Symbol NO_THREAD_ELEMENTS = new Symbol("NO_THREAD_ELEMENTS");
    private static final Function2 countAll;
    private static final Function2 findOne;
    private static final Function2 updateState;

    static {
        final int i = 0;
        countAll = new Function2() { // from class: kotlinx.coroutines.internal.ThreadContextKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                        if (!(element instanceof ThreadContextElement)) {
                            return obj;
                        }
                        Integer num = obj instanceof Integer ? (Integer) obj : null;
                        int iIntValue = num != null ? num.intValue() : 1;
                        return iIntValue == 0 ? element : Integer.valueOf(iIntValue + 1);
                    case 1:
                        ThreadContextElement threadContextElement = (ThreadContextElement) obj;
                        CoroutineContext.Element element2 = (CoroutineContext.Element) obj2;
                        if (threadContextElement != null) {
                            return threadContextElement;
                        }
                        if (element2 instanceof ThreadContextElement) {
                            return (ThreadContextElement) element2;
                        }
                        return null;
                    default:
                        ThreadState threadState = (ThreadState) obj;
                        CoroutineContext.Element element3 = (CoroutineContext.Element) obj2;
                        if (element3 instanceof ThreadContextElement) {
                            ThreadContextElement threadContextElement2 = (ThreadContextElement) element3;
                            threadState.append(threadContextElement2, threadContextElement2.updateThreadContext(threadState.context));
                        }
                        return threadState;
                }
            }
        };
        final int i2 = 1;
        findOne = new Function2() { // from class: kotlinx.coroutines.internal.ThreadContextKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                        if (!(element instanceof ThreadContextElement)) {
                            return obj;
                        }
                        Integer num = obj instanceof Integer ? (Integer) obj : null;
                        int iIntValue = num != null ? num.intValue() : 1;
                        return iIntValue == 0 ? element : Integer.valueOf(iIntValue + 1);
                    case 1:
                        ThreadContextElement threadContextElement = (ThreadContextElement) obj;
                        CoroutineContext.Element element2 = (CoroutineContext.Element) obj2;
                        if (threadContextElement != null) {
                            return threadContextElement;
                        }
                        if (element2 instanceof ThreadContextElement) {
                            return (ThreadContextElement) element2;
                        }
                        return null;
                    default:
                        ThreadState threadState = (ThreadState) obj;
                        CoroutineContext.Element element3 = (CoroutineContext.Element) obj2;
                        if (element3 instanceof ThreadContextElement) {
                            ThreadContextElement threadContextElement2 = (ThreadContextElement) element3;
                            threadState.append(threadContextElement2, threadContextElement2.updateThreadContext(threadState.context));
                        }
                        return threadState;
                }
            }
        };
        final int i3 = 2;
        updateState = new Function2() { // from class: kotlinx.coroutines.internal.ThreadContextKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i3) {
                    case 0:
                        CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                        if (!(element instanceof ThreadContextElement)) {
                            return obj;
                        }
                        Integer num = obj instanceof Integer ? (Integer) obj : null;
                        int iIntValue = num != null ? num.intValue() : 1;
                        return iIntValue == 0 ? element : Integer.valueOf(iIntValue + 1);
                    case 1:
                        ThreadContextElement threadContextElement = (ThreadContextElement) obj;
                        CoroutineContext.Element element2 = (CoroutineContext.Element) obj2;
                        if (threadContextElement != null) {
                            return threadContextElement;
                        }
                        if (element2 instanceof ThreadContextElement) {
                            return (ThreadContextElement) element2;
                        }
                        return null;
                    default:
                        ThreadState threadState = (ThreadState) obj;
                        CoroutineContext.Element element3 = (CoroutineContext.Element) obj2;
                        if (element3 instanceof ThreadContextElement) {
                            ThreadContextElement threadContextElement2 = (ThreadContextElement) element3;
                            threadState.append(threadContextElement2, threadContextElement2.updateThreadContext(threadState.context));
                        }
                        return threadState;
                }
            }
        };
    }

    public static final void restoreThreadContext(CoroutineContext coroutineContext, Object obj) {
        if (obj == NO_THREAD_ELEMENTS) {
            return;
        }
        if (obj instanceof ThreadState) {
            ((ThreadState) obj).restore(coroutineContext);
        } else {
            ((ThreadContextElement) coroutineContext.fold(null, findOne)).restoreThreadContext(coroutineContext, obj);
        }
    }

    public static final Object threadContextElements(CoroutineContext coroutineContext) {
        Object objFold = coroutineContext.fold(0, countAll);
        objFold.getClass();
        return objFold;
    }

    public static final Object updateThreadContext(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = threadContextElements(coroutineContext);
        }
        return obj == 0 ? NO_THREAD_ELEMENTS : obj instanceof Integer ? coroutineContext.fold(new ThreadState(coroutineContext, ((Number) obj).intValue()), updateState) : ((ThreadContextElement) obj).updateThreadContext(coroutineContext);
    }
}
