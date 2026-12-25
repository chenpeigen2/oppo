package com.android.systemui.privacy;

import android.provider.DeviceConfig;
import android.util.IndentingPrintWriter;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PrivacyConfig implements Dumpable {
    private static final String MEDIA_PROJECTION = "media_projection_indicators_enabled";
    private static final String MIC_CAMERA = "camera_mic_icons_enabled";
    public static final String TAG = "PrivacyConfig";
    private final List<WeakReference<Callback>> callbacks = new ArrayList();
    private final DeviceConfigProxy deviceConfigProxy;
    private final DeviceConfig.OnPropertiesChangedListener devicePropertiesChangedListener;
    public final boolean locationAvailable;
    public boolean mediaProjectionAvailable;
    public boolean micCameraAvailable;
    private final DelayableExecutor uiExecutor;
    public static final Companion Companion = new Companion(0);
    private static final Lazy oplusPrivacyConfigExImpl$delegate = LazyKt__LazyJVMKt.lazy(new PrivacyConfig$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Callback {
        default void onFlagLocationChanged(boolean z) {
        }

        default void onFlagMediaProjectionChanged() {
        }

        default void onFlagMicCameraChanged(boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.privacy.PrivacyConfig$addCallback$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ WeakReference $callback;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ PrivacyConfig this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.callbacks.add(this.$callback);
                    break;
                default:
                    List list = this.this$0.callbacks;
                    WeakReference weakReference = this.$callback;
                    PrivacyConfig$removeCallback$1$1 privacyConfig$removeCallback$1$1 = new PrivacyConfig$removeCallback$1$1();
                    privacyConfig$removeCallback$1$1.$callback = weakReference;
                    VarHandle.storeStoreFence();
                    list.removeIf(privacyConfig$removeCallback$1$1);
                    break;
            }
        }
    }

    public PrivacyConfig(DelayableExecutor delayableExecutor, DeviceConfigProxy deviceConfigProxy, DumpManager dumpManager) {
        this.uiExecutor = delayableExecutor;
        this.deviceConfigProxy = deviceConfigProxy;
        deviceConfigProxy.getClass();
        this.micCameraAvailable = DeviceConfig.getBoolean("privacy", MIC_CAMERA, true);
        this.locationAvailable = true;
        deviceConfigProxy.getClass();
        this.mediaProjectionAvailable = DeviceConfig.getBoolean("privacy", MEDIA_PROJECTION, true);
        PrivacyConfig$devicePropertiesChangedListener$1 privacyConfig$devicePropertiesChangedListener$1 = new PrivacyConfig$devicePropertiesChangedListener$1();
        privacyConfig$devicePropertiesChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.devicePropertiesChangedListener = privacyConfig$devicePropertiesChangedListener$1;
        dumpManager.registerNormalDumpable(TAG, this);
        deviceConfigProxy.getClass();
        DeviceConfig.addOnPropertiesChangedListener("privacy", delayableExecutor, privacyConfig$devicePropertiesChangedListener$1);
    }

    public final void addCallback(Callback callback) {
        WeakReference weakReference = new WeakReference(callback);
        DelayableExecutor delayableExecutor = this.uiExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$callback = weakReference;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("PrivacyConfig state:");
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            indentingPrintWriterAsIndenting.println("micCameraAvailable: " + this.micCameraAvailable);
            indentingPrintWriterAsIndenting.println("locationAvailable: " + this.locationAvailable);
            indentingPrintWriterAsIndenting.println("mediaProjectionAvailable: " + this.mediaProjectionAvailable);
            indentingPrintWriterAsIndenting.println("Callbacks:");
            indentingPrintWriterAsIndenting.increaseIndent();
            try {
                Iterator<T> it = this.callbacks.iterator();
                while (it.hasNext()) {
                    Callback callback = (Callback) ((WeakReference) it.next()).get();
                    if (callback != null) {
                        indentingPrintWriterAsIndenting.println(callback);
                    }
                }
                indentingPrintWriterAsIndenting.decreaseIndent();
                indentingPrintWriterAsIndenting.flush();
            } finally {
                indentingPrintWriterAsIndenting.decreaseIndent();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean getLocationAvailable() {
        return this.locationAvailable;
    }

    public final boolean getMediaProjectionAvailable() {
        return this.mediaProjectionAvailable;
    }

    public final boolean getMicCameraAvailable() {
        return this.micCameraAvailable;
    }

    public final void removeCallback(Callback callback) {
        WeakReference weakReference = new WeakReference(callback);
        DelayableExecutor delayableExecutor = this.uiExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        anonymousClass1.$callback = weakReference;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final PrivacyType getDominantPrivacyType(List<PrivacyItem> list) {
            return getOplusPrivacyConfigExImpl$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().dominantPrivacyType(list);
        }

        public final OplusPrivacyConfigEx getOplusPrivacyConfigExImpl$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            return (OplusPrivacyConfigEx) PrivacyConfig.oplusPrivacyConfigExImpl$delegate.getValue();
        }

        public final int getPrivacyColorRes(List<PrivacyItem> list) {
            return getOplusPrivacyConfigExImpl$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().privacyDotFillColorResForPrivacyItems(list);
        }

        public final boolean privacyItemsAreLocationOnly(List<PrivacyItem> list) {
            if (list.isEmpty()) {
                return false;
            }
            List<PrivacyItem> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return true;
            }
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((PrivacyItem) it.next()).getPrivacyType() != PrivacyType.TYPE_LOCATION) {
                    return false;
                }
            }
            return true;
        }

        private Companion() {
        }
    }
}
