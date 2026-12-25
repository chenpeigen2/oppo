package com.oplus.systemui.blur;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.qs.OplusQsColorManagerEx;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.statusbar.phone.ScrimControllerExImp;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.QsBgThread;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsColorManager extends OplusQsColorManagerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsColorManager";
    private final Context context;
    private WeakReference<Bitmap> mBitmapRef;
    private final OplusQsColorManager$mBlurStepsObserver$1 mBlurStepsObserver;
    public int mQsColorState = 2;
    private Handler mBgHandler = new Handler(QsBgThread.INSTANCE.getThreadLooper());
    private final CopyOnWriteArraySet<WeakReference<OplusQsColorManagerEx.QsColorStateObserver>> mQsColorStateObservers = new CopyOnWriteArraySet<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQsColorManager(Context context) {
        this.context = context;
        OplusQsColorManager$mBlurStepsObserver$1 oplusQsColorManager$mBlurStepsObserver$1 = new OplusQsColorManager$mBlurStepsObserver$1();
        oplusQsColorManager$mBlurStepsObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBlurStepsObserver = oplusQsColorManager$mBlurStepsObserver$1;
        ScrimControllerExImp.Companion.getNotifiAndQsBlurManager(context).addBlurredBitmapObserver(oplusQsColorManager$mBlurStepsObserver$1);
    }

    public static final void access$setBitmap(OplusQsColorManager oplusQsColorManager, Bitmap bitmap, Context context) {
        if (ScrimUtil.isLowGaussianLevel(context, false)) {
            return;
        }
        WeakReference<Bitmap> weakReference = oplusQsColorManager.mBitmapRef;
        if (Intrinsics.areEqual(bitmap, weakReference != null ? weakReference.get() : null)) {
            return;
        }
        oplusQsColorManager.mBitmapRef = new WeakReference<>(bitmap);
        Handler handler = oplusQsColorManager.mBgHandler;
        OplusQsColorManager$setBitmap$1 oplusQsColorManager$setBitmap$1 = new OplusQsColorManager$setBitmap$1();
        oplusQsColorManager$setBitmap$1.this$0 = oplusQsColorManager;
        VarHandle.storeStoreFence();
        handler.post(oplusQsColorManager$setBitmap$1);
    }

    @Override // com.android.systemui.qs.OplusQsColorManagerEx
    public void addQsColorStateObserver(OplusQsColorManagerEx.QsColorStateObserver qsColorStateObserver) {
        this.mQsColorStateObservers.add(new WeakReference<>(qsColorStateObserver));
    }

    @Override // com.android.systemui.qs.OplusQsColorManagerEx
    public int getQsColorState() {
        return this.mQsColorState;
    }

    @Override // com.android.systemui.qs.OplusQsColorManagerEx
    public void removeQsColorStateObserver(final OplusQsColorManagerEx.QsColorStateObserver qsColorStateObserver) {
        this.mQsColorStateObservers.removeIf(new Predicate() { // from class: com.oplus.systemui.blur.OplusQsColorManager.removeQsColorStateObserver.1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                WeakReference weakReference = (WeakReference) obj;
                return Intrinsics.areEqual(weakReference.get(), qsColorStateObserver) || weakReference.get() == null;
            }
        });
    }

    @Override // com.android.systemui.qs.OplusQsColorManagerEx
    public void setQsColorState(Integer num) {
        int i;
        if (num != null) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "[setQsColorState] [brightnessValue]= " + num, null, 8);
            i = num.intValue() > 196 ? 0 : 1;
        } else {
            i = 2;
        }
        if (i != 2 && this.mQsColorState != i) {
            this.mQsColorState = i;
            Iterator<T> it = this.mQsColorStateObservers.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                QsColorUtil.setQsColorState(i);
                OplusQsColorManagerEx.QsColorStateObserver qsColorStateObserver = (OplusQsColorManagerEx.QsColorStateObserver) weakReference.get();
                if (qsColorStateObserver != null) {
                    qsColorStateObserver.onQsColorStateChanged(this.mQsColorState);
                }
            }
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(this.mQsColorState, "[setQsColorState] mQsColorState "), null, 8);
        if (num == null) {
            LogUtil.w$default(LogUtil.TAG_COMMON, TAG, "[setQsColorState] brightnessValue is null, return default COLOR_NULL", null, 8);
        }
    }
}
