package com.android.systemui.keyguard.tips;

import android.view.ViewGroup;
import com.android.systemui.shade.ShadeExpansionStateManager;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OplusKeyguardTipsController {
    public static final Companion Companion = new Companion();
    public static final String TAG = "BaseKeyguardTipsController";
    private final CopyOnWriteArrayList<WeakReference<IOplusKeyguardTipsShowCallback>> mCallbacks = new CopyOnWriteArrayList<>();
    public int tipsState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public int getTipsState() {
        return this.tipsState;
    }

    public void init(ViewGroup viewGroup, StatusBarKeyguardViewManager statusBarKeyguardViewManager, ShadeExpansionStateManager shadeExpansionStateManager) {
    }

    public abstract void modifyTipsMargin();

    public final void notifyEndTipsShow() {
        CopyOnWriteArrayList<WeakReference<IOplusKeyguardTipsShowCallback>> copyOnWriteArrayList = this.mCallbacks;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
        Iterator<T> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            IOplusKeyguardTipsShowCallback iOplusKeyguardTipsShowCallback = (IOplusKeyguardTipsShowCallback) ((WeakReference) it.next()).get();
            KgdLogUtil.i(TAG, "notifyEndTipsShow  cb=" + iOplusKeyguardTipsShowCallback);
            arrayList.add(iOplusKeyguardTipsShowCallback != null ? Unit.INSTANCE : null);
        }
    }

    public final void notifyStartTipsShow() {
        Unit unit;
        CopyOnWriteArrayList<WeakReference<IOplusKeyguardTipsShowCallback>> copyOnWriteArrayList = this.mCallbacks;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
        Iterator<T> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            IOplusKeyguardTipsShowCallback iOplusKeyguardTipsShowCallback = (IOplusKeyguardTipsShowCallback) ((WeakReference) it.next()).get();
            KgdLogUtil.i(TAG, "notifyStartTipsShow  cb=" + iOplusKeyguardTipsShowCallback);
            if (iOplusKeyguardTipsShowCallback != null) {
                iOplusKeyguardTipsShowCallback.onStartTipsShow();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            arrayList.add(unit);
        }
    }

    public final void registerKeyguardTipsCallback(IOplusKeyguardTipsShowCallback iOplusKeyguardTipsShowCallback) {
        KgdLogUtil.i(TAG, "registerKeyguardTipsCallback");
        CopyOnWriteArrayList<WeakReference<IOplusKeyguardTipsShowCallback>> copyOnWriteArrayList = this.mCallbacks;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
        Iterator<T> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() == iOplusKeyguardTipsShowCallback) {
                return;
            } else {
                arrayList.add(Unit.INSTANCE);
            }
        }
        this.mCallbacks.add(new WeakReference<>(iOplusKeyguardTipsShowCallback));
        removeCallback(null);
    }

    public final void removeCallback(final IOplusKeyguardTipsShowCallback iOplusKeyguardTipsShowCallback) {
        KgdLogUtil.i(TAG, "removeCallback callback=" + iOplusKeyguardTipsShowCallback);
        this.mCallbacks.removeIf(new Predicate() { // from class: com.android.systemui.keyguard.tips.OplusKeyguardTipsController.removeCallback.1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((WeakReference) obj).get() == iOplusKeyguardTipsShowCallback;
            }
        });
    }

    public abstract void setTipsMarginStart(int i, int i2);

    public void setTipsState(int i) {
        this.tipsState = i;
    }
}
