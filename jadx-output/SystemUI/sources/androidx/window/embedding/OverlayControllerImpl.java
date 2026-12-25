package androidx.window.embedding;

import android.content.res.Configuration;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArrayMap;
import androidx.core.util.Consumer;
import androidx.profileinstaller.ProfileInstaller$$ExternalSyntheticLambda0;
import androidx.window.RequiresWindowSdkExtension;
import androidx.window.WindowSdkExtensions;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.extensions.embedding.ActivityStack;
import androidx.window.extensions.embedding.ActivityStackAttributes;
import androidx.window.extensions.embedding.ActivityStackAttributesCalculatorParams;
import androidx.window.layout.WindowLayoutInfo;
import androidx.window.layout.WindowMetrics;
import androidx.window.layout.WindowMetricsCalculator;
import androidx.window.layout.adapter.extensions.ExtensionsWindowLayoutInfoAdapter;
import androidx.window.layout.util.DensityCompatHelper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@RequiresWindowSdkExtension
/* loaded from: classes5.dex */
public class OverlayControllerImpl {
    private final EmbeddingAdapter adapter;
    private final ActivityEmbeddingComponent embeddingExtension;
    private Function1 overlayAttributesCalculator;
    private final ReentrantLock globalLock = new ReentrantLock();
    private final Map<String, OverlayAttributes> overlayTagToDefaultAttributesMap = new ArrayMap();
    private final ArrayMap<String, OverlayAttributes> overlayTagToCurrentAttributesMap = new ArrayMap<>();
    private final ArrayMap<String, androidx.window.extensions.embedding.ActivityStack> overlayTagToContainerMap = new ArrayMap<>();
    private final ArrayMap<Consumer, androidx.window.extensions.core.util.function.Consumer<List<androidx.window.extensions.embedding.ActivityStack>>> overlayInfoToActivityStackCallbackMap = new ArrayMap<>();

    /* renamed from: $r8$lambda$_6E66zIkLbrhjwYPlU5iKk-ux04, reason: not valid java name */
    public static void m4808$r8$lambda$_6E66zIkLbrhjwYPlU5iKkux04(String str, OverlayControllerImpl overlayControllerImpl, Consumer consumer, List list) {
        OverlayInfo overlayInfo;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((androidx.window.extensions.embedding.ActivityStack) obj).getTag(), str)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            Path$$ExternalSyntheticBUOutline0.m$1(FileProvider$$ExternalSyntheticOutline0.m("There must be at most one overlay ActivityStack with ", str));
            return;
        }
        if (arrayList.isEmpty()) {
            overlayInfo = new OverlayInfo(str, null, null);
        } else {
            androidx.window.extensions.embedding.ActivityStack activityStack = (androidx.window.extensions.embedding.ActivityStack) CollectionsKt___CollectionsKt.first((List) arrayList);
            overlayControllerImpl.getClass();
            String tag = activityStack.getTag();
            tag.getClass();
            ArrayMap<String, OverlayAttributes> arrayMap = overlayControllerImpl.overlayTagToCurrentAttributesMap;
            String tag2 = activityStack.getTag();
            tag2.getClass();
            overlayInfo = new OverlayInfo(tag, arrayMap.get(tag2), overlayControllerImpl.adapter.translate$window(activityStack));
        }
        consumer.accept(overlayInfo);
    }

    public static ActivityStackAttributes $r8$lambda$_oQVyBdcHIFFow3aalpzyJDkhiM(OverlayControllerImpl overlayControllerImpl, ActivityStackAttributesCalculatorParams activityStackAttributesCalculatorParams) {
        ReentrantLock reentrantLock = overlayControllerImpl.globalLock;
        reentrantLock.lock();
        try {
            androidx.window.extensions.embedding.ParentContainerInfo parentContainerInfo = activityStackAttributesCalculatorParams.getParentContainerInfo();
            float fDensity = DensityCompatHelper.Companion.getInstance().density(parentContainerInfo.getConfiguration(), parentContainerInfo.getWindowMetrics());
            WindowMetricsCalculator.Companion companion = WindowMetricsCalculator.Companion;
            WindowMetrics windowMetricsTranslateWindowMetrics$window = companion.translateWindowMetrics$window(parentContainerInfo.getWindowMetrics(), fDensity);
            String activityStackTag = activityStackAttributesCalculatorParams.getActivityStackTag();
            ActivityEmbeddingOptionsImpl activityEmbeddingOptionsImpl = ActivityEmbeddingOptionsImpl.INSTANCE;
            OverlayAttributes overlayAttributesCalculateOverlayAttributes$window = overlayControllerImpl.calculateOverlayAttributes$window(activityStackTag, activityEmbeddingOptionsImpl.getOverlayAttributes$window(activityStackAttributesCalculatorParams.getLaunchOptions()), companion.translateWindowMetrics$window(activityStackAttributesCalculatorParams.getParentContainerInfo().getWindowMetrics(), fDensity), activityStackAttributesCalculatorParams.getParentContainerInfo().getConfiguration(), ExtensionsWindowLayoutInfoAdapter.INSTANCE.translate$window(windowMetricsTranslateWindowMetrics$window, parentContainerInfo.getWindowLayoutInfo()));
            activityEmbeddingOptionsImpl.putActivityStackAlignment$window(activityStackAttributesCalculatorParams.getLaunchOptions(), overlayAttributesCalculateOverlayAttributes$window.getBounds());
            return overlayControllerImpl.toActivityStackAttributes(overlayAttributesCalculateOverlayAttributes$window, parentContainerInfo);
        } finally {
            reentrantLock.unlock();
        }
    }

    public static Unit $r8$lambda$uQH4c_eGVX4Fhe6DCEn13XiTW0w(OverlayControllerImpl overlayControllerImpl, List list) {
        ReentrantLock reentrantLock = overlayControllerImpl.globalLock;
        reentrantLock.lock();
        try {
            Set<String> setKeySet = overlayControllerImpl.overlayTagToContainerMap.keySet();
            overlayControllerImpl.overlayTagToContainerMap.clear();
            ArrayMap<String, androidx.window.extensions.embedding.ActivityStack> arrayMap = overlayControllerImpl.overlayTagToContainerMap;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((androidx.window.extensions.embedding.ActivityStack) obj).getTag() != null) {
                    arrayList.add(obj);
                }
            }
            List<androidx.window.extensions.embedding.ActivityStack> list2 = CollectionsKt___CollectionsKt.toList(arrayList);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (androidx.window.extensions.embedding.ActivityStack activityStack : list2) {
                String tag = activityStack.getTag();
                tag.getClass();
                arrayList2.add(new Pair(tag, activityStack));
            }
            MapsKt__MapsKt.putAll(arrayMap, arrayList2);
            overlayControllerImpl.cleanUpDismissedOverlayContainerRecords(setKeySet);
            reentrantLock.unlock();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public OverlayControllerImpl(ActivityEmbeddingComponent activityEmbeddingComponent, EmbeddingAdapter embeddingAdapter) {
        this.embeddingExtension = activityEmbeddingComponent;
        this.adapter = embeddingAdapter;
        WindowSdkExtensions.Companion.getInstance().requireExtensionVersion$window(8);
        OverlayControllerImpl$$ExternalSyntheticLambda0 overlayControllerImpl$$ExternalSyntheticLambda0 = new OverlayControllerImpl$$ExternalSyntheticLambda0();
        overlayControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        activityEmbeddingComponent.setActivityStackAttributesCalculator(overlayControllerImpl$$ExternalSyntheticLambda0);
        OverlayControllerImpl$$ExternalSyntheticLambda1 overlayControllerImpl$$ExternalSyntheticLambda1 = new OverlayControllerImpl$$ExternalSyntheticLambda1();
        overlayControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        activityEmbeddingComponent.registerActivityStackCallback(new ProfileInstaller$$ExternalSyntheticLambda0(), new OverlayControllerActivityStackConsumer(overlayControllerImpl$$ExternalSyntheticLambda1));
    }

    public void addOverlayInfoCallback(String str, Executor executor, Consumer consumer) {
        ReentrantLock reentrantLock = this.globalLock;
        reentrantLock.lock();
        try {
            OverlayControllerImpl$$ExternalSyntheticLambda2 overlayControllerImpl$$ExternalSyntheticLambda2 = new OverlayControllerImpl$$ExternalSyntheticLambda2();
            overlayControllerImpl$$ExternalSyntheticLambda2.f$0 = str;
            overlayControllerImpl$$ExternalSyntheticLambda2.f$1 = this;
            overlayControllerImpl$$ExternalSyntheticLambda2.f$2 = consumer;
            VarHandle.storeStoreFence();
            this.overlayInfoToActivityStackCallbackMap.put(consumer, overlayControllerImpl$$ExternalSyntheticLambda2);
            this.embeddingExtension.registerActivityStackCallback(executor, overlayControllerImpl$$ExternalSyntheticLambda2);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final OverlayAttributes calculateOverlayAttributes$window(String str, OverlayAttributes overlayAttributes, WindowMetrics windowMetrics, Configuration configuration, WindowLayoutInfo windowLayoutInfo) {
        OverlayAttributes overlayAttributes2;
        String str2;
        OverlayAttributes updatedOverlayAttributes$window = getUpdatedOverlayAttributes$window(str);
        if (updatedOverlayAttributes$window != null) {
            overlayAttributes2 = updatedOverlayAttributes$window;
        } else {
            if (overlayAttributes == null) {
                Path$$ExternalSyntheticBUOutline0.m("Can't retrieve overlay attributes from launch options");
                return null;
            }
            overlayAttributes2 = overlayAttributes;
        }
        Function1 overlayAttributesCalculator$window = getOverlayAttributesCalculator$window();
        if (overlayAttributesCalculator$window != null) {
            str2 = str;
            OverlayAttributes overlayAttributes3 = (OverlayAttributes) overlayAttributesCalculator$window.invoke(new OverlayAttributesCalculatorParams(windowMetrics, configuration, windowLayoutInfo, str2, overlayAttributes2));
            if (overlayAttributes3 != null) {
                overlayAttributes2 = overlayAttributes3;
            }
        } else {
            str2 = str;
        }
        this.overlayTagToCurrentAttributesMap.put(str2, overlayAttributes2);
        return overlayAttributes2;
    }

    public final void cleanUpDismissedOverlayContainerRecords(Set set) {
        if (set.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Set<String> setKeySet = this.overlayTagToContainerMap.keySet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!setKeySet.contains(str) && this.embeddingExtension.getActivityStackToken(str) == null) {
                arrayList.add(str);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            this.overlayTagToDefaultAttributesMap.remove(str2);
            this.overlayTagToCurrentAttributesMap.remove(str2);
        }
    }

    public final Function1 getOverlayAttributesCalculator$window() {
        ReentrantLock reentrantLock = this.globalLock;
        reentrantLock.lock();
        try {
            return this.overlayAttributesCalculator;
        } finally {
            reentrantLock.unlock();
        }
    }

    public OverlayAttributes getUpdatedOverlayAttributes$window(String str) {
        return this.overlayTagToDefaultAttributesMap.get(str);
    }

    public void removeOverlayInfoCallback(Consumer consumer) {
        ReentrantLock reentrantLock = this.globalLock;
        reentrantLock.lock();
        try {
            androidx.window.extensions.core.util.function.Consumer<List<androidx.window.extensions.embedding.ActivityStack>> consumerRemove = this.overlayInfoToActivityStackCallbackMap.remove(consumer);
            if (consumerRemove != null) {
                this.embeddingExtension.unregisterActivityStackCallback(consumerRemove);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void setOverlayAttributesCalculator$window(Function1 function1) {
        ReentrantLock reentrantLock = this.globalLock;
        reentrantLock.lock();
        try {
            this.overlayAttributesCalculator = function1;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final ActivityStackAttributes toActivityStackAttributes(OverlayAttributes overlayAttributes, androidx.window.extensions.embedding.ParentContainerInfo parentContainerInfo) {
        return new ActivityStackAttributes.Builder().setRelativeBounds(EmbeddingBounds.Companion.translateEmbeddingBounds$window(overlayAttributes.getBounds(), this.adapter.translate$window(parentContainerInfo)).toRect()).setWindowAttributes(this.adapter.translateWindowAttributes$window()).build();
    }

    public void updateOverlayAttributes$window(String str, OverlayAttributes overlayAttributes) {
        ActivityStack.Token activityStackToken;
        ReentrantLock reentrantLock = this.globalLock;
        reentrantLock.lock();
        try {
            androidx.window.extensions.embedding.ActivityStack activityStack = this.overlayTagToContainerMap.get(str);
            if (activityStack == null || (activityStackToken = activityStack.getActivityStackToken()) == null) {
                activityStackToken = this.embeddingExtension.getActivityStackToken(str);
                if (activityStackToken == null) {
                    reentrantLock.unlock();
                    return;
                }
            }
            ActivityEmbeddingComponent activityEmbeddingComponent = this.embeddingExtension;
            androidx.window.extensions.embedding.ParentContainerInfo parentContainerInfo = activityEmbeddingComponent.getParentContainerInfo(activityStackToken);
            parentContainerInfo.getClass();
            activityEmbeddingComponent.updateActivityStackAttributes(activityStackToken, toActivityStackAttributes(overlayAttributes, parentContainerInfo));
            this.overlayTagToDefaultAttributesMap.put(str, overlayAttributes);
            this.overlayTagToCurrentAttributesMap.put(str, overlayAttributes);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
