package com.android.systemui.biometrics.dagger;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.launcher3.icons.IconProvider;
import com.android.systemui.biometrics.EllipseOverlapDetectorParams;
import com.android.systemui.biometrics.UdfpsUtils;
import com.android.systemui.biometrics.udfps.BoundingBoxOverlapDetector;
import com.android.systemui.biometrics.udfps.EllipseOverlapDetector;
import com.android.systemui.biometrics.udfps.OverlapDetector;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.display.data.repository.DisplayStateRepository;
import com.android.systemui.util.concurrency.ThreadFactory;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface BiometricsModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final DisplayStateRepository displayStateRepository(PerDisplayRepository perDisplayRepository) {
            Object obj = perDisplayRepository.get(0);
            obj.getClass();
            return ((SystemUIDisplaySubcomponent) obj).getDisplayStateRepository();
        }

        public final IconProvider provideIconProvider(Context context) {
            return new IconProvider(context);
        }

        public final OverlapDetector providesOverlapDetector() throws Resources.NotFoundException {
            List listSplit$default = StringsKt__StringsKt.split$default(Resources.getSystem().getStringArray(R.array.policy_exempt_apps)[Resources.getSystem().getInteger(R.integer.device_idle_light_idle_to_ms)], new String[]{","}, 0, 6);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(Float.valueOf(Float.parseFloat((String) it.next())));
            }
            if (((Number) arrayList.get(0)).floatValue() != 1.0f) {
                return new BoundingBoxOverlapDetector(((Number) arrayList.get(2)).floatValue());
            }
            float fFloatValue = ((Number) arrayList.get(3)).floatValue();
            float fFloatValue2 = ((Number) arrayList.get(2)).floatValue();
            int iFloatValue = (int) ((Number) arrayList.get(4)).floatValue();
            EllipseOverlapDetectorParams ellipseOverlapDetectorParams = new EllipseOverlapDetectorParams();
            ellipseOverlapDetectorParams.minOverlap = fFloatValue;
            ellipseOverlapDetectorParams.targetSize = fFloatValue2;
            ellipseOverlapDetectorParams.stepSize = iFloatValue;
            VarHandle.storeStoreFence();
            return new EllipseOverlapDetector(ellipseOverlapDetectorParams);
        }

        public final Executor providesPluginExecutor(ThreadFactory threadFactory) {
            return ((ThreadFactoryImpl) threadFactory).buildExecutorOnNewThread("biometrics");
        }

        public final UdfpsUtils providesUdfpsUtils() {
            return new UdfpsUtils();
        }
    }

    static Executor providesPluginExecutor(ThreadFactory threadFactory) {
        return Companion.providesPluginExecutor(threadFactory);
    }
}
