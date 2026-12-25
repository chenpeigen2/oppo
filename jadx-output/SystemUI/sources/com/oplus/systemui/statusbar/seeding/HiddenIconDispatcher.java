package com.oplus.systemui.statusbar.seeding;

import android.graphics.Rect;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.Dumpable;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface HiddenIconDispatcher {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final boolean isInAreas(ArrayList<Rect> arrayList, Pair<Integer, Integer> pair) {
            if (arrayList.isEmpty()) {
                return false;
            }
            Iterator<Rect> it = arrayList.iterator();
            while (it.hasNext()) {
                Rect next = it.next();
                if (!next.isEmpty()) {
                    int iIntValue = pair.getFirst().intValue();
                    int iIntValue2 = pair.getSecond().intValue();
                    int i = next.left;
                    if (iIntValue > i && iIntValue < next.right) {
                        return true;
                    }
                    if (iIntValue2 > i && iIntValue2 < next.right) {
                        return true;
                    }
                }
            }
            return false;
        }

        public final boolean isValid(ArrayList<Rect> arrayList) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Rect rect = arrayList.get(i);
                i++;
                Rect rect2 = rect;
                if (rect2.right > rect2.left) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public interface HiddenReceiver extends Dumpable {
        void onHiddenChanged(ArrayList<Rect> arrayList, boolean z);

        default void setHiddenIconListChanged(boolean z, ArrayList<String> arrayList) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher$observe$1, reason: invalid class name */
    public final class AnonymousClass1 implements LifecycleEventObserver {
        public /* synthetic */ HiddenReceiver $listener;
        public /* synthetic */ StatusBarLocation $location;
        public /* synthetic */ HiddenIconDispatcher this$0;

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            HiddenReceiver hiddenReceiver = this.$listener;
            StatusBarLocation statusBarLocation = this.$location;
            HiddenIconDispatcher hiddenIconDispatcher = this.this$0;
            if (event == Lifecycle.Event.ON_RESUME) {
                hiddenIconDispatcher.addHiddenReceiver(statusBarLocation, hiddenReceiver);
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                hiddenIconDispatcher.removeHiddenReceiver(statusBarLocation, hiddenReceiver);
            }
        }
    }

    void addHiddenReceiver(StatusBarLocation statusBarLocation, HiddenReceiver hiddenReceiver);

    ArrayList<Rect> getHiddenAreas(StatusBarLocation statusBarLocation);

    boolean getLastShouldScale(StatusBarLocation statusBarLocation);

    List<HiddenReceiver> getReceivers(StatusBarLocation statusBarLocation);

    boolean isRegistered(StatusBarLocation statusBarLocation, HiddenReceiver hiddenReceiver);

    default HiddenReceiver observe(Lifecycle lifecycle, StatusBarLocation statusBarLocation, HiddenReceiver hiddenReceiver) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$location = statusBarLocation;
        anonymousClass1.$listener = hiddenReceiver;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(anonymousClass1);
        return hiddenReceiver;
    }

    void removeHiddenReceiver(StatusBarLocation statusBarLocation, HiddenReceiver hiddenReceiver);

    void setHiddenIconAreas(StatusBarLocation statusBarLocation, List<Rect> list);

    void setHiddenStatusBarIcon(StatusBarLocation statusBarLocation, ArrayList<String> arrayList);

    void setStatusBarPaddingRect(StatusBarLocation statusBarLocation, Rect rect);

    default HiddenReceiver observe(LifecycleOwner lifecycleOwner, StatusBarLocation statusBarLocation, HiddenReceiver hiddenReceiver) {
        return observe(lifecycleOwner.getLifecycle(), statusBarLocation, hiddenReceiver);
    }
}
